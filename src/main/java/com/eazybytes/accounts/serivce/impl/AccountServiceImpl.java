package com.eazybytes.accounts.serivce.impl;


import com.eazybytes.accounts.dto.CustomerDto;
import com.eazybytes.accounts.entity.CustomerEntity;
import com.eazybytes.accounts.exception.CustomerAlreadyExistsExeption;
import com.eazybytes.accounts.mapper.CustomerMapper;
import com.eazybytes.accounts.repository.AccountRepository;
import com.eazybytes.accounts.repository.CustomerRepository;
import com.eazybytes.accounts.serivce.IAccountService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@AllArgsConstructor
public class AccountServiceImpl implements IAccountService {

    private AccountRepository accountRepository;
    private CustomerRepository customerRepository;

    /**
     *
     * @param customerDto
     */
    @Override
    public void createAccount(CustomerDto customerDto) {

        Optional<CustomerEntity> customerEntity = customerRepository.findByMobileNumber(customerDto.getMobileNumber());

        if(customerEntity.isPresent()){
            throw new CustomerAlreadyExistsExeption("Customer already exists with the given phone number "+
                    customerDto.getMobileNumber() );
        }

        CustomerEntity customer = CustomerMapper.mapToCustomerEntity(customerDto, new CustomerEntity());

    }
}
