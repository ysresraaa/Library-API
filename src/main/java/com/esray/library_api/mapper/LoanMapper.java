package com.esray.library_api.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import com.esray.library_api.dto.loan.LoanCreateRequest;
import com.esray.library_api.dto.loan.LoanResponse;
import com.esray.library_api.models.Loan;

@Mapper(componentModel = "spring")
public interface LoanMapper {

    @Mapping(target = "key", ignore = true)
    @Mapping(target = "okur", ignore = true)
    @Mapping(target = "kitap", ignore = true)
    @Mapping(target = "geldi", ignore = true)
    @Mapping(target = "gelisTarihi", ignore = true)
    Loan toEntity(LoanCreateRequest req);

    @Mapping(target = "okurAdSoyad", expression = "java(entity.getOkur().getAd() + \" \" + entity.getOkur().getSoyad())")
    @Mapping(target = "kitapAd", source = "kitap.ad")
    LoanResponse toResponse(Loan entity);
}
