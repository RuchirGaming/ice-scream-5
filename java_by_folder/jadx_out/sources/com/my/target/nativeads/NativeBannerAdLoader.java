package com.my.target.nativeads;

import android.content.Context;
import com.my.target.ae;
import com.my.target.b;
import com.my.target.cg;
import com.my.target.common.BaseAd;
import com.my.target.cs;
import com.my.target.s;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class NativeBannerAdLoader extends BaseAd {
    private b<cs> adFactory;
    private final Context appContext;
    private OnLoad onLoad;

    public interface OnLoad {
        void onLoad(List<NativeBannerAd> list);
    }

    private NativeBannerAdLoader(int i, int i2, Context context) {
        super(i, "nativebanner");
        if (i2 < 1) {
            ae.a("NativeBannerAdLoader: invalid bannersCount < 1, bannersCount set to 1");
            i2 = 1;
        }
        this.adConfig.setBannersCount(i2);
        this.adConfig.setMediationEnabled(false);
        this.appContext = context.getApplicationContext();
        ae.c("NativeBannerAdLoader created. Version: 5.11.12");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleResult(cs csVar, String str) {
        if (this.onLoad != null) {
            List<cg> listCa = csVar == null ? null : csVar.ca();
            if (listCa == null || listCa.size() < 1) {
                this.onLoad.onLoad(new ArrayList());
                return;
            }
            ArrayList arrayList = new ArrayList();
            for (cg cgVar : listCa) {
                NativeBannerAd nativeBannerAd = new NativeBannerAd(this.adConfig.getSlotId(), this.appContext);
                nativeBannerAd.setCachePolicy(this.adConfig.getCachePolicy());
                nativeBannerAd.setTrackingLocationEnabled(this.adConfig.isTrackingLocationEnabled());
                nativeBannerAd.setTrackingEnvironmentEnabled(this.adConfig.isTrackingEnvironmentEnabled());
                nativeBannerAd.setBanner(cgVar);
                arrayList.add(nativeBannerAd);
            }
            this.onLoad.onLoad(arrayList);
        }
    }

    public static NativeBannerAdLoader newLoader(int i, int i2, Context context) {
        return new NativeBannerAdLoader(i, i2, context);
    }

    public int getCachePolicy() {
        return this.adConfig.getCachePolicy();
    }

    public NativeBannerAdLoader load() {
        final b<cs> bVarA = s.a(this.adConfig);
        this.adFactory = bVarA;
        bVarA.a(new s.b() { // from class: com.my.target.nativeads.NativeBannerAdLoader.1
            @Override // com.my.target.b.InterfaceC0165b
            public void onResult(cs csVar, String str) {
                if (bVarA == NativeBannerAdLoader.this.adFactory) {
                    NativeBannerAdLoader.this.adFactory = null;
                    NativeBannerAdLoader.this.handleResult(csVar, str);
                }
            }
        }).a(this.appContext);
        return this;
    }

    public void setCachePolicy(int i) {
        this.adConfig.setCachePolicy(i);
    }

    public NativeBannerAdLoader setOnLoad(OnLoad onLoad) {
        this.onLoad = onLoad;
        return this;
    }
}
