package com.bytedance.sdk.openadsdk.l.a;

/* JADX INFO: compiled from: ThreadPoolLogModel.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public class c {
    private final String a;
    private int b;
    private int c;
    private int d;
    private long e;
    private long f;
    private long g;
    private long h;
    private int i;

    public c(String str, int i, int i2, long j, long j2, long j3, long j4, int i3) {
        this.b = 0;
        this.c = 0;
        this.e = 0L;
        this.f = 0L;
        this.g = 0L;
        this.h = 0L;
        this.i = 0;
        this.a = str;
        this.b = i;
        this.c = i2;
        this.e = j;
        this.f = j2;
        this.g = j3;
        this.h = j4;
        this.i = i3;
    }

    public String a() {
        return this.a;
    }

    public long b() {
        return this.e;
    }

    public void a(long j) {
        this.e = j;
    }

    public void b(long j) {
        this.f += j;
    }

    public long c() {
        return this.g;
    }

    public void c(long j) {
        this.g = j;
    }

    public void d(long j) {
        this.h += j;
    }

    public int d() {
        return this.i;
    }

    public void a(int i) {
        this.i += i;
    }

    public void b(int i) {
        this.d = i;
    }
}
