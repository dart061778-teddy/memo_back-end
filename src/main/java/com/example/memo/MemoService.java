package com.example.memo;

import com.example.memo.model.FilterReq;
import com.example.memo.model.MemoGetRes;
import com.example.memo.model.MemoPostReq;
import com.example.memo.model.MemoPutReq;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MemoService {
    private final MemoMapper memoMapper;

    public List<MemoGetRes> memoList(FilterReq req){
        return memoMapper.memoList(req);
    }

    public void save(MemoPostReq req){
        memoMapper.save(req);
    }

    public void update(MemoPutReq req) {
        memoMapper.update(req);
    }

    public List<MemoGetRes> resList(){
        return memoMapper.resList();
    }

    public MemoGetRes listId(Long id) {
       return memoMapper.listId(id);
    }
    public List<MemoGetRes> search(FilterReq id) {
        return memoMapper.search(id);
    }
    public void delete(Long id){
        memoMapper.delete(id);
    }
    public void memoRestore(Long id){
        memoMapper.memoRestore(id);
    }
}
