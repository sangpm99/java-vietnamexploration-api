package com.vietnamexploration.vietnam_exploration_api.controllers;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.InputStream;
import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class FrController {
    @GetMapping("/api/fr/getContent")
    public Map<String, Object> getContent() throws Exception {
        ObjectMapper mapper = new ObjectMapper();
        InputStream is = getClass().getResourceAsStream("/static/json/fr.json");
        return mapper.readValue(is, new TypeReference<Map<String, Object>>() {});
    }
}
