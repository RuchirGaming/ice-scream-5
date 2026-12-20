package com.my.target;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Parcelable;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.my.target.common.models.ImageData;
import com.my.target.common.models.VideoData;
import com.my.target.nativeads.views.IconAdView;
import com.my.target.nativeads.views.MediaAdView;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class an {
    private final boolean aG;
    private final b aH;
    private final cg aI;
    private final ak aJ;
    private final iq.b aK;
    private final gh.a aL;
    private boolean aM;
    private am aO;
    private Parcelable aP;
    private boolean aQ;
    private boolean aR;
    private ig aT;
    private boolean aU;
    private View.OnClickListener aV;
    private final iq ab;
    private final boolean useExoPlayer;
    private int aN = 0;
    private boolean aS = true;

    public class a implements ag.b {
        public a() {
        }

        @Override // com.my.target.ag.b
        public void i(Context context) {
            im.a(an.this.aI.getStatHolder().K("closedByUser"), context);
            ViewGroup viewGroupEM = an.this.aT != null ? an.this.aT.eM() : null;
            an.this.ab.fk();
            an.this.ab.a(null);
            an.this.e(false);
            an.this.aU = true;
            if (viewGroupEM != null) {
                viewGroupEM.setVisibility(4);
            }
        }
    }

    public interface b extends View.OnClickListener, al.a, am.b, gn.a {
        void ab();

        void ac();

        void n(Context context);
    }

    private an(cg cgVar, b bVar, boolean z) {
        this.aH = bVar;
        this.aI = cgVar;
        this.aG = cgVar.getNativeAdCards().size() > 0;
        this.useExoPlayer = z && id.eG() && id.eH();
        cf<VideoData> videoBanner = cgVar.getVideoBanner();
        this.aM = (videoBanner == null || videoBanner.getMediaData() == null) ? false : true;
        this.aJ = ak.b(cgVar.getAdChoices());
        this.ab = iq.a(cgVar.getViewability(), cgVar.getStatHolder(), videoBanner == null);
        this.aK = new iq.b() { // from class: com.my.target.an.1
            @Override // com.my.target.iq.b
            public void aa() {
                an.this.X();
            }

            @Override // com.my.target.iq.b
            public void g(boolean z2) {
                an.this.f(z2);
            }
        };
        this.aL = new gh.a() { // from class: com.my.target.an.2
            @Override // com.my.target.gh.a
            public void h(boolean z2) {
                an.this.d(z2);
            }
        };
    }

    private void Y() {
        am amVar = this.aO;
        if (amVar == null) {
            return;
        }
        amVar.unregister();
    }

    private boolean Z() {
        gh ghVarEJ;
        ig igVar = this.aT;
        if (igVar == null || (ghVarEJ = igVar.eJ()) == null) {
            return false;
        }
        return ghVarEJ.eg();
    }

    public static an a(cg cgVar, b bVar, boolean z) {
        return new an(cgVar, bVar, z);
    }

    private fm a(final ci ciVar, MediaAdView mediaAdView) {
        fm fmVarB = b(mediaAdView);
        if (fmVarB == null) {
            fmVarB = new fm(mediaAdView.getContext());
            mediaAdView.addView(fmVarB, new ViewGroup.LayoutParams(-2, -2));
        }
        fmVarB.a(this.aI.getCtcText(), this.aI.getCtcIcon());
        View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.my.target.an.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                an.this.a(view, ciVar);
            }
        };
        this.aV = onClickListener;
        fmVarB.setOnClickListener(onClickListener);
        return fmVarB;
    }

    private void a(ViewGroup viewGroup) {
        ig igVar = this.aT;
        if (igVar == null) {
            return;
        }
        gh ghVarEJ = igVar.eJ();
        if (ghVarEJ == null) {
            ghVarEJ = new gh(viewGroup.getContext());
            io.a(ghVarEJ, "viewability_view");
            try {
                viewGroup.addView(ghVarEJ);
                this.aT.a(ghVarEJ);
            } catch (Throwable th) {
                ae.a("Unable to add Viewability View: " + th.getMessage());
                this.aQ = true;
                return;
            }
        }
        ghVarEJ.setViewabilityListener(this.aL);
    }

    private void a(gn gnVar) {
        this.aN = 2;
        gnVar.setPromoCardSliderListener(this.aH);
        Parcelable parcelable = this.aP;
        if (parcelable != null) {
            gnVar.restoreState(parcelable);
        }
    }

    private void a(IconAdView iconAdView) {
        ImageView imageView = iconAdView.getImageView();
        if (imageView instanceof gc) {
            ImageData icon = this.aI.getIcon();
            if (icon == null) {
                imageView.setImageBitmap(null);
                ((gc) imageView).h(0, 0);
                return;
            }
            Bitmap bitmap = icon.getBitmap();
            int width = icon.getWidth();
            int height = icon.getHeight();
            if (width <= 0 || height <= 0) {
                width = 100;
                height = 100;
            }
            ((gc) imageView).h(width, height);
            if (bitmap == null) {
                ia.a(icon, imageView, new ia.a() { // from class: com.my.target.an.3
                    @Override // com.my.target.ia.a
                    public void i(boolean z) {
                        if (z) {
                            an.this.aH.ab();
                        }
                    }
                });
            } else {
                imageView.setImageBitmap(bitmap);
            }
        }
    }

    private void a(MediaAdView mediaAdView) {
        ImageData image = this.aI.getImage();
        if (this.aG) {
            a(mediaAdView, image);
            return;
        }
        d(mediaAdView, image);
        ci content = this.aI.getContent();
        fm fmVarA = content != null ? a(content, mediaAdView) : null;
        if (this.aM) {
            a(mediaAdView, fmVarA != null, this.aH);
        } else {
            b(mediaAdView, image);
        }
    }

    private void a(MediaAdView mediaAdView, am amVar) {
        amVar.a((View.OnClickListener) this.aH);
        ig igVar = this.aT;
        if (igVar == null) {
            return;
        }
        amVar.a(mediaAdView, igVar.getContext());
    }

    private void a(MediaAdView mediaAdView, ImageData imageData) {
        c(mediaAdView, imageData);
        if (this.aN != 2) {
            this.aN = 3;
            Context context = mediaAdView.getContext();
            gm gmVarC = c(mediaAdView);
            if (gmVarC == null) {
                gmVarC = new gl(context);
                mediaAdView.addView(gmVarC.getView(), new ViewGroup.LayoutParams(-1, -1));
            }
            Parcelable parcelable = this.aP;
            if (parcelable != null) {
                gmVarC.restoreState(parcelable);
            }
            gmVarC.getView().setClickable(this.aS);
            gmVarC.setupCards(this.aI.getNativeAdCards());
            gmVarC.setPromoCardSliderListener(this.aH);
            mediaAdView.setBackgroundColor(0);
            gmVarC.setVisibility(0);
        }
    }

    private void a(MediaAdView mediaAdView, boolean z, am.b bVar) {
        VideoData videoData;
        this.aN = 1;
        cf<VideoData> videoBanner = this.aI.getVideoBanner();
        if (videoBanner != null) {
            mediaAdView.setPlaceHolderDimension(videoBanner.getWidth(), videoBanner.getHeight());
            videoData = (VideoData) videoBanner.getMediaData();
        } else {
            videoData = null;
        }
        if (this.aO == null && videoData != null) {
            this.aN = 1;
            this.aO = new am(this.aI, videoBanner, videoData, this.useExoPlayer);
        }
        if (this.aO == null) {
            return;
        }
        mediaAdView.setOnClickListener(new View.OnClickListener() { // from class: com.my.target.an.6
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                an anVar = an.this;
                anVar.a(view, anVar.aO);
            }
        });
        this.aO.a(bVar);
        this.aO.c(z);
        this.aO.b(z);
        a(mediaAdView, this.aO);
    }

    private fm b(MediaAdView mediaAdView) {
        int childCount = mediaAdView.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = mediaAdView.getChildAt(i);
            if (childAt instanceof fm) {
                return (fm) childAt;
            }
        }
        return null;
    }

    private void b(IconAdView iconAdView) {
        iconAdView.setOnClickListener(null);
        ImageView imageView = iconAdView.getImageView();
        imageView.setImageBitmap(null);
        if (imageView instanceof gc) {
            ((gc) imageView).h(0, 0);
        }
        ImageData icon = this.aI.getIcon();
        if (icon != null) {
            ia.b(icon, imageView);
        }
    }

    private void b(MediaAdView mediaAdView, ImageData imageData) {
        c(mediaAdView, imageData);
        this.aN = 0;
        mediaAdView.getImageView().setVisibility(0);
        mediaAdView.getPlayButtonView().setVisibility(8);
        mediaAdView.getProgressBarView().setVisibility(8);
        if (this.aS) {
            mediaAdView.setOnClickListener(this.aH);
        }
    }

    private gm c(MediaAdView mediaAdView) {
        if (!this.aG) {
            return null;
        }
        for (int i = 0; i < mediaAdView.getChildCount(); i++) {
            KeyEvent.Callback childAt = mediaAdView.getChildAt(i);
            if (childAt instanceof gn) {
                return (gm) childAt;
            }
        }
        return null;
    }

    private void c(MediaAdView mediaAdView, ImageData imageData) {
        if (imageData == null) {
            mediaAdView.setPlaceHolderDimension(0, 0);
            return;
        }
        int width = imageData.getWidth();
        int height = imageData.getHeight();
        if (!this.aR && width > 0 && height > 0) {
            mediaAdView.setPlaceHolderDimension(width, height);
        } else {
            mediaAdView.setPlaceHolderDimension(16, 9);
            this.aR = true;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void d(MediaAdView mediaAdView) {
        ImageData image = this.aI.getImage();
        gc gcVar = (gc) mediaAdView.getImageView();
        if (image != null) {
            ia.b(image, gcVar);
        }
        mediaAdView.getProgressBarView().setVisibility(8);
        mediaAdView.getPlayButtonView().setVisibility(8);
        gcVar.setImageData(null);
        mediaAdView.setPlaceHolderDimension(0, 0);
        mediaAdView.setOnClickListener(null);
        mediaAdView.setBackgroundColor(MediaAdView.COLOR_PLACEHOLDER_GRAY);
        gm gmVarC = c(mediaAdView);
        if (gmVarC != 0) {
            this.aP = gmVarC.getState();
            gmVarC.dispose();
            ((View) gmVarC).setVisibility(8);
        }
        fm fmVarB = b(mediaAdView);
        if (fmVarB != null) {
            mediaAdView.removeView(fmVarB);
        }
    }

    private void d(MediaAdView mediaAdView, ImageData imageData) {
        gc gcVar = (gc) mediaAdView.getImageView();
        if (imageData == null) {
            gcVar.setImageBitmap(null);
            return;
        }
        Bitmap bitmap = imageData.getBitmap();
        if (bitmap != null) {
            gcVar.setImageBitmap(bitmap);
        } else {
            gcVar.setImageBitmap(null);
            ia.a(imageData, gcVar, new ia.a() { // from class: com.my.target.an.5
                @Override // com.my.target.ia.a
                public void i(boolean z) {
                    if (z) {
                        an.this.aH.ac();
                    }
                }
            });
        }
    }

    public int[] V() {
        MediaAdView mediaAdView;
        gm gmVarC;
        ig igVar = this.aT;
        if (igVar == null) {
            return null;
        }
        int i = this.aN;
        if (i == 2) {
            gn gnVarEK = igVar.eK();
            if (gnVarEK == null) {
                return null;
            }
            return gnVarEK.getVisibleCardNumbers();
        }
        if (i != 3 || (mediaAdView = igVar.getMediaAdView()) == null || (gmVarC = c(mediaAdView)) == null) {
            return null;
        }
        return gmVarC.getVisibleCardNumbers();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void W() {
        MediaAdView mediaAdView;
        this.aM = false;
        this.aN = 0;
        am amVar = this.aO;
        if (amVar != null) {
            amVar.unregister();
        }
        ig igVar = this.aT;
        if (igVar == null || (mediaAdView = igVar.getMediaAdView()) == null) {
            return;
        }
        ImageData image = this.aI.getImage();
        mediaAdView.setBackgroundColor(MediaAdView.COLOR_PLACEHOLDER_GRAY);
        gm gmVarC = c(mediaAdView);
        if (gmVarC != 0) {
            this.aP = gmVarC.getState();
            gmVarC.dispose();
            ((View) gmVarC).setVisibility(8);
        }
        c(mediaAdView, image);
        mediaAdView.getImageView().setVisibility(0);
        if (this.aS) {
            mediaAdView.setOnClickListener(this.aH);
        }
    }

    void X() {
        ig igVar;
        ig igVar2 = this.aT;
        Context context = igVar2 != null ? igVar2.getContext() : null;
        if (context != null) {
            this.aH.n(context);
        }
        if (this.aN == 1 || (igVar = this.aT) == null) {
            return;
        }
        igVar.eN();
    }

    void a(View view, am amVar) {
        ci content = this.aI.getContent();
        if (content != null) {
            a(view, content);
        } else {
            amVar.c(view);
        }
    }

    void a(View view, ci ciVar) {
        al alVarA = al.a(ciVar);
        alVarA.a(this.aH);
        alVarA.k(view.getContext());
    }

    public void a(View view, List<View> list, int i, MediaAdView mediaAdView) {
        if (!(view instanceof ViewGroup)) {
            ae.b("unable to register view for displaying NativeAd " + view + ", should be instance of ViewGroup");
            return;
        }
        if (this.aU) {
            ae.b("Registering ad was disabled by user");
            view.setVisibility(4);
            return;
        }
        view.setVisibility(0);
        ViewGroup viewGroup = (ViewGroup) view;
        ig igVarA = ig.a(viewGroup, list, mediaAdView, this.aH);
        this.aT = igVarA;
        MediaAdView mediaAdView2 = igVarA.getMediaAdView();
        gn gnVarEK = this.aT.eK();
        IconAdView iconAdViewEI = this.aT.eI();
        this.aS = this.aT.eL();
        if (iconAdViewEI == null) {
            ae.b("IconAdView component not found in ad view " + viewGroup.getClass().getName() + ". It will be required in future versions of sdk.");
        } else {
            il.fc();
        }
        if (mediaAdView2 == null) {
            ae.b("MediaAdView component not found in ad view " + viewGroup.getClass().getName() + ". It will be required in future versions of sdk.");
        } else {
            il.fb();
        }
        this.ab.a(this.aK);
        a(viewGroup);
        this.aJ.a(viewGroup, this.aT.getAdChoicesView(), new a(), i);
        if (this.aG && gnVarEK != null) {
            a(gnVarEK);
        } else if (mediaAdView2 != null) {
            a(mediaAdView2);
        }
        if (iconAdViewEI != null) {
            a(iconAdViewEI);
        }
        il.ad(viewGroup.getContext());
        if (Z() || this.aQ) {
            this.ab.m(viewGroup);
        }
    }

    void d(boolean z) {
        ViewGroup viewGroupEM;
        if (!z) {
            e(false);
            this.ab.fk();
            return;
        }
        ig igVar = this.aT;
        if (igVar == null || (viewGroupEM = igVar.eM()) == null) {
            return;
        }
        this.ab.m(viewGroupEM);
    }

    void e(boolean z) {
        am amVar = this.aO;
        if (amVar == null) {
            return;
        }
        if (z) {
            amVar.w();
        } else {
            amVar.x();
        }
    }

    void f(boolean z) {
        ig igVar = this.aT;
        if (igVar == null || igVar.eM() == null) {
            unregisterView();
        } else if (this.aN == 1) {
            e(z);
        }
    }

    public void unregisterView() {
        this.ab.fk();
        this.ab.a(null);
        Y();
        ig igVar = this.aT;
        if (igVar == null) {
            return;
        }
        IconAdView iconAdViewEI = igVar.eI();
        if (iconAdViewEI != null) {
            b(iconAdViewEI);
        }
        MediaAdView mediaAdView = this.aT.getMediaAdView();
        if (mediaAdView != null) {
            d(mediaAdView);
        }
        gn gnVarEK = this.aT.eK();
        if (gnVarEK != null) {
            gnVarEK.setPromoCardSliderListener(null);
            this.aP = gnVarEK.getState();
            gnVarEK.dispose();
        }
        ViewGroup viewGroupEM = this.aT.eM();
        if (viewGroupEM != null) {
            this.aJ.a(viewGroupEM);
            viewGroupEM.setVisibility(0);
        }
        this.aT.clearViews();
        this.aT = null;
    }
}
