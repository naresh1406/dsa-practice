package com.dsa.heap;

import com.dsa.problems.heap.FindMedianFromDataStream;
import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;

class MedianFinderTest {

    @Test void medianOdd() {
        FindMedianFromDataStream.MedianFinder mf = new FindMedianFromDataStream.MedianFinder();
        mf.addNum(1); mf.addNum(2);
        assertThat(mf.findMedian()).isEqualTo(1.5);
        mf.addNum(3);
        assertThat(mf.findMedian()).isEqualTo(2.0);
    }

    @Test void medianSingle() {
        FindMedianFromDataStream.MedianFinder mf = new FindMedianFromDataStream.MedianFinder();
        mf.addNum(5);
        assertThat(mf.findMedian()).isEqualTo(5.0);
    }

    @Test void medianNegatives() {
        FindMedianFromDataStream.MedianFinder mf = new FindMedianFromDataStream.MedianFinder();
        mf.addNum(-1); mf.addNum(-2); mf.addNum(-3);
        assertThat(mf.findMedian()).isEqualTo(-2.0);
    }

    @Test void medianBrute() {
        FindMedianFromDataStream.MedianFinderBrute mf = new FindMedianFromDataStream.MedianFinderBrute();
        mf.addNum(1); mf.addNum(2);
        assertThat(mf.findMedian()).isEqualTo(1.5);
        mf.addNum(3);
        assertThat(mf.findMedian()).isEqualTo(2.0);
    }
}
