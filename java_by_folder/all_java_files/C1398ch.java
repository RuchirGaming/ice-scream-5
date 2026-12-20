package com.yandex.metrica.impl.ob;

import java.util.HashSet;
import java.util.Set;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ch, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1398ch {
    private boolean a;
    private Set<Integer> b;
    private int c;
    private int d;

    public C1398ch() {
        this(false, 0, 0, (Set<Integer>) new HashSet());
    }

    public void a() {
        this.b = new HashSet();
        this.d = 0;
    }

    public Set<Integer> b() {
        return this.b;
    }

    public int c() {
        return this.d;
    }

    public int d() {
        return this.c;
    }

    public boolean e() {
        return this.a;
    }

    public C1398ch(boolean z, int i, int i2, int[] iArr) {
        this(z, i, i2, C1818sd.a(iArr));
    }

    public void b(int i) {
        this.c = i;
        this.d = 0;
    }

    public void a(boolean z) {
        this.a = z;
    }

    public C1398ch(boolean z, int i, int i2, Set<Integer> set) {
        this.a = z;
        this.b = set;
        this.c = i;
        this.d = i2;
    }

    public void a(int i) {
        this.b.add(Integer.valueOf(i));
        this.d++;
    }
}
