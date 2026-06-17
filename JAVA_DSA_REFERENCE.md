# 📚 Java DSA Reference — LeetCode Cheat Sheet

A comprehensive guide to the most important Java classes, methods, and patterns used in LeetCode / competitive programming problems.

---

## Table of Contents
1. [Arrays](#1-arrays)
2. [ArrayList / List](#2-arraylist--list)
3. [LinkedList / Deque / Stack / Queue](#3-linkedlist--deque--stack--queue)
4. [PriorityQueue (Heap)](#4-priorityqueue-heap)
5. [HashMap / HashSet](#5-hashmap--hashset)
6. [TreeMap / TreeSet](#6-treemap--treeset)
7. [String & StringBuilder](#7-string--stringbuilder)
8. [Collections Utility](#8-collections-utility)
9. [Arrays Utility](#9-arrays-utility)
10. [Math Class](#10-math-class)
11. [Bit Manipulation](#11-bit-manipulation)
12. [Common Patterns & Snippets](#12-common-patterns--snippets)

---

## 1. Arrays

### Declaration & Initialization
```java
int[] arr = new int[n];            // default 0
int[] arr = {1, 2, 3};
int[][] matrix = new int[m][n];    // 2D array
int[][] matrix = {{1,2},{3,4}};
```

### Key Operations
```java
arr.length                         // length (not a method call!)
Arrays.sort(arr)                   // O(n log n) sort in place
Arrays.sort(arr, l, r)             // sort arr[l..r-1]
Arrays.fill(arr, val)              // fill all with val
Arrays.fill(arr, l, r, val)        // fill arr[l..r-1]
Arrays.copyOf(arr, newLen)         // copy with new length
Arrays.copyOfRange(arr, l, r)      // copy arr[l..r-1]
Arrays.equals(a, b)                // element-wise equality
Arrays.toString(arr)               // "[1, 2, 3]" for printing
Arrays.deepToString(matrix)        // nested array print
int idx = Arrays.binarySearch(arr, key)  // sorted array only
```

### 2D Array Tricks
```java
// Transpose
for (int i = 0; i < n; i++)
    for (int j = i+1; j < n; j++) {
        int tmp = mat[i][j]; mat[i][j] = mat[j][i]; mat[j][i] = tmp;
    }

// Rotate 90° clockwise = transpose + reverse each row
// Rotate 90° counter-clockwise = transpose + reverse each column
```

---

## 2. ArrayList / List

### Declaration
```java
List<Integer> list = new ArrayList<>();
List<List<Integer>> result = new ArrayList<>();
```

### Key Methods
```java
list.add(val)                      // append — O(1) amortized
list.add(idx, val)                 // insert at idx — O(n)
list.get(idx)                      // read — O(1)
list.set(idx, val)                 // update — O(1)
list.remove(idx)                   // remove by index — O(n)
list.remove(Integer.valueOf(val))  // remove by value — O(n)
list.size()                        // count
list.isEmpty()                     // true if empty
list.contains(val)                 // linear search — O(n)
list.indexOf(val)                  // first index or -1
list.lastIndexOf(val)              // last index or -1
list.clear()                       // remove all
list.subList(l, r)                 // view of [l..r-1]
Collections.sort(list)             // sort ascending
Collections.sort(list, Comparator.reverseOrder())
Collections.reverse(list)          // reverse in place

// Convert array ↔ list
List<Integer> list = Arrays.asList(1, 2, 3);   // fixed-size!
Integer[] arr = list.toArray(new Integer[0]);
// int[] ← List<Integer>
int[] arr = list.stream().mapToInt(Integer::intValue).toArray();
```

### Sorting with Custom Comparator
```java
// Sort 2D array by first element, then second
Arrays.sort(intervals, (a, b) -> a[0] != b[0] ? a[0]-b[0] : a[1]-b[1]);

// Sort list of strings by length
list.sort((a, b) -> a.length() - b.length());

// Reverse sort
list.sort(Collections.reverseOrder());
```

---

## 3. LinkedList / Deque / Stack / Queue

> Java's `Deque` (double-ended queue) is the recommended structure for both **Stack** and **Queue**. Prefer `ArrayDeque` over `LinkedList` for performance.

### Stack (LIFO)
```java
Deque<Integer> stack = new ArrayDeque<>();
stack.push(val)        // push to top — O(1)
stack.pop()            // remove top — O(1)
stack.peek()           // view top — O(1)
stack.isEmpty()
stack.size()
```

### Queue (FIFO)
```java
Queue<Integer> queue = new ArrayDeque<>();
queue.offer(val)       // enqueue — O(1)
queue.poll()           // dequeue — O(1), returns null if empty
queue.peek()           // front element — O(1)
queue.isEmpty()
queue.size()
```

### Deque (Both ends)
```java
Deque<Integer> dq = new ArrayDeque<>();
dq.offerFirst(val) / dq.addFirst(val)   // insert front
dq.offerLast(val)  / dq.addLast(val)    // insert back
dq.pollFirst()     / dq.removeFirst()   // remove front
dq.pollLast()      / dq.removeLast()    // remove back
dq.peekFirst()                          // view front
dq.peekLast()                           // view back
```

### LinkedList as Node-Based List
```java
// Custom ListNode (used in LeetCode problems)
class ListNode {
    int val;
    ListNode next;
    ListNode(int val) { this.val = val; }
}

// Common patterns:
// Dummy head node to simplify edge cases
ListNode dummy = new ListNode(0);
dummy.next = head;

// Two pointers (fast & slow) for cycle detection / middle
ListNode slow = head, fast = head;
while (fast != null && fast.next != null) {
    slow = slow.next;
    fast = fast.next.next;
}
// slow is now at middle
```

---

## 4. PriorityQueue (Heap)

### Min-Heap (default)
```java
PriorityQueue<Integer> minHeap = new PriorityQueue<>();
minHeap.offer(val)     // insert — O(log n)
minHeap.poll()         // remove min — O(log n)
minHeap.peek()         // view min — O(1)
minHeap.size()
minHeap.isEmpty()
minHeap.contains(val)  // O(n)
```

### Max-Heap
```java
PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());
// or
PriorityQueue<Integer> maxHeap = new PriorityQueue<>((a, b) -> b - a);
```

### Custom Object Heap
```java
// Min-heap by frequency
PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> a[1] - b[1]);
pq.offer(new int[]{val, freq});

// K-th largest element → use min-heap of size K
PriorityQueue<Integer> kth = new PriorityQueue<>();
for (int num : nums) {
    kth.offer(num);
    if (kth.size() > k) kth.poll();
}
return kth.peek();
```

### Useful Patterns
```java
// Merge K sorted lists → use min-heap with [val, listIndex, nodeIndex]
// Top K frequent elements → bucket sort or max-heap on frequency
// Dijkstra's shortest path → min-heap on [dist, node]
```

---

## 5. HashMap / HashSet

### HashMap
```java
Map<Integer, Integer> map = new HashMap<>();
map.put(key, val)                    // insert/update — O(1) avg
map.get(key)                         // returns null if missing
map.getOrDefault(key, default)       // safe get
map.containsKey(key)                 // O(1)
map.containsValue(val)               // O(n)
map.remove(key)                      // O(1)
map.size()
map.isEmpty()
map.keySet()                         // Set of keys
map.values()                         // Collection of values
map.entrySet()                       // Set of Map.Entry

// Increment counter pattern
map.put(key, map.getOrDefault(key, 0) + 1);

// Iterate entries
for (Map.Entry<Integer, Integer> e : map.entrySet()) {
    int k = e.getKey(), v = e.getValue();
}

// Sort map by value
map.entrySet().stream()
   .sorted(Map.Entry.comparingByValue())
   .forEach(e -> ...);
```

### LinkedHashMap — insertion/access order
```java
Map<Integer, Integer> lru = new LinkedHashMap<>(cap, 0.75f, true) {
    protected boolean removeEldestEntry(Map.Entry e) {
        return size() > cap;
    }
};
```

### HashSet
```java
Set<Integer> set = new HashSet<>();
set.add(val)           // O(1)
set.remove(val)        // O(1)
set.contains(val)      // O(1)
set.size()
set.isEmpty()

// Intersection, union, difference
set1.retainAll(set2);  // intersection (modifies set1)
set1.addAll(set2);     // union
set1.removeAll(set2);  // difference
```

---

## 6. TreeMap / TreeSet

Maintains **sorted order** (natural or custom). All operations O(log n).

### TreeMap
```java
TreeMap<Integer, Integer> tmap = new TreeMap<>();
tmap.put(key, val)
tmap.get(key)
tmap.containsKey(key)
tmap.remove(key)
tmap.firstKey()              // smallest key
tmap.lastKey()               // largest key
tmap.floorKey(key)           // largest key ≤ key
tmap.ceilingKey(key)         // smallest key ≥ key
tmap.lowerKey(key)           // largest key < key
tmap.higherKey(key)          // smallest key > key
tmap.headMap(toKey)          // keys < toKey
tmap.tailMap(fromKey)        // keys ≥ fromKey
tmap.subMap(from, to)        // keys in [from, to)
```

### TreeSet
```java
TreeSet<Integer> tset = new TreeSet<>();
tset.add(val)
tset.remove(val)
tset.contains(val)
tset.first()                 // smallest
tset.last()                  // largest
tset.floor(val)              // largest element ≤ val
tset.ceiling(val)            // smallest element ≥ val
tset.lower(val)              // strictly less
tset.higher(val)             // strictly greater
tset.pollFirst()             // remove & return smallest
tset.pollLast()              // remove & return largest
tset.headSet(val)            // elements < val
tset.tailSet(val)            // elements ≥ val
```

---

## 7. String & StringBuilder

### String (Immutable)
```java
String s = "hello";
s.length()
s.charAt(i)                          // char at index
s.indexOf(ch)   / s.indexOf(str)     // first occurrence or -1
s.lastIndexOf(ch)
s.substring(l)  / s.substring(l, r)  // [l, r)
s.contains(sub)
s.startsWith(pre) / s.endsWith(suf)
s.equals(t)     / s.equalsIgnoreCase(t)
s.compareTo(t)  / s.compareToIgnoreCase(t)
s.toLowerCase() / s.toUpperCase()
s.trim()                             // remove leading/trailing spaces
s.strip()                            // like trim but Unicode-aware
s.replace(old, new)                  // all occurrences (char or String)
s.replaceAll(regex, replacement)     // regex version
s.split(regex)                       // returns String[]
s.split(regex, limit)
s.toCharArray()                      // char[]
String.valueOf(num)                  // int/char/etc → String
Integer.parseInt(s)                  // String → int
s.isEmpty()     / s.isBlank()        // blank also checks whitespace
String.join("-", "a", "b", "c")     // "a-b-c"
String.join(",", list)               // join list elements
```

### Character Utilities
```java
Character.isLetter(c)
Character.isDigit(c)
Character.isLetterOrDigit(c)
Character.isUpperCase(c) / Character.isLowerCase(c)
Character.isWhitespace(c)
Character.toUpperCase(c) / Character.toLowerCase(c)
(int)(c - 'a')                       // 'a'→0, 'b'→1, ...
(char)('a' + i)                      // reverse
```

### StringBuilder (Mutable — use for building strings in loops)
```java
StringBuilder sb = new StringBuilder();
sb.append(str/char/int)              // add to end — O(1) amortized
sb.insert(idx, str)                  // insert at index
sb.delete(l, r)                      // remove [l, r)
sb.deleteCharAt(idx)
sb.replace(l, r, str)
sb.reverse()                         // reverse in place
sb.charAt(idx)
sb.setCharAt(idx, ch)
sb.indexOf(str)
sb.length()
sb.toString()                        // convert to String
sb.substring(l, r)
```

---

## 8. Collections Utility

```java
import java.util.Collections;

Collections.sort(list)                        // ascending
Collections.sort(list, Comparator.reverseOrder())
Collections.reverse(list)                    // reverse in place
Collections.shuffle(list)                    // random order
Collections.swap(list, i, j)
Collections.fill(list, val)
Collections.copy(dest, src)
Collections.min(list) / Collections.max(list)
Collections.frequency(list, val)             // count occurrences
Collections.disjoint(c1, c2)                // true if no common elements
Collections.nCopies(n, val)                  // list of n copies
Collections.unmodifiableList(list)
Collections.singletonList(val)               // immutable single-element list
int idx = Collections.binarySearch(list, key) // list must be sorted
```

---

## 9. Arrays Utility

```java
import java.util.Arrays;

Arrays.sort(arr)                             // primitive array
Arrays.sort(arr, (a, b) -> a[0] - b[0])     // Object/2D array with comparator
Arrays.fill(arr, val)
Arrays.copyOf(arr, newLen)
Arrays.copyOfRange(arr, from, to)
Arrays.equals(a, b)
Arrays.deepEquals(a, b)                      // for 2D arrays
Arrays.toString(arr)                         // "[1, 2, 3]"
Arrays.deepToString(matrix)
Arrays.stream(arr)                           // IntStream
Arrays.asList(arr)                           // List (fixed size for primitives wrapper)
int idx = Arrays.binarySearch(arr, key)      // -1 if not found
```

---

## 10. Math Class

```java
Math.max(a, b) / Math.min(a, b)
Math.abs(x)
Math.pow(base, exp)                          // returns double
Math.sqrt(x)                                 // returns double
Math.floor(x) / Math.ceil(x)                // returns double
Math.round(x)                                // rounds to long
Math.log(x)                                  // natural log
Math.log10(x)
Math.PI / Math.E
Integer.MAX_VALUE                            // 2^31 - 1 = 2147483647
Integer.MIN_VALUE                            // -2^31
Long.MAX_VALUE / Long.MIN_VALUE
Integer.toBinaryString(n)                    // binary representation
Integer.bitCount(n)                          // count set bits
Integer.parseInt("1010", 2)                  // binary string → int
Integer.reverse(n)                           // reverse bits
Integer.highestOneBit(n)                     // highest power of 2 ≤ n
Integer.numberOfLeadingZeros(n)
Integer.numberOfTrailingZeros(n)
```

---

## 11. Bit Manipulation

```java
// Common operations
n & 1                     // check if odd (last bit)
n >> 1                    // divide by 2
n << 1                    // multiply by 2
n & (n-1)                 // clear lowest set bit (Brian Kernighan)
n & (-n)                  // isolate lowest set bit
n ^ n                     // = 0 (XOR with itself)
n ^ 0                     // = n (XOR with 0)
~n                        // bitwise NOT (= -(n+1) for int)
a ^ b ^ a                 // = b (cancel out duplicates with XOR)

// Check/Set/Clear/Toggle bit at position i
(n >> i) & 1              // check bit i
n | (1 << i)              // set bit i
n & ~(1 << i)             // clear bit i
n ^ (1 << i)              // toggle bit i

// Common tricks
Integer.bitCount(n)       // count set bits (popcount)
(n & (n-1)) == 0          // true if n is a power of 2
n > 0 && (n & (n-1)) == 0 // is power of 2 (handles n=0)
```

---

## 12. Common Patterns & Snippets

### Two Pointers
```java
int l = 0, r = arr.length - 1;
while (l < r) {
    int sum = arr[l] + arr[r];
    if (sum == target) { /* found */ return; }
    else if (sum < target) l++;
    else r--;
}
```

### Sliding Window (Fixed Size)
```java
int sum = 0;
for (int i = 0; i < k; i++) sum += arr[i];
int max = sum;
for (int i = k; i < n; i++) {
    sum += arr[i] - arr[i-k];
    max = Math.max(max, sum);
}
```

### Sliding Window (Variable Size)
```java
int l = 0, sum = 0;
for (int r = 0; r < n; r++) {
    sum += arr[r];
    while (sum > target) sum -= arr[l++];
    // process window [l, r]
}
```

### Binary Search
```java
int lo = 0, hi = arr.length - 1;
while (lo <= hi) {
    int mid = lo + (hi - lo) / 2;  // avoids overflow
    if (arr[mid] == target) return mid;
    else if (arr[mid] < target) lo = mid + 1;
    else hi = mid - 1;
}
return -1; // not found

// Find leftmost position
while (lo < hi) {
    int mid = lo + (hi - lo) / 2;
    if (arr[mid] < target) lo = mid + 1;
    else hi = mid;
}

// Find rightmost position
while (lo < hi) {
    int mid = lo + (hi - lo + 1) / 2;  // upper mid
    if (arr[mid] > target) hi = mid - 1;
    else lo = mid;
}
```

### BFS (Graph / Grid)
```java
Queue<int[]> queue = new ArrayDeque<>();
boolean[][] visited = new boolean[rows][cols];
queue.offer(new int[]{startR, startC});
visited[startR][startC] = true;
int[][] dirs = {{0,1},{0,-1},{1,0},{-1,0}};

while (!queue.isEmpty()) {
    int[] curr = queue.poll();
    for (int[] d : dirs) {
        int nr = curr[0] + d[0], nc = curr[1] + d[1];
        if (nr >= 0 && nr < rows && nc >= 0 && nc < cols && !visited[nr][nc]) {
            visited[nr][nc] = true;
            queue.offer(new int[]{nr, nc});
        }
    }
}
```

### DFS (Recursive)
```java
boolean[] visited = new boolean[n];
void dfs(int node, List<List<Integer>> graph) {
    visited[node] = true;
    for (int neighbor : graph.get(node)) {
        if (!visited[neighbor]) dfs(neighbor, graph);
    }
}
```

### Union-Find (Disjoint Set)
```java
int[] parent, rank;

void init(int n) {
    parent = new int[n];
    rank = new int[n];
    for (int i = 0; i < n; i++) parent[i] = i;
}

int find(int x) {
    if (parent[x] != x) parent[x] = find(parent[x]); // path compression
    return parent[x];
}

boolean union(int x, int y) {
    int px = find(x), py = find(y);
    if (px == py) return false;
    if (rank[px] < rank[py]) { int t = px; px = py; py = t; }
    parent[py] = px;
    if (rank[px] == rank[py]) rank[px]++;
    return true;
}
```

### Prefix Sum
```java
int[] prefix = new int[n + 1];
for (int i = 0; i < n; i++) prefix[i+1] = prefix[i] + arr[i];
// Sum of arr[l..r] = prefix[r+1] - prefix[l]
```

### Monotonic Stack
```java
// Next Greater Element
int[] result = new int[n];
Arrays.fill(result, -1);
Deque<Integer> stack = new ArrayDeque<>(); // stores indices
for (int i = 0; i < n; i++) {
    while (!stack.isEmpty() && arr[stack.peek()] < arr[i]) {
        result[stack.pop()] = arr[i];
    }
    stack.push(i);
}
```

### Trie (Prefix Tree)
```java
class TrieNode {
    TrieNode[] children = new TrieNode[26];
    boolean isEnd;
}

class Trie {
    TrieNode root = new TrieNode();

    void insert(String word) {
        TrieNode node = root;
        for (char c : word.toCharArray()) {
            int i = c - 'a';
            if (node.children[i] == null) node.children[i] = new TrieNode();
            node = node.children[i];
        }
        node.isEnd = true;
    }

    boolean search(String word) {
        TrieNode node = root;
        for (char c : word.toCharArray()) {
            int i = c - 'a';
            if (node.children[i] == null) return false;
            node = node.children[i];
        }
        return node.isEnd;
    }

    boolean startsWith(String prefix) {
        TrieNode node = root;
        for (char c : prefix.toCharArray()) {
            int i = c - 'a';
            if (node.children[i] == null) return false;
            node = node.children[i];
        }
        return true;
    }
}
```

### Dynamic Programming Templates
```java
// 1D DP — Fibonacci style
int[] dp = new int[n + 1];
dp[0] = 1; dp[1] = 1;
for (int i = 2; i <= n; i++) dp[i] = dp[i-1] + dp[i-2];

// 2D DP — grid path
int[][] dp = new int[m][n];
dp[0][0] = 1;
for (int i = 0; i < m; i++)
    for (int j = 0; j < n; j++)
        dp[i][j] += (i > 0 ? dp[i-1][j] : 0) + (j > 0 ? dp[i][j-1] : 0);

// 0/1 Knapsack
int[] dp = new int[W + 1];
for (int i = 0; i < n; i++)
    for (int w = W; w >= weight[i]; w--)
        dp[w] = Math.max(dp[w], dp[w - weight[i]] + value[i]);

// Unbounded Knapsack / Coin Change
for (int i = 0; i < n; i++)
    for (int w = weight[i]; w <= W; w++)
        dp[w] = Math.max(dp[w], dp[w - weight[i]] + value[i]);
```

### Graph Adjacency List
```java
// Build graph from edges
List<List<Integer>> graph = new ArrayList<>();
for (int i = 0; i < n; i++) graph.add(new ArrayList<>());
for (int[] edge : edges) {
    graph.get(edge[0]).add(edge[1]);
    graph.get(edge[1]).add(edge[0]); // undirected
}
```

### Topological Sort (BFS / Kahn's Algorithm)
```java
int[] inDegree = new int[n];
List<List<Integer>> graph = new ArrayList<>();
// ... build graph and compute inDegree ...
Queue<Integer> q = new ArrayDeque<>();
for (int i = 0; i < n; i++) if (inDegree[i] == 0) q.offer(i);
List<Integer> order = new ArrayList<>();
while (!q.isEmpty()) {
    int node = q.poll();
    order.add(node);
    for (int next : graph.get(node))
        if (--inDegree[next] == 0) q.offer(next);
}
// order.size() == n means no cycle
```

### Dijkstra's Algorithm
```java
int[] dist = new int[n];
Arrays.fill(dist, Integer.MAX_VALUE);
dist[src] = 0;
PriorityQueue<int[]> pq = new PriorityQueue<>((a,b) -> a[0]-b[0]);
pq.offer(new int[]{0, src}); // {dist, node}
while (!pq.isEmpty()) {
    int[] curr = pq.poll();
    int d = curr[0], u = curr[1];
    if (d > dist[u]) continue;
    for (int[] edge : graph.get(u)) { // {neighbor, weight}
        int v = edge[0], w = edge[1];
        if (dist[u] + w < dist[v]) {
            dist[v] = dist[u] + w;
            pq.offer(new int[]{dist[v], v});
        }
    }
}
```

---

## Quick Reference: Time Complexities

| Structure | Access | Search | Insert | Delete |
|-----------|--------|--------|--------|--------|
| Array | O(1) | O(n) | O(n) | O(n) |
| ArrayList | O(1) | O(n) | O(1)* | O(n) |
| LinkedList | O(n) | O(n) | O(1) | O(1) |
| HashMap | — | O(1)* | O(1)* | O(1)* |
| TreeMap | — | O(log n) | O(log n) | O(log n) |
| HashSet | — | O(1)* | O(1)* | O(1)* |
| TreeSet | — | O(log n) | O(log n) | O(log n) |
| PriorityQueue | O(1) peek | O(n) | O(log n) | O(log n) |
| Stack/Queue | O(1) | O(n) | O(1) | O(1) |

> \* = amortized average case

---

*Last updated: May 2026*
