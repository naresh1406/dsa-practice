package com.dsa.companies.tiktok;

import java.util.*;

/**
 * ============================================================
 *  LC #79 — Word Search                                    [MEDIUM]
 * ============================================================
 * Given an m x n grid of characters board and a string word, return
 * true if word exists in the grid. The word must be constructed from
 * letters of sequentially adjacent cells, where adjacent cells are
 * horizontally or vertically neighboring. The same cell may not be
 * used more than once.
 *
 * Example:
 *  Input : board = [["A","B","C","E"],
 *                    ["S","F","C","S"],
 *                    ["A","D","E","E"]], word = "ABCCED"
 *  Output: true
 *
 * Constraints:
 *  1 <= board rows, cols <= 6, 1 <= word.length <= 15
 *
 * ============================================================
 *  SOLUTION TRICKS & INTUITION
 * ============================================================
 * KEY INSIGHT: This is backtracking over a grid — from each candidate
 * starting cell, DFS in all 4 directions trying to match the word
 * character by character, undoing (backtracking) whenever a path
 * dead-ends. The two engineering tricks that matter for efficiency:
 *
 * 1. USE THE GRID ITSELF AS THE VISITED MARKER: instead of allocating
 *    a separate boolean[rows][cols] "visited" matrix (O(rows*cols)
 *    extra space), temporarily overwrite the current cell with a
 *    sentinel character (one that can never appear in the word, e.g.
 *    '#') before recursing into neighbors, then RESTORE the original
 *    character on the way back up. This makes "already on this path"
 *    a property of the grid's own contents, at zero extra space.
 *
 * 2. FAIL FAST WITH FREQUENCY PRE-CHECKS: before launching any DFS,
 *    count each character's frequency across the whole board and
 *    across the word. If the board doesn't contain at least as many
 *    of some character as the word needs, the word CANNOT possibly be
 *    found, so we can return false immediately without touching the
 *    grid. Further, if the word's LAST character is rarer on the
 *    board than its FIRST character, we reverse the word before
 *    searching — starting DFS from the rarer endpoint means fewer
 *    candidate starting cells and fewer viable paths, which prunes
 *    the search tree faster on average (searching for "the end" of a
 *    common word ending is far more expensive than searching for a
 *    rare beginning).
 * ============================================================
 */
public class P79WordSearch {

    // ── APPROACH 1: DFS/Backtracking from Every Cell ────────────────────
    // Time : O(rows*cols*4^L) worst case, L = word.length()
    // Space: O(L) recursion depth (grid reused as the visited marker)
    // TRICK: overwrite the current cell with a sentinel char to mark it
    // "in use" for this path, then restore it when backtracking — this
    // avoids allocating a separate visited[][] matrix.
    public boolean existBruteForce(char[][] board, String word) {
        if (board.length == 0 || board[0].length == 0 || word.isEmpty()) return false;
        int rows = board.length, cols = board[0].length;

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (dfs(board, word, r, c, 0)) return true;
            }
        }
        return false;
    }

    private boolean dfs(char[][] board, String word, int r, int c, int wordIndex) {
        if (wordIndex == word.length()) return true; // matched every character
        if (r < 0 || r >= board.length || c < 0 || c >= board[0].length) return false;
        if (board[r][c] != word.charAt(wordIndex)) return false;

        char original = board[r][c];
        board[r][c] = '#'; // sentinel: marks this cell as "in use" on the current path

        boolean found = dfs(board, word, r + 1, c, wordIndex + 1)
                || dfs(board, word, r - 1, c, wordIndex + 1)
                || dfs(board, word, r, c + 1, wordIndex + 1)
                || dfs(board, word, r, c - 1, wordIndex + 1);

        board[r][c] = original; // restore on backtrack
        return found;
    }

    // ── APPROACH 2: Frequency Pre-Check + Rarer-Endpoint Start — optimized
    // Time : O(rows*cols*4^L) worst case, but with a much smaller
    //        practical branching factor due to pruning  |  Space: O(L)
    // TRICK: fail fast if the board lacks sufficient character counts;
    // search from whichever end of the word is rarer on the board to
    // minimize the number of viable starting points / early branches.
    public boolean exist(char[][] board, String word) {
        if (board.length == 0 || board[0].length == 0 || word.isEmpty()) return false;
        int rows = board.length, cols = board[0].length;

        // Count character frequencies across the whole board.
        Map<Character, Integer> boardFreq = new HashMap<>();
        for (char[] row : board) {
            for (char ch : row) {
                boardFreq.merge(ch, 1, Integer::sum);
            }
        }

        // Fail fast: if the board can't supply enough of any needed char, bail out.
        Map<Character, Integer> wordFreq = new HashMap<>();
        for (char ch : word.toCharArray()) wordFreq.merge(ch, 1, Integer::sum);
        for (Map.Entry<Character, Integer> entry : wordFreq.entrySet()) {
            if (boardFreq.getOrDefault(entry.getKey(), 0) < entry.getValue()) {
                return false;
            }
        }

        // Start DFS from the rarer endpoint: reverse the word if its last
        // character is scarcer on the board than its first character.
        char firstChar = word.charAt(0);
        char lastChar = word.charAt(word.length() - 1);
        String searchWord = word;
        if (boardFreq.getOrDefault(lastChar, 0) < boardFreq.getOrDefault(firstChar, 0)) {
            searchWord = new StringBuilder(word).reverse().toString();
        }

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (dfs(board, searchWord, r, c, 0)) return true;
            }
        }
        return false;
    }

    // ── TEST ──────────────────────────────────────────────────────────
    public static void main(String[] args) {
        P79WordSearch sol = new P79WordSearch();

        char[][] board1 = {
                {'A', 'B', 'C', 'E'},
                {'S', 'F', 'C', 'S'},
                {'A', 'D', 'E', 'E'}
        };
        System.out.println(sol.existBruteForce(clone(board1), "ABCCED")); // true
        System.out.println(sol.exist(clone(board1), "ABCCED"));           // true

        System.out.println(sol.exist(clone(board1), "SEE"));   // true
        System.out.println(sol.exist(clone(board1), "ABCB"));  // false (reuses a cell)

        char[][] board2 = {{'a', 'a'}};
        System.out.println(sol.exist(clone(board2), "aaa")); // false (not enough cells)
        System.out.println(sol.exist(clone(board2), "aa"));  // true

        char[][] board3 = {{'a'}};
        System.out.println(sol.exist(clone(board3), "a")); // true
        System.out.println(sol.exist(clone(board3), "b")); // false
    }

    private static char[][] clone(char[][] board) {
        char[][] copy = new char[board.length][];
        for (int i = 0; i < board.length; i++) copy[i] = board[i].clone();
        return copy;
    }
}
