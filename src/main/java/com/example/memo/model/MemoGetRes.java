package com.example.memo.model;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class MemoGetRes {
    private Long id;
    private String title;
    private String content;
}
