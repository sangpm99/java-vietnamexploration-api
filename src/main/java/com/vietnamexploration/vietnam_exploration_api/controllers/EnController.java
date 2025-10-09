package com.vietnamexploration.vietnam_exploration_api.controllers;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.InputStream;
import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class EnController {
    @GetMapping("/api/en/getLayout")
    public Map<String, Object> getLayout() throws Exception {
        ObjectMapper mapper = new ObjectMapper();
        InputStream is = getClass().getResourceAsStream("/static/json/layouts/en.json");
        return mapper.readValue(is, new TypeReference<Map<String, Object>>() {});
    }

    @GetMapping("/api/en/getHomePage")
    public Map<String, Object> getContent() throws Exception {
        ObjectMapper mapper = new ObjectMapper();
        InputStream is = getClass().getResourceAsStream("/static/json/pages/home/en.json");
        return mapper.readValue(is, new TypeReference<Map<String, Object>>() {});
    }
}