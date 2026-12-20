package com.my.target;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.my.target.common.MyTargetPrivacy;
import com.my.target.common.models.ImageData;
import com.my.target.mediation.MediationAdapter;
import com.my.target.mediation.MediationNativeBannerAdAdapter;
import com.my.target.mediation.MediationNativeBannerAdConfig;
import com.my.target.mediation.MyTargetNativeBannerAdAdapter;
import com.my.target.nativeads.NativeBannerAd;
import com.my.target.nativeads.banners.NativeBanner;
import com.my.target.nativeads.views.IconAdView;
import com.tapjoy.TJAdUnitConstants;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class bc extends az<MediationNativeBannerAdAdapter> implements ar {
    final NativeBannerAd ad;
    private final com.my.target.a adConfig;
    private WeakReference<IconAdView> bZ;
    NativeBanner banner;
    private WeakReference<View> cb;

    class a implements MediationNativeBannerAdAdapter.MediationNativeBannerAdListener {
        private final cm bU;

        a(cm cmVar) {
            this.bU = cmVar;
        }

        private boolean at() {
            return ("myTarget".equals(this.bU.getName()) || "0".equals(this.bU.bN().get("lg"))) ? false : true;
        }

        @Override // com.my.target.mediation.MediationNativeBannerAdAdapter.MediationNativeBannerAdListener
        public void onClick(MediationNativeBannerAdAdapter mediationNativeBannerAdAdapter) {
            if (bc.this.bL != mediationNativeBannerAdAdapter) {
                return;
            }
            Context context = bc.this.getContext();
            if (context != null) {
                im.a(this.bU.getStatHolder().K(TJAdUnitConstants.String.CLICK), context);
            }
            NativeBannerAd.NativeBannerAdListener listener = bc.this.ad.getListener();
            if (listener != null) {
                listener.onClick(bc.this.ad);
            }
        }

        @Override // com.my.target.mediation.MediationNativeBannerAdAdapter.MediationNativeBannerAdListener
        public void onLoad(NativeBanner nativeBanner, MediationNativeBannerAdAdapter mediationNativeBannerAdAdapter) {
            if (bc.this.bL != mediationNativeBannerAdAdapter) {
                return;
            }
            String name = this.bU.getName();
            ae.a("MediationNativeBannerAdEngine: data from " + name + " ad network loaded successfully");
            Context context = bc.this.getContext();
            if (at() && context != null) {
                ie.a(name, nativeBanner, context);
            }
            bc.this.a(this.bU, true);
            bc.this.banner = nativeBanner;
            NativeBannerAd.NativeBannerAdListener listener = bc.this.ad.getListener();
            if (listener != null) {
                listener.onLoad(nativeBanner, bc.this.ad);
            }
        }

        @Override // com.my.target.mediation.MediationNativeBannerAdAdapter.MediationNativeBannerAdListener
        public void onNoAd(String str, MediationNativeBannerAdAdapter mediationNativeBannerAdAdapter) {
            if (bc.this.bL != mediationNativeBannerAdAdapter) {
                return;
            }
            ae.a("MediationNativeBannerAdEngine: no data from " + this.bU.getName() + " ad network");
            bc.this.a(this.bU, false);
        }

        @Override // com.my.target.mediation.MediationNativeBannerAdAdapter.MediationNativeBannerAdListener
        public void onShow(MediationNativeBannerAdAdapter mediationNativeBannerAdAdapter) {
            if (bc.this.bL != mediationNativeBannerAdAdapter) {
                return;
            }
            Context context = bc.this.getContext();
            if (context != null) {
                im.a(this.bU.getStatHolder().K("playbackStarted"), context);
            }
            NativeBannerAd.NativeBannerAdListener listener = bc.this.ad.getListener();
            if (listener != null) {
                listener.onShow(bc.this.ad);
            }
        }
    }

    static class b extends az.a implements MediationNativeBannerAdConfig {
        private final int adChoicesPlacement;
        private final int cachePolicy;

        private b(String str, String str2, Map<String, String> map, int i, int i2, MyTargetPrivacy myTargetPrivacy, boolean z, boolean z2, int i3, int i4) {
            super(str, str2, map, i, i2, myTargetPrivacy, z, z2);
            this.cachePolicy = i3;
            this.adChoicesPlacement = i4;
        }

        public static b b(String str, String str2, Map<String, String> map, int i, int i2, MyTargetPrivacy myTargetPrivacy, boolean z, boolean z2, int i3, int i4) {
            return new b(str, str2, map, i, i2, myTargetPrivacy, z, z2, i3, i4);
        }

        @Override // com.my.target.mediation.MediationNativeBannerAdConfig
        public int getAdChoicesPlacement() {
            return this.adChoicesPlacement;
        }

        @Override // com.my.target.mediation.MediationNativeBannerAdConfig
        public int getCachePolicy() {
            return this.cachePolicy;
        }
    }

    private bc(NativeBannerAd nativeBannerAd, cl clVar, com.my.target.a aVar) {
        super(clVar);
        this.ad = nativeBannerAd;
        this.adConfig = aVar;
    }

    public static bc a(NativeBannerAd nativeBannerAd, cl clVar, com.my.target.a aVar) {
        return new bc(nativeBannerAd, clVar, aVar);
    }

    private void a(ImageData imageData, gc gcVar) {
        if (imageData != null) {
            ia.b(imageData, gcVar);
        }
        gcVar.setImageData(null);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0023  */
    /* JADX WARN: Code duplicated, block: B:14:0x0031  */
    /* JADX WARN: Code duplicated, block: B:15:0x0038  */
    /* JADX WARN: Code duplicated, block: B:17:? A[RETURN, SYNTHETIC] */
    private void a(IconAdView iconAdView, View view, ImageData imageData, List<View> list) {
        int i;
        int iIndexOf;
        if (imageData != null) {
            if (imageData.getWidth() <= 0 || imageData.getHeight() <= 0) {
                i = 1;
            } else {
                iconAdView.setPlaceHolderDimension(imageData.getWidth(), imageData.getHeight());
            }
            if (view != null) {
                b(imageData, (gc) iconAdView.getImageView());
                return;
            }
            ae.a("MediationNativeBannerAdEngine: got IconView from adapter");
            iconAdView.addView(view);
            iIndexOf = list.indexOf(iconAdView);
            if (iIndexOf >= 0) {
                list.remove(iIndexOf);
                list.add(view);
            }
        }
        i = 0;
        iconAdView.setPlaceHolderDimension(i, i);
        if (view != null) {
            b(imageData, (gc) iconAdView.getImageView());
            return;
        }
        ae.a("MediationNativeBannerAdEngine: got IconView from adapter");
        iconAdView.addView(view);
        iIndexOf = list.indexOf(iconAdView);
        if (iIndexOf >= 0) {
            list.remove(iIndexOf);
            list.add(view);
        }
    }

    private void b(ImageData imageData, gc gcVar) {
        gcVar.setImageData(imageData);
        if (imageData == null || imageData.getBitmap() != null) {
            return;
        }
        ia.a(imageData, gcVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.my.target.az
    public void a(MediationNativeBannerAdAdapter mediationNativeBannerAdAdapter, cm cmVar, Context context) {
        b bVarB = b.b(cmVar.getPlacementId(), cmVar.getPayload(), cmVar.bN(), this.adConfig.getCustomParams().getAge(), this.adConfig.getCustomParams().getGender(), MyTargetPrivacy.currentPrivacy(), this.adConfig.isTrackingLocationEnabled(), this.adConfig.isTrackingEnvironmentEnabled(), this.adConfig.getCachePolicy(), this.ad.getAdChoicesPlacement());
        if (mediationNativeBannerAdAdapter instanceof MyTargetNativeBannerAdAdapter) {
            cn cnVarBP = cmVar.bP();
            if (cnVarBP instanceof cs) {
                ((MyTargetNativeBannerAdAdapter) mediationNativeBannerAdAdapter).setSection((cs) cnVarBP);
            }
        }
        try {
            mediationNativeBannerAdAdapter.load(bVarB, new a(cmVar), context);
        } catch (Throwable th) {
            ae.b("MediationNativeBannerAdEngine error: " + th.toString());
        }
    }

    @Override // com.my.target.az
    boolean a(MediationAdapter mediationAdapter) {
        return mediationAdapter instanceof MediationNativeBannerAdAdapter;
    }

    @Override // com.my.target.ar
    public NativeBanner ag() {
        return this.banner;
    }

    @Override // com.my.target.az
    void ap() {
        NativeBannerAd.NativeBannerAdListener listener = this.ad.getListener();
        if (listener != null) {
            listener.onNoAd("No data for available ad networks", this.ad);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.my.target.az
    /* JADX INFO: renamed from: au, reason: merged with bridge method [inline-methods] */
    public MediationNativeBannerAdAdapter ao() {
        return new MyTargetNativeBannerAdAdapter();
    }

    @Override // com.my.target.ar
    public void registerView(View view, List<View> list, int i) {
        String str;
        if (this.bL == 0) {
            str = "MediationNativeBannerAdEngine error: can't register view, adapter is not set";
        } else {
            if (this.banner != null) {
                unregisterView();
                List<View> arrayList = list != null ? new ArrayList<>(list) : Collections.EMPTY_LIST;
                if (!(this.bL instanceof MyTargetNativeBannerAdAdapter) && (view instanceof ViewGroup)) {
                    IconAdView iconAdViewEI = ig.f((ViewGroup) view).eI();
                    if (iconAdViewEI != null) {
                        this.bZ = new WeakReference<>(iconAdViewEI);
                        View iconView = null;
                        try {
                            iconView = ((MediationNativeBannerAdAdapter) this.bL).getIconView(view.getContext());
                        } catch (Throwable th) {
                            ae.b("MediationNativeBannerAdEngine error: " + th.toString());
                        }
                        if (iconView != null) {
                            this.cb = new WeakReference<>(iconView);
                        }
                        a(iconAdViewEI, iconView, this.banner.getIcon(), arrayList);
                    } else {
                        str = "IconView component not found in ad view  " + view + ". It's required";
                    }
                }
                try {
                    ((MediationNativeBannerAdAdapter) this.bL).registerView(view, arrayList, i);
                    return;
                } catch (Throwable th2) {
                    ae.b("MediationNativeBannerAdEngine error: " + th2.toString());
                    return;
                }
            }
            str = "MediationNativeBannerAdEngine error: can't register view, banner is null or not loaded yet";
        }
        ae.b(str);
    }

    @Override // com.my.target.ar
    public void setMediaListener(NativeBannerAd.NativeBannerAdMediaListener nativeBannerAdMediaListener) {
        ae.a("NativeBannerAdMediaListener is not currently supported for mediation");
    }

    @Override // com.my.target.ar
    public void unregisterView() {
        if (this.bL == 0) {
            ae.b("MediationNativeBannerAdEngine error: can't unregister view, adapter is not set");
            return;
        }
        WeakReference<View> weakReference = this.cb;
        View view = weakReference != null ? weakReference.get() : null;
        if (view != null) {
            this.cb.clear();
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(view);
            }
        }
        WeakReference<IconAdView> weakReference2 = this.bZ;
        IconAdView iconAdView = weakReference2 != null ? weakReference2.get() : null;
        if (iconAdView != null) {
            this.bZ.clear();
            NativeBanner nativeBanner = this.banner;
            a(nativeBanner != null ? nativeBanner.getIcon() : null, (gc) iconAdView.getImageView());
        }
        this.cb = null;
        this.bZ = null;
        try {
            ((MediationNativeBannerAdAdapter) this.bL).unregisterView();
        } catch (Throwable th) {
            ae.b("MediationNativeBannerAdEngine error: " + th.toString());
        }
    }
}
