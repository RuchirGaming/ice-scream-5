package com.adcolony.sdk;

import android.content.Context;
import android.net.Uri;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.iab.omid.library.adcolony.adsession.FriendlyObstructionPurpose;
import com.ironsource.sdk.controller.BannerJSAdapter;
import java.io.File;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public class AdColonyAdView extends FrameLayout {
    private c a;
    private AdColonyAdViewListener b;
    private AdColonyAdSize c;
    private String d;
    private String e;
    private String f;
    private String g;
    private ImageView h;
    private j0 i;
    private c0 j;
    private boolean k;
    private boolean l;
    private boolean m;
    private boolean n;
    private boolean o;
    private int p;
    private int q;
    private int r;
    private int s;
    private int t;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Context contextB = com.adcolony.sdk.a.b();
            if (contextB instanceof AdColonyAdViewActivity) {
                ((AdColonyAdViewActivity) contextB).b();
            }
            d dVarB = com.adcolony.sdk.a.c().b();
            dVarB.b().remove(AdColonyAdView.this.d);
            dVarB.a(AdColonyAdView.this.a);
            JSONObject jSONObjectB = x.b();
            x.a(jSONObjectB, "id", AdColonyAdView.this.d);
            new c0("AdSession.on_ad_view_destroyed", 1, jSONObjectB).d();
        }
    }

    class b implements View.OnClickListener {
        final /* synthetic */ Context a;

        b(Context context) {
            this.a = context;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Context context = this.a;
            if (context instanceof AdColonyAdViewActivity) {
                ((AdColonyAdViewActivity) context).b();
            }
        }
    }

    AdColonyAdView(Context context, c0 c0Var, AdColonyAdViewListener adColonyAdViewListener) {
        super(context);
        this.b = adColonyAdViewListener;
        this.e = adColonyAdViewListener.c();
        JSONObject jSONObjectB = c0Var.b();
        this.d = x.i(jSONObjectB, "id");
        this.f = x.i(jSONObjectB, "close_button_filepath");
        this.k = x.c(jSONObjectB, "trusted_demand_source");
        this.o = x.c(jSONObjectB, "close_button_snap_to_webview");
        this.s = x.e(jSONObjectB, "close_button_width");
        this.t = x.e(jSONObjectB, "close_button_height");
        this.a = com.adcolony.sdk.a.c().b().d().get(this.d);
        this.c = adColonyAdViewListener.a();
        setLayoutParams(new FrameLayout.LayoutParams(this.a.d(), this.a.b()));
        setBackgroundColor(0);
        addView(this.a);
    }

    boolean c() {
        return this.l;
    }

    void d() {
        if (this.i != null) {
            getWebView().h();
        }
    }

    public boolean destroy() {
        if (this.l) {
            new z.a().a("Ignoring duplicate call to destroy().").a(z.g);
            return false;
        }
        this.l = true;
        j0 j0Var = this.i;
        if (j0Var != null && j0Var.c() != null) {
            this.i.b();
        }
        s0.a(new a());
        return true;
    }

    public AdColonyAdSize getAdSize() {
        return this.c;
    }

    String getClickOverride() {
        return this.g;
    }

    c getContainer() {
        return this.a;
    }

    public AdColonyAdViewListener getListener() {
        return this.b;
    }

    j0 getOmidManager() {
        return this.i;
    }

    int getOrientation() {
        return this.p;
    }

    boolean getTrustedDemandSource() {
        return this.k;
    }

    boolean getUserInteraction() {
        return this.n;
    }

    u0 getWebView() {
        c cVar = this.a;
        if (cVar == null) {
            return null;
        }
        return cVar.n().get(2);
    }

    public String getZoneId() {
        return this.e;
    }

    void setClickOverride(String str) {
        this.g = str;
    }

    void setExpandMessage(c0 c0Var) {
        this.j = c0Var;
    }

    void setExpandedHeight(int i) {
        this.r = (int) (i * com.adcolony.sdk.a.c().j().n());
    }

    void setExpandedWidth(int i) {
        this.q = (int) (i * com.adcolony.sdk.a.c().j().n());
    }

    public void setListener(AdColonyAdViewListener adColonyAdViewListener) {
        this.b = adColonyAdViewListener;
    }

    void setNoCloseButton(boolean z) {
        this.m = this.k && z;
    }

    void setOmidManager(j0 j0Var) {
        this.i = j0Var;
    }

    void setOrientation(int i) {
        this.p = i;
    }

    void setUserInteraction(boolean z) {
        this.n = z;
    }

    void a() {
        if (this.k || this.n) {
            float fN = com.adcolony.sdk.a.c().j().n();
            this.a.setLayoutParams(new FrameLayout.LayoutParams((int) (this.c.getWidth() * fN), (int) (this.c.getHeight() * fN)));
            u0 webView = getWebView();
            if (webView != null) {
                c0 c0Var = new c0("WebView.set_bounds", 0);
                JSONObject jSONObjectB = x.b();
                x.b(jSONObjectB, "x", webView.r());
                x.b(jSONObjectB, "y", webView.s());
                x.b(jSONObjectB, "width", webView.q());
                x.b(jSONObjectB, "height", webView.p());
                c0Var.b(jSONObjectB);
                webView.a(c0Var);
                JSONObject jSONObjectB2 = x.b();
                x.a(jSONObjectB2, "ad_session_id", this.d);
                new c0("MRAID.on_close", this.a.k(), jSONObjectB2).d();
            }
            ImageView imageView = this.h;
            if (imageView != null) {
                this.a.removeView(imageView);
                this.a.a(this.h);
            }
            addView(this.a);
            AdColonyAdViewListener adColonyAdViewListener = this.b;
            if (adColonyAdViewListener != null) {
                adColonyAdViewListener.onClosed(this);
            }
        }
    }

    boolean b() {
        if (!this.k && !this.n) {
            if (this.j != null) {
                JSONObject jSONObjectB = x.b();
                x.b(jSONObjectB, BannerJSAdapter.SUCCESS, false);
                this.j.a(jSONObjectB).d();
                this.j = null;
            }
            return false;
        }
        n nVarJ = com.adcolony.sdk.a.c().j();
        int iS = nVarJ.s();
        int iR = nVarJ.r();
        int i = this.q;
        if (i <= 0) {
            i = iS;
        }
        int i2 = this.r;
        if (i2 <= 0) {
            i2 = iR;
        }
        int i3 = (iS - i) / 2;
        int i4 = (iR - i2) / 2;
        this.a.setLayoutParams(new FrameLayout.LayoutParams(iS, iR));
        u0 webView = getWebView();
        if (webView != null) {
            c0 c0Var = new c0("WebView.set_bounds", 0);
            JSONObject jSONObjectB2 = x.b();
            x.b(jSONObjectB2, "x", i3);
            x.b(jSONObjectB2, "y", i4);
            x.b(jSONObjectB2, "width", i);
            x.b(jSONObjectB2, "height", i2);
            c0Var.b(jSONObjectB2);
            webView.a(c0Var);
            float fN = nVarJ.n();
            JSONObject jSONObjectB3 = x.b();
            x.b(jSONObjectB3, "app_orientation", s0.d(s0.e()));
            x.b(jSONObjectB3, "width", (int) (i / fN));
            x.b(jSONObjectB3, "height", (int) (i2 / fN));
            x.b(jSONObjectB3, "x", s0.a(webView));
            x.b(jSONObjectB3, "y", s0.b(webView));
            x.a(jSONObjectB3, "ad_session_id", this.d);
            new c0("MRAID.on_size_change", this.a.k(), jSONObjectB3).d();
        }
        ImageView imageView = this.h;
        if (imageView != null) {
            this.a.removeView(imageView);
        }
        Context contextB = com.adcolony.sdk.a.b();
        if (contextB != null && !this.m && webView != null) {
            float fN2 = com.adcolony.sdk.a.c().j().n();
            int i5 = (int) (this.s * fN2);
            int i6 = (int) (this.t * fN2);
            if (this.o) {
                iS = webView.n() + webView.m();
            }
            int iO = this.o ? webView.o() : 0;
            ImageView imageView2 = new ImageView(contextB.getApplicationContext());
            this.h = imageView2;
            imageView2.setImageURI(Uri.fromFile(new File(this.f)));
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i5, i6);
            layoutParams.setMargins(iS - i5, iO, 0, 0);
            this.h.setOnClickListener(new b(contextB));
            this.a.addView(this.h, layoutParams);
            this.a.a(this.h, FriendlyObstructionPurpose.CLOSE_AD);
        }
        if (this.j != null) {
            JSONObject jSONObjectB4 = x.b();
            x.b(jSONObjectB4, BannerJSAdapter.SUCCESS, true);
            this.j.a(jSONObjectB4).d();
            this.j = null;
        }
        return true;
    }
}
