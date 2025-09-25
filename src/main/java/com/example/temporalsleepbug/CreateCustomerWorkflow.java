package com.example.temporalsleepbug;

import io.temporal.api.common.v1.WorkflowExecution;
import io.temporal.api.enums.v1.ParentClosePolicy;
import io.temporal.spring.boot.WorkflowImpl;
import io.temporal.workflow.*;
import org.slf4j.Logger;

import java.util.UUID;

@WorkflowInterface
public interface CreateCustomerWorkflow {

    @WorkflowMethod
    void execute(Long subscriberId);

    @WorkflowImpl(taskQueues = TemporalSleepBugApplication.TASK_QUEUE)
    class CreateCustomerWorkflowImpl implements CreateCustomerWorkflow {

        private static final Logger workflowLog = Workflow.getLogger(CreateCustomerWorkflowImpl.class);

        @Override
        public void execute(Long subscriberId) {
            spawnUpdateContactPersonWorkflow(subscriberId);
            workflowLog.info("Done");
        }

        private void spawnUpdateContactPersonWorkflow(Long subscriberId) {
            ChildWorkflowOptions options =
                ChildWorkflowOptions.newBuilder()
                    .setWorkflowId(UpdateContactPersonWorkflow.class.getSimpleName() + "-" + UUID.randomUUID())
                    .setParentClosePolicy(ParentClosePolicy.PARENT_CLOSE_POLICY_ABANDON)
                    .build();
            UpdateContactPersonWorkflow updateContactPersonWorkflow = Workflow.newChildWorkflowStub(UpdateContactPersonWorkflow.class, options);
            Async.procedure(updateContactPersonWorkflow::execute, subscriberId);
            Promise<WorkflowExecution> childExecution = Workflow.getWorkflowExecution(updateContactPersonWorkflow);
            childExecution.get();
        }

    }

}