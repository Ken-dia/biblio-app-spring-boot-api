package com.kendia.biblio_app.mappers;

import com.kendia.biblio_app.Models.Loan;
import com.kendia.biblio_app.dtos.LoanDto;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface LoanMapper {

    LoanDto toLoanDto(Loan loan);
    Loan toLoan(LoanDto loanDto);
}
