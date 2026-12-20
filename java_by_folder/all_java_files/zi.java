package com.yandex.mobile.ads.impl;

import android.os.Handler;
import android.view.Surface;

/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public interface zi {

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.zi$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static void $default$a(zi ziVar, int i, int i2, int i3, float f) {
        }

        public static void $default$a(zi ziVar, int i, long j) {
        }

        public static void $default$a(zi ziVar, Surface surface) {
        }

        public static void $default$a(zi ziVar, le leVar) {
        }

        public static void $default$a(zi ziVar, nd ndVar) {
        }

        public static void $default$a(zi ziVar, String str, long j, long j2) {
        }

        public static void $default$b(zi ziVar, nd ndVar) {
        }
    }

    void a(int i, int i2, int i3, float f);

    void a(int i, long j);

    void a(Surface surface);

    void a(le leVar);

    void a(nd ndVar);

    void a(String str, long j, long j2);

    void b(nd ndVar);

    /* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
    public static final class a {
        private final Handler a;
        private final zi b;

        public a(Handler handler, zi ziVar) {
            this.a = ziVar != null ? (Handler) xu.b(handler) : null;
            this.b = ziVar;
        }

        public final void a(final nd ndVar) {
            Handler handler = this.a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: com.yandex.mobile.ads.impl.-$$Lambda$zi$a$5_Cttw99-UaJ7JIpSfxy3_IEahA
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.d(ndVar);
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void d(nd ndVar) {
            ((zi) yw.a(this.b)).a(ndVar);
        }

        public final void a(final String str, final long j, final long j2) {
            Handler handler = this.a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: com.yandex.mobile.ads.impl.-$$Lambda$zi$a$Xt0Vr5L5EK48RcevifylUdfpa4k
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.b(str, j, j2);
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void b(String str, long j, long j2) {
            ((zi) yw.a(this.b)).a(str, j, j2);
        }

        public final void a(final le leVar) {
            Handler handler = this.a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: com.yandex.mobile.ads.impl.-$$Lambda$zi$a$h5ocnPBQFQw6iK5MDWevRYS4iW4
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.b(leVar);
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void b(le leVar) {
            ((zi) yw.a(this.b)).a(leVar);
        }

        public final void a(final int i, final long j) {
            Handler handler = this.a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: com.yandex.mobile.ads.impl.-$$Lambda$zi$a$M-RSaiDl30aR9RWsBU9LQttaBfU
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.b(i, j);
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void b(int i, long j) {
            ((zi) yw.a(this.b)).a(i, j);
        }

        public final void a(final int i, final int i2, final int i3, final float f) {
            Handler handler = this.a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: com.yandex.mobile.ads.impl.-$$Lambda$zi$a$6SQ9P0sc1KsMiSEpmCFfHONP26U
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.b(i, i2, i3, f);
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void b(int i, int i2, int i3, float f) {
            ((zi) yw.a(this.b)).a(i, i2, i3, f);
        }

        public final void a(final Surface surface) {
            Handler handler = this.a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: com.yandex.mobile.ads.impl.-$$Lambda$zi$a$bggj47dHlYW1axwDXkZVDQ-KZQU
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.b(surface);
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void b(Surface surface) {
            ((zi) yw.a(this.b)).a(surface);
        }

        public final void b(final nd ndVar) {
            Handler handler = this.a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: com.yandex.mobile.ads.impl.-$$Lambda$zi$a$dqY973dEwxfGg7Bt-0Jz9h5vSTY
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.c(ndVar);
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void c(nd ndVar) {
            ((zi) yw.a(this.b)).b(ndVar);
        }
    }
}
