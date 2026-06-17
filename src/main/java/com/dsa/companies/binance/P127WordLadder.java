package com.dsa.companies.binance;

import java.util.*;

/**
 * ============================================================
 *  LC #127 — Word Ladder                                  [HARD]
 * ============================================================
 * Given beginWord, endWord, and a wordList, return the length of the
 * shortest transformation sequence from beginWord to endWord, such
 * that only one letter changes at a time, and every intermediate word
 * must exist in wordList. Return 0 if no such sequence exists.
 *
 * Example:
 *  Input : beginWord="hit", endWord="cog",
 *          wordList=["hot","dot","dog","lot","log","cog"]
 *  Output: 5   (hit -> hot -> dot -> dog -> cog)
 *
 * Constraints:
 *  1 <= beginWord.length <= 10, endWord.length == beginWord.length
 *  all words are lowercase letters, all words distinct.
 *
 * ============================================================
 *  SOLUTION TRICKS & INTUITION
 * ============================================================
 * KEY INSIGHT: "Shortest transformation sequence" with one-letter-at-a-
 * time moves is shortest path in an IMPLICIT graph: nodes = words,
 * edges connect two words that differ by exactly one letter. Since
 * every edge has the same weight (1 transformation), plain BFS gives
 * the shortest path length — no Dijkstra needed.
 *
 * The entire difficulty is how cheaply you can find a word's NEIGHBORS:
 *  - Brute force: compare every word to every other word -> O(n^2 * L)
 *    just to build the adjacency list before BFS even starts.
 *  - Optimal: don't compare to other words at all. For a word of
 *    length L, there are only 26*L possible one-letter edits. Generate
 *    them all and check membership in a HashSet of the word list in
 *    O(1). That's O(26*L) per word instead of O(n*L).
 *  - Bidirectional BFS: BFS's search space grows like b^d (b=branching
 *    factor, d=depth). Searching from both ends and meeting in the
 *    middle turns that into 2*b^(d/2), which is exponentially smaller
 *    for large d. TRICK: always expand the SMALLER of the two
 *    frontiers next — this keeps the total nodes visited minimal
 *    even if the two sides have very different branching behavior.
 * ============================================================
 */
public class P127WordLadder {

    // ── APPROACH 1: Brute Force — O(n^2*L) adjacency + BFS ────────────
    // Time : O(n^2*L + n)  |  Space: O(n^2) adjacency list
    public int ladderLengthBruteForce(String beginWord, String endWord, List<String> wordList) {
        List<String> words = new ArrayList<>(wordList);
        if (!words.contains(beginWord)) words.add(beginWord);
        if (!words.contains(endWord)) return 0;

        Map<String, List<String>> graph = new HashMap<>();
        for (String w : words) graph.put(w, new ArrayList<>());
        for (int i = 0; i < words.size(); i++) {
            for (int j = i + 1; j < words.size(); j++) {
                if (oneLetterApart(words.get(i), words.get(j))) {
                    graph.get(words.get(i)).add(words.get(j));
                    graph.get(words.get(j)).add(words.get(i));
                }
            }
        }

        Queue<String> queue = new LinkedList<>();
        Set<String> visited = new HashSet<>();
        queue.offer(beginWord);
        visited.add(beginWord);
        int level = 1;
        while (!queue.isEmpty()) {
            int size = queue.size();
            for (int i = 0; i < size; i++) {
                String word = queue.poll();
                if (word.equals(endWord)) return level;
                for (String next : graph.get(word)) {
                    if (visited.add(next)) queue.offer(next);
                }
            }
            level++;
        }
        return 0;
    }

    private boolean oneLetterApart(String a, String b) {
        if (a.length() != b.length()) return false;
        int diff = 0;
        for (int i = 0; i < a.length(); i++) if (a.charAt(i) != b.charAt(i)) diff++;
        return diff == 1;
    }

    // ── APPROACH 2: Optimal BFS — generate neighbors on the fly ───────
    // Time : O(n*26*L)  |  Space: O(n)
    // TRICK: don't search the word list for neighbors — synthesize all
    // 26*L candidate edits and probe the HashSet in O(1) each.
    public int ladderLengthBFS(String beginWord, String endWord, List<String> wordList) {
        Set<String> dict = new HashSet<>(wordList);
        if (!dict.contains(endWord)) return 0;

        Queue<String> queue = new LinkedList<>();
        queue.offer(beginWord);
        dict.remove(beginWord); // reuse dict as the "visited" set; removing = marking visited
        int level = 1;

        while (!queue.isEmpty()) {
            int size = queue.size();
            for (int i = 0; i < size; i++) {
                String word = queue.poll();
                if (word.equals(endWord)) return level;
                char[] chars = word.toCharArray();
                for (int pos = 0; pos < chars.length; pos++) {
                    char original = chars[pos];
                    for (char c = 'a'; c <= 'z'; c++) {
                        if (c == original) continue;
                        chars[pos] = c;
                        String candidate = new String(chars);
                        if (dict.remove(candidate)) queue.offer(candidate);
                    }
                    chars[pos] = original;
                }
            }
            level++;
        }
        return 0;
    }

    // ── APPROACH 3: Bidirectional BFS — most optimal ──────────────────
    // Time : O(n*26*L) but with a much smaller practical constant
    // Space: O(n)
    // TRICK: maintain two frontiers (from begin, from end). Always
    // expand whichever frontier is SMALLER. Stop the moment a word
    // generated from one side already exists in the other side's
    // frontier — that's where the two searches "meet".
    public int ladderLengthBidirectional(String beginWord, String endWord, List<String> wordList) {
        Set<String> dict = new HashSet<>(wordList);
        if (!dict.contains(endWord)) return 0;

        Set<String> frontStart = new HashSet<>(Collections.singletonList(beginWord));
        Set<String> frontEnd = new HashSet<>(Collections.singletonList(endWord));
        Set<String> visited = new HashSet<>();
        visited.add(beginWord);
        visited.add(endWord);
        int length = 1;

        while (!frontStart.isEmpty() && !frontEnd.isEmpty()) {
            if (frontStart.size() > frontEnd.size()) {
                Set<String> tmp = frontStart; frontStart = frontEnd; frontEnd = tmp; // always expand the smaller side
            }

            Set<String> nextFront = new HashSet<>();
            for (String word : frontStart) {
                char[] chars = word.toCharArray();
                for (int pos = 0; pos < chars.length; pos++) {
                    char original = chars[pos];
                    for (char c = 'a'; c <= 'z'; c++) {
                        if (c == original) continue;
                        chars[pos] = c;
                        String candidate = new String(chars);
                        if (frontEnd.contains(candidate)) return length + 1; // the two searches met
                        if (dict.contains(candidate) && visited.add(candidate)) nextFront.add(candidate);
                    }
                    chars[pos] = original;
                }
            }
            frontStart = nextFront;
            length++;
        }
        return 0;
    }

    // ── TEST ──────────────────────────────────────────────────────────
    public static void main(String[] args) {
        P127WordLadder sol = new P127WordLadder();
        List<String> wordList = Arrays.asList("hot", "dot", "dog", "lot", "log", "cog");

        System.out.println(sol.ladderLengthBruteForce("hit", "cog", wordList));     // 5
        System.out.println(sol.ladderLengthBFS("hit", "cog", wordList));             // 5
        System.out.println(sol.ladderLengthBidirectional("hit", "cog", wordList));   // 5

        List<String> noCog = Arrays.asList("hot", "dot", "dog", "lot", "log");
        System.out.println(sol.ladderLengthBFS("hit", "cog", noCog));                // 0 (endWord not in list)
        System.out.println(sol.ladderLengthBidirectional("hit", "cog", noCog));      // 0
    }
}
