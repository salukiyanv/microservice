package com.eazybytes.accounts.serivce.impl;


import com.eazybytes.accounts.constants.AccountConstant;
import com.eazybytes.accounts.dto.AccountDto;
import com.eazybytes.accounts.dto.CustomerDto;
import com.eazybytes.accounts.entity.AccountEntity;
import com.eazybytes.accounts.entity.CustomerEntity;
import com.eazybytes.accounts.exception.CustomerAlreadyExistsExeption;
import com.eazybytes.accounts.exception.ResourceNotFoundException;
import com.eazybytes.accounts.mapper.AccountMapper;
import com.eazybytes.accounts.mapper.CustomerMapper;
import com.eazybytes.accounts.repository.AccountRepository;
import com.eazybytes.accounts.repository.CustomerRepository;
import com.eazybytes.accounts.serivce.IAccountService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.Random;

@Service
@AllArgsConstructor
public class AccountServiceImpl implements IAccountService {

    private AccountRepository accountRepository;
    private CustomerRepository customerRepository;

    /**
     * @param customerDto
     */
    @Override
    public void createAccount(CustomerDto customerDto) {

        Optional<CustomerEntity> customerEntity = customerRepository.findByMobileNumber(customerDto.getMobileNumber());

        if (customerEntity.isPresent()) {
            throw new CustomerAlreadyExistsExeption("Customer already exists with the given phone number " +
                    customerDto.getMobileNumber());
        }
        CustomerEntity customer = CustomerMapper.mapToCustomerEntity(customerDto, new CustomerEntity());
        customerRepository.save(customer);

        createNewAccount(customer);
    }

    /**
     * @param mobileNumber
     * @return
     */
    @Override
    public CustomerDto fetchCustomerData(String mobileNumber) {

        CustomerEntity customerEntity = customerRepository.findByMobileNumber(mobileNumber).
                orElseThrow(() ->
                        new ResourceNotFoundException("Customer", "mobile number", mobileNumber));

        AccountEntity accountEntity = accountRepository.findByCustomerId(customerEntity.getCustomerId()).orElseThrow(
                () -> new ResourceNotFoundException("Account", "customer id", customerEntity.getCustomerId().toString())
        );

        CustomerDto customerDto = CustomerMapper.mapToCustomerDto(customerEntity, new CustomerDto());
        AccountDto accountDto = AccountMapper.mapToAccountsDto(accountEntity, new AccountDto());

        customerDto.setAccountDto(accountDto);

        return customerDto;
    }

    @Override
    public boolean updateCustomer(CustomerDto customerDto) {
        boolean isUpdated = false;
        AccountDto accountDto = customerDto.getAccountDto();

        if (accountDto != null) {

            AccountEntity accountEntity = accountRepository.findById(accountDto.getAccountNumber()).orElseThrow(
                    () -> new ResourceNotFoundException("Account", "Account number", accountDto.getAccountNumber().toString()));
            accountEntity = AccountMapper.mapToAccounts(accountDto, accountEntity);
            accountEntity = accountRepository.save(accountEntity);

            Long customerId = accountEntity.getCustomerId();
            CustomerEntity customerEntity = customerRepository.findById(accountEntity.getCustomerId())
                    .orElseThrow(() -> new ResourceNotFoundException("Customer", "Customer number", customerId.toString()));

            customerEntity = CustomerMapper.mapToCustomerEntity(customerDto, customerEntity);
            customerRepository.save(customerEntity);

            isUpdated = true;

        }
        return isUpdated;
    }

    @Override
    public boolean deleteAccount(String mobileNumber) {

        CustomerEntity customerEntity = customerRepository.findByMobileNumber(mobileNumber)
                .orElseThrow(()-> new ResourceNotFoundException("Customer", "Mobile Number", mobileNumber));

        accountRepository.deleteByCustomerId(customerEntity.getCustomerId());
        customerRepository.deleteById(customerEntity.getCustomerId());

        return  true;
    }

    private void createNewAccount(CustomerEntity customer) {

        AccountEntity accountEntity = new AccountEntity();

        Random random = new Random();
        Long accountNumber = 1_000_000_000L + (long) (random.nextDouble() * 9_000_000_000L);
        accountEntity.setAccountNumber(accountNumber);
        accountEntity.setAccountType(AccountConstant.SAVINGS);
        accountEntity.setBranchAddress(AccountConstant.ADDRESS);
        accountEntity.setCustomerId(customer.getCustomerId());

        accountRepository.save(accountEntity);
    }


}
