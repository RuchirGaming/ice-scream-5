package com.bytedance.sdk.openadsdk.core.nativeexpress;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.bytedance.sdk.openadsdk.core.widget.TTRatingBar;
import com.bytedance.sdk.openadsdk.utils.ag;
import com.bytedance.sdk.openadsdk.utils.ah;
import com.bytedance.sdk.openadsdk.utils.q;
import com.bytedance.sdk.openadsdk.utils.y;
import java.util.Locale;

/* JADX INFO: compiled from: FeedExpressBackupView.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
class h extends BackupView {
    private static i[] l = {new i(2, 3.0241935f, 375, 124), new i(3, 1.25f, 375, 300), new i(4, 1.4044944f, 375, 267), new i(16, 1.25f, 375, 300), new i(5, 1.25f, 375, 300), new i(15, 1.25f, 375, 300), new i(50, 1.25f, 375, 300)};
    private View m;
    private NativeExpressView n;
    private com.a.a.a.a.a.c o;

    public h(Context context) {
        super(context);
        this.a = context;
    }

    void a(com.bytedance.sdk.openadsdk.core.e.i iVar, NativeExpressView nativeExpressView, com.a.a.a.a.a.c cVar) {
        q.b("FeedExpressBackupView", "show backup view");
        setBackgroundColor(-1);
        this.b = iVar;
        this.n = nativeExpressView;
        this.o = cVar;
        this.h = ag.d(this.b.S());
        a(this.h);
        b();
        this.n.addView(this, new ViewGroup.LayoutParams(-2, -2));
    }

    private void b() {
        i iVarB = b(this.b.T());
        this.f = ah.d(this.a, this.n.getExpectExpressWidth());
        this.g = ah.d(this.a, this.n.getExpectExpressHeight());
        if (this.f <= 0) {
            this.f = ah.c(this.a);
        }
        if (this.g <= 0) {
            this.g = Float.valueOf(this.f / iVarB.b).intValue();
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
        if (ag.c(this.b.S()) == 9) {
            this.e = "draw_ad";
            g();
            return;
        }
        this.e = "embeded_ad";
        int iT = this.b.T();
        if (iT == 2) {
            d();
            return;
        }
        if (iT == 3) {
            e();
            return;
        }
        if (iT == 5) {
            h();
            return;
        }
        if (iT == 50) {
            c();
        } else if (iT == 15) {
            f();
        } else {
            if (iT != 16) {
                return;
            }
            i();
        }
    }

    private void c() {
        View viewInflate = LayoutInflater.from(this.a).inflate(y.f(this.a, "tt_backup_feed_horizontal"), (ViewGroup) this, true);
        this.m = viewInflate;
        FrameLayout frameLayout = (FrameLayout) viewInflate.findViewById(y.e(this.a, "tt_bu_video_container"));
        frameLayout.setVisibility(0);
        this.m.findViewById(y.e(this.a, "tt_bu_img_container")).setVisibility(8);
        ImageView imageView = (ImageView) this.m.findViewById(y.e(this.a, "tt_bu_close"));
        TextView textView = (TextView) this.m.findViewById(y.e(this.a, "tt_bu_desc"));
        TextView textView2 = (TextView) this.m.findViewById(y.e(this.a, "tt_bu_title"));
        TextView textView3 = (TextView) this.m.findViewById(y.e(this.a, "tt_bu_download"));
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.nativeexpress.h.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                h.this.a();
            }
        });
        textView.setText(getDescription());
        textView2.setText(getTitle());
        if (!TextUtils.isEmpty(this.b.O())) {
            textView3.setText(this.b.O());
        }
        View videoView = getVideoView();
        if (videoView != null) {
            frameLayout.removeAllViews();
            frameLayout.addView(videoView, new ViewGroup.LayoutParams(this.f, (this.f * 9) / 16));
        }
        a((View) this, false);
        a((View) textView3, true);
    }

    private i b(int i) {
        i[] iVarArr = l;
        i iVar = iVarArr[0];
        try {
            for (i iVar2 : iVarArr) {
                if (iVar2.a == i) {
                    return iVar2;
                }
            }
            return iVar;
        } catch (Throwable unused) {
            return iVar;
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0056  */
    private void a(ImageView imageView) {
        int i;
        boolean z = false;
        com.bytedance.sdk.openadsdk.core.e.h hVar = this.b.H().get(0);
        if (hVar != null) {
            String strA = hVar.a();
            int iB = hVar.b();
            int iC = hVar.c();
            float f = 1.0f;
            float f2 = (iB * 1.0f) / iC;
            if (f2 <= 1.0f) {
                iC = this.g - ah.d(this.a, 16.0f);
                i = this.g;
            } else {
                if (f2 > 1.78f) {
                    f = 1.91f;
                    if (f2 <= 1.91f) {
                        iC = this.g - ah.d(this.a, 16.0f);
                        i = this.g;
                    }
                }
                if (z) {
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) imageView.getLayoutParams();
                    layoutParams.height = iC;
                    layoutParams.width = iB;
                    layoutParams.gravity = 8388659;
                    imageView.setLayoutParams(layoutParams);
                }
                com.bytedance.sdk.openadsdk.j.e.c().a(strA, imageView);
            }
            iB = (int) (i * f);
            z = true;
            if (z) {
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) imageView.getLayoutParams();
                layoutParams2.height = iC;
                layoutParams2.width = iB;
                layoutParams2.gravity = 8388659;
                imageView.setLayoutParams(layoutParams2);
            }
            com.bytedance.sdk.openadsdk.j.e.c().a(strA, imageView);
        }
    }

    private void b(ImageView imageView) {
        com.bytedance.sdk.openadsdk.j.e.c().a(this.b.H().get(0).a(), imageView);
    }

    private void d() {
        View viewInflate = LayoutInflater.from(this.a).inflate(y.f(this.a, "tt_backup_feed_img_small"), (ViewGroup) this, true);
        this.m = viewInflate;
        ImageView imageView = (ImageView) viewInflate.findViewById(y.e(this.a, "tt_bu_img"));
        ImageView imageView2 = (ImageView) this.m.findViewById(y.e(this.a, "tt_bu_close"));
        TextView textView = (TextView) this.m.findViewById(y.e(this.a, "tt_bu_desc"));
        TextView textView2 = (TextView) this.m.findViewById(y.e(this.a, "tt_bu_title"));
        a(imageView);
        textView.setText(getDescription());
        textView2.setText(getTitle());
        imageView2.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.nativeexpress.h.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                h.this.a();
            }
        });
        a((View) this, true);
    }

    private void e() {
        View viewInflate = LayoutInflater.from(this.a).inflate(y.f(this.a, "tt_backup_feed_horizontal"), (ViewGroup) this, true);
        this.m = viewInflate;
        viewInflate.findViewById(y.e(this.a, "tt_bu_video_container")).setVisibility(8);
        this.m.findViewById(y.e(this.a, "tt_bu_img_container")).setVisibility(0);
        ImageView imageView = (ImageView) this.m.findViewById(y.e(this.a, "tt_bu_img"));
        ImageView imageView2 = (ImageView) this.m.findViewById(y.e(this.a, "tt_bu_close"));
        TextView textView = (TextView) this.m.findViewById(y.e(this.a, "tt_bu_desc"));
        TextView textView2 = (TextView) this.m.findViewById(y.e(this.a, "tt_bu_title"));
        TextView textView3 = (TextView) this.m.findViewById(y.e(this.a, "tt_bu_download"));
        imageView.setAdjustViewBounds(true);
        imageView.setMaxHeight(this.g);
        a(imageView);
        imageView2.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.nativeexpress.h.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                h.this.a();
            }
        });
        textView.setText(getDescription());
        textView2.setText(getTitle());
        if (!TextUtils.isEmpty(this.b.O())) {
            textView3.setText(this.b.O());
        }
        a((View) this, false);
        a((View) textView3, true);
    }

    private void f() {
        View viewInflate = LayoutInflater.from(this.a).inflate(y.f(this.a, "tt_backup_feed_vertical"), (ViewGroup) this, true);
        this.m = viewInflate;
        viewInflate.findViewById(y.e(this.a, "tt_bu_video_container")).setVisibility(0);
        this.m.findViewById(y.e(this.a, "tt_bu_img_container")).setVisibility(8);
        FrameLayout frameLayout = (FrameLayout) this.m.findViewById(y.e(this.a, "tt_bu_video_container_inner"));
        ImageView imageView = (ImageView) this.m.findViewById(y.e(this.a, "tt_bu_video_icon"));
        ImageView imageView2 = (ImageView) this.m.findViewById(y.e(this.a, "tt_bu_close"));
        TextView textView = (TextView) this.m.findViewById(y.e(this.a, "tt_bu_desc"));
        TextView textView2 = (TextView) this.m.findViewById(y.e(this.a, "tt_bu_title"));
        TextView textView3 = (TextView) this.m.findViewById(y.e(this.a, "tt_bu_video_name1"));
        TextView textView4 = (TextView) this.m.findViewById(y.e(this.a, "tt_bu_video_name2"));
        TextView textView5 = (TextView) this.m.findViewById(y.e(this.a, "tt_bu_download"));
        TextView textView6 = (TextView) this.m.findViewById(y.e(this.a, "tt_bu_video_score"));
        TTRatingBar tTRatingBar = (TTRatingBar) this.m.findViewById(y.e(this.a, "tt_bu_video_score_bar"));
        com.bytedance.sdk.openadsdk.j.e.c().a(this.b.E().a(), imageView);
        imageView2.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.nativeexpress.h.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                h.this.a();
            }
        });
        int iD = this.b.Q() != null ? this.b.Q().d() : 4;
        textView6.setText(String.format(Locale.getDefault(), "%.1f", Float.valueOf(iD)));
        tTRatingBar.setStarEmptyNum(1);
        tTRatingBar.setStarFillNum(iD);
        tTRatingBar.setStarImageWidth(ah.d(this.a, 15.0f));
        tTRatingBar.setStarImageHeight(ah.d(this.a, 14.0f));
        tTRatingBar.setStarImagePadding(ah.d(this.a, 4.0f));
        tTRatingBar.a();
        textView3.setText(getNameOrSource());
        textView4.setText(getTitle());
        textView.setText(getDescription());
        textView2.setText(getTitle());
        if (!TextUtils.isEmpty(this.b.O())) {
            textView5.setText(this.b.O());
        }
        View videoView = getVideoView();
        if (videoView != null) {
            int i = (this.f * 123) / 375;
            frameLayout.removeAllViews();
            frameLayout.addView(videoView, new ViewGroup.LayoutParams(i, (i * 16) / 9));
        }
        a((View) this, false);
        a((View) textView5, true);
    }

    private void g() {
        View viewInflate = LayoutInflater.from(this.a).inflate(y.f(this.a, "tt_backup_draw"), (ViewGroup) this, true);
        this.m = viewInflate;
        FrameLayout frameLayout = (FrameLayout) viewInflate.findViewById(y.e(this.a, "tt_bu_video_container"));
        TextView textView = (TextView) this.m.findViewById(y.e(this.a, "tt_bu_desc"));
        TextView textView2 = (TextView) this.m.findViewById(y.e(this.a, "tt_bu_title"));
        TextView textView3 = (TextView) this.m.findViewById(y.e(this.a, "tt_bu_download"));
        textView.setText(getDescription());
        textView2.setText(getTitle());
        if (!TextUtils.isEmpty(this.b.O())) {
            textView3.setText(this.b.O());
        }
        View videoView = getVideoView();
        if (videoView != null) {
            frameLayout.removeAllViews();
            frameLayout.addView(videoView, new ViewGroup.LayoutParams(-1, -1));
        }
        a((View) textView2, false);
        a((View) textView, false);
        a((View) textView3, true);
    }

    private void h() {
        View viewInflate = LayoutInflater.from(this.a).inflate(y.f(this.a, "tt_backup_feed_horizontal"), (ViewGroup) this, true);
        this.m = viewInflate;
        FrameLayout frameLayout = (FrameLayout) viewInflate.findViewById(y.e(this.a, "tt_bu_video_container"));
        frameLayout.setVisibility(0);
        this.m.findViewById(y.e(this.a, "tt_bu_img_container")).setVisibility(8);
        ImageView imageView = (ImageView) this.m.findViewById(y.e(this.a, "tt_bu_close"));
        TextView textView = (TextView) this.m.findViewById(y.e(this.a, "tt_bu_desc"));
        TextView textView2 = (TextView) this.m.findViewById(y.e(this.a, "tt_bu_title"));
        TextView textView3 = (TextView) this.m.findViewById(y.e(this.a, "tt_bu_download"));
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.nativeexpress.h.5
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                h.this.a();
            }
        });
        textView.setText(getDescription());
        textView2.setText(getTitle());
        if (!TextUtils.isEmpty(this.b.O())) {
            textView3.setText(this.b.O());
        }
        View videoView = getVideoView();
        if (videoView != null) {
            frameLayout.removeAllViews();
            frameLayout.addView(videoView, new ViewGroup.LayoutParams(this.f, (this.f * 9) / 16));
        }
        a((View) this, false);
        a((View) textView3, true);
    }

    private void i() {
        View viewInflate = LayoutInflater.from(this.a).inflate(y.f(this.a, "tt_backup_feed_vertical"), (ViewGroup) this, true);
        this.m = viewInflate;
        viewInflate.findViewById(y.e(this.a, "tt_bu_video_container")).setVisibility(8);
        this.m.findViewById(y.e(this.a, "tt_bu_img_container")).setVisibility(0);
        ImageView imageView = (ImageView) this.m.findViewById(y.e(this.a, "tt_bu_img"));
        ImageView imageView2 = (ImageView) this.m.findViewById(y.e(this.a, "tt_bu_close"));
        TextView textView = (TextView) this.m.findViewById(y.e(this.a, "tt_bu_desc"));
        TextView textView2 = (TextView) this.m.findViewById(y.e(this.a, "tt_bu_title"));
        TextView textView3 = (TextView) this.m.findViewById(y.e(this.a, "tt_bu_download"));
        b(imageView);
        imageView2.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.nativeexpress.h.6
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                h.this.a();
            }
        });
        textView.setText(getDescription());
        textView2.setText(getTitle());
        if (!TextUtils.isEmpty(this.b.O())) {
            textView3.setText(this.b.O());
        }
        a((View) this, false);
        a((View) textView3, true);
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.BackupView
    protected void a(int i, com.bytedance.sdk.openadsdk.core.e.g gVar) {
        NativeExpressView nativeExpressView = this.n;
        if (nativeExpressView != null) {
            nativeExpressView.a(i, gVar);
        }
    }
}
