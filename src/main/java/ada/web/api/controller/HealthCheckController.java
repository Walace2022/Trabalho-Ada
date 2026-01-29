package ada.web.api.controller;

import ada.web.api.domain.dtos.healthcheck.HealthCheck;
import ada.web.api.wrappers.result.Result;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController()
@RequestMapping("/healthcheck")
public class HealthCheckController {
    @GetMapping
    public ResponseEntity<?> get(){
        return Result.ok(new HealthCheck("1.0.0")).build();
    }
}

