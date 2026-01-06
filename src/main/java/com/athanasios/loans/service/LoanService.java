package com.athanasios.loans.service;

import com.athanasios.loans.dto.LoanDto;

public interface LoanService {
    void createLoan(String mobileNumber);
    LoanDto fetchLoan(String mobileNumber);
    boolean updateLoan(LoanDto loansDto);
    boolean deleteLoan(String mobileNumber);
}
