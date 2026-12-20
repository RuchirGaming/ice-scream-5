package com.my.target.ads;

import android.content.Context;
import com.my.target.ae;
import com.my.target.ap;
import com.my.target.common.BaseAd;
import com.my.target.cq;
import com.my.target.il;
import com.my.target.o;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public abstract class BaseInterstitialAd extends BaseAd {
    final Context context;
    ap engine;
    boolean useExoPlayer;

    protected BaseInterstitialAd(int i, String str, Context context) {
        super(i, str);
        this.useExoPlayer = true;
        this.context = context;
    }

    public void destroy() {
        ap apVar = this.engine;
        if (apVar != null) {
            apVar.destroy();
            this.engine = null;
        }
    }

    public void dismiss() {
        ap apVar = this.engine;
        if (apVar != null) {
            apVar.dismiss();
        }
    }

    public String getAdSource() {
        ap apVar = this.engine;
        if (apVar != null) {
            return apVar.ad();
        }
        return null;
    }

    public float getAdSourcePriority() {
        ap apVar = this.engine;
        if (apVar != null) {
            return apVar.ae();
        }
        return 0.0f;
    }

    abstract void handleResult(cq cqVar, String str);

    public final void handleSection(cq cqVar) {
        o.a(cqVar, this.adConfig).a(new o.b() { // from class: com.my.target.ads.BaseInterstitialAd.2
            @Override // com.my.target.b.InterfaceC0165b
            public void onResult(cq cqVar2, String str) {
                BaseInterstitialAd.this.handleResult(cqVar2, str);
            }
        }).a(this.context);
    }

    public boolean isMediationEnabled() {
        return this.adConfig.isMediationEnabled();
    }

    public boolean isUseExoPlayer() {
        return this.useExoPlayer;
    }

    public final void load() {
        o.a(this.adConfig).a(new o.b() { // from class: com.my.target.ads.BaseInterstitialAd.1
            @Override // com.my.target.b.InterfaceC0165b
            public void onResult(cq cqVar, String str) {
                BaseInterstitialAd.this.handleResult(cqVar, str);
            }
        }).a(this.context);
    }

    public void loadFromBid(String str) {
        this.adConfig.setBidId(str);
        load();
    }

    public void setMediationEnabled(boolean z) {
        this.adConfig.setMediationEnabled(z);
    }

    public void show() {
        show(null);
    }

    public void show(Context context) {
        if (this.engine == null) {
            ae.c("InterstitialAd.show: No ad");
            return;
        }
        if (context == null) {
            context = this.context;
        }
        this.engine.o(context);
    }

    public void useExoPlayer(boolean z) {
        this.useExoPlayer = z;
        if (z) {
            return;
        }
        il.ff();
    }
}
