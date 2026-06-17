# 📋 Noon Problems Summary (19 Problems)

Every file implements every approach from **brute force → optimal**, with a
`SOLUTION TRICKS & INTUITION` header block explaining the key insight and
why the naive approach falls short. This set targets the core topics
asked in Noon interviews: Arrays/Strings, Linked Lists, Trees/Graphs,
Dynamic Programming, and Stacks/Queues.

## 🪟 Arrays / Strings — Subarrays & Two Pointers
| # | Problem | Difficulty | Key Insight |
|---|---------|-----------|-------------|
| 209 | Minimum Size Subarray Sum | Medium | Brute O(n²) → prefix sum + binary search O(n log n) → sliding window O(n); positive-only array makes the window sum monotonic |
| 167 | Two Sum II (sorted array) | Medium | Two pointers from both ends; move the side that fixes the sum direction — O(1) space because the array is pre-sorted |

## 🔤 Arrays / Strings — String Manipulation
| # | Problem | Difficulty | Key Insight |
|---|---------|-----------|-------------|
| 242 | Valid Anagram | Easy | Sort-and-compare O(n log n) vs. fixed-size frequency array O(n); HashMap variant for Unicode follow-up |
| 5 | Longest Palindromic Substring | Medium | Brute O(n³) → DP table O(n²) → expand-around-center O(n²), O(1) space; Manacher's O(n) mentioned as the ultimate trick |
| 28 | Find Index of First Occurrence (strStr) | Easy | Brute O(n·m) → KMP O(n+m) via LPS-table fallback (no backtracking on the text) → Rabin-Karp rolling hash as an alternative |

---

## 🔗 Linked Lists
| # | Problem | Difficulty | Key Insight |
|---|---------|-----------|-------------|
| 141 / 142 | Linked List Cycle (+ find cycle start) | Easy/Medium | HashSet O(n) space vs. Floyd's tortoise-and-hare O(1) space; cycle-start math derivation included |
| 206 / 25 | Reverse Linked List (+ Reverse in k-Group) | Easy/Hard | Iterative 3-pointer rewire vs. recursive "reverse the tail, fix one edge"; k-group follow-up reuses the iterative reversal as a subroutine |
| 21 | Merge Two Sorted Lists | Easy | Collect+sort O(n log n) (ignores pre-sorted input) vs. optimal O(n) merge — iterative with a dummy head, and recursive |
| 876 | Middle of the Linked List | Easy | Two-pass count-then-walk vs. one-pass slow/fast two pointers |

---

## 🌳 Trees / Graphs
| # | Problem | Difficulty | Key Insight |
|---|---------|-----------|-------------|
| — | BFS / DFS Traversals | Core Pattern | BFS level order via queue-size snapshot; DFS pre/in/postorder recursive AND iterative (explicit stack) — postorder needs the two-stack trick |
| 236 | Lowest Common Ancestor | Medium | Brute force root-to-node paths vs. single post-order pass: a node is the LCA when both recursive calls return non-null; LC1650 parent-pointer follow-up reduces to linked-list intersection |
| 543 | Diameter of Binary Tree | Easy | Brute force recomputes height per node O(n²) vs. optimal: update a global diameter as a SIDE EFFECT of one height-computing post-order pass O(n) |
| 200 | Number of Islands | Medium | DFS/BFS flood fill (mutate grid to mark visited) vs. Union-Find (merge land cells); Union-Find shines when land is added incrementally |

---

## 💡 Dynamic Programming
| # | Problem | Difficulty | Key Insight |
|---|---------|-----------|-------------|
| — | 0/1 Knapsack (+ Subset Sum / Partition / Target Sum variants) | Medium-Hard | Brute O(2ⁿ) → memo O(n·W) → bottom-up 2D → 1D space-optimized (iterate capacity HIGH→LOW so each item is used once); Target Sum reduces to counting subset sums via P=(target+S)/2 |
| 1143 | Longest Common Subsequence | Medium | Brute exponential recursion → memoization → bottom-up 2D table → 1D rolling-row space optimization |
| 322 | Coin Change | Medium | Unbounded-knapsack pattern: `dp[x] = 1 + min(dp[x-coin])`; LOW→HIGH iteration allows coin reuse (contrast with 0/1 knapsack's HIGH→LOW) |
| 53 | Maximum Subarray (Kadane's) | Medium | Brute O(n²) → divide & conquer O(n log n) (cross-midpoint combine) → Kadane's O(n): discard a prefix the moment it goes negative-enough to never help |

---

## 📚 Stacks / Queues
| # | Problem | Difficulty | Key Insight |
|---|---------|-----------|-------------|
| 739 / 503 | Daily Temperatures (+ Next Greater Element II, circular) | Medium | Brute O(n²) vs. monotonic decreasing stack of indices O(n) amortized; circular follow-up iterates `2n` times with `i % n` |
| 232 | Queue using Two Stacks | Easy | Expensive-enqueue (reverse on every push, O(n)) vs. amortized O(1): push onto `in`, only flip `in` → `out` when `out` is empty |

---

## 📊 Difficulty Breakdown
| Difficulty | Count |
|-----------|-------|
| 🟢 Easy | 7 |
| 🟡 Medium | 11 |
| 🔴 Hard | 1 (k-Group reversal follow-up, bundled with #206) |
| **Total** | **19** |

---

## 🧠 Key Patterns Used
- **Sliding Window** → 209
- **Prefix Sum + Binary Search** → 209
- **Two Pointers (sorted array)** → 167
- **Frequency Counting** → 242
- **Expand Around Center / DP on Strings** → 5
- **KMP / Rabin-Karp (string matching)** → 28
- **Floyd's Cycle Detection (slow/fast pointers)** → 141, 876
- **Linked List Reversal (iterative + recursive)** → 206
- **Merge Step (merge-sort style)** → 21
- **BFS / DFS Traversal (recursive + iterative)** → TreeTraversalsBFSDFS
- **Post-Order Tree DP (LCA, Diameter)** → 236, 543
- **Flood Fill / Union-Find (grid graphs)** → 200
- **0/1 Knapsack & Subset-Sum Reductions** → Knapsack01
- **Unbounded Knapsack** → 322
- **Longest Common Subsequence DP** → 1143
- **Kadane's Algorithm / Divide & Conquer** → 53
- **Monotonic Stack** → 739
- **Stack-Based Queue (amortized analysis)** → QueueUsingTwoStacks

## 🏗️ Shared Infrastructure
- `com.dsa.datastructures.ListNode` — used by 141, 206, 21, 876
- `com.dsa.datastructures.TreeNode` — used by TreeTraversalsBFSDFS, 236, 543
