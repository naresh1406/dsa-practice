package com.dsa.dp;

import com.dsa.problems.dp.*;
import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;
import java.util.Arrays;

class Blind75DPTest {

    // ── Unique Paths ──────────────────────────────────────────────────
    @Test void uniquePaths()  { assertThat(new UniquePaths().uniquePaths(3,7)).isEqualTo(28); }
    @Test void uniquePaths2() { assertThat(new UniquePaths().uniquePaths(3,2)).isEqualTo(3); }
    @Test void uniquePathsDP(){ assertThat(new UniquePaths().uniquePathsDP(3,7)).isEqualTo(28); }

    // ── House Robber ──────────────────────────────────────────────────
    @Test void houseRobber()  { assertThat(new HouseRobber().rob(new int[]{1,2,3,1})).isEqualTo(4); }
    @Test void houseRobber2() { assertThat(new HouseRobber().rob(new int[]{2,7,9,3,1})).isEqualTo(12); }
    @Test void houseRobberDP(){ assertThat(new HouseRobber().robDP(new int[]{1,2,3,1})).isEqualTo(4); }

    // ── House Robber II ───────────────────────────────────────────────
    @Test void houseRobberII()  { assertThat(new HouseRobberII().rob(new int[]{2,3,2})).isEqualTo(3); }
    @Test void houseRobberII2() { assertThat(new HouseRobberII().rob(new int[]{1,2,3,1})).isEqualTo(4); }

    // ── Decode Ways ───────────────────────────────────────────────────
    @Test void decodeWays()  { assertThat(new DecodeWays().numDecodings("12")).isEqualTo(2); }
    @Test void decodeWays2() { assertThat(new DecodeWays().numDecodings("226")).isEqualTo(3); }
    @Test void decodeWays3() { assertThat(new DecodeWays().numDecodings("06")).isEqualTo(0); }
    @Test void decodeWaysMemo(){ assertThat(new DecodeWays().numDecodingsMemo("12")).isEqualTo(2); }

    // ── Word Break ────────────────────────────────────────────────────
    @Test void wordBreak()  { assertThat(new WordBreak().wordBreak("leetcode",    Arrays.asList("leet","code"))).isTrue(); }
    @Test void wordBreak2() { assertThat(new WordBreak().wordBreak("catsandog",   Arrays.asList("cats","dog","sand","and","cat"))).isFalse(); }
    @Test void wordBreak3() { assertThat(new WordBreak().wordBreak("applepenapple",Arrays.asList("apple","pen"))).isTrue(); }

    // ── LIS ───────────────────────────────────────────────────────────
    @Test void lis()  { assertThat(new LongestIncreasingSubsequence().lengthOfLIS(new int[]{10,9,2,5,3,7,101,18})).isEqualTo(4); }
    @Test void lis2() { assertThat(new LongestIncreasingSubsequence().lengthOfLIS(new int[]{0,1,0,3,2,3})).isEqualTo(4); }
    @Test void lisDP(){ assertThat(new LongestIncreasingSubsequence().lisDP(new int[]{10,9,2,5,3,7,101,18})).isEqualTo(4); }
}
