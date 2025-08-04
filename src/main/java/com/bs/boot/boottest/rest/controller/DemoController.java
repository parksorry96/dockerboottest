package com.bs.boot.boottest.rest.controller;

import com.bs.boot.boottest.rest.model.dto.DemoDTO;
import com.bs.boot.boottest.rest.model.service.DemoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.CacheControl;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/*
    RestAPI로 만들기!

*/
@RequiredArgsConstructor
@RestController//@Controller, @ResponseBody
@RequestMapping("/demos")
public class DemoController {

    private final DemoService demoService;

    @Operation(summary="회원전체 조회",description = "저장된 회원정보 전체를 조회하는 기능")
    @ApiResponses(value={
            @ApiResponse(responseCode="200", description = "전체회원조회를 완료"),
            @ApiResponse(responseCode="404", description = "회원이 없음")
    })
    @GetMapping
    public ResponseEntity<List<DemoDTO>> findByAll(){
        return ResponseEntity.ok().body(demoService.findByAll());
//                .cacheControl(
//                        CacheControl.maxAge(2, TimeUnit.MINUTES)
//                                .cachePrivate()
//                ).body(demoService.findByAll());
    }

    @GetMapping("/{no}")
    public DemoDTO findByNo(
            @Parameter(description = "찾을 회원번호",
                    example = "1") @PathVariable("no") Integer no){
        return demoService.findByNo(no);
    }

    //저장 수정 삭제
    @PostMapping
    public ResponseEntity save(@Valid @RequestBody DemoDTO demo,
                               BindingResult bindResult){
        if(bindResult.hasErrors()){
            List<Map<String,String>> responseData=
                    bindResult.getFieldErrors().stream()
                    .map(err->
                            Map.of("field",err.getField(),
                            "message",err.getDefaultMessage()))
                    .toList();
            return ResponseEntity
                    .status(HttpStatus.UNPROCESSABLE_ENTITY)
                    .body(responseData);
        }
        try {
            demoService.insertDemo(demo);
        }catch (Exception e){
            return ResponseEntity.badRequest().body("저장실패");
        }
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(demo);
//                .build();
    }


    @PutMapping
    public ResponseEntity update(@RequestBody DemoDTO demo){
       try {
           demoService.updateDemo(demo);
       }catch (Exception e){
           return ResponseEntity.badRequest().body("수정실패");
       }
        return ResponseEntity.ok().body("수정성공");
    }
    @DeleteMapping("/{no}")
    public ResponseEntity delete(@PathVariable Integer no){
        try{
            demoService.deleteDemo(no);
        }catch (Exception e){
            return ResponseEntity.badRequest().build();
        }
        return ResponseEntity.noContent().build();
    }


//    @PostMapping("/upload")
//    public ResponseEntity upload(MultipartFile file){
//
//    }
}
