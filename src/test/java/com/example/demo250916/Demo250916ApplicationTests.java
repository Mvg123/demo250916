package com.example.demo250916;

import com.example.demo250916.dao.BoardMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class Demo250916ApplicationTests {

    @Autowired
    private BoardMapper boardMapper;

    @Test
    void contextLoads() {

    }

}
