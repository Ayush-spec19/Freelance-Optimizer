# Freelancer Job Scheduling Optimizer

## **Project Description**

The **Freelancer Job Scheduling Optimizer** is a Spring Boot–based REST API designed to help freelancers maximize their earnings by intelligently scheduling jobs based on deadlines and profits.

Freelancers often receive multiple job offers, each with different deadlines and profit values. Choosing the optimal combination of jobs can be challenging—this system solves exactly that problem.

---

## **How It Works**

The project accepts a list of jobs, where each job contains:

- **Job ID**
- **Deadline**
- **Profit**

Using the **Greedy Job Sequencing Algorithm**, the system:

1. Sorts all jobs by profit (descending).
2. Finds the maximum deadline available.
3. Allocates each job to the latest free slot before its deadline.
4. Calculates the **maximum profit** and **jobs selected**.

The API returns:
- A list of completed job IDs  
- The total profit earned  

---

## **Use Cases**

- Freelancers evaluating multiple gig offers  
- Platforms scheduling tasks for workers  
- Optimization systems requiring deadline-bound profit maximization  
- Students learning greedy algorithms  

---

## **Spring Boot Controller Code**

```java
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
```

---

## **API Endpoint**

### **POST** `/optimize`

#### Request Body
```json
[
  [jobId, deadline, profit],
  [jobId, deadline, profit]
]
```

#### Example
```json
[
  [1, 2, 80],
  [2, 1, 50],
  [3, 2, 100]
]
```

---

## **Response Example**

```
The freelancer can complete the jobs [3, 1] and earn a total profit of 180.
```

---

## **Conclusion**

This project demonstrates how greedy algorithms can be applied in real-world scenarios to make profit‑maximizing decisions efficiently. It is lightweight, fast, and practical for freelancer platforms or scheduling applications.
