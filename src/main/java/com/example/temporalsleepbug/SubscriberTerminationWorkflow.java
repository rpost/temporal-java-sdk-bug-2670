package com.example.temporalsleepbug;

import io.temporal.spring.boot.WorkflowImpl;
import io.temporal.workflow.Workflow;
import io.temporal.workflow.WorkflowInterface;
import io.temporal.workflow.WorkflowMethod;
import org.slf4j.Logger;

import java.time.Duration;

@WorkflowInterface
public interface SubscriberTerminationWorkflow {

    @WorkflowMethod
    void execute(long subscriberId);

    @WorkflowImpl(taskQueues = TemporalSleepBugApplication.TASK_QUEUE)
    class SubscriberTerminationWorkflowImpl implements SubscriberTerminationWorkflow {

        private static final Logger workflowLog = Workflow.getLogger(SubscriberTerminationWorkflowImpl.class);

        @Override
        public void execute(long subscriberId) {
            workflowLog.info("Starting termination workflow for subscriber {}", subscriberId);
            Workflow.await(Duration.ofDays(1), () -> false);
            workflowLog.info("Done");
        }

    }

}