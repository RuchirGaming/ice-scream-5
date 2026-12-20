package com.yandex.metrica.impl.ob;

import android.text.TextUtils;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.zo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C2011zo {
    public static final Map<String, String> a = Collections.unmodifiableMap(new C1985yo());
    private Ao b;

    public C2011zo(Ao ao) {
        this.b = ao;
    }

    private boolean c(String str) {
        return !TextUtils.isEmpty(str) && "DONE".equals(this.b.e().get(Ao.b(str)));
    }

    void a(String str) {
        if (str != null) {
            b(str);
            h();
        }
    }

    String b() {
        return a.get(this.b.b());
    }

    public void d() {
        if (c()) {
            h();
            g();
        }
    }

    public void e() {
        a(a());
    }

    public void f() {
        String strB = b();
        if (c(strB)) {
            a(strB);
        }
    }

    void g() {
        this.b.f();
    }

    void h() {
        this.b.j();
    }

    void b(String str) {
        this.b.g(str);
    }

    String a() {
        Map<String, ?> mapE = this.b.e();
        Iterator<String> it = a.values().iterator();
        while (it.hasNext()) {
            mapE.remove(Ao.b(it.next()));
        }
        LinkedList linkedList = new LinkedList();
        Iterator<String> it2 = mapE.keySet().iterator();
        while (it2.hasNext()) {
            try {
                linkedList.add(Integer.valueOf(Integer.parseInt(Ao.h(it2.next()))));
            } catch (Throwable unused) {
            }
        }
        if (linkedList.size() == 1) {
            return ((Integer) linkedList.getFirst()).toString();
        }
        return null;
    }

    boolean c() {
        return this.b.c(null) != null;
    }
}
