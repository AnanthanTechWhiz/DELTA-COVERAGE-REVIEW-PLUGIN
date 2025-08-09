package io.incipere.deltacoverage;

import org.jenkinsci.plugins.workflow.steps.*;
import java.io.File;
import java.util.*;

public class DeltaCoverageStepExecution extends SynchronousStepExecution<Boolean> {
    protected DeltaCoverageStepExecution(StepContext context) {
        super(context);
    }

    @Override
    protected Boolean run() throws Exception {
        // Example: combine helpers to calculate delta coverage
        File workspace = new File("."); // Replace with actual workspace
        File reportFile = new File("jacoco.xml"); // Replace with actual report path

        GitDiffHelper diffHelper = new GitDiffHelper();
        CoverageReportParser parser = new CoverageReportParser();
        DeltaCoverageCalculator calculator = new DeltaCoverageCalculator();

        Map<String, Set<Integer>> changedLines = diffHelper.getChangedLinesInPR(workspace);
        Map<String, Set<Integer>> coverageLines = parser.parseJacocoXml(reportFile);

        double deltaCoverage = calculator.calculateDeltaCoverage(coverageLines, changedLines);

        System.out.println("Delta coverage: " + deltaCoverage + "%");
        return true;
    }
}
