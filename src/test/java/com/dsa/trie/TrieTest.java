package com.dsa.trie;

import com.dsa.problems.trie.*;
import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;
import java.util.*;

class TrieTest {

    // ── Implement Trie ────────────────────────────────────────────────
    @Test void trieSearch() {
        ImplementTrie.Trie trie = new ImplementTrie.Trie();
        trie.insert("apple");
        assertThat(trie.search("apple")).isTrue();
        assertThat(trie.search("app")).isFalse();
        assertThat(trie.startsWith("app")).isTrue();
        trie.insert("app");
        assertThat(trie.search("app")).isTrue();
    }

    // ── Add and Search Words ──────────────────────────────────────────
    @Test void addSearchWords() {
        AddAndSearchWords ws = new AddAndSearchWords();
        ws.addWord("bad"); ws.addWord("dad"); ws.addWord("mad");
        assertThat(ws.search("pad")).isFalse();
        assertThat(ws.search("bad")).isTrue();
        assertThat(ws.search(".ad")).isTrue();
        assertThat(ws.search("b..")).isTrue();
    }

    // ── Word Search II ─────────────────────────────────────────────────
    @Test void wordSearchII() {
        char[][] board = {{'o','a','a','n'},{'e','t','a','e'},{'i','h','k','r'},{'i','f','l','v'}};
        List<String> result = new WordSearchII().findWords(board, new String[]{"oath","pea","eat","rain"});
        assertThat(result).containsExactlyInAnyOrder("oath","eat");
    }
}
