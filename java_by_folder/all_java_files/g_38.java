package com.bytedance.sdk.openadsdk.l;

import java.util.UUID;

/* JADX INFO: compiled from: TTRunnable.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public abstract class g implements Comparable<g>, Runnable {
    private int a;
    private String b;
    private String c;

    public g(String str, int i) {
        this.a = 0;
        this.a = i == 0 ? 5 : i;
        this.b = UUID.randomUUID().toString() + "-" + String.valueOf(System.nanoTime());
        this.c = str;
    }

    public g(String str) {
        this.a = 0;
        this.a = 5;
        this.b = UUID.randomUUID().toString() + "-" + String.valueOf(System.nanoTime());
        this.c = str;
    }

    public int a() {
        return this.a;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(g gVar) {
        if (a() < gVar.a()) {
            return 1;
        }
        return a() > gVar.a() ? -1 : 0;
    }

    public String b() {
        return this.c;
    }
}
