package com.ironsource.mediationsdk.utils;

import java.util.Date;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class DurationMeasurement {
    private long mStartedTimestamp = new Date().getTime();

    public static long getMeasuredDuration(DurationMeasurement durationMeasurement) {
        if (durationMeasurement == null) {
            return 0L;
        }
        return new Date().getTime() - durationMeasurement.mStartedTimestamp;
    }
}
