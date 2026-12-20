package com.bytedance.sdk.openadsdk.core.b;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.sdk.openadsdk.TTDrawFeedAd;
import com.bytedance.sdk.openadsdk.core.e.i;
import com.bytedance.sdk.openadsdk.core.n;
import com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeVideoTsView;
import com.bytedance.sdk.openadsdk.core.y;
import com.bytedance.sdk.openadsdk.utils.ag;
import com.bytedance.sdk.openadsdk.utils.q;
import com.bytedance.sdk.openadsdk.utils.t;
import com.tapjoy.TJAdUnitConstants;

/* JADX INFO: compiled from: ClickCreativeListener.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public class a extends b {
    private boolean A;
    private TTDrawFeedAd.DrawVideoListener B;
    private int C;
    private boolean a;
    private boolean z;

    public boolean b() {
        return false;
    }

    public boolean c() {
        return false;
    }

    public void a(TTDrawFeedAd.DrawVideoListener drawVideoListener) {
        this.B = drawVideoListener;
    }

    public a(Context context, i iVar, String str, int i) {
        super(context, iVar, str, i);
        this.a = true;
        this.z = false;
        this.A = false;
    }

    public void a(boolean z) {
        this.a = z;
    }

    public void b(boolean z) {
        this.z = z;
    }

    /* JADX WARN: Code duplicated, block: B:62:0x0158  */
    /* JADX WARN: Code duplicated, block: B:64:0x015c  */
    /* JADX WARN: Code duplicated, block: B:66:0x0160  */
    /* JADX WARN: Code duplicated, block: B:69:0x018f  */
    @Override // com.bytedance.sdk.openadsdk.core.b.b, com.bytedance.sdk.openadsdk.core.b.c
    public void a(View view, int i, int i2, int i3, int i4) {
        boolean zA;
        TTDrawFeedAd.DrawVideoListener drawVideoListener;
        if (a(2)) {
            return;
        }
        if (g() && c(view) && !this.A) {
            q.b("ClickCreativeListener", "Intercept the native video view , Select the normal click event.....");
            super.a(view, i, i2, i3, i4);
            return;
        }
        q.b("ClickCreativeListener", "Select creative area click event.....");
        if (this.b == null) {
            this.b = n.a();
        }
        if (this.b == null) {
            return;
        }
        this.h = a(i, i2, i3, i4, this.u, this.v, this.f == null ? null : this.f.get(), this.g == null ? null : this.g.get(), d());
        int iD = this.c.D();
        if (iD == 2 || iD == 3) {
            if (iD == 3) {
                String strG = this.c.G();
                if (!TextUtils.isEmpty(strG) && strG.contains("play.google.com/store/apps/details?id=")) {
                    if (com.a.a.a.a.a.b.b(this.b, strG.substring(strG.indexOf("?id=") + 4))) {
                        if (this.a) {
                            com.bytedance.sdk.openadsdk.d.e.a(this.b, TJAdUnitConstants.String.CLICK, this.c, this.h, this.d, true, this.n);
                        }
                    } else {
                        if (this.j == null) {
                            com.bytedance.sdk.openadsdk.d.e.a(this.b, "click_button", this.c, this.h, this.d, true, this.n);
                        } else {
                            com.bytedance.sdk.openadsdk.d.e.a(this.b, "click_button", this.c, this.h, this.d, true, this.n);
                        }
                        y.a(true);
                        zA = y.a(this.b, this.c, this.e, this.j, this.o, ag.a(this.e), this.m, true);
                        if (this.a) {
                            com.bytedance.sdk.openadsdk.d.e.a(this.b, TJAdUnitConstants.String.CLICK, this.c, this.h, this.d, zA, this.n);
                        }
                    }
                } else {
                    if (this.j == null || this.z) {
                        com.bytedance.sdk.openadsdk.d.e.a(this.b, "click_button", this.c, this.h, this.d, true, this.n);
                    }
                    y.a(true);
                    zA = y.a(this.b, this.c, this.e, this.j, this.o, ag.a(this.e), this.m, true);
                    if (this.a) {
                        com.bytedance.sdk.openadsdk.d.e.a(this.b, TJAdUnitConstants.String.CLICK, this.c, this.h, this.d, zA, this.n);
                    }
                }
            } else {
                if (this.j == null) {
                    com.bytedance.sdk.openadsdk.d.e.a(this.b, "click_button", this.c, this.h, this.d, true, this.n);
                } else {
                    com.bytedance.sdk.openadsdk.d.e.a(this.b, "click_button", this.c, this.h, this.d, true, this.n);
                }
                y.a(true);
                zA = y.a(this.b, this.c, this.e, this.j, this.o, ag.a(this.e), this.m, true);
                if (this.a) {
                    com.bytedance.sdk.openadsdk.d.e.a(this.b, TJAdUnitConstants.String.CLICK, this.c, this.h, this.d, zA, this.n);
                }
            }
        } else if (iD != 4) {
            if (iD != 5) {
                iD = -1;
            } else {
                String strB = b(this.d);
                if (!TextUtils.isEmpty(strB)) {
                    com.bytedance.sdk.openadsdk.d.e.a(this.b, "click_call", this.c, this.h, strB, true, this.n);
                }
                com.bytedance.sdk.openadsdk.d.e.a(this.b, TJAdUnitConstants.String.CLICK, this.c, this.h, this.d, ag.d(view.getContext(), this.c.I()), this.n);
            }
        } else if (this.c.w() && (this.j != null || this.o != null)) {
            boolean zA2 = y.a(this.b, this.c, this.e, this.j, this.o, this.d, this.m, true);
            if (this.a) {
                com.bytedance.sdk.openadsdk.d.e.a(this.b, TJAdUnitConstants.String.CLICK, this.c, this.h, this.d, zA2, this.n);
            }
        } else if (this.m != null) {
            this.m.d();
            if (this.a) {
                com.bytedance.sdk.openadsdk.d.e.a(this.b, TJAdUnitConstants.String.CLICK, this.c, this.h, this.d, true, this.n);
            }
        }
        if (this.i != null) {
            this.i.a(view, iD);
        }
        if (!ag.b(this.c) || (drawVideoListener = this.B) == null) {
            return;
        }
        drawVideoListener.onClick();
    }

    protected boolean a() {
        if (this.c == null) {
            return true;
        }
        int iC = n.h().c(ag.d(this.c.S()));
        if (iC == 1) {
            return t.d(this.b);
        }
        if (iC == 2) {
            return t.e(this.b) || t.d(this.b) || t.f(this.b);
        }
        if (iC != 3) {
            return iC != 5 || t.d(this.b) || t.f(this.b);
        }
        return false;
    }

    private boolean e() {
        return i.e(this.c) && this.c.h() == 1;
    }

    private boolean c(View view) {
        if (view == null) {
            return false;
        }
        if (view instanceof NativeVideoTsView) {
            q.c("ClickCreativeListener", "NativeVideoTsView....");
            return true;
        }
        if (view.getId() == com.bytedance.sdk.openadsdk.utils.y.e(this.b, "tt_video_ad_cover_center_layout") || view.getId() == com.bytedance.sdk.openadsdk.utils.y.e(this.b, "tt_video_ad_logo_image") || view.getId() == com.bytedance.sdk.openadsdk.utils.y.e(this.b, "tt_video_btn_ad_image_tv") || view.getId() == com.bytedance.sdk.openadsdk.utils.y.e(this.b, "tt_video_ad_name") || view.getId() == com.bytedance.sdk.openadsdk.utils.y.e(this.b, "tt_video_ad_button")) {
            q.c("ClickCreativeListener", "tt_video_ad_cover_center_layout....");
            return true;
        }
        if (view.getId() == com.bytedance.sdk.openadsdk.utils.y.e(this.b, "tt_root_view") || view.getId() == com.bytedance.sdk.openadsdk.utils.y.e(this.b, "tt_video_play")) {
            q.c("ClickCreativeListener", "tt_root_view....");
            return true;
        }
        if (!(view instanceof ViewGroup)) {
            return false;
        }
        int i = 0;
        while (true) {
            ViewGroup viewGroup = (ViewGroup) view;
            if (i >= viewGroup.getChildCount()) {
                return false;
            }
            if (c(viewGroup.getChildAt(i))) {
                return true;
            }
            i++;
        }
    }

    private boolean f() {
        return this instanceof com.bytedance.sdk.openadsdk.core.nativeexpress.d;
    }

    private boolean g() {
        if (this.c == null || f()) {
            return false;
        }
        if (this.c.T() != 5 && this.c.T() != 15) {
            return false;
        }
        if (this.C == 0) {
            this.C = ag.c(this.c.S());
        }
        StringBuilder sb = new StringBuilder();
        sb.append("!isViewVisibility()=");
        sb.append(!b());
        sb.append(",isAutoPlay()=");
        sb.append(a());
        sb.append(",!isCoverPageVisibility()=");
        sb.append(!c());
        q.b("ClickCreativeListener", sb.toString());
        if (this.C == 5 && e() && a() && !b() && !c()) {
            return false;
        }
        int i = this.C;
        return i == 1 || i == 2 || i == 5;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:23:0x0049  */
    private String b(String str) {
        byte b;
        switch (str) {
            case "banner_ad":
                b = 2;
                break;
            case "embeded_ad":
                b = 0;
                break;
            case "splash_ad":
                b = 5;
                break;
            case "interaction":
                b = 4;
                break;
            case "draw_ad":
                b = 1;
                break;
            case "slide_banner_ad":
                b = 3;
                break;
            default:
                b = -1;
                break;
        }
        if (b == 0 || b == 1) {
            return "feed_call";
        }
        if (b == 2 || b == 3) {
            return "banner_call";
        }
        if (b != 4) {
            return b != 5 ? "" : "splash_ad";
        }
        return "interaction_call";
    }

    public void c(boolean z) {
        this.A = z;
    }
}
