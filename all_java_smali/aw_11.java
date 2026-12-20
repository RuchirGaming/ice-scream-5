package com.inmobi.media;

import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: Click.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class aw {
    int a;
    public String b;
    public Map<String, String> c;
    long d;
    long e;
    int f;
    AtomicBoolean g;
    boolean h;
    boolean i;

    aw(String str, boolean z, boolean z2, int i) {
        this(new Random().nextInt() & Integer.MAX_VALUE, str, new HashMap(), z, z2, i, System.currentTimeMillis(), System.currentTimeMillis());
    }

    aw(String str, Map<String, String> map, boolean z, int i) {
        this(new Random().nextInt() & Integer.MAX_VALUE, str, map, z, false, i, System.currentTimeMillis(), System.currentTimeMillis());
    }

    aw(int i, String str, Map<String, String> map, boolean z, boolean z2, int i2, long j, long j2) {
        this.a = i;
        this.b = str;
        this.c = map;
        this.d = j;
        this.e = j2;
        this.f = i2;
        this.g = new AtomicBoolean(false);
        this.i = z;
        this.h = z2;
    }

    public final boolean a(long j) {
        return System.currentTimeMillis() - this.e > j * 1000;
    }
}
