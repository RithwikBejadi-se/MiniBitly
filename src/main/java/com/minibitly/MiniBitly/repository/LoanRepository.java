package com.minibitly.MiniBitly.repository;

import com.minibitly.MiniBitly.model.Loan;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface LoanRepository extends JpaRepository<Loan, Long> {

    Optional<Loan> findByBankNameAndBorrowerName(String bankName, String borrowerName);
}
