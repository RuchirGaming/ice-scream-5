package com.yandex.mobile.ads.impl;

import android.os.Looper;
import com.yandex.mobile.ads.impl.no;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public interface nm<T extends no> {
    public static final nm<no> b = new nm<no>() { // from class: com.yandex.mobile.ads.impl.nm.1
        @Override // com.yandex.mobile.ads.impl.nm
        public /* synthetic */ nl<T> a(Looper looper, int i) {
            return CC.$default$a(this, looper, i);
        }

        @Override // com.yandex.mobile.ads.impl.nm
        public /* synthetic */ void a() {
            CC.$default$a(this);
        }

        @Override // com.yandex.mobile.ads.impl.nm
        public final boolean a(nk nkVar) {
            return false;
        }

        @Override // com.yandex.mobile.ads.impl.nm
        public final Class<no> b(nk nkVar) {
            return null;
        }

        @Override // com.yandex.mobile.ads.impl.nm
        public /* synthetic */ void b() {
            CC.$default$b(this);
        }

        @Override // com.yandex.mobile.ads.impl.nm
        public final nl<no> a(Looper looper, nk nkVar) {
            return new nn(new nl.a(new nt()));
        }
    };

    nl<T> a(Looper looper, int i);

    nl<T> a(Looper looper, nk nkVar);

    void a();

    boolean a(nk nkVar);

    Class<? extends no> b(nk nkVar);

    void b();

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.nm$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static nl $default$a(nm nmVar, Looper looper, int i) {
            return null;
        }

        public static void $default$a(nm nmVar) {
        }

        public static void $default$b(nm nmVar) {
        }

        public static <T extends no> nm<T> c() {
            return (nm<T>) nm.b;
        }
    }
}
