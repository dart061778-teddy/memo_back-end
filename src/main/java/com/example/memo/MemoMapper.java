package com.example.memo;

import com.example.memo.model.FilterReq;
import com.example.memo.model.MemoGetRes;
import com.example.memo.model.MemoPostReq;
import com.example.memo.model.MemoPutReq;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface MemoMapper {
    List<MemoGetRes> memoList(FilterReq req);

    void save(MemoPostReq req);

    void update(MemoPutReq req);

    MemoGetRes listId(Long id);

    List<MemoGetRes> resList();

    List<MemoGetRes> search(FilterReq id);

    void delete(Long id);

    void memoRestore(Long id);

}
