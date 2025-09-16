package com.example.demo250916.controller;

import com.example.demo250916.dao.BoardMapper;
import com.example.demo250916.model.Board;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class MyController {

    @Autowired
    private BoardMapper boardMapper;

    @GetMapping("/index")
    public String index(){

        List<Board> boards = boardMapper.findAll();
        for(Board board:boards){
            System.out.println(board);
        }
        return "index";
    }
}
