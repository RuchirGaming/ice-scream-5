package com.yandex.metrica.impl.ob;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.text.TextUtils;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.is, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1569is extends C1435ds {
    private String u;
    private String v;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.is$a */
    protected static abstract class a<T extends C1569is, A extends C1435ds.a> extends C1435ds.b<T, A> {
        private final C1657lz c;

        protected a(Context context, String str) {
            this(context, str, new C1657lz());
        }

        private String b(ApplicationInfo applicationInfo) {
            return (applicationInfo.flags & 1) != 0 ? "1" : "0";
        }

        @Override // com.yandex.metrica.impl.ob.C1435ds.b
        public T a(C1435ds.c<A> cVar) {
            T t = (T) super.a((C1435ds.c) cVar);
            String packageName = this.a.getPackageName();
            ApplicationInfo applicationInfoA = this.c.a(this.a, this.b, 0);
            if (applicationInfoA != null) {
                t.k(a(applicationInfoA));
                t.l(b(applicationInfoA));
            } else if (TextUtils.equals(packageName, this.b)) {
                t.k(a(this.a.getApplicationInfo()));
                t.l(b(this.a.getApplicationInfo()));
            } else {
                t.k("0");
                t.l("0");
            }
            return t;
        }

        protected a(Context context, String str, C1657lz c1657lz) {
            super(context, str);
            this.c = c1657lz;
        }

        private String a(ApplicationInfo applicationInfo) {
            return (applicationInfo.flags & 2) != 0 ? "1" : "0";
        }
    }

    public String D() {
        return this.u;
    }

    public String E() {
        return this.v;
    }

    void k(String str) {
        this.u = str;
    }

    void l(String str) {
        this.v = str;
    }

    public String toString() {
        return "CoreRequestConfig{mAppDebuggable='" + this.u + "', mAppSystem='" + this.v + "'} " + super.toString();
    }
}
