package com.dsa.companies.tiktok;

import java.util.*;

/**
 * ============================================================
 *  LC #185 — Department Top Three Salaries                 [HARD]
 * ============================================================
 * NOTE: On LeetCode this is a SQL-only problem. There is no "input
 * array" — the input is two tables:
 *   Employee(id, name, salary, departmentId)
 *   Department(id, name)
 * A company's executives want to know which employees are the
 * "top earners" in each department, where "top 3" means the top 3
 * DISTINCT salary VALUES (ties on the same salary all count as the
 * same rank, and multiple employees may share a rank).
 * Below is a faithful Java SIMULATION of the same problem: POJOs for
 * Employee/Department, in-memory Lists standing in for SQL tables,
 * and two approaches to compute the same result a SQL query would.
 *
 * Example:
 *  Employee: (1,Joe,85000,1) (2,Henry,80000,2) (3,Sam,60000,1)
 *            (4,Max,90000,1) (5,Janet,69000,1) (6,Randy,85000,1)
 *            (7,Will,70000,1)
 *  Department: (1,IT) (2,Sales)
 *  Output (IT): Max/90000, Joe/85000, Randy/85000, Will/70000
 *               (85000 ties for 2nd place, so BOTH Joe and Randy
 *                appear; Will's 70000 is the 3rd DISTINCT value)
 *
 * ============================================================
 *  SOLUTION TRICKS & INTUITION
 * ============================================================
 * KEY INSIGHT: "Top 3" here means top 3 DISTINCT salary VALUES per
 * department, not top 3 employees. If five employees all earn the
 * department's highest salary, they ALL count as rank 1 and ALL
 * appear in the output — a naive "sort employees, take first 3 rows"
 * approach is wrong because it would under- or over-count depending
 * on ties.
 *
 * OPTIMAL TRICK: for each department maintain a bounded TreeSet<Integer>
 * (sorted, DISTINCT salary values) capped at size 3. On seeing a new
 * salary:
 *   - if the set has fewer than 3 elements, or the salary is greater
 *     than the current minimum kept, add it;
 *   - if adding pushes the set over size 3, evict the smallest.
 * A TreeSet (not a List) is essential because duplicate salary VALUES
 * from different employees must only count ONCE toward the "top 3
 * distinct values" cutoff — a List would let duplicates crowd out a
 * genuinely different 3rd-place salary. Each update costs O(log 3) =
 * O(1), so one pass over all employees is O(n log 3) = O(n) total,
 * versus brute force's O(n log n) full sort + dedupe per department.
 * Once each department's top-3 distinct salary VALUES are known
 * (O(D) tiny sets), a second pass over employees selects everyone
 * whose salary is IN their department's top-3 set.
 * ============================================================
 *
 * EQUIVALENT SQL SOLUTION (the canonical LeetCode answer):
 *
 *   SELECT d.name AS Department, e.name AS Employee, e.salary AS Salary
 *   FROM (
 *       SELECT
 *           name,
 *           salary,
 *           departmentId,
 *           DENSE_RANK() OVER (
 *               PARTITION BY departmentId ORDER BY salary DESC
 *           ) AS rnk
 *       FROM Employee
 *   ) e
 *   JOIN Department d ON d.id = e.departmentId
 *   WHERE e.rnk <= 3;
 *
 * DENSE_RANK() (not RANK() or ROW_NUMBER()) is essential: it assigns
 * the SAME rank to tied salaries and does not skip ranks afterward,
 * exactly matching "top 3 distinct values, ties all included".
 * ============================================================
 */
public class P185DepartmentTopThreeSalaries {

    public static class Employee {
        int id;
        String name;
        int salary;
        int departmentId;
        Employee(int id, String name, int salary, int departmentId) {
            this.id = id; this.name = name; this.salary = salary; this.departmentId = departmentId;
        }
    }

    public static class Department {
        int id;
        String name;
        Department(int id, String name) { this.id = id; this.name = name; }
    }

    public static class ResultRow {
        String department, employee;
        int salary;
        ResultRow(String department, String employee, int salary) {
            this.department = department; this.employee = employee; this.salary = salary;
        }
        @Override public String toString() { return department + "," + employee + "," + salary; }
        @Override public boolean equals(Object o) {
            if (!(o instanceof ResultRow)) return false;
            ResultRow r = (ResultRow) o;
            return salary == r.salary && department.equals(r.department) && employee.equals(r.employee);
        }
        @Override public int hashCode() { return Objects.hash(department, employee, salary); }
    }

    // ── APPROACH 1: Brute Force — sort + dedupe per department ────────
    // Time : O(n log n) per department scan (dominated by sorting)  |  Space: O(n)
    // For each department, collect ALL salaries, sort descending,
    // dedupe into distinct values, keep the top 3 distinct values, then
    // filter employees whose salary is among them. Correct but redoes
    // a full sort of every department's salary list from scratch.
    public List<ResultRow> topThreeSalariesBruteForce(List<Employee> employees, List<Department> departments) {
        Map<Integer, String> deptNames = new HashMap<>();
        for (Department d : departments) deptNames.put(d.id, d.name);

        Map<Integer, List<Integer>> salariesByDept = new HashMap<>();
        for (Employee e : employees) {
            salariesByDept.computeIfAbsent(e.departmentId, k -> new ArrayList<>()).add(e.salary);
        }

        Map<Integer, Set<Integer>> topThreeByDept = new HashMap<>();
        for (Map.Entry<Integer, List<Integer>> entry : salariesByDept.entrySet()) {
            List<Integer> distinctSorted = new ArrayList<>(new TreeSet<>(entry.getValue()));
            distinctSorted.sort(Collections.reverseOrder());
            Set<Integer> top = new HashSet<>(distinctSorted.subList(0, Math.min(3, distinctSorted.size())));
            topThreeByDept.put(entry.getKey(), top);
        }

        List<ResultRow> result = new ArrayList<>();
        for (Employee e : employees) {
            Set<Integer> top = topThreeByDept.get(e.departmentId);
            if (top != null && top.contains(e.salary)) {
                result.add(new ResultRow(deptNames.get(e.departmentId), e.name, e.salary));
            }
        }
        return result;
    }

    // ── APPROACH 2: Optimal — bounded TreeSet<Integer> per department ─
    // Time : O(n log 3) = O(n)  |  Space: O(n + D) (D = number of departments)
    // TRICK: cap each department's TreeSet of DISTINCT salaries at size
    // 3, evicting the smallest whenever a genuinely new 4th distinct
    // value arrives. Using a Set means duplicate salary values from
    // different employees never inflate the "distinct value" count.
    public List<ResultRow> topThreeSalaries(List<Employee> employees, List<Department> departments) {
        Map<Integer, String> deptNames = new HashMap<>();
        for (Department d : departments) deptNames.put(d.id, d.name);

        // one pass: maintain bounded (size <= 3) sorted set of distinct salaries per department
        Map<Integer, TreeSet<Integer>> topThreeByDept = new HashMap<>();
        for (Employee e : employees) {
            TreeSet<Integer> top = topThreeByDept.computeIfAbsent(e.departmentId, k -> new TreeSet<>());
            if (top.contains(e.salary)) continue; // already tracked distinct value, no-op
            top.add(e.salary);
            if (top.size() > 3) {
                top.pollFirst(); // evict current smallest kept salary
            }
        }

        // second pass: select every employee whose salary lands in their dept's top-3 distinct set
        List<ResultRow> result = new ArrayList<>();
        for (Employee e : employees) {
            TreeSet<Integer> top = topThreeByDept.get(e.departmentId);
            if (top != null && top.contains(e.salary)) {
                result.add(new ResultRow(deptNames.get(e.departmentId), e.name, e.salary));
            }
        }
        return result;
    }

    // ── TEST ──────────────────────────────────────────────────────────
    public static void main(String[] args) {
        P185DepartmentTopThreeSalaries sol = new P185DepartmentTopThreeSalaries();

        List<Employee> employees = Arrays.asList(
                new Employee(1, "Joe", 85000, 1),
                new Employee(2, "Henry", 80000, 2),
                new Employee(3, "Sam", 60000, 1),
                new Employee(4, "Max", 90000, 1),
                new Employee(5, "Janet", 69000, 1),
                new Employee(6, "Randy", 85000, 1),
                new Employee(7, "Will", 70000, 1)
        );
        List<Department> departments = Arrays.asList(
                new Department(1, "IT"),
                new Department(2, "Sales")
        );

        List<ResultRow> brute = sol.topThreeSalariesBruteForce(employees, departments);
        List<ResultRow> optimal = sol.topThreeSalaries(employees, departments);

        brute.sort(Comparator.comparing((ResultRow r) -> r.department).thenComparing(r -> -r.salary).thenComparing(r -> r.employee));
        optimal.sort(Comparator.comparing((ResultRow r) -> r.department).thenComparing(r -> -r.salary).thenComparing(r -> r.employee));

        System.out.println(brute);
        System.out.println(optimal);
        // Expected (order may vary in real SQL, sorted here for determinism):
        // IT,Max,90000
        // IT,Joe,85000
        // IT,Randy,85000
        // IT,Will,70000
        // Sales,Henry,80000
        System.out.println("Match: " + brute.equals(optimal)); // true

        // Edge case: department with fewer than 3 distinct salaries -> all are "top 3"
        List<Employee> small = Arrays.asList(
                new Employee(1, "A", 100, 3),
                new Employee(2, "B", 200, 3)
        );
        List<Department> deptSmall = Collections.singletonList(new Department(3, "HR"));
        System.out.println(sol.topThreeSalaries(small, deptSmall));       // [HR,B,200, HR,A,100] (order may vary)
        System.out.println(sol.topThreeSalariesBruteForce(small, deptSmall));
    }
}
