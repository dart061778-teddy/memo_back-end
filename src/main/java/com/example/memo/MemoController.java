package com.example.memo;

import com.example.memo.model.FilterReq;
import com.example.memo.model.MemoPostReq;
import com.example.memo.model.MemoPutReq;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/memo")
public class MemoController {
    private final MemoService memoService;

    @GetMapping("/list")
    public ResponseEntity<?> memoList(@ModelAttribute FilterReq req) {

        return ResponseEntity.ok(memoService.memoList(req));
    }

    @PostMapping
    public ResponseEntity<?> save(@RequestBody MemoPostReq req){
        memoService.save(req);
        return ResponseEntity.ok(req);
    }
    @PutMapping
    public ResponseEntity<?> update(@RequestBody MemoPutReq req){
        memoService.update(req);
        return ResponseEntity.ok("수정했습니다");
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> listId(@PathVariable Long id){

        return ResponseEntity.ok(memoService.listId(id));
    }

//    @GetMapping("/list")
//    public ResponseEntity<?> select(MemoPostReq res){
//        memoService.resList();
//        return ResponseEntity.ok(memoService.resList());
//    }

    @GetMapping
    public ResponseEntity<?> search(@ModelAttribute FilterReq req){
        return ResponseEntity.ok(memoService.search(req));
    }

    @DeleteMapping
    public ResponseEntity<?> delete(@RequestParam Long id){
        return ResponseEntity.ok(id);
    }

    @PutMapping("/re")
    public ResponseEntity<?> memoRestore(@RequestParam("id") Long id){
        return ResponseEntity.ok(id);
    }
}
