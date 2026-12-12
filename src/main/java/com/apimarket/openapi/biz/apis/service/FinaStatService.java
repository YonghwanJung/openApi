package com.apimarket.openapi.biz.apis.service;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

import org.json.JSONArray;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.apimarket.openapi.biz.apis.model.FinaStatQVo;
import com.apimarket.openapi.biz.apis.model.FinaStatVO;
import com.apimarket.openapi.biz.apis.repository.FinaStatRepository;


@Service
public class FinaStatService {
    @Autowired
    private FinaStatRepository finaStatRepository;

    public static final int PAGE_NO = 1;
    public static final long NUM_OF_ROWS = 10000;
    public static final String BS_END_URL = "http://apis.data.go.kr/1160100/service/GetFinaStatInfoService_V2/getBs_V2";
    public static final String INCO_END_URL = "http://apis.data.go.kr/1160100/service/GetFinaStatInfoService_V2/getIncoStat_V2";

    public void loadFinaStat( FinaStatQVo finaStatQVo) throws IOException
    {

        // 1. DB DELETE
        FinaStatVO finaStatDeleteVo = new FinaStatVO();
        finaStatDeleteVo.setCrno(finaStatQVo.getCrno());
        finaStatDeleteVo.setBizYear(finaStatQVo.getBizYear());

        finaStatRepository.deleteFinaStat(finaStatDeleteVo);

        // 2. 재무상태표 Load
        loadFinaStatRun( finaStatQVo , BS_END_URL);

        // 3. 손익계산서 Load
        loadFinaStatRun( finaStatQVo , INCO_END_URL);

    }

    private void loadFinaStatRun( FinaStatQVo finaStatQVo , String baseUrl)
            throws IOException {

        // 1. 공공데이터포털에서 발급받은 인증키 (Decoding 키 사용 시 URLEncoder로 인코딩)
        String serviceKey = "29d252d9d50f54bbf6af5154e7d0fe56275c7f43f826d624bcb32ce4c2d14d7f";

        // 2. 요청 파라미터 구성
        StringBuilder urlBuilder = new StringBuilder(baseUrl);
        urlBuilder.append("?" + URLEncoder.encode("serviceKey", "UTF-8") + "=" + URLEncoder.encode(serviceKey, "UTF-8"));
        urlBuilder.append("&" + URLEncoder.encode("pageNo", "UTF-8") + "=" + URLEncoder.encode(String.valueOf(PAGE_NO), "UTF-8")); // 페이지 번호
        urlBuilder.append("&" + URLEncoder.encode("numOfRows", "UTF-8") + "=" + URLEncoder.encode(String.valueOf(NUM_OF_ROWS), "UTF-8")); // 한 페이지 결과 수
        urlBuilder.append("&" + URLEncoder.encode("resultType", "UTF-8") + "=" + URLEncoder.encode("json", "UTF-8")); // 응답 형식 (xml 또는 json)
        urlBuilder.append("&" + URLEncoder.encode("crno", "UTF-8") + "=" + URLEncoder.encode(finaStatQVo.getCrno(), "UTF-8")); // 법인등록번호 (예: 삼성전자)
        urlBuilder.append("&" + URLEncoder.encode("bizYear", "UTF-8") + "=" + URLEncoder.encode(finaStatQVo.getBizYear(), "UTF-8")); // 사업연도

        // 3. HTTP GET 요청 실행
        URL url = new URL(urlBuilder.toString());
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        conn.setRequestMethod("GET");
        conn.setRequestProperty("Content-type", "application/json");

        // 4. 응답 코드 확인 및 데이터 읽기
        int responseCode = conn.getResponseCode();
        BufferedReader rd;
        if (responseCode >= 200 && responseCode <= 300) {
            rd = new BufferedReader(new InputStreamReader(conn.getInputStream(), StandardCharsets.UTF_8));
        } else {
            rd = new BufferedReader(new InputStreamReader(conn.getErrorStream(), StandardCharsets.UTF_8));
        }

        StringBuilder sb = new StringBuilder();
        String line;
        while ((line = rd.readLine()) != null) {
            sb.append(line);
        }
        rd.close();
        conn.disconnect();
        String result = sb.toString();

        // 5. 결과 출력
        System.out.println("Response Code: " + responseCode);
        System.out.println("Response Body: " + result);

        JSONObject jObject = new JSONObject(result);
        JSONArray item = jObject.getJSONObject("response").getJSONObject("body").getJSONObject("items").getJSONArray("item");
        FinaStatVO finaStatInsertVo ;

        // 6. 배열의 모든 아이템을 출력하여 저장한다.
        for (int i = 0; i < item.length(); i++) {
            JSONObject obj = item.getJSONObject(i);
            finaStatInsertVo = new FinaStatVO();
            finaStatInsertVo.setBasDt(obj.getString("basDt"));
            finaStatInsertVo.setCrno(obj.getString("crno"));
            finaStatInsertVo.setCurCd(obj.getString("curCd"));
            finaStatInsertVo.setBizYear(obj.getString("bizYear"));
            finaStatInsertVo.setFnclDcd(obj.getString("fnclDcd"));
            finaStatInsertVo.setFnclDcdNm(obj.getString("fnclDcdNm"));
            finaStatInsertVo.setAcitId(obj.getString("acitId"));
            finaStatInsertVo.setAcitNm(obj.getString("acitNm"));
            finaStatInsertVo.setCrtmAcitAmt(obj.getBigDecimal("crtmAcitAmt"));
            finaStatInsertVo.setPvtrAcitAmt(obj.getBigDecimal("pvtrAcitAmt"));
            finaStatInsertVo.setBpvtrAcitAmt(obj.getBigDecimal("bpvtrAcitAmt"));
            finaStatRepository.insertFinaStat(finaStatInsertVo);
        }

    }

}
