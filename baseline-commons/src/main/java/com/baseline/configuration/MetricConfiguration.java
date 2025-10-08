/*
 * Copyright (c) Omnissa, LLC. All rights reserved.
 *
 * This product is protected by copyright and intellectual property laws in the
 * United States and other countries as well as by international treaties.
 * -- Omnissa Restricted
 */
package com.baseline.configuration;

import io.micrometer.core.instrument.binder.jvm.ClassLoaderMetrics;
import io.micrometer.core.instrument.binder.jvm.JvmGcMetrics;
import io.micrometer.core.instrument.binder.jvm.JvmMemoryMetrics;
import io.micrometer.core.instrument.binder.jvm.JvmThreadMetrics;
import io.micrometer.statsd.StatsdConfig;
import io.micrometer.statsd.StatsdFlavor;
import io.micrometer.statsd.StatsdMeterRegistry;
import io.micrometer.statsd.StatsdProtocol;
import java.time.Duration;
import java.util.UUID;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.env.Environment;

@Configuration
public class MetricConfiguration {

    private static final Logger logger = LoggerFactory.getLogger(MetricConfiguration.class);

    @Bean
    public StatsdConfig statsdConfig() {
        return new StatsdConfig() {
            @Override
            public String get(String key) {
                return null; // accept defaults unless overridden below
            }

            @Override
            public String host() {
                return "statsd"; // set your StatsD host
            }

            @Override
            public int port() {
                return 8125; // set your StatsD port
            }

            @Override
            public StatsdFlavor flavor() {
                return StatsdFlavor.TELEGRAF; // set your StatsD flavor
            }

            @Override
            public StatsdProtocol protocol() {
                return StatsdProtocol.UDP; // set your StatsD protocol
            }

            @Override
            public Duration pollingFrequency() {
                return Duration.ofSeconds(10);
            }
        };
    }

    @Bean
    public StatsdMeterRegistry statsdMeterRegistry(StatsdConfig config, Environment environment) {
        logger.debug("StatsdConfig: {}", config);
        StatsdMeterRegistry registry = new StatsdMeterRegistry(config, io.micrometer.core.instrument.Clock.SYSTEM);
        String profile = environment.getProperty("spring.profiles.active", "default");
        registry
            .config()
            .commonTags(
                "application",
                String.join("-", environment.getProperty(BuildInfoInitializer.NAME_PROPERTY), profile),
                "version",
                environment.getProperty(BuildInfoInitializer.VERSION_PROPERTY)
            );
        return registry;
    }

    @Bean
    public CommandLineRunner metricsBinder(StatsdMeterRegistry registry) {
        logger.debug("StatsdMeterRegistry: {}", registry);
        registry.config().commonTags("application", "baseline", "version", UUID.randomUUID().toString());
        return args -> {
            new ClassLoaderMetrics().bindTo(registry);
            new JvmMemoryMetrics().bindTo(registry);
            new JvmGcMetrics().bindTo(registry);
            new JvmThreadMetrics().bindTo(registry);
        };
    }
}
