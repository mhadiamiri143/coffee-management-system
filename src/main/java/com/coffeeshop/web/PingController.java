package com.coffeeshop.web;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Smallest possible controller. It lets us (and Docker/CI later) check that the
 * application started and answers HTTP requests. It will be replaced by a real
 * health check in a later phase.
 */
@RestController
public class PingController {

    @GetMapping("/api/ping")
    public String ping() {
        return "pong";
    }
}
