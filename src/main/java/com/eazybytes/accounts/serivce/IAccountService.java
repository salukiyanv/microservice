package com.eazybytes.accounts.serivce;

import com.eazybytes.accounts.dto.CustomerDto;

public interface IAccountService {

    /**
     *
     * @param customerDto
     */
    public void createAccount(CustomerDto customerDto);
}
