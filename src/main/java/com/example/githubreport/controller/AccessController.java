package com.example.githubreport.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.githubreport.service.AccessService;

@RestController
@RequestMapping("/api")
public class AccessController {

    @Autowired
    private AccessService service;

    @GetMapping("/access-report")
    public Map<String, List<Map<String, String>>> getReport(
            @RequestParam String org) {

        return service.generateReport(org);
    }
}