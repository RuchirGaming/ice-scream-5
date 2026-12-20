package com.bytedance.sdk.openadsdk.component.reward.view;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity;
import com.bytedance.sdk.openadsdk.core.b.e;
import com.bytedance.sdk.openadsdk.core.e.g;
import com.bytedance.sdk.openadsdk.core.e.i;
import com.bytedance.sdk.openadsdk.core.nativeexpress.BackupView;
import com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeVideoTsView;
import com.bytedance.sdk.openadsdk.core.widget.TTRoundRectImageView;
import com.bytedance.sdk.openadsdk.utils.ag;
import com.bytedance.sdk.openadsdk.utils.ah;
import com.bytedance.sdk.openadsdk.utils.y;

/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public class FullInteractionStyleView extends BackupView {
    private float l;
    private boolean m;
    private int n;
    private int o;
    private int p;
    private View q;
    private View r;
    private FrameLayout s;
    private e t;

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.BackupView
    protected void a(int i, g gVar) {
    }

    public FullInteractionStyleView(Context context, String str) {
        super(context, str);
        this.p = 1;
        this.a = context;
    }

    public void a(i iVar, float f, int i, int i2, int i3) {
        this.l = f;
        this.p = i;
        this.b = iVar;
        this.e = "fullscreen_interstitial_ad";
        this.n = i2;
        this.o = i3;
        a(this.h);
        b();
    }

    private void b() {
        this.f = ah.d(this.a, this.n);
        this.g = ah.d(this.a, this.o);
        int i = (int) (this.l * 1000.0f);
        if (this.p == 1) {
            if (i == 666) {
                e();
                return;
            }
            if (i == 1000) {
                c();
                return;
            }
            if (i == 1500) {
                k();
                return;
            } else if (i == 1777) {
                m();
                return;
            } else {
                a(0.562f);
                l();
                return;
            }
        }
        if (i == 562) {
            i();
            return;
        }
        if (i == 666) {
            g();
            return;
        }
        if (i == 1000) {
            c();
        } else if (i == 1500) {
            h();
        } else {
            a(1.777f);
            j();
        }
    }

    private void c() {
        this.q = LayoutInflater.from(this.a).inflate(y.f(this.a, "tt_interaction_style_1_1"), (ViewGroup) this, true);
        d();
        f();
    }

    private void d() {
        this.s = (FrameLayout) this.q.findViewById(y.e(this.a, "tt_ad_container"));
        ImageView imageView = (ImageView) this.q.findViewById(y.e(this.a, "tt_full_img"));
        TTRoundRectImageView tTRoundRectImageView = (TTRoundRectImageView) this.q.findViewById(y.e(this.a, "tt_full_ad_icon"));
        TextView textView = (TextView) this.q.findViewById(y.e(this.a, "tt_full_ad_app_name"));
        TextView textView2 = (TextView) this.q.findViewById(y.e(this.a, "tt_full_ad_download"));
        LinearLayout linearLayout = (LinearLayout) this.q.findViewById(y.e(this.a, "tt_ad_logo_layout"));
        if (!TextUtils.isEmpty(this.b.O())) {
            textView2.setText(this.b.O());
        }
        a(this.s, imageView);
        com.bytedance.sdk.openadsdk.j.e.c().a(this.b.E().a(), tTRoundRectImageView);
        textView.setText(getTitle());
        b(this.s);
        b(imageView);
        b(tTRoundRectImageView);
        b(textView);
        b(textView2);
        linearLayout.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.view.FullInteractionStyleView.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                try {
                    TTWebsiteActivity.a(FullInteractionStyleView.this.a, FullInteractionStyleView.this.b, FullInteractionStyleView.this.e);
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
        });
    }

    private void e() {
        this.q = LayoutInflater.from(this.a).inflate(y.f(this.a, "tt_interaction_style_2_3"), (ViewGroup) this, true);
        d();
        f();
    }

    private void f() {
        TextView textView = (TextView) this.q.findViewById(y.e(this.a, "tt_full_ad_desc"));
        if (textView != null) {
            textView.setText(getDescription());
            b(textView);
        }
    }

    private void g() {
        this.q = LayoutInflater.from(this.a).inflate(y.f(this.a, "tt_interaction_style_2_3_h"), (ViewGroup) this, true);
        d();
        f();
    }

    private void h() {
        this.q = LayoutInflater.from(this.a).inflate(y.f(this.a, "tt_interaction_style_3_2_h"), (ViewGroup) this, true);
        d();
    }

    private void i() {
        this.q = LayoutInflater.from(this.a).inflate(y.f(this.a, "tt_interaction_style_9_16_h"), (ViewGroup) this, true);
        d();
        f();
    }

    private void j() {
        this.q = LayoutInflater.from(this.a).inflate(y.f(this.a, "tt_interaction_style_16_9_h"), (ViewGroup) this, true);
        d();
    }

    private void k() {
        View viewInflate = LayoutInflater.from(this.a).inflate(y.f(this.a, "tt_interaction_style_3_2"), (ViewGroup) this, true);
        this.q = viewInflate;
        this.s = (FrameLayout) viewInflate.findViewById(y.e(this.a, "tt_ad_container"));
        ImageView imageView = (ImageView) this.q.findViewById(y.e(this.a, "tt_bu_img"));
        TextView textView = (TextView) this.q.findViewById(y.e(this.a, "tt_bu_desc"));
        LinearLayout linearLayout = (LinearLayout) this.q.findViewById(y.e(this.a, "tt_ad_logo_layout"));
        a(this.s, imageView);
        textView.setText(getDescription());
        b(this.s);
        b(imageView);
        b(textView);
        linearLayout.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.view.FullInteractionStyleView.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                try {
                    TTWebsiteActivity.a(FullInteractionStyleView.this.a, FullInteractionStyleView.this.b, FullInteractionStyleView.this.e);
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
        });
    }

    private void a(FrameLayout frameLayout, ImageView imageView) {
        if (this.b == null) {
            return;
        }
        int iT = this.b.T();
        boolean z = iT == 5 || iT == 15 || iT == 50;
        if (this.b.B() != null && z) {
            ah.a((View) imageView, 8);
            ah.a((View) frameLayout, 0);
        } else {
            a(imageView);
            ah.a((View) imageView, 0);
            ah.a((View) frameLayout, 8);
        }
    }

    private void a(ImageView imageView) {
        if (this.b == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.j.e.c().a(this.b.H().get(0).a(), imageView);
    }

    private void l() {
        this.q = LayoutInflater.from(this.a).inflate(y.f(this.a, "tt_interaction_style_9_16_v"), (ViewGroup) this, true);
        d();
    }

    private void m() {
        this.q = LayoutInflater.from(this.a).inflate(y.f(this.a, "tt_interaction_style_16_9_v"), (ViewGroup) this, true);
        d();
        f();
    }

    private void b(View view) {
        if (view == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.b.a aVar = this.t;
        if (aVar == null) {
            aVar = new com.bytedance.sdk.openadsdk.core.b.a(this.a, this.b, this.e, ag.a(this.e));
            aVar.a(a(this.b, this.a));
        }
        view.setOnTouchListener(aVar);
        view.setOnClickListener(aVar);
    }

    private com.a.a.a.a.a.c a(i iVar, Context context) {
        if (iVar != null && iVar.D() == 4) {
            return new com.a.a.a.a.a.b(context, iVar, this.e);
        }
        return null;
    }

    public View getInteractionStyleRootView() {
        return this.q;
    }

    public void setIsMute(boolean z) {
        this.m = z;
        View view = this.r;
        if (view != null && (view instanceof NativeVideoTsView)) {
            ((NativeVideoTsView) view).setIsQuiet(z);
        }
    }

    public FrameLayout getVideoContainer() {
        return this.s;
    }

    public void setDownloadListener(e eVar) {
        this.t = eVar;
    }

    private float getHeightDp() {
        return ah.c(this.a, ah.h(this.a));
    }

    private float getWidthDp() {
        return ah.c(this.a, ah.i(this.a));
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0078  */
    private void a(float f) {
        float fMin;
        float fMax;
        int iMax;
        int iMax2;
        float heightDp = getHeightDp();
        float widthDp = getWidthDp();
        if (this.p == 2) {
            fMin = Math.max(heightDp, widthDp);
            fMax = Math.min(heightDp, widthDp);
        } else {
            fMin = Math.min(heightDp, widthDp);
            fMax = Math.max(heightDp, widthDp);
        }
        if (this.p != 2 && ah.b((Activity) this.a)) {
            fMax -= ah.c(this.a, ah.j(this.a));
        }
        int i = 20;
        int i2 = 0;
        if (this.p != 2) {
            if (f == 0.0f || f == 100.0f) {
                iMax2 = 0;
                iMax = 0;
                i = 0;
            } else {
                float f2 = 20;
                iMax2 = (int) Math.max((fMax - (((fMin - f2) - f2) / f)) / 2.0f, 0.0f);
                i = iMax2;
                iMax = 20;
                i2 = 20;
            }
        } else if (f == 0.0f || f == 100.0f) {
            iMax2 = 0;
            iMax = 0;
            i = 0;
        } else {
            float f3 = 20;
            iMax = (int) Math.max((fMin - (((fMax - f3) - f3) * f)) / 2.0f, 0.0f);
            i2 = iMax;
            iMax2 = 20;
        }
        ((Activity) this.a).getWindow().getDecorView().setPadding(ah.d(this.a, i2), ah.d(this.a, i), ah.d(this.a, iMax), ah.d(this.a, iMax2));
    }
}
