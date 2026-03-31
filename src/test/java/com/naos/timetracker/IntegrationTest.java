package com.naos.timetracker;

import com.naos.timetracker.config.AsyncSyncConfiguration;
import com.naos.timetracker.config.EmbeddedSQL;
import com.naos.timetracker.config.JacksonConfiguration;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import org.springframework.boot.test.context.SpringBootTest;

/**
 * Base composite annotation for integration tests.
 */
@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
@SpringBootTest(
    classes = {
        TimeTrackerApp.class,
        JacksonConfiguration.class,
        AsyncSyncConfiguration.class,
        com.naos.timetracker.config.JacksonHibernateConfiguration.class,
    }
)
@EmbeddedSQL
public @interface IntegrationTest {}
