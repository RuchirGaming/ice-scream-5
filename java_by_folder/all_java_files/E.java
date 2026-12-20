package com.yandex.metrica.impl.ob;

import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class E extends W {
    private HashMap<a, Integer> n;
    private InterfaceC1416cz<String> o;
    private InterfaceC1416cz<String> p;
    private InterfaceC1416cz<String> q;
    private InterfaceC1416cz<byte[]> r;
    private InterfaceC1416cz<String> s;
    private InterfaceC1416cz<String> t;

    public enum a {
        NAME,
        VALUE,
        USER_INFO
    }

    public E(Wx wx) {
        this.n = new HashMap<>();
        c(wx);
    }

    private byte[] b(byte[] bArr) {
        byte[] bArrA = this.r.a(bArr);
        a(bArr, bArrA, a.VALUE);
        return bArrA;
    }

    private void c(Wx wx) {
        this.o = new C1362az(1000, "event name", wx);
        this.p = new _y(245760, "event value", wx);
        this.q = new _y(1024000, "event extended value", wx);
        this.r = new Qy(245760, "event value bytes", wx);
        this.s = new C1362az(200, "user profile id", wx);
        this.t = new C1362az(10000, "UserInfo", wx);
    }

    private String g(String str) {
        String strA = this.o.a(str);
        a(str, strA, a.NAME);
        return strA;
    }

    private String h(String str) {
        String strA = this.q.a(str);
        a(str, strA, a.VALUE);
        return strA;
    }

    private String i(String str) {
        String strA = this.p.a(str);
        a(str, strA, a.VALUE);
        return strA;
    }

    public static W r() {
        return new W().c(C1789ra.a.EVENT_TYPE_APP_ENVIRONMENT_CLEARED.b());
    }

    public static W s() {
        return new W().c(C1789ra.a.EVENT_TYPE_SEND_USER_PROFILE.b());
    }

    private void u() {
        this.h = 0;
        Iterator<Integer> it = this.n.values().iterator();
        while (it.hasNext()) {
            this.h += it.next().intValue();
        }
    }

    public E a(HashMap<a, Integer> map) {
        this.n = map;
        return this;
    }

    @Override // com.yandex.metrica.impl.ob.W
    public W d(String str) {
        String strA = this.t.a(str);
        a(str, strA, a.USER_INFO);
        return super.d(strA);
    }

    @Override // com.yandex.metrica.impl.ob.W
    public W e(String str) {
        return super.e(i(str));
    }

    public E f(String str) {
        this.b = h(str);
        return this;
    }

    public HashMap<a, Integer> t() {
        return this.n;
    }

    private void a(String str, String str2, a aVar) {
        if (Wy.a(str, str2)) {
            this.n.put(aVar, Integer.valueOf(C1662md.c(str).length - C1662md.c(str2).length));
        } else {
            this.n.remove(aVar);
        }
        u();
    }

    public static W b(String str, String str2) {
        return new W().c(C1789ra.a.EVENT_TYPE_APP_ENVIRONMENT_UPDATED.b()).a(str, str2);
    }

    public E(String str, int i, Wx wx) {
        this("", str, i, wx);
    }

    public E(String str, String str2, int i, Wx wx) {
        this(str, str2, i, 0, wx);
    }

    public E(String str, String str2, int i, int i2, Wx wx) {
        this.n = new HashMap<>();
        c(wx);
        this.b = i(str);
        this.a = g(str2);
        this.e = i;
        this.f = i2;
    }

    static W b(Wx wx) {
        return new E(wx).c(C1789ra.a.EVENT_TYPE_SEND_REVENUE_EVENT.b());
    }

    @Override // com.yandex.metrica.impl.ob.W
    public W c(String str) {
        return super.c(this.s.a(str));
    }

    private void a(byte[] bArr, byte[] bArr2, a aVar) {
        if (bArr.length != bArr2.length) {
            this.n.put(aVar, Integer.valueOf(bArr.length - bArr2.length));
        } else {
            this.n.remove(aVar);
        }
        u();
    }

    @Override // com.yandex.metrica.impl.ob.W
    public W a(String str) {
        return super.a(g(str));
    }

    public E(byte[] bArr, String str, int i, Wx wx) {
        this.n = new HashMap<>();
        c(wx);
        a(bArr);
        this.a = g(str);
        this.e = i;
    }

    @Override // com.yandex.metrica.impl.ob.W
    public final W a(byte[] bArr) {
        return super.a(b(bArr));
    }

    static W a(String str, Wx wx) {
        return new E(wx).c(C1789ra.a.EVENT_TYPE_SET_USER_PROFILE_ID.b()).c(str);
    }

    static W a(Wx wx) {
        return new E(wx).c(C1789ra.a.EVENT_TYPE_SEND_ECOMMERCE_EVENT.b());
    }
}
