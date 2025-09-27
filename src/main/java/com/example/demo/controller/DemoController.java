package com.example.demo.controller;

import com.example.demo.Service.DemoService;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DemoController {

    @Autowired
    private DemoService demoService;

    @GetMapping("/remove")
    public ResponseEntity<String> stringRemover(@RequestParam String element) {
        // For strings with less than 2 characters, return a 400 Bad Request response
        if(StringUtils.trim(element).isEmpty() || element.length() < 2) {
            return ResponseEntity.status(400).body("Bad Request");
        }

        String result = demoService.processString(element);
        return ResponseEntity.status(200).body(result);
    }
}
