package com.study.board.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

@Entity //테이블을 의미함
@Data
public class Board {

    @Id //기본키
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id; //테이블 타입들

    private String title;

    private String content;
}
