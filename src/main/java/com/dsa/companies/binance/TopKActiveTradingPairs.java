package com.dsa.companies.binance;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Deque;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.stream.Collectors;

/**
 * ============================================================
 *  BINANCE VARIATION — Top-K Most Active Trading Pairs       [MEDIUM]
 * ============================================================
 * You receive a live stream of trade events `(pair, volume, timestampMs)`.
 * At any moment, report the top-K trading pairs by TOTAL volume traded
 * within the trailing 1-hour (rolling) window.
 *
 * Example:
 *  Events: (BTCUSDT, 100, t=0), (ETHUSDT, 50, t=10), (BTCUSDT, 30, t=4_000_000)
 *  Window: 3_600_000 ms (1 hour). At t=4_000_000 the first two events have
 *  expired (older than 1 hour), so only BTCUSDT's 30 counts.
 *
 * Constraints (typical of a live exchange):
 *  Millions of events/day, queried continuously — recomputation from
 *  scratch on every query is not acceptable.
 *
 * ============================================================
 *  SOLUTION TRICKS & INTUITION
 * ============================================================
 * KEY INSIGHT: this is "sliding window aggregation" + "top-K", combined.
 * Naively rescanning every event still inside the window on every query
 * is O(window size) per query — too slow at exchange scale.
 *
 * TRICK (two structures doing two different jobs):
 *  1. A `Deque<Event>` ordered by arrival time, used ONLY to know which
 *     events have expired so far — since events arrive in non-decreasing
 *     time order, the OLDEST event is always at the front, so expiring
 *     events is O(1) amortized per expiry (no need to scan or re-sort).
 *  2. A `HashMap<pair, runningVolume>` that is incrementally updated:
 *     `+volume` when an event arrives, `-volume` when it expires. This
 *     keeps the "current window volume per pair" always up to date in
 *     O(1) per event, instead of resumming.
 * Only at QUERY time do we pay for ranking: push all (pair, volume) into
 * a min-heap of size K, O(distinctPairs * log K) — far cheaper than
 * O(window size) because distinctPairs is small relative to raw events.
 * ============================================================
 */
public class TopKActiveTradingPairs {

    private static class Event {
        final String pair;
        final long volume;
        final long timestamp;

        Event(String pair, long volume, long timestamp) {
            this.pair = pair;
            this.volume = volume;
            this.timestamp = timestamp;
        }
    }

    // ── APPROACH 1: Brute Force — recompute on every query ─────────────
    // Time : O(n log n) per query (n = total events ever seen)  |  Space: O(n)
    public List<String> topKBruteForce(List<Event> events, long currentTime, long windowMillis, int k) {
        Map<String, Long> volumeByPair = new HashMap<>();
        for (Event e : events) {
            if (e.timestamp <= currentTime && currentTime - e.timestamp < windowMillis) {
                volumeByPair.merge(e.pair, e.volume, Long::sum);
            }
        }
        return volumeByPair.entrySet().stream()
                .sorted((a, b) -> Long.compare(b.getValue(), a.getValue()))
                .limit(k)
                .map(Map.Entry::getKey)
                .collect(Collectors.toList());
    }

    // ── APPROACH 2: Optimal — incremental sliding window + heap at query
    // time ──────────────────────────────────────────────────────────
    // record(): O(1) amortized  |  topK(): O(distinctPairs log k)
    static class TradingPairTracker {
        private final long windowMillis;
        private final Deque<Event> window = new ArrayDeque<>();
        private final Map<String, Long> volumeByPair = new HashMap<>();

        TradingPairTracker(long windowMillis) {
            this.windowMillis = windowMillis;
        }

        // Call as each new trade event arrives, in increasing timestamp order.
        void record(Event e) {
            window.offerLast(e);
            volumeByPair.merge(e.pair, e.volume, Long::sum);
            evictExpired(e.timestamp);
        }

        private void evictExpired(long now) {
            while (!window.isEmpty() && now - window.peekFirst().timestamp >= windowMillis) {
                Event expired = window.pollFirst();
                long remaining = volumeByPair.merge(expired.pair, -expired.volume, Long::sum);
                if (remaining <= 0) volumeByPair.remove(expired.pair);
            }
        }

        List<String> topK(int k) {
            PriorityQueue<Map.Entry<String, Long>> minHeap =
                    new PriorityQueue<>(Comparator.comparingLong(Map.Entry::getValue));
            for (Map.Entry<String, Long> entry : volumeByPair.entrySet()) {
                minHeap.offer(entry);
                if (minHeap.size() > k) minHeap.poll();
            }
            List<String> result = new ArrayList<>();
            while (!minHeap.isEmpty()) result.add(minHeap.poll().getKey());
            Collections.reverse(result); // heap pops smallest-first; reverse for largest-first
            return result;
        }
    }

    // ── TEST ──────────────────────────────────────────────────────────
    public static void main(String[] args) {
        TopKActiveTradingPairs solBrute = new TopKActiveTradingPairs();
        // Using a 1000ms window here (instead of a real 3_600_000ms hour) purely so the
        // numbers stay readable; the eviction/aggregation logic is identical at any scale.
        long windowMillis = 1000;

        List<Event> events = List.of(
                new Event("BTCUSDT", 100, 0),    // will fully expire by t=1100
                new Event("ETHUSDT", 50, 100),   // will fully expire by t=1100
                new Event("BNBUSDT", 200, 200),  // still active at t=1100 -> 200
                new Event("BTCUSDT", 30, 500),   // still active at t=1100 -> 30
                new Event("ETHUSDT", 80, 1100)   // current event -> 80
        );

        // At t=1100: BTC@0 and ETH@100 have aged out (>= 1000ms old); remaining
        // active volumes are BNB=200, BTC=30, ETH=80 -> top 2 = BNBUSDT, ETHUSDT.
        System.out.println(solBrute.topKBruteForce(events, 1100, windowMillis, 2)); // [BNBUSDT, ETHUSDT]

        TradingPairTracker tracker = new TradingPairTracker(windowMillis);
        for (Event e : events) tracker.record(e);
        System.out.println(tracker.topK(2)); // [BNBUSDT, ETHUSDT]
    }
}
