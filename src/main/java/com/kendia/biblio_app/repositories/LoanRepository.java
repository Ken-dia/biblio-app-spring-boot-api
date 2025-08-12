package com.kendia.biblio_app.repositories;

import com.kendia.biblio_app.Models.Loan;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LoanRepository extends JpaRepository<Loan, Long> {
}
