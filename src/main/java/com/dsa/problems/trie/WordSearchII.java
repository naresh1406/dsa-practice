package com.dsa.problems.trie;

import java.util.*;

/**
 * ============================================================
 *  LC #212 — Word Search II                         [HARD]
 * ============================================================
 * Find all words from a given dictionary that exist in an m×n board.
 *
 * Example: board=[["o","a","a","n"],["e","t","a","e"],["i","h","k","r"],["i","f","l","v"]],
 *          words=["oath","pea","eat","rain"] → ["eat","oath"]
 * ============================================================
 */
public class WordSearchII {

    // ── Approach 1: Brute Force — Word Search I for each word ─────────
    // Run LC #79 for every word in the dictionary.
    // Time: O(W * m*n * 4^L) where W=words, L=max word length  — TLE for large inputs

    // ── Approach 2: Optimal — Trie + DFS Backtracking ─────────────────
    // Build a Trie from the word list. DFS the board; traverse Trie simultaneously.
    // When a Trie leaf is reached → word found. Backtrack.
    // Time: O(m*n * 4^L)  |  Space: O(W*L) for Trie
    private static class TrieNode {
        TrieNode[] children = new TrieNode[26];
        String word = null; // non-null at end of a word
    }

    public List<String> findWords(char[][] board, String[] words) {
        // Build Trie
        TrieNode root = new TrieNode();
        for (String w : words) {
            TrieNode curr = root;
            for (char c : w.toCharArray()) {
                int idx = c - 'a';
                if (curr.children[idx] == null) curr.children[idx] = new TrieNode();
                curr = curr.children[idx];
            }
            curr.word = w;
        }

        Set<String> result = new HashSet<>();
        int m = board.length, n = board[0].length;
        for (int i = 0; i < m; i++)
            for (int j = 0; j < n; j++)
                dfs(board, i, j, root, result);
        return new ArrayList<>(result);
    }

    private void dfs(char[][] board, int r, int c, TrieNode node, Set<String> result) {
        if (r < 0 || r >= board.length || c < 0 || c >= board[0].length || board[r][c] == '#') return;
        char ch = board[r][c];
        TrieNode next = node.children[ch - 'a'];
        if (next == null) return;
        if (next.word != null) result.add(next.word);

        board[r][c] = '#'; // mark visited
        dfs(board, r+1, c, next, result);
        dfs(board, r-1, c, next, result);
        dfs(board, r, c+1, next, result);
        dfs(board, r, c-1, next, result);
        board[r][c] = ch;  // restore
    }
}
