package com.database.common.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;

import java.util.concurrent.Executor;

@Configuration
@EnableAsync
public class AsyncConfig {

    @Bean(name = "emailExecutor") //tells Spring to create and register a thread pool as a Spring Bean with the name emailExecutor.
    public Executor emailExecutor() {

        ThreadPoolTaskExecutor executor = new ThreadPoolTaskExecutor();
        executor.setCorePoolSize(5); //core size used 100/5 -95 pending
        executor.setMaxPoolSize(10); //The Maximum core size is 10
        executor.setQueueCapacity(500); //can hold 500 writing task before growing beyond 5 thread
        executor.setThreadNamePrefix("email-worker-"); // logg ko lagi
        executor.setWaitForTasksToCompleteOnShutdown(true); //waits for submitted task during granceful shutdown
        executor.setAwaitTerminationSeconds(30); //Waits up to 30 seconds for termination.
        executor.initialize();
        return executor;
    }
}
