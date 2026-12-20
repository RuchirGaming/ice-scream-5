package com.yandex.mobile.ads.impl;

import android.os.Handler;

/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public interface mg {

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.mg$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static void $default$a(mg mgVar, int i, long j, long j2) {
        }

        public static void $default$b(mg mgVar, le leVar) {
        }

        public static void $default$b(mg mgVar, String str, long j, long j2) {
        }

        public static void $default$c(mg mgVar, int i) {
        }

        public static void $default$c(mg mgVar, nd ndVar) {
        }

        public static void $default$d(mg mgVar, nd ndVar) {
        }
    }

    void a(int i, long j, long j2);

    void b(le leVar);

    void b(String str, long j, long j2);

    void c(int i);

    void c(nd ndVar);

    void d(nd ndVar);

    /* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
    public static final class a {
        private final Handler a;
        private final mg b;

        public a(Handler handler, mg mgVar) {
            this.a = mgVar != null ? (Handler) xu.b(handler) : null;
            this.b = mgVar;
        }

        public final void a(final nd ndVar) {
            Handler handler = this.a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: com.yandex.mobile.ads.impl.-$$Lambda$mg$a$YxMmc_PvW3S1q0qwwpck3nYqCy8
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.d(ndVar);
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void d(nd ndVar) {
            ((mg) yw.a(this.b)).c(ndVar);
        }

        public final void a(final String str, final long j, final long j2) {
            Handler handler = this.a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: com.yandex.mobile.ads.impl.-$$Lambda$mg$a$klAT5Rdb9lFrpkJ3SAE-dGka1-8
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.b(str, j, j2);
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void b(String str, long j, long j2) {
            ((mg) yw.a(this.b)).b(str, j, j2);
        }

        public final void a(final le leVar) {
            Handler handler = this.a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: com.yandex.mobile.ads.impl.-$$Lambda$mg$a$z1_4SqiFaQ_cjupZACVvgVrriFk
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.b(leVar);
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void b(le leVar) {
            ((mg) yw.a(this.b)).b(leVar);
        }

        public final void a(final int i, final long j, final long j2) {
            Handler handler = this.a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: com.yandex.mobile.ads.impl.-$$Lambda$mg$a$g4oE2KKXKjN-XZXNT-569KTYLXQ
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.b(i, j, j2);
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void b(int i, long j, long j2) {
            ((mg) yw.a(this.b)).a(i, j, j2);
        }

        public final void b(final nd ndVar) {
            Handler handler = this.a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: com.yandex.mobile.ads.impl.-$$Lambda$mg$a$bSf3TdD2KSlmGCFpr08U0F9bivs
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.c(ndVar);
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void c(nd ndVar) {
            ((mg) yw.a(this.b)).d(ndVar);
        }

        public final void a(final int i) {
            Handler handler = this.a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: com.yandex.mobile.ads.impl.-$$Lambda$mg$a$IaoR9-JVyanEzYXsabdpGg6hoE8
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.b(i);
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void b(int i) {
            ((mg) yw.a(this.b)).c(i);
        }
    }
}
