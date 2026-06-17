# 📋 Binance Problems Summary (27 Problems)

Every file implements every approach from **brute force → optimal**, with a
`SOLUTION TRICKS & INTUITION` header block explaining the key insight and
why the naive approach falls short. Explicitly-asked interview follow-ups
(e.g. "what if K is dynamic?", "what if the stream is distributed?", "now do
it for an N-ary tree", "now the grid is 2D") are implemented as additional
methods in the same file, not skipped.

## 🪟 Sliding Window
| # | Problem | Difficulty | Key Insight |
|---|---------|-----------|-------------|
| — | Maximum Sum Subarray of Size K | Easy | Fixed window running sum; follow-up "at most K, negatives allowed" uses prefix sums + monotonic min-deque (sliding window minimum trick) |
| 340 | Longest Substring with At Most K Distinct Chars | Medium | Sliding window with frequency map; shrink while `map.size() > k`; generalizes to any element type |
| 76 | Minimum Window Substring | Hard | Sliding window with `need`/`formed` counters; shrink greedily once window satisfies all required chars |
| — | Highest Average Price Window (trading) | Easy | Fixed-size SMA via running-sum sliding window; compare sums since k is constant |

---

## 🏔️ Priority Queue / Heap
| # | Problem | Difficulty | Key Insight |
|---|---------|-----------|-------------|
| 703 | Kth Largest Element in a Stream | Easy | Min-heap of size k; root is always the kth largest. Distributed follow-up: merge each server's local top-k into one global min-heap of size k |
| 23 | Merge K Sorted Lists | Hard | Heap merges node-by-node O(N log k); divide & conquer pairwise merge (merge-sort style) avoids heap overhead |
| 621 | Task Scheduler | Medium | Idle time driven by most frequent task; `idleSlots = max(0, (maxFreq-1)*(n+1) + maxFreqCount - total)` |
| 253 | Meeting Rooms II | Medium | Answer = peak concurrent meetings; sort+sweep start/end arrays, or min-heap of room end-times |
| — | Top-K Active Trading Pairs (rolling 1hr window) | Medium | Deque for O(1) amortized expiry + HashMap running volume; heap only at query time for top-K |

---

## 🌐 Graph
| # | Problem | Difficulty | Key Insight |
|---|---------|-----------|-------------|
| 200 | Number of Islands | Medium | DFS/BFS/Union-Find flood fill; memory-bounded variant carries only boundary-row labels between row stripes |
| 210 | Course Schedule II | Medium | Topological sort (DFS 3-color or Kahn's in-degree BFS); cycle = circular service dependency |
| 787 | Cheapest Flights Within K Stops | Medium | Bellman-Ford relaxed k+1 times from a snapshot; plain Dijkstra fails since cheapest-per-stop ≠ cheapest-within-budget |
| 127 | Word Ladder | Hard | BFS on implicit graph; generate 26·L neighbor edits instead of comparing all word pairs; bidirectional BFS expands smaller frontier |

---

## 🌳 Tree
| # | Problem | Difficulty | Key Insight |
|---|---------|-----------|-------------|
| 297 | Serialize and Deserialize Binary Tree | Hard | Preorder DFS with `#` null markers (or BFS level-order); N-ary follow-up needs explicit child-count since there's no fixed null slot |
| 236 / 1650 | Lowest Common Ancestor (+ parent-pointer variant) | Medium | Post-order DFS split-point detection; LC1650 reduces to linked-list-intersection two-pointer trick |
| 124 | Binary Tree Maximum Path Sum | Hard | Post-order DFS: return value (single chain) vs. global max update (bends through both children) use different formulas |
| 105 | Construct Binary Tree from Preorder/Inorder | Medium | HashMap for O(1) root lookup in inorder + shared preorder cursor instead of array slicing |

---

## ↔️ Two Pointers / Arrays
| # | Problem | Difficulty | Key Insight |
|---|---------|-----------|-------------|
| 11 | Container With Most Water | Medium | Two pointers from ends; move the SHORTER side inward — it's the bottleneck |
| 15 | 3Sum | Medium | Sort → fix one element → two-pointer for the rest; generalizes to k-Sum |
| 18 | 4Sum (extension) | Medium | Fix two elements (nested loops), two-pointer the remaining pair |
| 42 | Trapping Rain Water | Hard | `min(leftMax,rightMax)-height[i]`; two pointers track running max, move smaller side |
| 407 | Trapping Rain Water II (follow-up) | Hard | Min-heap boundary expansion — water bounded by lowest point on surrounding wall |
| 26 | Remove Duplicates from Sorted Array | Easy | Two pointers; compare against last KEPT value since array is sorted |
| 80 | Remove Duplicates II (variant) | Medium | Compare against `nums[slow-2]`; generalizes to "keep at most k" via `slow-k` |

---

## 💡 Dynamic Programming
| # | Problem | Difficulty | Key Insight |
|---|---------|-----------|-------------|
| 121/122/123/188 | Best Time to Buy/Sell Stock Series | Easy→Hard | State machine with buy[j]/sell[j] pairs; k=1 is LC121, k=∞ collapses to greedy upswing-sum, k≥n/2 short-circuits to greedy |
| 322 | Coin Change | Medium | `dp[x]=1+min(dp[x-coin])`; same recurrence reframed as "minimum fee combinations" |
| 300 | Longest Increasing Subsequence | Medium | O(n log n) patience sorting — `tails[]` tracks smallest tail per length, binary search keeps it sorted; length of `tails`, not its contents, is the answer |

---

## 📚 Stack
| # | Problem | Difficulty | Key Insight |
|---|---------|-----------|-------------|
| 20 | Valid Parentheses | Easy | Stack; push expected closer for each opener, pop-and-match on closers — brute force repeatedly strips adjacent pairs |
| 739 | Daily Temperatures | Medium | Monotonic decreasing stack of indices; pop and resolve wait-time when a warmer day arrives, amortized O(n) |
| 84 | Largest Rectangle in Histogram | Hard | Monotonic increasing stack of indices; popping a bar finds its right boundary, exposed stack top gives its left boundary |

---

## 📊 Difficulty Breakdown
| Difficulty | Count |
|-----------|-------|
| 🟢 Easy | 6 |
| 🟡 Medium | 16 |
| 🔴 Hard | 8 |
| **Total** | **27** (some files cover multiple LC numbers, e.g. the stock series and 3Sum/4Sum) |

---

## 🧠 Key Patterns Used
- **Sliding Window** → MaxSumSubarrayOfSizeK, 340, 76, TradingMaxAveragePriceWindow
- **Monotonic Deque** → MaxSumSubarrayOfSizeK (dynamic-K follow-up)
- **Min/Max Heap** → 703, 23, 621, 253, TopKActiveTradingPairs
- **Divide & Conquer** → 23 (pairwise merge)
- **DFS / BFS Graph Traversal** → 200, 210, 127
- **Topological Sort** → 210
- **Bellman-Ford / Shortest Path with Constraints** → 787
- **Union-Find** → 200
- **Tree DFS (pre/post-order)** → 297, 236, 124, 105
- **Two Pointers** → 11, 15, 18, 42, 26, 80
- **Min-Heap Boundary Expansion (Dijkstra-style greedy)** → 407
- **Bottom-up / State-Machine DP** → BestTimeToBuyAndSellStockSeries, 322, 300
- **Patience Sorting + Binary Search** → 300
- **Monotonic Stack** → 739, 84
- **Stack (matching/bracket)** → 20

## 🏗️ Shared Infrastructure
- `com.dsa.datastructures.TreeNode` — used by 297, 236, 124, 105
- `com.dsa.datastructures.ListNode` — used by 23
