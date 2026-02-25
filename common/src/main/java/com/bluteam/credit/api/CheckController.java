package com.bluteam.credit.api;


import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CheckController {
    @GetMapping("/test")
    public ResponseEntity<String>get(){
        return ResponseEntity.ok("test");
    }
}
