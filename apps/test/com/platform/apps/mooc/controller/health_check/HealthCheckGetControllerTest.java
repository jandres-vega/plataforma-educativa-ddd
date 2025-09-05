package com.platform.apps.mooc.controller.health_check;

import com.platform.apps.mooc.controller.ApplicationTestCase;
import org.junit.jupiter.api.Test;


class HealthCheckGetControllerTest extends ApplicationTestCase {

    @Test
    void check_health_check_is_working() throws Exception {
        assertResponse("/health-check", 200, "{'status':'ok'}");
    }

}