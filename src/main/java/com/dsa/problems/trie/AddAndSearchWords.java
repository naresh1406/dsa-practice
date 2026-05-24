package com.dsa.problems.trie;

/**
 * ============================================================
 *  LC #211 — Design Add and Search Words Data Structure [MEDIUM]
 * ============================================================
 * addWord(word): Add a word.
 * search(word):  Return true if any string in the data structure
 *                matches word. '.' can match any letter.
 *
 * Example: addWord("bad"), addWord("dad"), addWord("mad"),
 *          search("pad")→false, search("bad")→true, search(".ad")→true, search("b..")→true
 * ============================================================
 */
public class AddAndSearchWords {

    private static class TrieNode {
        TrieNode[] children = new TrieNode[26];
        boolean isEnd;
    }

    private TrieNode root = new TrieNode();

    // ── addWord: O(L)  |  Space: O(L) ───────────────────────────────
    public void addWord(String word) {
        TrieNode curr = root;
        for (char c : word.toCharArray()) {
            int idx = c - 'a';
            if (curr.children[idx] == null) curr.children[idx] = new TrieNode();
            curr = curr.children[idx];
        }
        curr.isEnd = true;
    }

    // ── search: O(L) typical, O(26^L) worst (all '.')  ───────────────
    public boolean search(String word) {
        return searchFrom(root, word, 0);
    }

    private boolean searchFrom(TrieNode node, String word, int idx) {
        if (idx == word.length()) return node.isEnd;
        char c = word.charAt(idx);
        if (c == '.') {
            // Try all possible children
            for (TrieNode child : node.children)
                if (child != null && searchFrom(child, word, idx + 1)) return true;
            return false;
        } else {
            TrieNode next = node.children[c - 'a'];
            return next != null && searchFrom(next, word, idx + 1);
        }
    }
}
