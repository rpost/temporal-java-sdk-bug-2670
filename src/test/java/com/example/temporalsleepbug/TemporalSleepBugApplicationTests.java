package com.example.temporalsleepbug;

import io.temporal.client.WorkflowClient;
import io.temporal.client.WorkflowOptions;
import io.temporal.testing.TestWorkflowEnvironment;
import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.TestPropertySource;

import java.time.Duration;

@TestPropertySource(properties = {
        "spring.temporal.test-server.enabled=true"
})
@SpringBootTest
class TemporalSleepBugApplicationTests {

    private static final Logger log = LoggerFactory.getLogger(TemporalSleepBugApplicationTests.class);
    @Autowired
    WorkflowClient workflowClient;

    @Autowired
    TestWorkflowEnvironment testWorkflowEnvironment;

    @Test
    void shouldExecuteWorkflow() throws Exception {
        CreateCustomerWorkflow createCustomerWorkflow = workflowClient.newWorkflowStub(
                CreateCustomerWorkflow.class,
                WorkflowOptions.newBuilder()
                        .setWorkflowId(CreateCustomerWorkflow.class.getSimpleName() + "-" + 1234L)
                        .setTaskQueue(TemporalSleepBugApplication.TASK_QUEUE)
                        .build()
        );
        WorkflowClient.execute(createCustomerWorkflow::execute, 1234L);

        Thread.sleep(5000); // let previous workflow complete

        SubscriberTerminationWorkflow terminationWorkflow = workflowClient.newWorkflowStub(
                SubscriberTerminationWorkflow.class,
                WorkflowOptions.newBuilder()
                        .setWorkflowId(SubscriberTerminationWorkflow.class.getSimpleName() + "-" + 1234L)
                        .setTaskQueue(TemporalSleepBugApplication.TASK_QUEUE)
                        .build()
        );
        WorkflowClient.execute(terminationWorkflow::execute, 1234L);

        Thread.sleep(2000);
        log.info("Sleeping for 1 day");
        testWorkflowEnvironment.sleep(Duration.ofDays(1));
    }

}
