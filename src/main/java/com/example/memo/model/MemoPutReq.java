package com.example.memo.model;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class MemoPutReq {
    private Long id;
    private String title;
    private String content;
}
