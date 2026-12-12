package com.apimarket.openapi.biz.apis.controller;

import java.io.IOException;
import java.nio.charset.Charset;
import java.time.LocalDate;
import java.time.ZoneId;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.apimarket.openapi.biz.apis.model.FinaStatQVo;
import com.apimarket.openapi.biz.apis.service.FinaStatService;
import com.apimarket.openapi.config.data.Message;
import com.apimarket.openapi.config.data.StatusEnum;

@RestController
@RequestMapping(value = "/apis/finaStat")
public class FinaStatController {

    @Autowired
    private FinaStatService finaStatService;

    public static final int START_YEAR = 1980;

    @RequestMapping(value = "/loadfinaStat" , method = RequestMethod.POST)
    public ResponseEntity<Message> loadFinaStat(@RequestBody FinaStatQVo finaStatQVo)
            throws IOException {
        System.out.println("start loadFinaStat");

        finaStatService.loadFinaStat(finaStatQVo);

        String rt = "success";
        Message message = new Message();
        HttpHeaders headers= new HttpHeaders();
        headers.setContentType(new MediaType("application", "json", Charset.forName("UTF-8")));
        message.setCode(StatusEnum.OK);
        message.setData(rt);
        return new ResponseEntity<>(message, headers, HttpStatus.OK);
    }

    @RequestMapping(value = "/loadfinaStatAllYear" , method = RequestMethod.POST)
    public ResponseEntity<Message> loadFinaStatAllYear(@RequestBody String crno)
            throws IOException {
        System.out.println("start loadFinaStatAllYear");
        // 시스템 기본 시간대 기준 현재 연도 (int)
        int nowYear = LocalDate.now().getYear();

        System.out.println(nowYear);
        FinaStatQVo finaStatQVo;
        for(int year = START_YEAR ; year <= nowYear ; year ++)
        {
        	finaStatQVo = new FinaStatQVo();
        	String yearStr = String.valueOf(year);
        	finaStatQVo.setCrno(crno);
        	finaStatQVo.setBizYear(yearStr);
            finaStatService.loadFinaStat(finaStatQVo);
        }

        String rt = "success";
        Message message = new Message();
        HttpHeaders headers= new HttpHeaders();
        headers.setContentType(new MediaType("application", "json", Charset.forName("UTF-8")));
        message.setCode(StatusEnum.OK);
        message.setData(rt);
        return new ResponseEntity<>(message, headers, HttpStatus.OK);
    }

}
