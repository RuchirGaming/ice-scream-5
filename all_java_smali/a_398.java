package com.bytedance.sdk.openadsdk.core.d;

import android.app.Dialog;
import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity;
import com.bytedance.sdk.openadsdk.core.e.g;
import com.bytedance.sdk.openadsdk.core.nativeexpress.BackupView;
import com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView;
import com.bytedance.sdk.openadsdk.core.nativeexpress.i;
import com.bytedance.sdk.openadsdk.core.widget.RatioFrameLayout;
import com.bytedance.sdk.openadsdk.core.widget.TTRatingBar;
import com.bytedance.sdk.openadsdk.j.e;
import com.bytedance.sdk.openadsdk.utils.ah;
import com.bytedance.sdk.openadsdk.utils.y;
import java.util.Locale;

/* JADX INFO: compiled from: InteractionExpressBackupView.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
class a extends BackupView {
    private static i[] l = {new i(1, 1.0f, 300, 300), new i(2, 0.6666667f, 300, 450), new i(3, 1.5f, 300, 200)};
    private View m;
    private NativeExpressView n;
    private com.a.a.a.a.a.c o;
    private int p;
    private Dialog q;

    public a(Context context) {
        super(context);
        this.p = 1;
        this.a = context;
    }

    public void a(Dialog dialog) {
        this.q = dialog;
    }

    void a(com.bytedance.sdk.openadsdk.core.e.i iVar, NativeExpressView nativeExpressView, com.a.a.a.a.a.c cVar) {
        setBackgroundColor(-1);
        this.b = iVar;
        this.n = nativeExpressView;
        this.o = cVar;
        this.e = "interaction";
        a(this.h);
        this.n.addView(this, new ViewGroup.LayoutParams(-2, -2));
        b();
    }

    private void b() {
        i iVarA = a(this.n.getExpectExpressWidth(), this.n.getExpectExpressHeight());
        if (this.n.getExpectExpressWidth() > 0 && this.n.getExpectExpressHeight() > 0) {
            if (this.n.getExpectExpressWidth() > this.n.getExpectExpressHeight()) {
                this.f = ah.d(this.a, this.n.getExpectExpressHeight() * iVarA.b);
                this.g = ah.d(this.a, this.n.getExpectExpressHeight());
            } else {
                this.f = ah.d(this.a, this.n.getExpectExpressWidth());
                this.g = ah.d(this.a, this.n.getExpectExpressWidth() / iVarA.b);
            }
        } else {
            this.f = ah.d(this.a, iVarA.c);
            this.g = ah.d(this.a, iVarA.d);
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
        setLayoutParams(layoutParams);
        if (iVarA.a == 1) {
            c();
            return;
        }
        if (iVarA.a == 2) {
            d();
        } else if (iVarA.a == 3) {
            e();
        } else {
            c();
        }
    }

    private void a(ImageView imageView) {
        e.c().a(this.b.H().get(0).a(), imageView);
    }

    private void c() {
        View viewInflate = LayoutInflater.from(this.a).inflate(y.f(this.a, "tt_backup_insert_layout1"), (ViewGroup) this, true);
        this.m = viewInflate;
        ImageView imageView = (ImageView) viewInflate.findViewById(y.e(this.a, "tt_bu_img"));
        View viewFindViewById = this.m.findViewById(y.e(this.a, "tt_bu_close"));
        ImageView imageView2 = (ImageView) this.m.findViewById(y.e(this.a, "tt_bu_icon"));
        TextView textView = (TextView) this.m.findViewById(y.e(this.a, "tt_bu_title"));
        TextView textView2 = (TextView) this.m.findViewById(y.e(this.a, "tt_bu_desc"));
        TextView textView3 = (TextView) this.m.findViewById(y.e(this.a, "tt_bu_download"));
        TextView textView4 = (TextView) this.m.findViewById(y.e(this.a, "tt_bu_dislike"));
        View viewFindViewById2 = this.m.findViewById(y.e(this.a, "tt_backup_logoLayout"));
        if (viewFindViewById2 != null) {
            viewFindViewById2.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.d.a.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    TTWebsiteActivity.a(a.this.a, a.this.b, a.this.e);
                }
            });
        }
        int iB = (int) ah.b(this.a, 15.0f);
        ah.a(viewFindViewById, iB, iB, iB, iB);
        b(viewFindViewById);
        textView4.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.d.a.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                a.this.a();
            }
        });
        if (!TextUtils.isEmpty(this.b.O())) {
            textView3.setText(this.b.O());
        }
        a(imageView);
        e.c().a(this.b.E().a(), imageView2);
        textView.setText(getTitle());
        textView2.setText(getDescription());
        a((View) this, true);
        a((View) textView3, true);
        a((View) textView4, true);
    }

    private void b(View view) {
        if (view == null) {
            return;
        }
        view.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.d.a.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                if (a.this.q != null) {
                    a.this.q.dismiss();
                }
            }
        });
    }

    private void d() {
        if (this.b != null) {
            int iT = this.b.T();
            View viewInflate = LayoutInflater.from(this.a).inflate(y.f(this.a, "tt_backup_insert_layout2_3"), (ViewGroup) this, true);
            this.m = viewInflate;
            TTRatingBar tTRatingBar = (TTRatingBar) viewInflate.findViewById(y.e(this.a, "tt_bu_score_bar"));
            RatioFrameLayout ratioFrameLayout = (RatioFrameLayout) this.m.findViewById(y.e(this.a, "ratio_frame_layout"));
            View viewFindViewById = this.m.findViewById(y.e(this.a, "tt_bu_close"));
            ImageView imageView = (ImageView) this.m.findViewById(y.e(this.a, "tt_bu_icon"));
            TextView textView = (TextView) this.m.findViewById(y.e(this.a, "tt_bu_title"));
            TextView textView2 = (TextView) this.m.findViewById(y.e(this.a, "tt_bu_desc"));
            TextView textView3 = (TextView) this.m.findViewById(y.e(this.a, "tt_bu_download"));
            TextView textView4 = (TextView) this.m.findViewById(y.e(this.a, "tt_bu_dislike"));
            View viewFindViewById2 = this.m.findViewById(y.e(this.a, "tt_backup_logoLayout"));
            if (viewFindViewById2 != null) {
                viewFindViewById2.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.d.a.4
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        TTWebsiteActivity.a(a.this.a, a.this.b, a.this.e);
                    }
                });
            }
            ratioFrameLayout.removeAllViews();
            if (this.b.B() == null) {
                if (iT == 3) {
                    ratioFrameLayout.setRatio(1.91f);
                    tTRatingBar.setVisibility(0);
                } else {
                    ratioFrameLayout.setRatio(1.0f);
                    tTRatingBar.setVisibility(8);
                    textView3.setVisibility(8);
                }
                ImageView imageView2 = new ImageView(ratioFrameLayout.getContext());
                imageView2.setVisibility(0);
                imageView2.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
                ratioFrameLayout.addView(imageView2);
                a(imageView2);
            } else {
                if (iT == 5) {
                    ratioFrameLayout.setRatio(1.7777778f);
                    tTRatingBar.setVisibility(0);
                } else if (iT == 50) {
                    ratioFrameLayout.setRatio(1.0f);
                    tTRatingBar.setVisibility(8);
                    textView3.setVisibility(8);
                } else if (iT == 15) {
                    ratioFrameLayout.setRatio(1.7777778f);
                    tTRatingBar.setVisibility(0);
                    RatioFrameLayout ratioFrameLayout2 = new RatioFrameLayout(this.m.getContext());
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -1);
                    ratioFrameLayout2.setRatio(0.5625f);
                    ratioFrameLayout.addView(ratioFrameLayout2, layoutParams);
                    ratioFrameLayout = ratioFrameLayout2;
                }
                View videoView = getVideoView();
                if (videoView != null) {
                    ratioFrameLayout.addView(videoView, new FrameLayout.LayoutParams(-1, -1));
                }
            }
            int iB = (int) ah.b(this.a, 15.0f);
            ah.a(viewFindViewById, iB, iB, iB, iB);
            b(viewFindViewById);
            textView4.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.d.a.5
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    a.this.a();
                }
            });
            if (!TextUtils.isEmpty(this.b.O()) && iT != 33) {
                textView3.setText(this.b.O());
                textView3.setVisibility(0);
            } else {
                textView3.setVisibility(8);
            }
            com.bytedance.sdk.openadsdk.core.e.b bVarQ = this.b.Q();
            if (bVarQ == null || bVarQ.d() <= 0) {
                tTRatingBar.setVisibility(8);
            } else {
                tTRatingBar.setVisibility(0);
                int iD = bVarQ.d();
                tTRatingBar.setStarEmptyNum(1);
                tTRatingBar.setStarFillNum(iD);
                tTRatingBar.setStarImageWidth(ah.d(this.a, 15.0f));
                tTRatingBar.setStarImageHeight(ah.d(this.a, 14.0f));
                tTRatingBar.setStarImagePadding(ah.d(this.a, 4.0f));
                tTRatingBar.a();
            }
            e.c().a(this.b.E().a(), imageView);
            textView.setText(getTitle());
            textView2.setText(getDescription());
            a((View) this, true);
            a((View) textView3, true);
            a((View) textView4, true);
            a(ratioFrameLayout);
        }
    }

    private void e() {
        RatioFrameLayout ratioFrameLayout;
        int i;
        int i2;
        if (this.b != null) {
            int iT = this.b.T();
            if (this.b.B() == null) {
                if (iT == 3) {
                    this.m = LayoutInflater.from(this.a).inflate(y.f(this.a, "tt_backup_insert_layout3_2_image_191_1"), (ViewGroup) this, true);
                } else if (iT == 33) {
                    this.m = LayoutInflater.from(this.a).inflate(y.f(this.a, "tt_backup_insert_layout3_2_image_1_1"), (ViewGroup) this, true);
                }
                View view = this.m;
                if (view == null) {
                    return;
                }
                TTRatingBar tTRatingBar = (TTRatingBar) view.findViewById(y.e(this.a, "tt_bu_score_bar"));
                RatioFrameLayout ratioFrameLayout2 = (RatioFrameLayout) this.m.findViewById(y.e(this.a, "ratio_frame_layout"));
                if (iT == 3) {
                    ratioFrameLayout2.setRatio(1.91f);
                } else if (iT == 33) {
                    ratioFrameLayout2.setRatio(1.0f);
                }
                View viewFindViewById = this.m.findViewById(y.e(this.a, "tt_bu_close"));
                ImageView imageView = (ImageView) this.m.findViewById(y.e(this.a, "tt_bu_icon"));
                TextView textView = (TextView) this.m.findViewById(y.e(this.a, "tt_bu_title"));
                TextView textView2 = (TextView) this.m.findViewById(y.e(this.a, "tt_bu_desc"));
                TextView textView3 = (TextView) this.m.findViewById(y.e(this.a, "tt_bu_download"));
                TextView textView4 = (TextView) this.m.findViewById(y.e(this.a, "tt_bu_dislike"));
                TextView textView5 = (TextView) this.m.findViewById(y.e(this.a, "tt_score_val"));
                View viewFindViewById2 = this.m.findViewById(y.e(this.a, "tt_backup_logoLayout"));
                if (viewFindViewById2 != null) {
                    viewFindViewById2.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.d.a.6
                        @Override // android.view.View.OnClickListener
                        public void onClick(View view2) {
                            TTWebsiteActivity.a(a.this.a, a.this.b, a.this.e);
                        }
                    });
                }
                int iB = (int) ah.b(this.a, 15.0f);
                ah.a(viewFindViewById, iB, iB, iB, iB);
                b(viewFindViewById);
                textView4.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.d.a.7
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view2) {
                        a.this.a();
                    }
                });
                if (!TextUtils.isEmpty(this.b.O())) {
                    textView3.setText(this.b.O());
                    i2 = 0;
                    textView3.setVisibility(0);
                } else {
                    i2 = 0;
                    textView3.setVisibility(8);
                }
                if (tTRatingBar != null) {
                    com.bytedance.sdk.openadsdk.core.e.b bVarQ = this.b.Q();
                    if (bVarQ == null || bVarQ.d() <= 0) {
                        tTRatingBar.setVisibility(8);
                    } else {
                        tTRatingBar.setVisibility(i2);
                        int iD = bVarQ.d();
                        tTRatingBar.setStarEmptyNum(1);
                        tTRatingBar.setStarFillNum(iD);
                        tTRatingBar.setStarImageWidth(ah.d(this.a, 15.0f));
                        tTRatingBar.setStarImageHeight(ah.d(this.a, 14.0f));
                        tTRatingBar.setStarImagePadding(ah.d(this.a, 4.0f));
                        tTRatingBar.a();
                        if (textView5 != null) {
                            textView5.setText(String.format(Locale.getDefault(), "%.1f", Float.valueOf(iD)));
                        }
                    }
                }
                ImageView imageView2 = new ImageView(this.m.getContext());
                ratioFrameLayout2.addView(imageView2, new FrameLayout.LayoutParams(-1, -1));
                a(imageView2);
                e.c().a(this.b.E().a(), imageView);
                if (textView != null) {
                    textView.setText(getTitle());
                }
                textView2.setText(getDescription());
                a((View) this, true);
                a((View) textView3, true);
                a((View) textView4, true);
                return;
            }
            View videoView = getVideoView();
            if (iT == 5) {
                View viewInflate = LayoutInflater.from(this.a).inflate(y.f(this.a, "tt_backup_insert_layout3_2_image_191_1"), (ViewGroup) this, true);
                this.m = viewInflate;
                ratioFrameLayout = (RatioFrameLayout) viewInflate.findViewById(y.e(this.a, "ratio_frame_layout"));
                ratioFrameLayout.setRatio(1.7777778f);
            } else if (iT == 50) {
                View viewInflate2 = LayoutInflater.from(this.a).inflate(y.f(this.a, "tt_backup_insert_layout3_2_image_1_1"), (ViewGroup) this, true);
                this.m = viewInflate2;
                ratioFrameLayout = (RatioFrameLayout) viewInflate2.findViewById(y.e(this.a, "ratio_frame_layout"));
                ratioFrameLayout.setRatio(1.0f);
            } else if (iT == 15) {
                View viewInflate3 = LayoutInflater.from(this.a).inflate(y.f(this.a, "tt_backup_insert_layout3_2_image_191_1"), (ViewGroup) this, true);
                this.m = viewInflate3;
                RatioFrameLayout ratioFrameLayout3 = (RatioFrameLayout) viewInflate3.findViewById(y.e(this.a, "ratio_frame_layout"));
                ratioFrameLayout3.setRatio(1.7777778f);
                RatioFrameLayout ratioFrameLayout4 = new RatioFrameLayout(this.m.getContext());
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -1);
                layoutParams.gravity = 17;
                ratioFrameLayout4.setRatio(0.5625f);
                ratioFrameLayout3.addView(ratioFrameLayout4, layoutParams);
                ratioFrameLayout = ratioFrameLayout4;
            } else {
                ratioFrameLayout = null;
            }
            if (this.m == null || ratioFrameLayout == null) {
                return;
            }
            if (videoView != null) {
                ratioFrameLayout.addView(videoView, new FrameLayout.LayoutParams(-1, -1));
            }
            TTRatingBar tTRatingBar2 = (TTRatingBar) this.m.findViewById(y.e(this.a, "tt_bu_score_bar"));
            View viewFindViewById3 = this.m.findViewById(y.e(this.a, "tt_bu_close"));
            ImageView imageView3 = (ImageView) this.m.findViewById(y.e(this.a, "tt_bu_icon"));
            TextView textView6 = (TextView) this.m.findViewById(y.e(this.a, "tt_bu_title"));
            TextView textView7 = (TextView) this.m.findViewById(y.e(this.a, "tt_bu_desc"));
            TextView textView8 = (TextView) this.m.findViewById(y.e(this.a, "tt_bu_download"));
            TextView textView9 = (TextView) this.m.findViewById(y.e(this.a, "tt_bu_dislike"));
            TextView textView10 = (TextView) this.m.findViewById(y.e(this.a, "tt_score_val"));
            View viewFindViewById4 = this.m.findViewById(y.e(this.a, "tt_backup_logoLayout"));
            if (viewFindViewById4 != null) {
                viewFindViewById4.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.d.a.8
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view2) {
                        TTWebsiteActivity.a(a.this.a, a.this.b, a.this.e);
                    }
                });
            }
            int iB2 = (int) ah.b(this.a, 15.0f);
            ah.a(viewFindViewById3, iB2, iB2, iB2, iB2);
            b(viewFindViewById3);
            textView9.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.d.a.9
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    a.this.a();
                }
            });
            if (!TextUtils.isEmpty(this.b.O())) {
                textView8.setText(this.b.O());
                i = 0;
                textView8.setVisibility(0);
            } else {
                i = 0;
                textView8.setVisibility(8);
            }
            if (tTRatingBar2 != null) {
                com.bytedance.sdk.openadsdk.core.e.b bVarQ2 = this.b.Q();
                if (bVarQ2 == null || bVarQ2.d() <= 0) {
                    tTRatingBar2.setVisibility(8);
                } else {
                    tTRatingBar2.setVisibility(i);
                    int iD2 = bVarQ2.d();
                    tTRatingBar2.setStarEmptyNum(1);
                    tTRatingBar2.setStarFillNum(iD2);
                    tTRatingBar2.setStarImageWidth(ah.d(this.a, 15.0f));
                    tTRatingBar2.setStarImageHeight(ah.d(this.a, 14.0f));
                    tTRatingBar2.setStarImagePadding(ah.d(this.a, 4.0f));
                    tTRatingBar2.a();
                    if (textView10 != null) {
                        textView10.setText(String.format(Locale.getDefault(), "%.1f", Float.valueOf(iD2)));
                    }
                }
            }
            e.c().a(this.b.E().a(), imageView3);
            if (textView6 != null) {
                textView6.setText(getTitle());
            }
            textView7.setText(getDescription());
            a((View) this, true);
            a((View) textView8, true);
            a((View) textView9, true);
            a(ratioFrameLayout);
        }
    }

    private i a(int i, int i2) {
        try {
            float fFloatValue = Float.valueOf(i).floatValue() / Float.valueOf(i2).floatValue();
            i iVar = l[0];
            float f = Float.MAX_VALUE;
            for (i iVar2 : l) {
                float fAbs = Math.abs(iVar2.b - fFloatValue);
                if (fAbs <= f) {
                    iVar = iVar2;
                    f = fAbs;
                }
            }
            return iVar;
        } catch (Throwable unused) {
            return l[0];
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.BackupView
    protected void a(int i, g gVar) {
        NativeExpressView nativeExpressView = this.n;
        if (nativeExpressView != null) {
            nativeExpressView.a(i, gVar);
        }
    }
}
