/*
 * Copyright (c) Omnissa, LLC. All rights reserved.
 *
 * This product is protected by copyright and intellectual property laws in the
 * United States and other countries as well as by international treaties.
 * -- Omnissa Restricted
 */
package com.example.baseline;

import com.example.baseline.configuration.Bootstrap;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;

public class BaselineApplication {

    private static final Logger logger = LoggerFactory.getLogger(BaselineApplication.class);

    public static void main(String[] args) {
        logger.info("Starting Baseline Application");
        SpringApplication.run(Bootstrap.class);
    }
}
