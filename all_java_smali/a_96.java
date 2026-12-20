package com.bytedance.sdk.openadsdk.core.h;

import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;

/* JADX INFO: compiled from: AdSlotSetter.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public class a {
    public String a;
    public List<String> z;
    public int b = 1;
    public int c = 1;
    public int d = 2;
    public int e = 1;
    public int f = 100;
    public int g = 0;
    public int h = 2;
    public int i = 1;
    public int j = 3;
    public int k = -1;
    public int l = -1;
    public int m = -1;
    public int n = 2;
    public int o = 1;
    public int p = 0;
    public int q = 1500;
    public int r = 2;
    public int s = -1;
    public int t = 20;
    public int u = -1;
    public int v = 0;
    public int w = 5;
    public boolean x = false;
    public int y = 0;
    public int A = 2;

    public static a a() {
        return new a();
    }

    private a() {
    }

    public a a(int i) {
        this.u = i;
        return this;
    }

    public a b(int i) {
        this.v = i;
        return this;
    }

    public a c(int i) {
        this.y = i;
        return this;
    }

    public a d(int i) {
        this.t = i;
        return this;
    }

    public a e(int i) {
        this.s = i;
        return this;
    }

    public a f(int i) {
        this.p = i;
        return this;
    }

    public a g(int i) {
        this.q = i;
        return this;
    }

    public a h(int i) {
        this.r = i;
        return this;
    }

    public a i(int i) {
        this.n = i;
        return this;
    }

    public a j(int i) {
        this.l = i;
        return this;
    }

    public a k(int i) {
        this.m = i;
        return this;
    }

    public a l(int i) {
        this.k = i;
        return this;
    }

    public a m(int i) {
        this.j = i;
        return this;
    }

    public a a(String str) {
        this.a = str;
        return this;
    }

    public a n(int i) {
        this.b = i;
        return this;
    }

    public a o(int i) {
        this.c = i;
        return this;
    }

    public a p(int i) {
        this.d = i;
        return this;
    }

    public a q(int i) {
        this.e = i;
        return this;
    }

    public a r(int i) {
        this.f = i;
        return this;
    }

    public a s(int i) {
        this.g = i;
        return this;
    }

    public a t(int i) {
        this.h = i;
        return this;
    }

    public a u(int i) {
        this.i = i;
        return this;
    }

    public a v(int i) {
        this.o = i;
        return this;
    }

    public a w(int i) {
        this.A = i;
        return this;
    }

    public a a(JSONArray jSONArray) {
        if (jSONArray != null && jSONArray.length() != 0) {
            this.z = new ArrayList();
            for (int i = 0; i < jSONArray.length(); i++) {
                try {
                    this.z.add(jSONArray.get(i).toString());
                } catch (Exception unused) {
                }
            }
        }
        return this;
    }

    public a x(int i) {
        this.w = i;
        return this;
    }

    public a a(boolean z) {
        this.x = z;
        return this;
    }
}
