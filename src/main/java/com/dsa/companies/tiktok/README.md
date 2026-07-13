# 📋 TikTok Problems Summary (41 Problems)

Every file implements every approach from **brute force → optimal**, with a
`SOLUTION TRICKS & INTUITION` header block explaining the key insight and
why the naive approach falls short.

## 🗂️ Design / Data Structures
| # | Problem | Difficulty | Key Insight |
|---|---------|-----------|-------------|
| 146 | LRU Cache | Medium | HashMap<key,Node> + doubly linked list with dummy head/tail sentinels; O(1) get/put by moving nodes to front and evicting from the tail |
| 432 | All O`one Data Structure | Hard | HashMap<key,count> + a doubly linked list of "count buckets" (each holding the set of keys with that exact count); since counts only ever change by ±1, a key only ever moves to an adjacent bucket — O(1) inc/dec/getMax/getMin |
| 706 | Design HashMap | Easy | Array of buckets, each a linked list of (key,value) nodes; hash = key % buckets.length gives O(1) average per op |
| 297 | Serialize and Deserialize Binary Tree | Hard | Preorder DFS with "#" null markers lets deserialize rebuild unambiguously via a shared token queue; BFS level-order is the alternative |
| 428 | Serialize and Deserialize N-ary Tree | Hard | Encode "val,childCount" per node (no null markers possible since arity varies) so the decoder knows exactly how many children to recurse into |
| 25 | Reverse Nodes in k-Group | Hard | Peek k nodes ahead before reversing (so a trailing partial group is left untouched); iterative 3-pointer in-place reversal with a `groupPrevTail` pointer for O(1) space |

## 🧭 Graphs
| # | Problem | Difficulty | Key Insight |
|---|---------|-----------|-------------|
| 200 | Number of Islands | Medium | DFS/BFS flood-fill, sinking visited land in-place ('1'→'0') to avoid a second visited grid |
| 207 | Course Schedule | Medium | Kahn's algorithm (BFS topological sort via in-degrees) — a cycle shows up as "leftover unprocessed nodes", no explicit recursion-stack coloring needed |
| 694 | Number of Distinct Islands | Medium | DFS recording the PATH of relative moves (with explicit backtrack markers) instead of absolute coordinates — automatically translation-invariant |
| 886 | Possible Bipartition | Medium | Bipartiteness = 2-colorability; BFS/DFS 2-coloring, or Union-Find (union all of a node's neighbors together, contradiction if a neighbor unions with the node itself) |
| 787 | Cheapest Flights Within K Stops | Medium | Bellman-Ford relaxed exactly k+1 times using a snapshot of the previous round (so one round can't chain >1 edge); Dijkstra needs state (node, stopsUsed) since plain Dijkstra's early-finalization breaks under a stop budget |
| 1041 | Robot Bounded In Circle | Medium | Simulate the instruction string ONCE — bounded iff it returns to origin, or its final facing direction isn't north (any net rotation closes the loop within 4 repetitions by 2D rotational symmetry) |

## 📐 Intervals / Greedy
| # | Problem | Difficulty | Key Insight |
|---|---------|-----------|-------------|
| 56 | Merge Intervals | Medium | Sort by start, then a single linear pass — once sorted, only the last merged interval can overlap the next one |
| 78 | Subsets | Medium | Power set = 2^n; backtracking (include/exclude branch) or bitmask (bit i = "is nums[i] in the subset") both enumerate it directly |
| 134 | Gas Station | Medium | If the running tank goes negative starting from `start`, every station between `start` and the failure point is also disqualified — skip the whole range in one shot; feasible iff total gas >= total cost |
| 253 | Meeting Rooms II | Medium | Answer = peak concurrent meetings; sort+sweep separate start/end arrays, or a min-heap of room end-times |
| 55 | Jump Game | Medium | Track a single running `maxReach`; reachability is monotonic so no need to know *which* path got you there |
| 189 | Rotate Array | Medium | The reversal trick: reverse the whole array, then reverse each of the two rotated halves independently — O(1) extra space |

## 🪟 Sliding Window / Prefix Sum
| # | Problem | Difficulty | Key Insight |
|---|---------|-----------|-------------|
| 1248 | Count Number of Nice Subarrays | Medium | Map odd→1, even→0; "exactly k odd numbers" becomes literally LC560 (subarray sum == k) on the transformed array |
| 560 | Subarray Sum Equals K | Medium | Running prefix sum + HashMap<prefixSum,freq> seeded {0:1}; subarray(i+1..j) == k iff prefix[i] == prefix[j]-k |
| 974 | Subarray Sums Divisible by K | Medium | Same trick bucketed by remainder mod k instead of raw sum; normalize negative remainders with `((x%k)+k)%k` |
| 904 | Fruit Into Baskets | Medium | Classic "longest subarray with at most K distinct" sliding window (K=2 here); shrink from the left only when a 3rd type appears |
| 438 | Find All Anagrams in a String | Medium | Fixed-size sliding window with a running `matches` counter (increments/decrements only when a letter's window-count starts/stops exactly matching p's count) — O(1) amortized per slide instead of O(26) |
| 1352 | Product of the Last K Numbers | Medium | Prefix-product array with a hard reset on every `add(0)`, since any window crossing a zero has product 0 anyway and division-based prefix products can't represent a zero |

## 🧵 String / Stack Parsing
| # | Problem | Difficulty | Key Insight |
|---|---------|-----------|-------------|
| 32 | Longest Valid Parentheses | Hard | Stack of INDICES (not chars) seeded with a -1 sentinel; `i - stack.peek()` directly gives the current valid run's length |
| 224 | Basic Calculator | Hard | Single pass with a stack storing just (outerResult, outerSign) per nesting level — collapses parens/signs into a running accumulator, no AST needed |
| 394 | Decode String | Medium | Nested brackets are a stack structure; push (count, partial-string) on '[', pop-and-repeat-append on ']' |
| 43 | Multiply Strings | Medium | num1[i] * num2[j] always lands at result[i+j] (carry) and result[i+j+1] (units) of a fixed-size digit array — no repeated string addition |
| 68 | Text Justification | Hard | `spaces/gaps` base spaces per gap, leftmost `spaces%gaps` gaps get one extra — computed directly, no simulation |

## 🔍 Binary Search / Matrix / Heap
| # | Problem | Difficulty | Key Insight |
|---|---------|-----------|-------------|
| 33 | Search in Rotated Sorted Array | Medium | At any mid, at least one half is always properly sorted — check containment in that half to decide direction in O(1) |
| 34 | Find First and Last Position | Medium | Two biased binary searches: keep narrowing left on equality for the leftmost bound, right for the rightmost |
| 54 | Spiral Matrix | Medium | Four shrinking boundary pointers (top/bottom/left/right); guard the 3rd/4th side of each layer so non-square/degenerate matrices don't get corrupted |
| 215 | Kth Largest Element in an Array | Medium | Quickselect only recurses into the single side containing the k-th index — expected O(n) via the n + n/2 + n/4 + ... geometric series |
| 347 | Top K Frequent Elements | Medium | Bucket sort by frequency (bounded by n) — O(n), no comparison sort needed |
| 79 | Word Search | Medium | Temporarily mutate the board cell to a sentinel during DFS and restore on backtrack — the board itself doubles as the visited set |

## 🌳 Trees / DP / Misc
| # | Problem | Difficulty | Key Insight |
|---|---------|-----------|-------------|
| 437 | Path Sum III | Medium | Tree version of LC560: running root-to-node prefix sum + HashMap, decrementing on backtrack so sibling subtrees don't see an ancestor's prefix |
| 845 | Longest Mountain in Array | Medium | Single pass tracking "up-run length" and "down-run length" counters instead of expanding from every index as a peak candidate |
| 1043 | Partition Array for Maximum Sum | Medium | dp[i] tries every last-partition-length L in 1..k, tracking a running max of the trailing window incrementally |
| 121 | Best Time to Buy and Sell Stock | Easy | Single running `minPriceSoFar`; best profit only depends on the lowest price seen before the current day |
| 124 | Binary Tree Maximum Path Sum | Hard | Single post-order DFS returning "best single-direction downward extension"; a global max considers left+node+right at every node as a potential full path |
| 185 | Department Top Three Salaries | Hard | SQL-only on LeetCode — simulated in Java. Bounded TreeSet<Integer> (size ≤ 3) of DISTINCT salary values per department; dedupe by value BEFORE ranking, since ties must all qualify |

---
*Package: `com.dsa.companies.tiktok`*
