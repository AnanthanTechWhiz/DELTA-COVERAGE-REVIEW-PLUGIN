package io.incipere.deltacoverage;

import java.util.*;

public class DeltaCoverageCalculator {
    public double calculateDeltaCoverage(
            Map<String, Set<Integer>> coverageLines,
            Map<String, Set<Integer>> changedLines) {

        int totalChanged = 0;
        int coveredChanged = 0;

        for (String file : changedLines.keySet()) {
            Set<Integer> changed = changedLines.get(file);
            Set<Integer> covered = coverageLines.getOrDefault(file, Collections.emptySet());

            for (int line : changed) {
                totalChanged++;
                if (covered.contains(line)) {
                    coveredChanged++;
                }
            }
        }
        return totalChanged == 0 ? 100.0 : (coveredChanged * 100.0 / totalChanged);
    }
}
