package com.bootcamp.onlineschool.config;

import com.bootcamp.onlineschool.StudentRegistry;
import com.bootcamp.onlineschool.TeacherRegistry;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Spring Boot configuration class declaring shared registry beans.
 */
@Configuration
public class AppConfig {

    /**
     * Creates the StudentRegistry bean for dependency injection.
     *
     * @return new StudentRegistry instance
     */
    @Bean
    public StudentRegistry studentRegistry() {
        return new StudentRegistry();
    }

    /**
     * Creates the TeacherRegistry bean for dependency injection.
     *
     * @return new TeacherRegistry instance
     */
    @Bean
    public TeacherRegistry teacherRegistry() {
        return new TeacherRegistry();
    }
}