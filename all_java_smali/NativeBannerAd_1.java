package com.my.target.nativeads;

import android.content.Context;
import android.view.View;
import com.my.target.Cif;
import com.my.target.ae;
import com.my.target.ar;
import com.my.target.bc;
import com.my.target.bh;
import com.my.target.cg;
import com.my.target.cl;
import com.my.target.common.BaseAd;
import com.my.target.cs;
import com.my.target.nativeads.banners.NativeBanner;
import com.my.target.s;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class NativeBannerAd extends BaseAd implements INativeAd {
    private int adChoicesPlacement;
    private final Context appContext;
    private ar engine;
    private NativeBannerAdListener listener;
    private NativeBannerAdMediaListener mediaListener;

    public interface NativeBannerAdListener {
        void onClick(NativeBannerAd nativeBannerAd);

        void onLoad(NativeBanner nativeBanner, NativeBannerAd nativeBannerAd);

        void onNoAd(String str, NativeBannerAd nativeBannerAd);

        void onShow(NativeBannerAd nativeBannerAd);
    }

    public interface NativeBannerAdMediaListener {
        void onIconLoad(NativeBannerAd nativeBannerAd);
    }

    public NativeBannerAd(int i, Context context) {
        super(i, "nativebanner");
        this.adChoicesPlacement = 0;
        this.appContext = context.getApplicationContext();
        ae.c("NativeBannerAd created. Version: 5.11.12");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleResult(cs csVar, String str) {
        cl clVarBQ;
        if (this.listener != null) {
            cg cgVarCh = null;
            if (csVar != null) {
                cgVarCh = csVar.ch();
                clVarBQ = csVar.bQ();
            } else {
                clVarBQ = null;
            }
            if (cgVarCh != null) {
                bh bhVarA = bh.a(this, cgVarCh);
                this.engine = bhVarA;
                bhVarA.setMediaListener(this.mediaListener);
                NativeBanner nativeBannerAg = this.engine.ag();
                if (nativeBannerAg != null) {
                    this.listener.onLoad(nativeBannerAg, this);
                    return;
                }
                return;
            }
            if (clVarBQ != null) {
                bc bcVarA = bc.a(this, clVarBQ, this.adConfig);
                this.engine = bcVarA;
                bcVarA.s(this.appContext);
            } else {
                NativeBannerAdListener nativeBannerAdListener = this.listener;
                if (str == null) {
                    str = "no ad";
                }
                nativeBannerAdListener.onNoAd(str, this);
            }
        }
    }

    @Override // com.my.target.nativeads.INativeAd
    public int getAdChoicesPlacement() {
        return this.adChoicesPlacement;
    }

    public String getAdSource() {
        ar arVar = this.engine;
        if (arVar != null) {
            return arVar.ad();
        }
        return null;
    }

    public float getAdSourcePriority() {
        ar arVar = this.engine;
        if (arVar != null) {
            return arVar.ae();
        }
        return 0.0f;
    }

    public NativeBanner getBanner() {
        ar arVar = this.engine;
        if (arVar == null) {
            return null;
        }
        return arVar.ag();
    }

    @Override // com.my.target.nativeads.INativeAd
    public int getCachePolicy() {
        return this.adConfig.getCachePolicy();
    }

    public NativeBannerAdListener getListener() {
        return this.listener;
    }

    public NativeBannerAdMediaListener getMediaListener() {
        return this.mediaListener;
    }

    @Override // com.my.target.nativeads.INativeAd
    public void handleData(String str) {
        s.a(str, this.adConfig).a(new s.b() { // from class: com.my.target.nativeads.NativeBannerAd.3
            @Override // com.my.target.b.InterfaceC0165b
            public void onResult(cs csVar, String str2) {
                NativeBannerAd.this.handleResult(csVar, str2);
            }
        }).a(this.appContext);
    }

    public final void handleSection(cs csVar) {
        s.a(csVar, this.adConfig).a(new s.b() { // from class: com.my.target.nativeads.NativeBannerAd.2
            @Override // com.my.target.b.InterfaceC0165b
            public void onResult(cs csVar2, String str) {
                NativeBannerAd.this.handleResult(csVar2, str);
            }
        }).a(this.appContext);
    }

    public boolean isMediationEnabled() {
        return this.adConfig.isMediationEnabled();
    }

    @Override // com.my.target.nativeads.INativeAd
    public final void load() {
        s.a(this.adConfig).a(new s.b() { // from class: com.my.target.nativeads.NativeBannerAd.1
            @Override // com.my.target.b.InterfaceC0165b
            public void onResult(cs csVar, String str) {
                NativeBannerAd.this.handleResult(csVar, str);
            }
        }).a(this.appContext);
    }

    @Override // com.my.target.nativeads.INativeAd
    public void loadFromBid(String str) {
        this.adConfig.setBidId(str);
        load();
    }

    @Override // com.my.target.nativeads.INativeAd
    public final void registerView(View view) {
        registerView(view, null);
    }

    @Override // com.my.target.nativeads.INativeAd
    public final void registerView(View view, List<View> list) {
        Cif.a(view, this);
        ar arVar = this.engine;
        if (arVar != null) {
            arVar.registerView(view, list, this.adChoicesPlacement);
        }
    }

    @Override // com.my.target.nativeads.INativeAd
    public void setAdChoicesPlacement(int i) {
        this.adChoicesPlacement = i;
    }

    void setBanner(cg cgVar) {
        this.engine = bh.a(this, cgVar);
    }

    @Override // com.my.target.nativeads.INativeAd
    public void setCachePolicy(int i) {
        this.adConfig.setCachePolicy(i);
    }

    public void setListener(NativeBannerAdListener nativeBannerAdListener) {
        this.listener = nativeBannerAdListener;
    }

    public void setMediaListener(NativeBannerAdMediaListener nativeBannerAdMediaListener) {
        this.mediaListener = nativeBannerAdMediaListener;
        ar arVar = this.engine;
        if (arVar != null) {
            arVar.setMediaListener(nativeBannerAdMediaListener);
        }
    }

    public void setMediationEnabled(boolean z) {
        this.adConfig.setMediationEnabled(z);
    }

    @Override // com.my.target.nativeads.INativeAd
    public final void unregisterView() {
        Cif.a(this);
        ar arVar = this.engine;
        if (arVar != null) {
            arVar.unregisterView();
        }
    }
}
