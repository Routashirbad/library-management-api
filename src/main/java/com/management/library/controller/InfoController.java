package com.management.library.controller;

import com.management.library.dto.ApiInfoResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class InfoController {

    @Value("${app.name}")
    private String appName;

    @Value("${app.version}")
    private String appVersion;

    @GetMapping("/info")
    public ResponseEntity<ApiInfoResponse> getInfo(){
        ApiInfoResponse response = new ApiInfoResponse();
        response.setAppName(appName);
        response.setVersion(appVersion);
        return ResponseEntity.ok(response);
    }
}
