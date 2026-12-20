package com.bytedance.sdk.openadsdk.core.bannerexpress;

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
import com.bytedance.sdk.openadsdk.core.e.g;
import com.bytedance.sdk.openadsdk.core.nativeexpress.BackupView;
import com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView;
import com.bytedance.sdk.openadsdk.core.nativeexpress.i;
import com.bytedance.sdk.openadsdk.core.widget.RatioFrameLayout;
import com.bytedance.sdk.openadsdk.core.widget.RatioImageView;
import com.bytedance.sdk.openadsdk.core.widget.TTRatingBar;
import com.bytedance.sdk.openadsdk.j.e;
import com.bytedance.sdk.openadsdk.utils.ah;
import com.bytedance.sdk.openadsdk.utils.y;
import java.util.Locale;

/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public class BannerExpressBackupView extends BackupView {
    private static i[] l = {new i(1, 6.4f, 320, 50), new i(4, 1.2f, 300, 250)};
    private View m;
    private NativeExpressView n;
    private com.a.a.a.a.a.c o;
    private int p;

    public BannerExpressBackupView(Context context) {
        super(context);
        this.p = 1;
        this.a = context;
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.BackupView
    protected void a(int i, g gVar) {
        NativeExpressView nativeExpressView = this.n;
        if (nativeExpressView != null) {
            nativeExpressView.a(i, gVar);
        }
    }

    void a(com.bytedance.sdk.openadsdk.core.e.i iVar, NativeExpressView nativeExpressView, com.a.a.a.a.a.c cVar) {
        setBackgroundColor(-1);
        this.b = iVar;
        this.n = nativeExpressView;
        this.o = cVar;
        this.e = "banner_ad";
        this.n.addView(this, new ViewGroup.LayoutParams(-2, -2));
        b();
    }

    private void b() {
        i iVarA = a(this.n.getExpectExpressWidth(), this.n.getExpectExpressHeight());
        if (this.n.getExpectExpressWidth() > 0 && this.n.getExpectExpressHeight() > 0) {
            this.f = ah.d(this.a, this.n.getExpectExpressWidth());
            this.g = ah.d(this.a, this.n.getExpectExpressHeight());
        } else {
            this.f = ah.c(this.a);
            this.g = Float.valueOf(this.f / iVarA.b).intValue();
        }
        if (this.f > 0 && this.f > ah.c(this.a)) {
            float fC = ah.c(this.a) / this.f;
            this.f = ah.c(this.a);
            this.g = Float.valueOf(this.g * fC).intValue();
        }
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new ViewGroup.LayoutParams(this.f, this.g);
        }
        layoutParams.width = this.f;
        layoutParams.height = this.g;
        if (layoutParams instanceof FrameLayout.LayoutParams) {
            ((FrameLayout.LayoutParams) layoutParams).gravity = 17;
        }
        setLayoutParams(layoutParams);
        if (iVarA.a == 1) {
            c();
        } else if (iVarA.a == 4) {
            d();
        } else {
            d();
        }
    }

    private void a(ImageView imageView) {
        e.c().a(this.b.H().get(0).a(), imageView);
    }

    private void c() {
        float fD = (this.g * 1.0f) / ah.d(this.a, 50.0f);
        if ((this.g * 1.0f) / this.f > 0.21875f) {
            fD = (this.f * 1.0f) / ah.d(this.a, 320.0f);
        }
        View viewInflate = LayoutInflater.from(this.a).inflate(y.f(this.a, "tt_backup_banner_layout1"), (ViewGroup) this, true);
        this.m = viewInflate;
        View viewFindViewById = viewInflate.findViewById(y.e(this.a, "tt_bu_close"));
        ImageView imageView = (ImageView) this.m.findViewById(y.e(this.a, "tt_bu_icon"));
        TextView textView = (TextView) this.m.findViewById(y.e(this.a, "tt_bu_title"));
        TextView textView2 = (TextView) this.m.findViewById(y.e(this.a, "tt_bu_score"));
        TTRatingBar tTRatingBar = (TTRatingBar) this.m.findViewById(y.e(this.a, "tt_bu_score_bar"));
        TextView textView3 = (TextView) this.m.findViewById(y.e(this.a, "tt_bu_download"));
        textView.setTextSize(2, ah.a(this.a, textView.getTextSize()) * fD);
        textView2.setTextSize(2, ah.a(this.a, textView2.getTextSize()) * fD);
        textView3.setTextSize(2, ah.a(this.a, textView3.getTextSize()) * fD);
        View viewFindViewById2 = this.m.findViewById(y.e(this.a, "tt_backup_logoLayout"));
        if (viewFindViewById2 != null) {
            viewFindViewById2.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.bannerexpress.BannerExpressBackupView.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    TTWebsiteActivity.a(BannerExpressBackupView.this.a, BannerExpressBackupView.this.b, BannerExpressBackupView.this.e);
                }
            });
        }
        viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.bannerexpress.BannerExpressBackupView.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                BannerExpressBackupView.this.a();
            }
        });
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.width = (int) (ah.d(this.a, 45.0f) * fD);
            layoutParams.height = (int) (ah.d(this.a, 45.0f) * fD);
        }
        e.c().a(this.b.E().a(), imageView);
        textView.setText(getTitle());
        if (!TextUtils.isEmpty(this.b.O())) {
            textView3.setText(this.b.O());
        } else {
            textView3.setVisibility(8);
        }
        int iD = this.b.Q() != null ? this.b.Q().d() : 4;
        textView2.setText(String.format(Locale.getDefault(), "%.1f", Float.valueOf(iD)));
        tTRatingBar.setStarEmptyNum(1);
        tTRatingBar.setStarFillNum(iD);
        tTRatingBar.setStarImageWidth(ah.d(this.a, 15.0f) * fD);
        tTRatingBar.setStarImageHeight(ah.d(this.a, 14.0f) * fD);
        tTRatingBar.setStarImagePadding(ah.d(this.a, 4.0f));
        tTRatingBar.a();
        a((View) this, true);
        a((View) textView3, true);
    }

    private void d() {
        if (this.b != null) {
            int iT = this.b.T();
            float fD = (this.g * 1.0f) / ah.d(this.a, 250.0f);
            if (this.b.B() == null) {
                View viewInflate = LayoutInflater.from(this.a).inflate(y.f(this.a, "tt_backup_banner_layout4"), (ViewGroup) this, true);
                this.m = viewInflate;
                View viewFindViewById = viewInflate.findViewById(y.e(this.a, "tt_bu_close"));
                RatioImageView ratioImageView = (RatioImageView) this.m.findViewById(y.e(this.a, "ratio_image_view"));
                ImageView imageView = (ImageView) this.m.findViewById(y.e(this.a, "tt_bu_icon"));
                TextView textView = (TextView) this.m.findViewById(y.e(this.a, "tt_bu_title"));
                TextView textView2 = (TextView) this.m.findViewById(y.e(this.a, "tt_bu_desc"));
                TextView textView3 = (TextView) this.m.findViewById(y.e(this.a, "tt_bu_name"));
                TextView textView4 = (TextView) this.m.findViewById(y.e(this.a, "tt_bu_download"));
                FrameLayout frameLayout = (FrameLayout) this.m.findViewById(y.e(this.a, "tt_image_layout"));
                LinearLayout linearLayout = (LinearLayout) this.m.findViewById(y.e(this.a, "tt_bu_total_title"));
                ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
                if (layoutParams != null) {
                    layoutParams.width = (int) (ah.d(this.a, 45.0f) * fD);
                    layoutParams.height = (int) (ah.d(this.a, 45.0f) * fD);
                }
                textView.setTextSize(2, ah.a(this.a, textView.getTextSize()) * fD);
                textView2.setTextSize(2, ah.a(this.a, textView2.getTextSize()) * fD);
                textView3.setTextSize(2, ah.a(this.a, textView3.getTextSize()) * fD);
                textView4.setTextSize(2, ah.a(this.a, textView4.getTextSize()) * fD);
                try {
                    FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) linearLayout.getLayoutParams();
                    float f = fD - 1.0f;
                    if (f > 0.0f) {
                        layoutParams2.topMargin = ah.d(this.a, f * 8.0f);
                    }
                    ((LinearLayout.LayoutParams) textView4.getLayoutParams()).setMargins(0, (int) (ah.d(this.a, 16.0f) * fD), 0, 0);
                } catch (Throwable unused) {
                }
                View viewFindViewById2 = this.m.findViewById(y.e(this.a, "tt_backup_logoLayout"));
                if (viewFindViewById2 != null) {
                    viewFindViewById2.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.bannerexpress.BannerExpressBackupView.4
                        @Override // android.view.View.OnClickListener
                        public void onClick(View view) {
                            TTWebsiteActivity.a(BannerExpressBackupView.this.a, BannerExpressBackupView.this.b, BannerExpressBackupView.this.e);
                        }
                    });
                }
                if (iT == 33) {
                    ratioImageView.setRatio(1.0f);
                } else {
                    ((LinearLayout.LayoutParams) frameLayout.getLayoutParams()).weight = 2.5f;
                    ratioImageView.setRatio(1.91f);
                }
                viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.bannerexpress.BannerExpressBackupView.5
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        BannerExpressBackupView.this.a();
                    }
                });
                int iB = (int) ah.b(this.a, 15.0f);
                ah.a(viewFindViewById, iB, iB, iB, iB);
                a((ImageView) ratioImageView);
                e.c().a(this.b.E().a(), imageView);
                textView3.setText(getNameOrSource());
                textView.setText(getNameOrSource());
                textView2.setText(getDescription());
                if (!TextUtils.isEmpty(this.b.O())) {
                    textView4.setText(this.b.O());
                } else {
                    textView4.setVisibility(8);
                }
                a((View) this, true);
                a((View) textView4, true);
                return;
            }
            View viewInflate2 = LayoutInflater.from(this.a).inflate(y.f(this.a, "tt_backup_banner_layout4_video"), (ViewGroup) this, true);
            this.m = viewInflate2;
            View viewFindViewById3 = viewInflate2.findViewById(y.e(this.a, "tt_bu_close"));
            TextView textView5 = (TextView) this.m.findViewById(y.e(this.a, "tt_bu_title"));
            TextView textView6 = (TextView) this.m.findViewById(y.e(this.a, "tt_bu_desc"));
            TextView textView7 = (TextView) this.m.findViewById(y.e(this.a, "tt_bu_download"));
            RatioFrameLayout ratioFrameLayout = (RatioFrameLayout) this.m.findViewById(y.e(this.a, "ratio_frame_layout"));
            textView5.setTextSize(2, ah.a(this.a, textView5.getTextSize()) * fD);
            textView6.setTextSize(2, ah.a(this.a, textView6.getTextSize()) * fD);
            textView7.setTextSize(2, ah.a(this.a, textView7.getTextSize()) * fD);
            View viewFindViewById4 = this.m.findViewById(y.e(this.a, "tt_backup_logoLayout"));
            if (viewFindViewById4 != null) {
                viewFindViewById4.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.bannerexpress.BannerExpressBackupView.6
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        TTWebsiteActivity.a(BannerExpressBackupView.this.a, BannerExpressBackupView.this.b, BannerExpressBackupView.this.e);
                    }
                });
            }
            if (iT == 15) {
                ratioFrameLayout.setRatio(0.5625f);
            } else if (iT == 5) {
                ratioFrameLayout.setRatio(1.7777778f);
            } else {
                ratioFrameLayout.setRatio(1.0f);
            }
            ratioFrameLayout.removeAllViews();
            FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-1, -1);
            View videoView = getVideoView();
            if (videoView != null) {
                ratioFrameLayout.addView(videoView, layoutParams3);
            }
            textView5.setText(getNameOrSource());
            textView6.setText(getDescription());
            if (!TextUtils.isEmpty(this.b.O())) {
                textView7.setText(this.b.O());
            } else {
                textView7.setVisibility(8);
            }
            viewFindViewById3.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.bannerexpress.BannerExpressBackupView.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    BannerExpressBackupView.this.a();
                }
            });
            int iB2 = (int) ah.b(this.a, 15.0f);
            ah.a(viewFindViewById3, iB2, iB2, iB2, iB2);
            a((View) this, true);
            a((View) textView7, true);
            a(ratioFrameLayout);
        }
    }

    private i a(int i, int i2) {
        try {
            i iVar = l[0];
            double d = i2;
            double d2 = i;
            Double.isNaN(d2);
            return d >= Math.floor((d2 * 450.0d) / 600.0d) ? l[1] : iVar;
        } catch (Throwable unused) {
            return l[0];
        }
    }
}
