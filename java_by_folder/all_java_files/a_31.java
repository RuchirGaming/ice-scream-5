package com.yandex.mobile.ads.mediation.banner;

import android.content.Context;
import android.view.View;
import com.yandex.mobile.ads.AdRequestError;
import com.yandex.mobile.ads.impl.bh;
import com.yandex.mobile.ads.impl.bk;
import com.yandex.mobile.ads.impl.u;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class a implements MediatedBannerAdapter.MediatedBannerAdapterListener {
    private final WeakReference<com.yandex.mobile.ads.impl.a> a;
    private final g b;
    private final bk<MediatedBannerAdapter, MediatedBannerAdapter.MediatedBannerAdapterListener> c;
    private boolean d;

    a(com.yandex.mobile.ads.impl.a aVar, bk<MediatedBannerAdapter, MediatedBannerAdapter.MediatedBannerAdapterListener> bkVar, g gVar) {
        this.c = bkVar;
        this.b = gVar;
        this.a = new WeakReference<>(aVar);
    }

    @Override // com.yandex.mobile.ads.mediation.banner.MediatedBannerAdapter.MediatedBannerAdapterListener
    public final void onAdClicked() {
        com.yandex.mobile.ads.impl.a aVar = this.a.get();
        if (aVar != null) {
            this.c.b(aVar.p());
        }
    }

    @Override // com.yandex.mobile.ads.mediation.banner.MediatedBannerAdapter.MediatedBannerAdapterListener
    public final void onAdLeftApplication() {
        com.yandex.mobile.ads.impl.a aVar = this.a.get();
        if (aVar != null) {
            aVar.x();
        }
    }

    @Override // com.yandex.mobile.ads.mediation.banner.MediatedBannerAdapter.MediatedBannerAdapterListener
    public final void onAdFailedToLoad(AdRequestError adRequestError) {
        com.yandex.mobile.ads.impl.a aVar = this.a.get();
        if (aVar != null) {
            Context contextP = aVar.p();
            u uVar = new u(adRequestError.getCode(), adRequestError.getDescription());
            if (!this.d) {
                this.c.a(contextP, uVar, this);
            } else {
                this.c.b(contextP, uVar, this);
            }
        }
    }

    @Override // com.yandex.mobile.ads.mediation.banner.MediatedBannerAdapter.MediatedBannerAdapterListener
    public final void onAdLoaded(View view) {
        com.yandex.mobile.ads.impl.a aVar = this.a.get();
        if (aVar != null) {
            Context context = view.getContext();
            if (!this.d) {
                this.d = true;
                this.c.e(context);
            } else {
                this.c.d(context);
            }
            this.b.a(view);
            aVar.b(new bh(this.c).a());
            aVar.f();
        }
    }
}
