# 📋 Agoda Problems Summary (44 Problems)

## 🔍 Binary Search
| # | Problem | Difficulty | Key Insight |
|---|---------|-----------|-------------|
| 1011 | Capacity To Ship Packages | Medium | Binary search on answer; lo = max(weights), hi = sum(weights) |
| 1283 | Smallest Divisor Given Threshold | Medium | Binary search on divisor; lo = 1, hi = max(nums) |

---

## 🪟 Sliding Window
| # | Problem | Difficulty | Key Insight |
|---|---------|-----------|-------------|
| 3 | Longest Substring Without Repeating | Medium | Sliding window with HashSet; shrink left on duplicate |
| 239 | Sliding Window Maximum | Hard | Monotonic decreasing deque of indices; front = current max |
| 560 | Subarray Sum Equals K | Medium | Prefix sum + HashMap; count subarrays where `prefixSum[i] - prefixSum[j] == k` |
| 713 | Subarray Product Less Than K | Medium | Sliding window; all positives → shrink left when product ≥ k |

---

## 📚 Stack / Monotonic Stack
| # | Problem | Difficulty | Key Insight |
|---|---------|-----------|-------------|
| 20 | Valid Parentheses | Easy | Stack; push open brackets, pop on close |
| 394 | Decode String | Medium | Stack; push (string, count) on `[`, pop and repeat on `]` |
| 496 | Next Greater Element I | Easy | Precompute NGE for nums2 with monotonic stack + HashMap |
| 726 | Number of Atoms | Hard | Stack of maps; push on `(`, pop × multiplier on `)`, merge down |
| 739 | Daily Temperatures | Medium | Monotonic stack of indices; pop when warmer day found |
| 1190 | Reverse Substrings Between Parentheses | Medium | Stack-based reversal on each `(…)` |
| 1209 | Remove Adjacent Duplicates II | Medium | Stack of `[char, count]`; pop when count reaches k |

---

## 💡 Dynamic Programming
| # | Problem | Difficulty | Key Insight |
|---|---------|-----------|-------------|
| 63 | Unique Paths II | Medium | `dp[i][j] = dp[i-1][j] + dp[i][j-1]`; 0 if obstacle |
| 70 | Climbing Stairs | Easy | Fibonacci — `dp[n] = dp[n-1] + dp[n-2]` |
| 120 | Triangle | Medium | Bottom-up DP from last row; `dp[j] = min(dp[j], dp[j+1]) + triangle[r][j]` |
| 198 | House Robber | Medium | `dp[i] = max(dp[i-1], dp[i-2] + nums[i])` |
| 300 | Longest Increasing Subsequence | Medium | `dp[i] = max(dp[j]+1)` for all `j < i` where `nums[j] < nums[i]` |
| 322 | Coin Change | Medium | `dp[i] = min(dp[i - coin] + 1)` for each coin ≤ i |
| 1048 | Longest String Chain | Medium | Sort by length; try removing each char → `dp[word] = dp[predecessor] + 1` |

---

## 🤑 Greedy
| # | Problem | Difficulty | Key Insight |
|---|---------|-----------|-------------|
| 12 | Integer to Roman | Medium | Greedy with 13 value-symbol pairs (includes 6 subtractive cases) |
| 55 | Jump Game | Medium | Track `maxReach`; if `i > maxReach` at any point, return false |
| 121 | Best Time to Buy & Sell Stock | Easy | Track running min price; update max profit each day |
| 122 | Best Time to Buy & Sell Stock II | Medium | Sum all positive differences — capture every upslope |
| 1921 | Eliminate Maximum Number of Monsters | Medium | Sort by arrival time; eliminate greedily before each reaches you |
| 2734 | Lexicographically Smallest String After Op | Medium | Decrement all non-`a` chars starting from leftmost non-`a` run |

---

## 🗃️ Arrays / Two Pointers / Sorting
| # | Problem | Difficulty | Key Insight |
|---|---------|-----------|-------------|
| 1 | Two Sum | Easy | HashMap `{value → index}`; check `target - current` on each pass |
| 15 | 3Sum | Medium | Sort → fix one element → two-pointer for the other two |
| 75 | Sort Colors | Medium | Dutch National Flag — 3 pointers: lo, mid, hi |
| 724 | Find Pivot Index | Easy | `leftSum == total - leftSum - nums[i]` |
| 977 | Squares of Sorted Array | Easy | Two pointers from ends; fill result right-to-left |
| 1200 | Minimum Absolute Difference | Easy | Min diff is always between adjacent elements in sorted array |
| 1331 | Rank Transform of Array | Easy | Sort unique values → assign ranks → map originals |
| 1636 | Sort Array by Increasing Frequency | Easy | Custom comparator: ascending frequency, then descending value |

---

## 🔤 String
| # | Problem | Difficulty | Key Insight |
|---|---------|-----------|-------------|
| 767 | Reorganize String | Medium | Max-heap (PriorityQueue) by frequency; always place most frequent next |
| 844 | Backspace String Compare | Easy | Right-to-left with skip counter; O(1) space |
| 1071 | GCD of Strings | Easy | Answer length = `gcd(len1, len2)`; verify by checking `str1 + str2 == str2 + str1` |

---

## 🏗️ Data Structure Design
| # | Problem | Difficulty | Key Insight |
|---|---------|-----------|-------------|
| 202 | Happy Number | Easy | Floyd's cycle detection or HashSet; unhappy numbers cycle through `4→16→...→4` |
| 380 | Insert Delete GetRandom O(1) | Medium | HashMap `{val → index}` + ArrayList; swap-with-last for O(1) delete |

---

## 🌳 Graph / Tree
| # | Problem | Difficulty | Key Insight |
|---|---------|-----------|-------------|
| 3787 | Find Diameter Endpoints of Tree | Medium | 2-BFS: BFS from any node → find farthest u → BFS from u → find farthest v |
| 3893 | Maximum Team Size (Overlapping Intervals) | Medium | Events sweep (start/end); max simultaneous overlaps = answer |

---

## 🔢 Math / Misc
| # | Problem | Difficulty | Key Insight |
|---|---------|-----------|-------------|
| 46 | Permutations | Medium | Backtracking; mark used, recurse, unmark |
| 412 | FizzBuzz | Easy | Check div by 15 first, then 3, then 5 |
| 3178 | Find Child With Ball After K Seconds | Easy | Ball bounces with period `2(n-1)`; use modulo |

---

## 📊 Difficulty Breakdown
| Difficulty | Count |
|-----------|-------|
| 🟢 Easy | 16 |
| 🟡 Medium | 26 |
| 🔴 Hard | 2 |
| **Total** | **44** |

---

## 🧠 Key Patterns Used
- **Binary Search on Answer** → 1011, 1283
- **Monotonic Stack/Deque** → 239, 496, 739
- **Prefix Sum + HashMap** → 560
- **Two Pointers** → 15, 75, 844, 977
- **Bottom-up DP** → 63, 70, 120, 198, 300, 322, 1048
- **Sliding Window** → 3, 713
- **Backtracking** → 46
