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
public final class NativeAdLoader extends BaseAd {
    private b<cs> adFactory;
    private final Context appContext;
    private OnLoad onLoad;

    public interface OnLoad {
        void onLoad(List<NativeAd> list);
    }

    private NativeAdLoader(int i, int i2, Context context) {
        super(i, "nativeads");
        if (i2 < 1) {
            ae.a("NativeAdLoader: invalid bannersCount < 1, bannersCount set to 1");
            i2 = 1;
        }
        this.adConfig.setBannersCount(i2);
        this.adConfig.setMediationEnabled(false);
        this.appContext = context.getApplicationContext();
        ae.c("NativeAdLoader created. Version: 5.11.12");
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
                NativeAd nativeAd = new NativeAd(this.adConfig.getSlotId(), this.appContext);
                nativeAd.setCachePolicy(this.adConfig.getCachePolicy());
                nativeAd.setTrackingLocationEnabled(this.adConfig.isTrackingLocationEnabled());
                nativeAd.setTrackingEnvironmentEnabled(this.adConfig.isTrackingEnvironmentEnabled());
                nativeAd.setBanner(cgVar);
                arrayList.add(nativeAd);
            }
            this.onLoad.onLoad(arrayList);
        }
    }

    public static NativeAdLoader newLoader(int i, int i2, Context context) {
        return new NativeAdLoader(i, i2, context);
    }

    public int getCachePolicy() {
        return this.adConfig.getCachePolicy();
    }

    public NativeAdLoader load() {
        final b<cs> bVarA = s.a(this.adConfig);
        this.adFactory = bVarA;
        bVarA.a(new s.b() { // from class: com.my.target.nativeads.NativeAdLoader.1
            @Override // com.my.target.b.InterfaceC0165b
            public void onResult(cs csVar, String str) {
                if (bVarA == NativeAdLoader.this.adFactory) {
                    NativeAdLoader.this.adFactory = null;
                    NativeAdLoader.this.handleResult(csVar, str);
                }
            }
        }).a(this.appContext);
        return this;
    }

    public void setCachePolicy(int i) {
        this.adConfig.setCachePolicy(i);
    }

    public NativeAdLoader setOnLoad(OnLoad onLoad) {
        this.onLoad = onLoad;
        return this;
    }
}
