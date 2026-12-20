package com.my.target;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.my.target.common.models.ImageData;
import com.my.target.nativeads.views.IconAdView;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class ao {
    private final cg aI;
    private final ak aJ;
    private final iq.b aK = new iq.b() { // from class: com.my.target.ao.1
        @Override // com.my.target.iq.b
        public void aa() {
            ao.this.X();
        }
    };
    private final gh.a aL = new gh.a() { // from class: com.my.target.ao.2
        @Override // com.my.target.gh.a
        public void h(boolean z) {
            ao.this.d(z);
        }
    };
    private boolean aQ;
    private ig aT;
    private boolean aU;
    private final b aY;
    private final iq ab;

    public class a implements ag.b {
        public a() {
        }

        @Override // com.my.target.ag.b
        public void i(Context context) {
            im.a(ao.this.aI.getStatHolder().K("closedByUser"), context);
            ViewGroup viewGroupEM = ao.this.aT != null ? ao.this.aT.eM() : null;
            ao.this.ab.fk();
            ao.this.ab.a(null);
            ao.this.aU = true;
            if (viewGroupEM != null) {
                viewGroupEM.setVisibility(4);
            }
        }
    }

    public interface b extends View.OnClickListener {
        void ab();

        void n(Context context);
    }

    private ao(cg cgVar, b bVar) {
        this.aY = bVar;
        this.aI = cgVar;
        this.aJ = ak.b(cgVar.getAdChoices());
        this.ab = iq.a(cgVar.getViewability(), cgVar.getStatHolder(), true);
    }

    private boolean Z() {
        gh ghVarEJ;
        ig igVar = this.aT;
        if (igVar == null || (ghVarEJ = igVar.eJ()) == null) {
            return false;
        }
        return ghVarEJ.eg();
    }

    public static ao a(cg cgVar, b bVar) {
        return new ao(cgVar, bVar);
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
                ia.a(icon, imageView, new ia.a() { // from class: com.my.target.ao.3
                    @Override // com.my.target.ia.a
                    public void i(boolean z) {
                        if (z) {
                            ao.this.aY.ab();
                        }
                    }
                });
            } else {
                imageView.setImageBitmap(bitmap);
            }
        }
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

    void X() {
        ig igVar = this.aT;
        Context context = igVar != null ? igVar.getContext() : null;
        if (context != null) {
            this.aY.n(context);
        }
        ig igVar2 = this.aT;
        if (igVar2 == null) {
            return;
        }
        igVar2.eN();
    }

    void d(boolean z) {
        ViewGroup viewGroupEM;
        if (!z) {
            this.ab.fk();
            return;
        }
        ig igVar = this.aT;
        if (igVar == null || (viewGroupEM = igVar.eM()) == null) {
            return;
        }
        this.ab.m(viewGroupEM);
    }

    public void registerView(View view, List<View> list, int i) {
        if (this.aU) {
            ae.b("Registering ad was disabled by user");
            view.setVisibility(4);
            return;
        }
        view.setVisibility(0);
        if (!(view instanceof ViewGroup)) {
            ae.b("unable to register view for displaying NativeBannerAd " + view + ", should be instance of ViewGroup");
            return;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        ig igVarA = ig.a(viewGroup, list, this.aY);
        this.aT = igVarA;
        IconAdView iconAdViewEI = igVarA.eI();
        if (iconAdViewEI == null) {
            ae.b("IconAdView component not found in ad view  " + viewGroup + ". It's required");
            return;
        }
        il.fc();
        a(iconAdViewEI);
        this.ab.a(this.aK);
        a(viewGroup);
        this.aJ.a(viewGroup, this.aT.getAdChoicesView(), new a(), i);
        if (Z() || this.aQ) {
            this.ab.m(viewGroup);
        }
    }

    public void unregisterView() {
        this.ab.fk();
        this.ab.a(null);
        ig igVar = this.aT;
        if (igVar == null) {
            return;
        }
        IconAdView iconAdViewEI = igVar.eI();
        if (iconAdViewEI != null) {
            b(iconAdViewEI);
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
