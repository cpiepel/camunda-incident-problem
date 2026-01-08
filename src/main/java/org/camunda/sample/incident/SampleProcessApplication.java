package org.camunda.sample.incident;


import org.camunda.bpm.engine.RuntimeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;

@SpringBootApplication
@EnableScheduling
public class SampleProcessApplication {
    public static void main(String... args) {
        SpringApplication.run(SampleProcessApplication.class, args);
    }

    @Autowired
    private RuntimeService runtimeService;

    @Scheduled(fixedRate = 10000)
    private void startProcess() {
        runtimeService.startProcessInstanceByKey("IncidentProcessId");
    }
}