/*
 * Copyright (c) 2026 Xceptance Software Technologies GmbH
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
// AI-generated: Gemini Helium
package com.xceptance.posters.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Component;

/**
 * Logs the storefront and backoffice URLs once the application is ready to serve requests.
 */
@Component
public final class StartupUrlLogger
{
    private static final Logger log = LoggerFactory.getLogger(StartupUrlLogger.class);

    private final Environment environment;

    /**
     * Creates a new startup URL logger using the Spring environment.
     *
     * @param environment the Spring environment used to resolve server properties
     */
    public StartupUrlLogger(final Environment environment)
    {
        this.environment = environment;
    }

    /**
     * Logs the storefront and backoffice URLs after the application finishes starting.
     */
    @EventListener(ApplicationReadyEvent.class)
    public void logApplicationUrls()
    {
        final String baseUrl = resolveBaseUrl();
        log.info("Posters Demo Store is ready:");
        log.info("  Storefront: {}/", baseUrl);
        log.info("  Backoffice: {}/backoffice/", baseUrl);
    }

    /**
     * Resolves the base URL from server SSL, port, and context-path properties.
     *
     * @return the base URL without a trailing slash
     */
    public String resolveBaseUrl()
    {
        final boolean sslEnabled = Boolean.TRUE.equals(
            environment.getProperty("server.ssl.enabled", Boolean.class, Boolean.FALSE));
        final String scheme = sslEnabled ? "https" : "http";

        // Prefer the actual bound port when running with a random port (e.g., tests).
        final String port = environment.getProperty(
            "local.server.port",
            environment.getProperty("server.port", "8080"));

        final String rawContextPath = environment.getProperty("server.servlet.context-path", "");
        final String contextPath = normalizeContextPath(rawContextPath);

        return scheme + "://localhost:" + port + contextPath;
    }

    private String normalizeContextPath(final String rawContextPath)
    {
        if (rawContextPath == null || rawContextPath.isBlank() || "/".equals(rawContextPath.trim()))
        {
            return "";
        }

        String normalized = rawContextPath.trim();
        if (!normalized.startsWith("/"))
        {
            normalized = "/" + normalized;
        }
        while (normalized.endsWith("/"))
        {
            normalized = normalized.substring(0, normalized.length() - 1);
        }
        return normalized;
    }
}
