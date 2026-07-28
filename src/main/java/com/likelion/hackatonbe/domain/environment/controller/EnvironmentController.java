package com.likelion.hackatonbe.domain.environment.controller;

import com.likelion.hackatonbe.domain.environment.dto.EnvironmentRequest;
import com.likelion.hackatonbe.domain.environment.dto.EnvironmentResponse;
import com.likelion.hackatonbe.domain.environment.service.EnvironmentService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/v1/environment")
public class EnvironmentController {

    private final EnvironmentService service;

    public EnvironmentController(EnvironmentService service) {
        this.service = service;
    }

    @PostMapping("/observations")
    @ResponseStatus(HttpStatus.CREATED)
    public EnvironmentResponse save(@Valid @RequestBody EnvironmentRequest request) {
        return service.save(request);
    }

    @GetMapping("/latest")
    public EnvironmentResponse latest(
            @RequestParam Integer gridX,
            @RequestParam Integer gridY,
            @RequestParam(defaultValue = "false") boolean allowStale
    ) {
        return service.latest(gridX, gridY, allowStale);
    }
}
