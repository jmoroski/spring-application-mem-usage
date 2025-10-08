/*
 * Copyright (c) Omnissa, LLC. All rights reserved.
 *
 * This product is protected by copyright and intellectual property laws in the
 * United States and other countries as well as by international treaties.
 * -- Omnissa Restricted
 */
package com.baseline.configuration;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(path = "/basic")
public class BasicController {

    private static final Logger logger = LoggerFactory.getLogger(BasicController.class);

    @GetMapping("")
    public String home() {
        logger.info("Home endpoint accessed");
        return "Baseline Application - Explicit Dependencies";
    }

    @GetMapping("/health")
    public String health() {
        logger.debug("Health check endpoint accessed");
        return "OK";
    }
}
