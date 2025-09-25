package com.example.temporalsleepbug;

import io.temporal.spring.boot.WorkflowImpl;
import io.temporal.workflow.Workflow;
import io.temporal.workflow.WorkflowInterface;
import io.temporal.workflow.WorkflowMethod;
import org.slf4j.Logger;

@WorkflowInterface
public interface UpdateContactPersonWorkflow  {

    @WorkflowMethod
    void execute(Long subscriberId);

    @WorkflowImpl(taskQueues = TemporalSleepBugApplication.TASK_QUEUE)
    class UpdateContactPersonWorkflowImpl implements UpdateContactPersonWorkflow {

        private static final Logger workflowLog = Workflow.getLogger(UpdateContactPersonWorkflowImpl.class);

        @Override
        public void execute(Long subscriberId) {
            workflowLog.info("Done");
        }

    }

}