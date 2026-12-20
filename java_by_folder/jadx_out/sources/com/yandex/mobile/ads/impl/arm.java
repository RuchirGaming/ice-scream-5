package com.yandex.mobile.ads.impl;

import android.net.Uri;
import android.text.TextUtils;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public abstract class arm<T> implements Comparable<arm<T>> {
    private final int b;
    private final String c;
    private final int d;
    private final aro.a e;
    private Integer f;
    private arn g;
    private Object n;
    private final kp.a a = null;
    private boolean h = true;
    private boolean i = false;
    private boolean j = false;
    private boolean k = false;
    private arf.a m = null;
    private arq l = new arh();

    public enum a {
        LOW,
        NORMAL,
        HIGH,
        IMMEDIATE
    }

    public static String k() {
        return "application/x-www-form-urlencoded; charset=UTF-8";
    }

    protected arz a(arz arzVar) {
        return arzVar;
    }

    protected abstract aro<T> a_(arl arlVar);

    protected abstract void b(T t);

    public byte[] c() throws ars {
        return null;
    }

    @Override // java.lang.Comparable
    public /* synthetic */ int compareTo(Object obj) {
        arm armVar = (arm) obj;
        a aVarO = o();
        a aVarO2 = armVar.o();
        if (aVarO == aVarO2) {
            return this.f.intValue() - armVar.f.intValue();
        }
        return aVarO2.ordinal() - aVarO.ordinal();
    }

    public arm(int i, String str, aro.a aVar) {
        Uri uri;
        String host;
        int iHashCode = 0;
        this.b = i;
        this.c = str;
        this.e = aVar;
        if (!TextUtils.isEmpty(str) && (uri = Uri.parse(str)) != null && (host = uri.getHost()) != null) {
            iHashCode = host.hashCode();
        }
        this.d = iHashCode;
    }

    public final int d() {
        return this.b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final arm<?> a(Object obj) {
        this.n = obj;
        return this;
    }

    public final Object e() {
        return this.n;
    }

    public final int f() {
        return this.d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final arm<?> a(arq arqVar) {
        this.l = arqVar;
        return this;
    }

    final void g() {
        arn arnVar = this.g;
        if (arnVar != null) {
            arnVar.b(this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final arm<?> a(arn arnVar) {
        this.g = arnVar;
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final arm<?> b(int i) {
        this.f = Integer.valueOf(i);
        return this;
    }

    public String b() {
        return this.c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final arm<?> a(arf.a aVar) {
        this.m = aVar;
        return this;
    }

    public final arf.a h() {
        return this.m;
    }

    public final void i() {
        this.i = true;
    }

    public final boolean j() {
        return this.i;
    }

    public Map<String, String> a() throws ars {
        return Collections.emptyMap();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final arm<?> l() {
        this.h = false;
        return this;
    }

    public final boolean m() {
        return this.h;
    }

    public final boolean n() {
        return this.k;
    }

    public a o() {
        return a.NORMAL;
    }

    public final int p() {
        return this.l.a();
    }

    public final arq q() {
        return this.l;
    }

    public final void r() {
        this.j = true;
    }

    public final boolean s() {
        return this.j;
    }

    public final void b(arz arzVar) {
        aro.a aVar = this.e;
        if (aVar != null) {
            aVar.a(arzVar);
        }
    }

    public String toString() {
        String str = "0x" + Integer.toHexString(this.d);
        StringBuilder sb = new StringBuilder();
        sb.append(this.i ? "[X] " : "[ ] ");
        sb.append(b());
        sb.append(" ");
        sb.append(str);
        sb.append(" ");
        sb.append(o());
        sb.append(" ");
        sb.append(this.f);
        return sb.toString();
    }
}
