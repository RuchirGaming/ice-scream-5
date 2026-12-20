package com.fyber.inneractive.sdk.dv.e;

import com.fyber.inneractive.sdk.config.a.s;
import com.fyber.inneractive.sdk.config.u;
import com.fyber.inneractive.sdk.dv.c;
import com.fyber.inneractive.sdk.dv.f;
import com.fyber.inneractive.sdk.util.l;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.rewarded.RewardedAd;
import com.google.android.gms.ads.rewarded.RewardedAdLoadCallback;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class a extends com.fyber.inneractive.sdk.dv.a<RewardedAd> {
    private final RewardedAdLoadCallback d;

    @Override // com.fyber.inneractive.sdk.d.g
    public final boolean f() {
        return true;
    }

    public a(u uVar, s sVar, f fVar) {
        super(uVar, sVar, fVar);
        this.d = new RewardedAdLoadCallback() { // from class: com.fyber.inneractive.sdk.dv.e.a.1
            public final void onRewardedAdLoaded() {
                if (a.this.a != null) {
                    a.this.a.c();
                }
            }

            public final void onRewardedAdFailedToLoad(int i) {
                if (a.this.a != null) {
                    a.this.a.d();
                }
            }
        };
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.fyber.inneractive.sdk.dv.a, com.fyber.inneractive.sdk.d.g
    public final boolean c() {
        if (this.c != 0) {
            return ((RewardedAd) this.c).isLoaded();
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1, types: [T, com.google.android.gms.ads.rewarded.RewardedAd] */
    @Override // com.fyber.inneractive.sdk.dv.a
    public final void a(AdRequest adRequest, c cVar) {
        super.a(adRequest, cVar);
        this.c = new RewardedAd(l.p(), "FyberRewarded");
        ((RewardedAd) this.c).loadAd(adRequest, this.d);
    }
}
