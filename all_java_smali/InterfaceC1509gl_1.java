package com.yandex.metrica.impl.ob;

import android.content.Context;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.gl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public interface InterfaceC1509gl<T> {

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.gl$a */
    public static class a {
        private final HashMap<Class<?>, InterfaceC1509gl<?>> a;
        private final InterfaceC1509gl<C1411cu> b;
        private final InterfaceC1509gl<C1831sq.a> c;
        private final InterfaceC1509gl<List<C1803ro>> d;
        private final InterfaceC1509gl<C1619ko> e;
        private final InterfaceC1509gl<Cs> f;

        @Deprecated
        private final InterfaceC1509gl<To> g;
        private final InterfaceC1509gl<Xc> h;
        private final InterfaceC1509gl<Mo> i;

        /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.gl$a$a, reason: collision with other inner class name */
        private static final class C0189a {
            static final a a = new a();
        }

        public static <T> InterfaceC1509gl<T> a(Class<T> cls) {
            return C0189a.a.c(cls);
        }

        public static <T> InterfaceC1509gl<Collection<T>> b(Class<T> cls) {
            return C0189a.a.d(cls);
        }

        <T> InterfaceC1509gl<T> c(Class<T> cls) {
            return (InterfaceC1509gl) this.a.get(cls);
        }

        <T> InterfaceC1509gl<Collection<T>> d(Class<T> cls) {
            return (InterfaceC1509gl) this.a.get(cls);
        }

        private a() {
            this.a = new HashMap<>();
            this.b = new Zk(this);
            this.c = new _k(this);
            this.d = new C1348al(this);
            this.e = new C1375bl(this);
            this.f = new C1402cl(this);
            this.g = new C1429dl(this);
            this.h = new C1455el(this);
            this.i = new C1482fl(this);
            this.a.put(C1411cu.class, this.b);
            this.a.put(C1831sq.a.class, this.c);
            this.a.put(C1803ro.class, this.d);
            this.a.put(C1619ko.class, this.e);
            this.a.put(Cs.class, this.f);
            this.a.put(To.class, this.g);
            this.a.put(Xc.class, this.h);
            this.a.put(Mo.class, this.i);
        }
    }

    Tj<T> a(Context context);

    Tj<T> b(Context context);
}
