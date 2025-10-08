/*
 * Copyright (c) Omnissa, LLC. All rights reserved.
 *
 * This product is protected by copyright and intellectual property laws in the
 * United States and other countries as well as by international treaties.
 * -- Omnissa Restricted
 */
package com.example.starters;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan(basePackages = { "com.example.starters", "com.baseline.configuration" })
public class BaselineStartersApplication {

    private static final Logger logger = LoggerFactory.getLogger(BaselineStartersApplication.class);

    public static void main(String[] args) {
        logger.info("Starting Baseline Starters Application with starter dependencies");
        SpringApplication.run(BaselineStartersApplication.class, args);
    }
}
