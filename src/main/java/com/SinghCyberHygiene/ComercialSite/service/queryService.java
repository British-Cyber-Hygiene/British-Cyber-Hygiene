package com.SinghCyberHygiene.ComercialSite.service;

import com.SinghCyberHygiene.ComercialSite.model.QueryDetails;
import com.SinghCyberHygiene.ComercialSite.repo.QueryRepository;
import lombok.SneakyThrows;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.sql.SQLException;
import java.util.List;

@Service
public class queryService {

    @Autowired
    private QueryRepository queryRepository;

    public void saveQuery(QueryDetails queryDetails) throws SQLException, ClassNotFoundException {
        System.out.println("in service layer adding Queries = " + queryDetails);
        queryRepository.save(queryDetails);

    }

    @SneakyThrows
    public List<QueryDetails> getAllQueries() {
        return queryRepository.findAll();
    }

    public List<QueryDetails> getSingleUserQuery(int queryNo) throws SQLException {
        System.out.println("Query Service test");
        return null;//\\\(List<QueryDetails>) queryRepository.findById(queryNo).orElse(new QueryDetails());

    }

    public List<QueryDetails> queryDetailsById(int id) {
        return queryRepository.findAllById(id);
    }
}
