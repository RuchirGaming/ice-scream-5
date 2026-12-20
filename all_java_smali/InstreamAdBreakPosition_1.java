package com.yandex.mobile.ads.instream;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class InstreamAdBreakPosition {
    private final Type a;
    private final long b;

    public enum Type {
        PERCENTS,
        MILLISECONDS,
        POSITION
    }

    public InstreamAdBreakPosition(Type type, long j) {
        this.b = j;
        this.a = type;
    }

    public long getValue() {
        return this.b;
    }

    public Type getPositionType() {
        return this.a;
    }
}
