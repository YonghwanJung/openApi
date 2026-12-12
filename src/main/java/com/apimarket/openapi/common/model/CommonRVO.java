package com.apimarket.openapi.common.model;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CommonRVO {

    //keyindex
    private long keyindex;

    //API호출 결과 코드
    private String resultCode;

    //API호출 결과 메시지
    private String resultMsg;

    //총건수
    private long totalCount;

    //검색건수
    private long numOfRows;

    //페이지 번호
    private long pageNo;

}
