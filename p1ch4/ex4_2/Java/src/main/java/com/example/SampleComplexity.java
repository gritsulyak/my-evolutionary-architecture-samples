package com.example;

public class SampleComplexity {
    public int decision(int c1, int c2) {
        if (c1 < 100) {
            return 0;
        } else if (c1 + c2 > 500) {
            return 1;
        } else {
            return -1;
        }
    }
}
