package com.athanasios.loans.service;

import com.athanasios.loans.constants.LoanConstants;
import com.athanasios.loans.dto.LoanDto;
import com.athanasios.loans.entity.Loan;
import com.athanasios.loans.exception.LoanAlreadyExistsException;
import com.athanasios.loans.exception.ResourceNotFoundException;
import com.athanasios.loans.mapper.LoanMapper;
import com.athanasios.loans.repository.LoanRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.Random;

@Service
public class LoanServiceImpl implements LoanService {

   private LoanRepository loanRepository;

    public LoanServiceImpl(LoanRepository loanRepository) {
        this.loanRepository = loanRepository;
    }


    @Override
    public void createLoan(String mobileNumber) {
        Optional<Loan> optionalLoan= loanRepository.findByMobileNumber(mobileNumber);
        if(optionalLoan.isPresent()){
            throw new LoanAlreadyExistsException("Loan already registered with given mobileNumber "+mobileNumber);
        }
        loanRepository.save(createNewLoan(mobileNumber));
    }

    private Loan createNewLoan(String mobileNumber) {
        Loan newLoan = new Loan();
        long randomLoanNumber = 100000000000L + new Random().nextInt(900000000);
        newLoan.setLoanNumber(Long.toString(randomLoanNumber));
        newLoan.setMobileNumber(mobileNumber);
        newLoan.setLoanType(LoanConstants.HOME_LOAN);
        newLoan.setTotalLoan(LoanConstants.NEW_LOAN_LIMIT);
        newLoan.setAmountPaid(0);
        newLoan.setOutstandingAmount(LoanConstants.NEW_LOAN_LIMIT);
        return newLoan;
    }

    @Override
    public LoanDto fetchLoan(String mobileNumber) {
        Loan loans = loanRepository
                .findByMobileNumber(mobileNumber)
                .orElseThrow(
                        () -> new ResourceNotFoundException(
                                "Loan",
                                "mobileNumber",
                                mobileNumber)
        );
        return LoanMapper.mapToLoanDto(loans, new LoanDto());
    }

    @Override
    public boolean updateLoan(LoanDto loanDto) {
        Loan loan = loanRepository
                .findByLoanNumber(loanDto.getLoanNumber())
                .orElseThrow(
                        () -> new ResourceNotFoundException(
                                "Loan",
                                "LoanNumber",
                                loanDto.getLoanNumber()));

        LoanMapper.mapToLoan(loanDto, loan);
        loanRepository.save(loan);
        return  true;
    }

    @Override
    public boolean deleteLoan(String mobileNumber) {
        Loan loan = loanRepository
                .findByMobileNumber(mobileNumber)
                .orElseThrow(
                        () -> new ResourceNotFoundException(
                                "Loan",
                                "mobileNumber",
                                mobileNumber));

        loanRepository.deleteById(loan.getLoanId());
        return true;
    }
}
