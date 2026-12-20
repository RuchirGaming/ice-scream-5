package com.my.target.nativeads;

import android.content.Context;
import android.view.View;
import com.my.target.Cif;
import com.my.target.ae;
import com.my.target.aq;
import com.my.target.bb;
import com.my.target.bf;
import com.my.target.cg;
import com.my.target.cl;
import com.my.target.common.BaseAd;
import com.my.target.cs;
import com.my.target.il;
import com.my.target.nativeads.banners.NativePromoBanner;
import com.my.target.nativeads.views.MediaAdView;
import com.my.target.s;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class NativeAd extends BaseAd implements INativeAd {
    private int adChoicesPlacement;
    private final Context appContext;
    private aq engine;
    private NativeAdListener listener;
    private NativeAdMediaListener mediaListener;
    private boolean useExoPlayer;

    public interface NativeAdListener {
        void onClick(NativeAd nativeAd);

        void onLoad(NativePromoBanner nativePromoBanner, NativeAd nativeAd);

        void onNoAd(String str, NativeAd nativeAd);

        void onShow(NativeAd nativeAd);

        void onVideoComplete(NativeAd nativeAd);

        void onVideoPause(NativeAd nativeAd);

        void onVideoPlay(NativeAd nativeAd);
    }

    public interface NativeAdMediaListener {
        void onIconLoad(NativeAd nativeAd);

        void onImageLoad(NativeAd nativeAd);
    }

    public NativeAd(int i, Context context) {
        super(i, "nativeads");
        this.adChoicesPlacement = 0;
        this.useExoPlayer = true;
        this.appContext = context.getApplicationContext();
        ae.c("NativeAd created. Version: 5.11.12");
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
                bf bfVarA = bf.a(this, cgVarCh);
                this.engine = bfVarA;
                bfVarA.setMediaListener(this.mediaListener);
                if (this.engine.af() != null) {
                    this.listener.onLoad(this.engine.af(), this);
                    return;
                }
                return;
            }
            if (clVarBQ != null) {
                bb bbVarA = bb.a(this, clVarBQ, this.adConfig);
                this.engine = bbVarA;
                bbVarA.s(this.appContext);
            } else {
                NativeAdListener nativeAdListener = this.listener;
                if (str == null) {
                    str = "no ad";
                }
                nativeAdListener.onNoAd(str, this);
            }
        }
    }

    @Override // com.my.target.nativeads.INativeAd
    public int getAdChoicesPlacement() {
        return this.adChoicesPlacement;
    }

    public String getAdSource() {
        aq aqVar = this.engine;
        if (aqVar != null) {
            return aqVar.ad();
        }
        return null;
    }

    public float getAdSourcePriority() {
        aq aqVar = this.engine;
        if (aqVar != null) {
            return aqVar.ae();
        }
        return 0.0f;
    }

    public NativePromoBanner getBanner() {
        aq aqVar = this.engine;
        if (aqVar == null) {
            return null;
        }
        return aqVar.af();
    }

    @Override // com.my.target.nativeads.INativeAd
    public int getCachePolicy() {
        return this.adConfig.getCachePolicy();
    }

    public NativeAdListener getListener() {
        return this.listener;
    }

    public NativeAdMediaListener getMediaListener() {
        return this.mediaListener;
    }

    @Override // com.my.target.nativeads.INativeAd
    public void handleData(String str) {
        s.a(str, this.adConfig).a(new s.b() { // from class: com.my.target.nativeads.NativeAd.3
            @Override // com.my.target.b.InterfaceC0165b
            public void onResult(cs csVar, String str2) {
                NativeAd.this.handleResult(csVar, str2);
            }
        }).a(this.appContext);
    }

    public final void handleSection(cs csVar) {
        s.a(csVar, this.adConfig).a(new s.b() { // from class: com.my.target.nativeads.NativeAd.2
            @Override // com.my.target.b.InterfaceC0165b
            public void onResult(cs csVar2, String str) {
                NativeAd.this.handleResult(csVar2, str);
            }
        }).a(this.appContext);
    }

    public boolean isMediationEnabled() {
        return this.adConfig.isMediationEnabled();
    }

    public boolean isUseExoPlayer() {
        return this.useExoPlayer;
    }

    @Override // com.my.target.nativeads.INativeAd
    public final void load() {
        s.a(this.adConfig).a(new s.b() { // from class: com.my.target.nativeads.NativeAd.1
            @Override // com.my.target.b.InterfaceC0165b
            public void onResult(cs csVar, String str) {
                NativeAd.this.handleResult(csVar, str);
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
        aq aqVar = this.engine;
        if (aqVar != null) {
            aqVar.a(view, list, this.adChoicesPlacement, null);
        }
    }

    void registerView(View view, List<View> list, MediaAdView mediaAdView) {
        Cif.a(view, this);
        aq aqVar = this.engine;
        if (aqVar != null) {
            aqVar.a(view, list, this.adChoicesPlacement, mediaAdView);
        }
    }

    @Override // com.my.target.nativeads.INativeAd
    public void setAdChoicesPlacement(int i) {
        this.adChoicesPlacement = i;
    }

    void setBanner(cg cgVar) {
        this.engine = bf.a(this, cgVar);
    }

    @Override // com.my.target.nativeads.INativeAd
    public void setCachePolicy(int i) {
        this.adConfig.setCachePolicy(i);
    }

    public void setListener(NativeAdListener nativeAdListener) {
        this.listener = nativeAdListener;
    }

    public void setMediaListener(NativeAdMediaListener nativeAdMediaListener) {
        this.mediaListener = nativeAdMediaListener;
        aq aqVar = this.engine;
        if (aqVar != null) {
            aqVar.setMediaListener(nativeAdMediaListener);
        }
    }

    public void setMediationEnabled(boolean z) {
        this.adConfig.setMediationEnabled(z);
    }

    @Override // com.my.target.nativeads.INativeAd
    public final void unregisterView() {
        Cif.a(this);
        aq aqVar = this.engine;
        if (aqVar != null) {
            aqVar.unregisterView();
        }
    }

    public void useExoPlayer(boolean z) {
        this.useExoPlayer = z;
        if (z) {
            return;
        }
        il.ff();
    }
}
