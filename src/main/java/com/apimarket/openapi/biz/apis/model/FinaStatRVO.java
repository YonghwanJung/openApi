package com.apimarket.openapi.biz.apis.model;

import java.math.BigDecimal;

import com.apimarket.openapi.common.model.CommonRVO;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class FinaStatRVO extends CommonRVO{

    //법인등록번호
    private String crno;

    //통화 코드
    private String curCd;

    //사업연도
    private String bizYear;

    //재무제표구분코드
    private String fnclDcd;

    //재무제표구분코드명
    private String fnclDcdNm;

    //계정과목ID
    private String acitId;

    //계정과목명
    private String acitNm;

    //기준일자
    private String basDt;

    //당기계정과목금액
    private BigDecimal crtmAcitAmt;

    //전기계정과목금액
    private BigDecimal pvtrAcitAmt;

    //전전기계정과목금액
    private BigDecimal bpvtrAcitAmt;

}
