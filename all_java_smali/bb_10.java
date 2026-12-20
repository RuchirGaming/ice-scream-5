package com.my.target;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.my.target.common.MyTargetPrivacy;
import com.my.target.common.models.ImageData;
import com.my.target.mediation.MediationAdapter;
import com.my.target.mediation.MediationNativeAdAdapter;
import com.my.target.mediation.MediationNativeAdConfig;
import com.my.target.mediation.MyTargetNativeAdAdapter;
import com.my.target.nativeads.NativeAd;
import com.my.target.nativeads.banners.NativePromoBanner;
import com.my.target.nativeads.views.IconAdView;
import com.my.target.nativeads.views.MediaAdView;
import com.tapjoy.TJAdUnitConstants;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class bb extends az<MediationNativeAdAdapter> implements aq {
    final NativeAd ad;
    private final com.my.target.a adConfig;
    private WeakReference<MediaAdView> as;
    NativePromoBanner bX;
    private WeakReference<View> bY;
    private WeakReference<IconAdView> bZ;

    class a implements MediationNativeAdAdapter.MediationNativeAdListener {
        private final cm bU;

        a(cm cmVar) {
            this.bU = cmVar;
        }

        private boolean at() {
            return ("myTarget".equals(this.bU.getName()) || "0".equals(this.bU.bN().get("lg"))) ? false : true;
        }

        @Override // com.my.target.mediation.MediationNativeAdAdapter.MediationNativeAdListener
        public void onClick(MediationNativeAdAdapter mediationNativeAdAdapter) {
            if (bb.this.bL != mediationNativeAdAdapter) {
                return;
            }
            Context context = bb.this.getContext();
            if (context != null) {
                im.a(this.bU.getStatHolder().K(TJAdUnitConstants.String.CLICK), context);
            }
            NativeAd.NativeAdListener listener = bb.this.ad.getListener();
            if (listener != null) {
                listener.onClick(bb.this.ad);
            }
        }

        @Override // com.my.target.mediation.MediationNativeAdAdapter.MediationNativeAdListener
        public void onLoad(NativePromoBanner nativePromoBanner, MediationNativeAdAdapter mediationNativeAdAdapter) {
            if (bb.this.bL != mediationNativeAdAdapter) {
                return;
            }
            String name = this.bU.getName();
            ae.a("MediationNativeAdEngine: data from " + name + " ad network loaded successfully");
            Context context = bb.this.getContext();
            if (at() && context != null) {
                ie.a(name, nativePromoBanner, context);
            }
            bb.this.a(this.bU, true);
            bb.this.bX = nativePromoBanner;
            NativeAd.NativeAdListener listener = bb.this.ad.getListener();
            if (listener != null) {
                listener.onLoad(nativePromoBanner, bb.this.ad);
            }
        }

        @Override // com.my.target.mediation.MediationNativeAdAdapter.MediationNativeAdListener
        public void onNoAd(String str, MediationNativeAdAdapter mediationNativeAdAdapter) {
            if (bb.this.bL != mediationNativeAdAdapter) {
                return;
            }
            ae.a("MediationNativeAdEngine: no data from " + this.bU.getName() + " ad network");
            bb.this.a(this.bU, false);
        }

        @Override // com.my.target.mediation.MediationNativeAdAdapter.MediationNativeAdListener
        public void onShow(MediationNativeAdAdapter mediationNativeAdAdapter) {
            if (bb.this.bL != mediationNativeAdAdapter) {
                return;
            }
            Context context = bb.this.getContext();
            if (context != null) {
                im.a(this.bU.getStatHolder().K("playbackStarted"), context);
            }
            NativeAd.NativeAdListener listener = bb.this.ad.getListener();
            if (listener != null) {
                listener.onShow(bb.this.ad);
            }
        }

        @Override // com.my.target.mediation.MediationNativeAdAdapter.MediationNativeAdListener
        public void onVideoComplete(MediationNativeAdAdapter mediationNativeAdAdapter) {
            NativeAd.NativeAdListener listener;
            if (bb.this.bL == mediationNativeAdAdapter && (listener = bb.this.ad.getListener()) != null) {
                listener.onVideoComplete(bb.this.ad);
            }
        }

        @Override // com.my.target.mediation.MediationNativeAdAdapter.MediationNativeAdListener
        public void onVideoPause(MediationNativeAdAdapter mediationNativeAdAdapter) {
            NativeAd.NativeAdListener listener;
            if (bb.this.bL == mediationNativeAdAdapter && (listener = bb.this.ad.getListener()) != null) {
                listener.onVideoPause(bb.this.ad);
            }
        }

        @Override // com.my.target.mediation.MediationNativeAdAdapter.MediationNativeAdListener
        public void onVideoPlay(MediationNativeAdAdapter mediationNativeAdAdapter) {
            NativeAd.NativeAdListener listener;
            if (bb.this.bL == mediationNativeAdAdapter && (listener = bb.this.ad.getListener()) != null) {
                listener.onVideoPlay(bb.this.ad);
            }
        }
    }

    static class b extends az.a implements MediationNativeAdConfig {
        private final int adChoicesPlacement;
        private final int cachePolicy;

        private b(String str, String str2, Map<String, String> map, int i, int i2, MyTargetPrivacy myTargetPrivacy, boolean z, boolean z2, int i3, int i4) {
            super(str, str2, map, i, i2, myTargetPrivacy, z, z2);
            this.cachePolicy = i3;
            this.adChoicesPlacement = i4;
        }

        public static b a(String str, String str2, Map<String, String> map, int i, int i2, MyTargetPrivacy myTargetPrivacy, boolean z, boolean z2, int i3, int i4) {
            return new b(str, str2, map, i, i2, myTargetPrivacy, z, z2, i3, i4);
        }

        @Override // com.my.target.mediation.MediationNativeAdConfig
        public int getAdChoicesPlacement() {
            return this.adChoicesPlacement;
        }

        @Override // com.my.target.mediation.MediationNativeAdConfig
        public int getCachePolicy() {
            return this.cachePolicy;
        }

        @Override // com.my.target.mediation.MediationNativeAdConfig
        @Deprecated
        public boolean isAutoLoadImages() {
            int i = this.cachePolicy;
            return i == 0 || i == 1;
        }

        @Override // com.my.target.mediation.MediationNativeAdConfig
        @Deprecated
        public boolean isAutoLoadVideo() {
            int i = this.cachePolicy;
            return i == 0 || i == 2;
        }
    }

    private bb(NativeAd nativeAd, cl clVar, com.my.target.a aVar) {
        super(clVar);
        this.ad = nativeAd;
        this.adConfig = aVar;
    }

    public static final bb a(NativeAd nativeAd, cl clVar, com.my.target.a aVar) {
        return new bb(nativeAd, clVar, aVar);
    }

    private void a(ImageData imageData, gc gcVar) {
        if (imageData != null) {
            ia.b(imageData, gcVar);
        }
        gcVar.setImageData(null);
    }

    private void a(MediaAdView mediaAdView, View view, ImageData imageData, boolean z, List<View> list) {
        int width;
        int height;
        int iIndexOf;
        if (imageData != null || z) {
            if (imageData == null || imageData.getWidth() <= 0 || imageData.getHeight() <= 0) {
                width = 16;
                height = 10;
            } else {
                width = imageData.getWidth();
                height = imageData.getHeight();
            }
            mediaAdView.setPlaceHolderDimension(width, height);
        } else {
            mediaAdView.setPlaceHolderDimension(0, 0);
        }
        if (view == null) {
            b(imageData, (gc) mediaAdView.getImageView());
            return;
        }
        ae.a("MediationNativeAdEngine: got MediaView from adapter");
        mediaAdView.addView(view);
        if (list == null || (iIndexOf = list.indexOf(mediaAdView)) < 0) {
            return;
        }
        list.remove(iIndexOf);
        list.add(view);
    }

    private void b(ImageData imageData, gc gcVar) {
        gcVar.setImageData(imageData);
        if (imageData == null || imageData.getBitmap() != null) {
            return;
        }
        ia.a(imageData, gcVar);
    }

    @Override // com.my.target.aq
    public void a(View view, List<View> list, int i, MediaAdView mediaAdView) {
        ArrayList arrayList;
        String str;
        if (this.bL == 0) {
            str = "MediationNativeAdEngine error: can't register view, adapter is not set";
        } else {
            if (this.bX != null) {
                unregisterView();
                View mediaView = null;
                if (list != null) {
                    arrayList = new ArrayList();
                    for (View view2 : list) {
                        if (view2 != null) {
                            arrayList.add(view2);
                        }
                    }
                } else {
                    arrayList = null;
                }
                if (!(this.bL instanceof MyTargetNativeAdAdapter) && (view instanceof ViewGroup)) {
                    ig igVarA = ig.a((ViewGroup) view, mediaAdView);
                    MediaAdView mediaAdView2 = igVarA.getMediaAdView();
                    if (mediaAdView2 != null) {
                        this.as = new WeakReference<>(mediaAdView2);
                        try {
                            mediaView = ((MediationNativeAdAdapter) this.bL).getMediaView(view.getContext());
                        } catch (Throwable th) {
                            ae.b("MediationNativeAdEngine error: " + th.toString());
                        }
                        View view3 = mediaView;
                        if (view3 != null) {
                            this.bY = new WeakReference<>(view3);
                        }
                        a(mediaAdView2, view3, this.bX.getImage(), this.bX.hasVideo(), arrayList);
                    }
                    IconAdView iconAdViewEI = igVarA.eI();
                    ImageData icon = this.bX.getIcon();
                    if (iconAdViewEI != null && icon != null) {
                        this.bZ = new WeakReference<>(iconAdViewEI);
                        b(icon, (gc) iconAdViewEI.getImageView());
                    }
                }
                try {
                    ((MediationNativeAdAdapter) this.bL).registerView(view, arrayList, i);
                    return;
                } catch (Throwable th2) {
                    ae.b("MediationNativeAdEngine error: " + th2.toString());
                    return;
                }
            }
            str = "MediationNativeAdEngine error: can't register view, banner is null or not loaded yet";
        }
        ae.b(str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.my.target.az
    public void a(MediationNativeAdAdapter mediationNativeAdAdapter, cm cmVar, Context context) {
        b bVarA = b.a(cmVar.getPlacementId(), cmVar.getPayload(), cmVar.bN(), this.adConfig.getCustomParams().getAge(), this.adConfig.getCustomParams().getGender(), MyTargetPrivacy.currentPrivacy(), this.adConfig.isTrackingLocationEnabled(), this.adConfig.isTrackingEnvironmentEnabled(), this.adConfig.getCachePolicy(), this.ad.getAdChoicesPlacement());
        if (mediationNativeAdAdapter instanceof MyTargetNativeAdAdapter) {
            cn cnVarBP = cmVar.bP();
            if (cnVarBP instanceof cs) {
                ((MyTargetNativeAdAdapter) mediationNativeAdAdapter).setSection((cs) cnVarBP);
            }
        }
        try {
            mediationNativeAdAdapter.load(bVarA, new a(cmVar), context);
        } catch (Throwable th) {
            ae.b("MediationNativeAdEngine error: " + th.toString());
        }
    }

    @Override // com.my.target.az
    boolean a(MediationAdapter mediationAdapter) {
        return mediationAdapter instanceof MediationNativeAdAdapter;
    }

    @Override // com.my.target.aq
    public NativePromoBanner af() {
        return this.bX;
    }

    @Override // com.my.target.az
    void ap() {
        NativeAd.NativeAdListener listener = this.ad.getListener();
        if (listener != null) {
            listener.onNoAd("No data for available ad networks", this.ad);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.my.target.az
    /* JADX INFO: renamed from: as, reason: merged with bridge method [inline-methods] */
    public MediationNativeAdAdapter ao() {
        return new MyTargetNativeAdAdapter();
    }

    @Override // com.my.target.aq
    public void setMediaListener(NativeAd.NativeAdMediaListener nativeAdMediaListener) {
        ae.a("NativeAdMediaListener is not currently supported for mediation");
    }

    @Override // com.my.target.aq
    public void unregisterView() {
        if (this.bL == 0) {
            ae.b("MediationNativeAdEngine error: can't unregister view, adapter is not set");
            return;
        }
        WeakReference<View> weakReference = this.bY;
        View view = weakReference != null ? weakReference.get() : null;
        if (view != null) {
            this.bY.clear();
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(view);
            }
        }
        WeakReference<MediaAdView> weakReference2 = this.as;
        MediaAdView mediaAdView = weakReference2 != null ? weakReference2.get() : null;
        if (mediaAdView != null) {
            this.as.clear();
            NativePromoBanner nativePromoBanner = this.bX;
            a(nativePromoBanner != null ? nativePromoBanner.getImage() : null, (gc) mediaAdView.getImageView());
            mediaAdView.setPlaceHolderDimension(0, 0);
        }
        WeakReference<IconAdView> weakReference3 = this.bZ;
        IconAdView iconAdView = weakReference3 != null ? weakReference3.get() : null;
        if (iconAdView != null) {
            this.bZ.clear();
            NativePromoBanner nativePromoBanner2 = this.bX;
            a(nativePromoBanner2 != null ? nativePromoBanner2.getIcon() : null, (gc) iconAdView.getImageView());
        }
        this.bY = null;
        this.as = null;
        try {
            ((MediationNativeAdAdapter) this.bL).unregisterView();
        } catch (Throwable th) {
            ae.b("MediationNativeAdEngine error: " + th.toString());
        }
    }
}
