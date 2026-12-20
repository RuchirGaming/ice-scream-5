package com.sensorsdata.analytics.android.minisdk;

import android.os.SystemClock;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class EventTimer {
    private final TimeUnit timeUnit;
    private long startTime = SystemClock.elapsedRealtime();
    private long eventAccumulatedDuration = 0;

    EventTimer(TimeUnit timeUnit) {
        this.timeUnit = timeUnit;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0047 A[Catch: Exception -> 0x0063, TryCatch #0 {Exception -> 0x0063, blocks: (B:7:0x0019, B:20:0x0041, B:23:0x0047, B:24:0x004c, B:26:0x0051, B:10:0x0020, B:12:0x0028, B:13:0x002b, B:15:0x0033, B:16:0x0035, B:17:0x0037, B:19:0x003d, B:28:0x005e), top: B:33:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:24:0x004c A[Catch: Exception -> 0x0063, TRY_LEAVE, TryCatch #0 {Exception -> 0x0063, blocks: (B:7:0x0019, B:20:0x0041, B:23:0x0047, B:24:0x004c, B:26:0x0051, B:10:0x0020, B:12:0x0028, B:13:0x002b, B:15:0x0033, B:16:0x0035, B:17:0x0037, B:19:0x003d, B:28:0x005e), top: B:33:0x000f }] */
    String duration() {
        float f;
        float f2;
        long jElapsedRealtime = (SystemClock.elapsedRealtime() - this.startTime) + this.eventAccumulatedDuration;
        try {
            if (jElapsedRealtime < 0 || jElapsedRealtime > 86400000) {
                return String.valueOf(0);
            }
            if (this.timeUnit != TimeUnit.MILLISECONDS) {
                if (this.timeUnit == TimeUnit.SECONDS) {
                    f2 = jElapsedRealtime / 1000.0f;
                } else {
                    if (this.timeUnit == TimeUnit.MINUTES) {
                        f = jElapsedRealtime / 1000.0f;
                    } else if (this.timeUnit == TimeUnit.HOURS) {
                        f = (jElapsedRealtime / 1000.0f) / 60.0f;
                    }
                    f2 = f / 60.0f;
                }
                return f2 < 0.0f ? String.valueOf(0) : String.format(Locale.CHINA, "%.3f", Float.valueOf(f2));
            }
            f2 = jElapsedRealtime;
            if (f2 < 0.0f) {
            }
        } catch (Exception e) {
            e.printStackTrace();
            return String.valueOf(0);
        }
    }

    public long getEventAccumulatedDuration() {
        return this.eventAccumulatedDuration;
    }

    public long getStartTime() {
        return this.startTime;
    }

    public void setEventAccumulatedDuration(long j) {
        this.eventAccumulatedDuration = j;
    }

    public void setStartTime(long j) {
        this.startTime = j;
    }
}
