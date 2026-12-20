package com.yandex.mobile.ads.mediation.interstitial;

import android.content.Context;
import com.yandex.mobile.ads.impl.aa;
import com.yandex.mobile.ads.impl.agh;
import com.yandex.mobile.ads.impl.bs;
import com.yandex.mobile.ads.impl.zu;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class e implements agh {
    private final WeakReference<zu> a;
    private final bs b;

    @Override // com.yandex.mobile.ads.impl.agh
    public final void a(Context context) {
    }

    public e(zu zuVar) {
        this.a = new WeakReference<>(zuVar);
        this.b = new bs(zuVar.s());
    }

    @Override // com.yandex.mobile.ads.impl.agh
    public final boolean a() {
        zu zuVar = this.a.get();
        return zuVar != null && zuVar.n();
    }

    @Override // com.yandex.mobile.ads.impl.agh
    public final void a(Context context, aa<String> aaVar) {
        zu zuVar = this.a.get();
        if (zuVar != null) {
            this.b.a(context, aaVar);
            this.b.b(context, aaVar);
            zuVar.b(aaVar);
        }
    }

    @Override // com.yandex.mobile.ads.impl.agh
    public final void b() {
        zu zuVar = this.a.get();
        if (zuVar != null) {
            zuVar.i();
        }
    }
}
