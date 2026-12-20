package com.yandex.mobile.ads.impl;

import com.google.android.exoplayer2.C;
import java.io.IOException;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class ql implements ob {
    public static final of a = new of() { // from class: com.yandex.mobile.ads.impl.-$$Lambda$ql$6ZE31zC6doQmBOcyJQu8i4t4Wik
        @Override // com.yandex.mobile.ads.impl.of
        public final ob[] createExtractors() {
            return ql.a();
        }
    };
    private final qm b = new qm();
    private final yk c = new yk(16384);
    private boolean d;

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ob[] a() {
        return new ob[]{new ql()};
    }

    @Override // com.yandex.mobile.ads.impl.ob
    public final boolean a(oc ocVar) throws InterruptedException, IOException {
        yk ykVar = new yk(10);
        int i = 0;
        while (true) {
            ocVar.d(ykVar.a, 0, 10);
            ykVar.c(0);
            if (ykVar.k() != 4801587) {
                break;
            }
            ykVar.d(3);
            int iT = ykVar.t();
            i += iT + 10;
            ocVar.c(iT);
        }
        ocVar.a();
        ocVar.c(i);
        int i2 = i;
        while (true) {
            int i3 = 0;
            while (true) {
                ocVar.d(ykVar.a, 0, 7);
                ykVar.c(0);
                int iH = ykVar.h();
                if (iH == 44096 || iH == 44097) {
                    i3++;
                    if (i3 >= 4) {
                        return true;
                    }
                    int iA = mb.a(ykVar.a, iH);
                    if (iA == -1) {
                        return false;
                    }
                    ocVar.c(iA - 7);
                }
            }
            ocVar.a();
            i2++;
            if (i2 - i >= 8192) {
                return false;
            }
            ocVar.c(i2);
        }
    }

    @Override // com.yandex.mobile.ads.impl.ob
    public final void a(od odVar) {
        this.b.a(odVar, new rl.d(0, 1));
        odVar.a();
        odVar.a(new on.b(C.TIME_UNSET));
    }

    @Override // com.yandex.mobile.ads.impl.ob
    public final void a(long j, long j2) {
        this.d = false;
        this.b.a();
    }

    @Override // com.yandex.mobile.ads.impl.ob
    public final int a(oc ocVar, om omVar) throws InterruptedException, IOException {
        int iA = ocVar.a(this.c.a, 0, 16384);
        if (iA == -1) {
            return -1;
        }
        this.c.c(0);
        this.c.b(iA);
        if (!this.d) {
            this.b.a(0L, 4);
            this.d = true;
        }
        this.b.a(this.c);
        return 0;
    }
}
