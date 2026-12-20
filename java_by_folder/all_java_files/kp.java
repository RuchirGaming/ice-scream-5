package com.yandex.mobile.ads.impl;

import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class kp {

    public static class a {
        private final List<C0202a> a;
        private boolean b;

        /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.kp$a$a, reason: collision with other inner class name */
        private static class C0202a {
            public final String a;
            public final long b;
            public final long c;
        }

        protected final void finalize() throws Throwable {
            long j;
            if (!this.b) {
                this.b = true;
                if (this.a.size() == 0) {
                    j = 0;
                } else {
                    long j2 = this.a.get(0).c;
                    List<C0202a> list = this.a;
                    j = list.get(list.size() - 1).c - j2;
                }
                if (j > 0) {
                    long j3 = this.a.get(0).c;
                    Long.valueOf(j);
                    for (C0202a c0202a : this.a) {
                        long j4 = c0202a.c;
                        Long.valueOf(j4 - j3);
                        Long.valueOf(c0202a.b);
                        String str = c0202a.a;
                        j3 = j4;
                    }
                }
            }
            super.finalize();
        }
    }
}
