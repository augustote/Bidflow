package com.bidflow.shared.infrastructure.web;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.bidflow.shared.infrastructure.web.dto.ApplicationInfoResponse;

import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/v1")
public class ApplicationInfoController {
    
    @GetMapping("/info")
    public Mono<ApplicationInfoResponse> getApplicationInfo() {
        ApplicationInfoResponse info = new ApplicationInfoResponse(
            "BidFlow",
            "0.0.1",
            "Reactive real-time auction platform",
            "RUNNING"
        );

        return Mono.just(info);
    }
}
