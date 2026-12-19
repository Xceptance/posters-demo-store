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

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.boot.test.system.CapturedOutput;
import org.springframework.boot.test.system.OutputCaptureExtension;
import org.springframework.mock.env.MockEnvironment;

/**
 * Unit tests for {@link StartupUrlLogger}.
 */
@ExtendWith(OutputCaptureExtension.class)
final class StartupUrlLoggerTest
{
    @Test
    void buildsDefaultHttpUrlsFromServerPort()
    {
        final MockEnvironment environment = new MockEnvironment()
            .withProperty("server.port", "8088");
        final StartupUrlLogger logger = new StartupUrlLogger(environment);

        assertEquals("http://localhost:8088", logger.resolveBaseUrl());
    }

    @Test
    void buildsHttpsUrlWithNormalizedContextPath()
    {
        final MockEnvironment environment = new MockEnvironment()
            .withProperty("server.port", "8443")
            .withProperty("server.ssl.enabled", "true")
            .withProperty("server.servlet.context-path", "/posters/");
        final StartupUrlLogger logger = new StartupUrlLogger(environment);

        assertEquals("https://localhost:8443/posters", logger.resolveBaseUrl());
    }

    @Test
    void prefersLocalServerPortWhenPresent()
    {
        final MockEnvironment environment = new MockEnvironment()
            .withProperty("server.port", "8088")
            .withProperty("local.server.port", "43210");
        final StartupUrlLogger logger = new StartupUrlLogger(environment);

        assertEquals("http://localhost:43210", logger.resolveBaseUrl());
    }

    @Test
    void logsStorefrontAndBackofficeUrlsOnApplicationReady(final CapturedOutput output)
    {
        final MockEnvironment environment = new MockEnvironment()
            .withProperty("server.port", "8088");
        final StartupUrlLogger logger = new StartupUrlLogger(environment);

        logger.logApplicationUrls();

        assertTrue(output.getOut().contains("Storefront: http://localhost:8088/"));
        assertTrue(output.getOut().contains("Backoffice: http://localhost:8088/backoffice/"));
    }
}
