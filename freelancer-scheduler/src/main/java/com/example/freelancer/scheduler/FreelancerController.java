package com.example.freelancer.scheduler;

import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
public class FreelancerController {

    @PostMapping("/optimize")
    public String optimize(@RequestBody int[][] jobs) {

        // Sort jobs by profit descending
        Arrays.sort(jobs, (a, b) -> Integer.compare(b[2], a[2]));

        // Find max deadline
        int maxDeadline = 0;
        for (int[] job : jobs) {
            maxDeadline = Math.max(maxDeadline, job[1]);
        }

        boolean[] slot = new boolean[maxDeadline];
        int totalProfit = 0;
        List<Integer> completedJobs = new ArrayList<>();

        // Schedule jobs
        for (int[] job : jobs) {
            int jobId = job[0];
            int deadline = job[1];
            int profit = job[2];

            for (int day = deadline - 1; day >= 0; day--) {
                if (!slot[day]) {
                    slot[day] = true;
                    totalProfit += profit;
                    completedJobs.add(jobId);
                    break;
                }
            }
        }

        return "The freelancer can complete the jobs " + completedJobs +
                " and earn a total profit of " + totalProfit + ".";
    }
}
