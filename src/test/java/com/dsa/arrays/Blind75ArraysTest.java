package com.dsa.arrays;

import com.dsa.problems.arrays.*;
import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;
import java.util.*;

class Blind75ArraysTest {

    // ── Contains Duplicate ───────────────────────────────────────────
    @Test void containsDuplicateTrue()  { assertThat(new ContainsDuplicate().containsDuplicate(new int[]{1,2,3,1})).isTrue(); }
    @Test void containsDuplicateFalse() { assertThat(new ContainsDuplicate().containsDuplicate(new int[]{1,2,3,4})).isFalse(); }

    // ── Longest Consecutive Sequence ─────────────────────────────────
    @Test void longestConsecutive()   { assertThat(new LongestConsecutiveSequence().longestConsecutive(new int[]{100,4,200,1,3,2})).isEqualTo(4); }
    @Test void longestConsecutive2()  { assertThat(new LongestConsecutiveSequence().longestConsecutive(new int[]{0,3,7,2,5,8,4,6,0,1})).isEqualTo(9); }
    @Test void longestConSort()       { assertThat(new LongestConsecutiveSequence().longestConsecutiveSort(new int[]{100,4,200,1,3,2})).isEqualTo(4); }

    // ── Group Anagrams ───────────────────────────────────────────────
    @Test void groupAnagrams() {
        List<List<String>> res = new GroupAnagrams().groupAnagrams(new String[]{"eat","tea","tan","ate","nat","bat"});
        assertThat(res).hasSize(3);
    }

    // ── Top K Frequent Elements ──────────────────────────────────────
    @Test void topKFrequent() { assertThat(new TopKFrequentElements().topKFrequent(new int[]{1,1,1,2,2,3}, 2)).containsExactlyInAnyOrder(1, 2); }

    // ── Maximum Product Subarray ─────────────────────────────────────
    @Test void maxProduct()  { assertThat(new MaximumProductSubarray().maxProduct(new int[]{2,3,-2,4})).isEqualTo(6); }
    @Test void maxProduct2() { assertThat(new MaximumProductSubarray().maxProduct(new int[]{-2,0,-1})).isEqualTo(0); }
    @Test void maxProduct3() { assertThat(new MaximumProductSubarray().maxProduct(new int[]{-2,3,-4})).isEqualTo(24); }

    // ── Find Min in Rotated Sorted Array ─────────────────────────────
    @Test void findMin()  { assertThat(new FindMinInRotatedSortedArray().findMin(new int[]{3,4,5,1,2})).isEqualTo(1); }
    @Test void findMin2() { assertThat(new FindMinInRotatedSortedArray().findMin(new int[]{4,5,6,7,0,1,2})).isEqualTo(0); }
    @Test void findMin3() { assertThat(new FindMinInRotatedSortedArray().findMin(new int[]{11,13,15,17})).isEqualTo(11); }

    // ── Search in Rotated Sorted Array ───────────────────────────────
    @Test void searchRotated()     { assertThat(new SearchInRotatedSortedArray().search(new int[]{4,5,6,7,0,1,2}, 0)).isEqualTo(4); }
    @Test void searchRotatedMiss() { assertThat(new SearchInRotatedSortedArray().search(new int[]{4,5,6,7,0,1,2}, 3)).isEqualTo(-1); }

    // ── Missing Number ───────────────────────────────────────────────
    @Test void missingNum()    { assertThat(new MissingNumber().missingNumber(new int[]{3,0,1})).isEqualTo(2); }
    @Test void missingNumXOR() { assertThat(new MissingNumber().missingNumber(new int[]{9,6,4,2,3,5,7,0,1})).isEqualTo(8); }

    // ── Rotate Image ─────────────────────────────────────────────────
    @Test void rotateImage() {
        int[][] m = {{1,2,3},{4,5,6},{7,8,9}};
        new RotateImage().rotate(m);
        assertThat(m[0]).containsExactly(7,4,1);
        assertThat(m[1]).containsExactly(8,5,2);
        assertThat(m[2]).containsExactly(9,6,3);
    }

    // ── Spiral Matrix ────────────────────────────────────────────────
    @Test void spiralMatrix() {
        int[][] m = {{1,2,3},{4,5,6},{7,8,9}};
        assertThat(new SpiralMatrix().spiralOrder(m)).containsExactly(1,2,3,6,9,8,7,4,5);
    }

    // ── Jump Game ────────────────────────────────────────────────────
    @Test void jumpGameTrue()  { assertThat(new JumpGame().canJump(new int[]{2,3,1,1,4})).isTrue(); }
    @Test void jumpGameFalse() { assertThat(new JumpGame().canJump(new int[]{3,2,1,0,4})).isFalse(); }

    // ── Merge Intervals ──────────────────────────────────────────────
    @Test void mergeIntervals() {
        int[][] res = new MergeIntervals().merge(new int[][]{{1,3},{2,6},{8,10},{15,18}});
        assertThat(res.length).isEqualTo(3);
        assertThat(res[0]).containsExactly(1,6);
        assertThat(res[1]).containsExactly(8,10);
        assertThat(res[2]).containsExactly(15,18);
    }

    // ── Insert Interval ──────────────────────────────────────────────
    @Test void insertInterval() {
        int[][] res = new InsertInterval().insert(new int[][]{{1,3},{6,9}}, new int[]{2,5});
        assertThat(res.length).isEqualTo(2);
        assertThat(res[0]).containsExactly(1,5);
        assertThat(res[1]).containsExactly(6,9);
    }

    // ── Meeting Rooms ─────────────────────────────────────────────────
    @Test void meetingRoomsFalse() { assertThat(new MeetingRooms().canAttendMeetings(new int[][]{{0,30},{5,10},{15,20}})).isFalse(); }
    @Test void meetingRoomsTrue()  { assertThat(new MeetingRooms().canAttendMeetings(new int[][]{{7,10},{2,4}})).isTrue(); }

    // ── Meeting Rooms II ──────────────────────────────────────────────
    @Test void meetingRoomsII()  { assertThat(new MeetingRoomsII().minMeetingRooms(new int[][]{{0,30},{5,10},{15,20}})).isEqualTo(2); }
    @Test void meetingRoomsII2() { assertThat(new MeetingRoomsII().minMeetingRooms(new int[][]{{7,10},{2,4}})).isEqualTo(1); }

    // ── Non-overlapping Intervals ─────────────────────────────────────
    @Test void nonOverlap()  { assertThat(new NonOverlappingIntervals().eraseOverlapIntervals(new int[][]{{1,2},{2,3},{3,4},{1,3}})).isEqualTo(1); }
    @Test void nonOverlap2() { assertThat(new NonOverlappingIntervals().eraseOverlapIntervals(new int[][]{{1,2},{1,2},{1,2}})).isEqualTo(2); }
}
