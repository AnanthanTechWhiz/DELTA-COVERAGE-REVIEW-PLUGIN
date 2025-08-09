package io.incipere.deltacoverage;

import org.jenkinsci.plugins.workflow.steps.*;
import org.kohsuke.stapler.DataBoundConstructor;
import org.jenkinsci.Symbol;

@Symbol("deltaCoverageReview")
public class DeltaCoverageStep extends Step {
    @DataBoundConstructor
    public DeltaCoverageStep() {}

    @Override
    public StepExecution start(StepContext context) throws Exception {
        return new DeltaCoverageStepExecution(context);
    }
}
