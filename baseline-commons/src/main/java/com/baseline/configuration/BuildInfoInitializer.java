/*
 * Copyright (c) Omnissa, LLC. All rights reserved.
 *
 * This product is protected by copyright and intellectual property laws in the
 * United States and other countries as well as by international treaties.
 * -- Omnissa Restricted
 */
package com.baseline.configuration;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.ApplicationContextInitializer;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.core.env.PropertiesPropertySource;
import org.springframework.core.env.PropertySource;

public class BuildInfoInitializer implements ApplicationContextInitializer<ConfigurableApplicationContext> {

    private static final Logger logger = LoggerFactory.getLogger(BuildInfoInitializer.class);

    public static final String VERSION_PROPERTY = "build.version";
    public static final String NAME_PROPERTY = "build.name";

    @Override
    public void initialize(ConfigurableApplicationContext context) {
        try (InputStream in = getClass().getClassLoader().getResourceAsStream("META-INF/build-info.properties")) {
            if (in != null) {
                Properties props = new Properties();
                props.load(in);
                PropertySource<?> source = new PropertiesPropertySource("buildInfo", props);
                logger.debug("Loaded build-info.properties: " + props);
                context.getEnvironment().getPropertySources().addFirst(source);
            }
        } catch (IOException e) {
            // log or handle error
        }
    }
}
