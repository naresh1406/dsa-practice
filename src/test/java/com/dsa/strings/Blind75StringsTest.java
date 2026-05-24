package com.dsa.strings;

import com.dsa.problems.strings.*;
import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;
import java.util.*;

class Blind75StringsTest {

    // ── Longest Palindromic Substring ────────────────────────────────
    @Test void longestPalin()  {
        String r = new LongestPalindromicSubstring().longestPalindrome("babad");
        assertThat(r).isIn("bab","aba");
    }
    @Test void longestPalin2() { assertThat(new LongestPalindromicSubstring().longestPalindrome("cbbd")).isEqualTo("bb"); }
    @Test void longestPalinDP(){ assertThat(new LongestPalindromicSubstring().longestPalindromeDP("cbbd")).isEqualTo("bb"); }

    // ── Palindromic Substrings ───────────────────────────────────────
    @Test void palindromicCount()  { assertThat(new PalindromicSubstrings().countSubstrings("abc")).isEqualTo(3); }
    @Test void palindromicCount2() { assertThat(new PalindromicSubstrings().countSubstrings("aaa")).isEqualTo(6); }
    @Test void palindromicDP()     { assertThat(new PalindromicSubstrings().countSubstringsDP("aaa")).isEqualTo(6); }

    // ── Longest Repeating Character Replacement ──────────────────────
    @Test void charReplacement()  { assertThat(new LongestRepeatingCharacterReplacement().characterReplacement("AABABBA", 1)).isEqualTo(4); }
    @Test void charReplacement2() { assertThat(new LongestRepeatingCharacterReplacement().characterReplacement("ABAB", 2)).isEqualTo(4); }

    // ── Minimum Window Substring ─────────────────────────────────────
    @Test void minWindow()    { assertThat(new MinimumWindowSubstring().minWindow("ADOBECODEBANC", "ABC")).isEqualTo("BANC"); }
    @Test void minWindowNone(){ assertThat(new MinimumWindowSubstring().minWindow("a", "aa")).isEqualTo(""); }

    // ── Encode / Decode Strings ──────────────────────────────────────
    @Test void encodeDecodeStrings() {
        EncodeDecodeStrings ed = new EncodeDecodeStrings();
        List<String> input = Arrays.asList("lint","code","love","you");
        assertThat(ed.decode(ed.encode(input))).isEqualTo(input);
    }
    @Test void encodeDecodeEmpty() {
        EncodeDecodeStrings ed = new EncodeDecodeStrings();
        List<String> input = Arrays.asList("","");
        assertThat(ed.decode(ed.encode(input))).isEqualTo(input);
    }
}
