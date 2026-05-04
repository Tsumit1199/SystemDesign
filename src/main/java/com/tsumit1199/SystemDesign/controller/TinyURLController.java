package com.tsumit1199.SystemDesign.controller;

import org.apache.coyote.Response;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/")
public class TinyURLController {
    @GetMapping
    public ResponseEntity<String> getURL(@PathVariable String ID){
        String res = "Hello World" + ID;
        return ResponseEntity.ok(res);
    }
}
