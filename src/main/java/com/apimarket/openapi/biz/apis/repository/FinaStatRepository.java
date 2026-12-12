package com.apimarket.openapi.biz.apis.repository;

import org.mybatis.spring.SqlSessionTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.apimarket.openapi.biz.apis.model.FinaStatVO;

@Repository
public class FinaStatRepository {
    private static final String MAPPER_NAME_SPACE = "mapper.FinaStatMapper.";

    @Autowired
    private SqlSessionTemplate sqlSessionTemplate;

//    public List<ImsiVo> getImsiInfoAll() {
//        return sqlSessionTemplate.selectList(MAPPER_NAME_SPACE + "selectImsiInfoAll");
//    }

    public int insertFinaStat(FinaStatVO finaStatVO) {
        return sqlSessionTemplate.insert(MAPPER_NAME_SPACE + "insertFinaStat" ,finaStatVO);
    }

    public int deleteFinaStat(FinaStatVO finaStatVO) {
        return sqlSessionTemplate.insert(MAPPER_NAME_SPACE + "deleteFinaStat" ,finaStatVO);
    }


}
