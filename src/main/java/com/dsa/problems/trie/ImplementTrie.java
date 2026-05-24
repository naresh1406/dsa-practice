package com.dsa.problems.trie;

/**
 * ============================================================
 *  LC #208 — Implement Trie (Prefix Tree)           [MEDIUM]
 * ============================================================
 * Implement a Trie with insert, search, and startsWith operations.
 *
 * Example:
 *  insert("apple"), search("apple")→true, search("app")→false,
 *  startsWith("app")→true, insert("app"), search("app")→true
 * ============================================================
 */
public class ImplementTrie {

    // ── Approach 1: HashMap-based Trie ────────────────────────────────
    // Each node holds a HashMap<Character, TrieNode>.
    // Space overhead per node is higher, but more flexible (unicode).
    public static class TrieWithMap {
        private static class Node {
            java.util.HashMap<Character, Node> children = new java.util.HashMap<>();
            boolean isEnd;
        }
        private Node root = new Node();

        public void insert(String word) {
            Node curr = root;
            for (char c : word.toCharArray()) curr = curr.children.computeIfAbsent(c, k -> new Node());
            curr.isEnd = true;
        }
        public boolean search(String word) {
            Node curr = root;
            for (char c : word.toCharArray()) {
                if (!curr.children.containsKey(c)) return false;
                curr = curr.children.get(c);
            }
            return curr.isEnd;
        }
        public boolean startsWith(String prefix) {
            Node curr = root;
            for (char c : prefix.toCharArray()) {
                if (!curr.children.containsKey(c)) return false;
                curr = curr.children.get(c);
            }
            return true;
        }
    }

    // ── Approach 2: Optimal — Array-based Trie ────────────────────────
    // Each node holds a TrieNode[26] for 'a'-'z'. Faster, fixed alphabet.
    // Time: O(L) per operation  |  Space: O(26 * L * N) where N=total words
    public static class Trie {
        private TrieNode root = new TrieNode();

        private static class TrieNode {
            TrieNode[] children = new TrieNode[26];
            boolean isEnd;
        }

        public void insert(String word) {
            TrieNode curr = root;
            for (char c : word.toCharArray()) {
                int idx = c - 'a';
                if (curr.children[idx] == null) curr.children[idx] = new TrieNode();
                curr = curr.children[idx];
            }
            curr.isEnd = true;
        }

        public boolean search(String word) {
            TrieNode curr = root;
            for (char c : word.toCharArray()) {
                int idx = c - 'a';
                if (curr.children[idx] == null) return false;
                curr = curr.children[idx];
            }
            return curr.isEnd;
        }

        public boolean startsWith(String prefix) {
            TrieNode curr = root;
            for (char c : prefix.toCharArray()) {
                int idx = c - 'a';
                if (curr.children[idx] == null) return false;
                curr = curr.children[idx];
            }
            return true;
        }
    }
}
