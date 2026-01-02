package com.eazybytes.accounts.serivce;

import com.eazybytes.accounts.dto.CustomerDto;

public interface IAccountService {

    /**
     *
     * @param customerDto
     */
    public void createAccount(CustomerDto customerDto);

    /**
     *
     * @param mobileNumber
     * @return
     */
    public CustomerDto fetchCustomerData(String mobileNumber);

    /**
     *
     * @param customerDto
     * @return
     */
    public boolean updateCustomer(CustomerDto customerDto);

    /**
     * 
     * @param mobileNumber
     * @return
     */
    public boolean deleteAccount(String mobileNumber);
}
