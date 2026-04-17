package com.eazybytes.accounts.Service;

import com.eazybytes.accounts.dto.CustomersDto;

public interface AccountsService {
    void createAccount(CustomersDto customersDto);
    CustomersDto fetchAccount(String mobileNumber);
    boolean updateAccount(CustomersDto customerDto);
    boolean deleteAccount(String mobileNumber);
}
