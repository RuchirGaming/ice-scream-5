package com.bytedance.sdk.openadsdk.component.reward.view;

import android.animation.Keyframe;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity;
import com.bytedance.sdk.openadsdk.core.e.i;
import com.bytedance.sdk.openadsdk.core.n;
import com.bytedance.sdk.openadsdk.core.widget.TTRatingBar;
import com.bytedance.sdk.openadsdk.core.widget.TTRoundRectImageView;
import com.bytedance.sdk.openadsdk.j.e;
import com.bytedance.sdk.openadsdk.utils.ag;
import com.bytedance.sdk.openadsdk.utils.ah;
import com.bytedance.sdk.openadsdk.utils.q;
import com.bytedance.sdk.openadsdk.utils.y;
import com.tapjoy.TapjoyConstants;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: RewardFullVideoLayout.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public class c {
    com.bytedance.sdk.openadsdk.component.reward.a.c b;
    View c;
    RelativeLayout d;
    ImageView e;
    RelativeLayout f;
    TTRoundRectImageView g;
    TextView h;
    TextView i;
    TextView j;
    FrameLayout k;
    FrameLayout l;
    FrameLayout m;
    TTRatingBar n;
    TextView o;
    private Activity s;
    private i t;
    private boolean u;
    private String v;
    private int w;
    int a = 3;
    boolean p = true;
    protected int q = 0;
    protected final AtomicBoolean r = new AtomicBoolean(false);
    private boolean x = false;

    public c(Activity activity) {
        this.s = activity;
    }

    public void a(i iVar, String str, int i, boolean z, com.bytedance.sdk.openadsdk.component.reward.a.c cVar) {
        if (this.x) {
            return;
        }
        this.x = true;
        this.t = iVar;
        this.v = str;
        this.w = i;
        this.u = z;
        this.b = cVar;
        l();
    }

    private void l() {
        Activity activity = this.s;
        this.c = activity.findViewById(y.e(activity, "tt_reward_root"));
        Activity activity2 = this.s;
        this.d = (RelativeLayout) activity2.findViewById(y.e(activity2, "tt_video_reward_bar"));
        Activity activity3 = this.s;
        this.j = (TextView) activity3.findViewById(y.e(activity3, "tt_reward_ad_download"));
        Activity activity4 = this.s;
        this.g = (TTRoundRectImageView) activity4.findViewById(y.e(activity4, "tt_reward_ad_icon"));
        Activity activity5 = this.s;
        this.h = (TextView) activity5.findViewById(y.e(activity5, "tt_reward_ad_appname"));
        Activity activity6 = this.s;
        this.i = (TextView) activity6.findViewById(y.e(activity6, "tt_comment_vertical"));
        Activity activity7 = this.s;
        this.o = (TextView) activity7.findViewById(y.e(activity7, "tt_ad_logo"));
        Activity activity8 = this.s;
        this.e = (ImageView) activity8.findViewById(y.e(activity8, "tt_video_ad_close"));
        Activity activity9 = this.s;
        this.f = (RelativeLayout) activity9.findViewById(y.e(activity9, "tt_video_ad_close_layout"));
        Activity activity10 = this.s;
        this.k = (FrameLayout) activity10.findViewById(y.e(activity10, "tt_video_reward_container"));
        Activity activity11 = this.s;
        this.l = (FrameLayout) activity11.findViewById(y.e(activity11, "tt_click_upper_non_content_layout"));
        Activity activity12 = this.s;
        this.m = (FrameLayout) activity12.findViewById(y.e(activity12, "tt_click_lower_non_content_layout"));
        Activity activity13 = this.s;
        TTRatingBar tTRatingBar = (TTRatingBar) activity13.findViewById(y.e(activity13, "tt_rb_score"));
        this.n = tTRatingBar;
        if (tTRatingBar != null) {
            tTRatingBar.setStarEmptyNum(1);
            this.n.setStarFillNum(4);
            this.n.setStarImageWidth(ah.d(this.s, 15.0f));
            this.n.setStarImageHeight(ah.d(this.s, 14.0f));
            this.n.setStarImagePadding(ah.d(this.s, 4.0f));
            this.n.a();
        }
    }

    public void a(String str, boolean z) {
        g();
        ah.a((View) this.o, this.t.x() ? 8 : 0);
        f();
        a(str);
        a(z);
        d();
        if (this.u) {
            c();
        }
    }

    public void a() {
        if (!this.p) {
            a(4);
        }
        try {
            if (this.w == 2 && this.t.l() == 1) {
                RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.j.getLayoutParams();
                layoutParams.height = (int) ah.b(this.s, 55.0f);
                layoutParams.topMargin = (int) ah.b(this.s, 20.0f);
                this.j.setLayoutParams(layoutParams);
                RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.d.getLayoutParams();
                layoutParams2.bottomMargin = (int) ah.b(this.s, 12.0f);
                this.d.setLayoutParams(layoutParams2);
            }
        } catch (Throwable unused) {
        }
        i iVar = this.t;
        if (iVar == null || iVar.l() != 1 || this.k == null) {
            return;
        }
        int iC = ah.c((Context) this.s);
        RelativeLayout.LayoutParams layoutParams3 = (RelativeLayout.LayoutParams) this.k.getLayoutParams();
        layoutParams3.width = iC;
        int i = (iC * 9) / 16;
        layoutParams3.height = i;
        this.k.setLayoutParams(layoutParams3);
        this.q = (ah.d(this.s) - i) / 2;
        q.e("RewardFullVideoLayout", "NonContentAreaHeight:" + this.q);
    }

    public void a(View.OnClickListener onClickListener, View.OnTouchListener onTouchListener, View.OnClickListener onClickListener2) {
        FrameLayout frameLayout;
        FrameLayout frameLayout2;
        i iVar;
        i iVar2 = this.t;
        if (iVar2 != null && iVar2.m() != null) {
            if (this.t.m().e) {
                this.j.setOnClickListener(onClickListener);
                this.j.setOnTouchListener(onTouchListener);
            } else {
                this.j.setOnClickListener(onClickListener2);
            }
            if (this.t.l() == 1) {
                if (this.t.m().a) {
                    ah.a(this.d, onClickListener, "TTBaseVideoActivity#mRlDownloadBar");
                    ah.a(this.d, onTouchListener, "TTBaseVideoActivity#mRlDownloadBar");
                    this.h.setOnClickListener(onClickListener);
                    this.h.setOnTouchListener(onTouchListener);
                    this.i.setOnClickListener(onClickListener);
                    this.i.setOnTouchListener(onTouchListener);
                    this.n.setOnClickListener(onClickListener);
                    this.n.setOnTouchListener(onTouchListener);
                    this.g.setOnClickListener(onClickListener);
                    this.g.setOnTouchListener(onTouchListener);
                } else {
                    ah.a(this.d, onClickListener2, "TTBaseVideoActivity#mRlDownloadBar");
                    this.h.setOnClickListener(onClickListener2);
                    this.i.setOnClickListener(onClickListener2);
                    this.n.setOnClickListener(onClickListener2);
                    this.g.setOnClickListener(onClickListener2);
                }
            } else if (this.t.m().c) {
                ah.a(this.d, onClickListener, "TTBaseVideoActivity#mRlDownloadBar");
                ah.a(this.d, onTouchListener, "TTBaseVideoActivity#mRlDownloadBar");
            } else {
                ah.a(this.d, onClickListener2, "TTBaseVideoActivity#mRlDownloadBar");
            }
        }
        if (this.k != null && (iVar = this.t) != null && iVar.m() != null) {
            if (this.t.m().f) {
                a(onClickListener);
            } else {
                a(onClickListener2);
            }
        }
        i iVar3 = this.t;
        if (iVar3 != null && iVar3.l() == 1) {
            if (this.t.m() != null && (frameLayout2 = this.l) != null) {
                ah.a((View) frameLayout2, 0);
                RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.l.getLayoutParams();
                layoutParams.height = this.q;
                this.l.setLayoutParams(layoutParams);
                if (this.t.m().b) {
                    this.l.setOnClickListener(onClickListener);
                    this.l.setOnTouchListener(onTouchListener);
                } else {
                    this.l.setOnClickListener(onClickListener2);
                }
            }
            if (this.t.m() != null && (frameLayout = this.m) != null) {
                ah.a((View) frameLayout, 0);
                RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.m.getLayoutParams();
                layoutParams2.height = this.q;
                this.m.setLayoutParams(layoutParams2);
                if (this.t.m().d) {
                    this.m.setOnClickListener(onClickListener);
                    this.m.setOnTouchListener(onTouchListener);
                } else {
                    this.m.setOnClickListener(onClickListener2);
                }
            }
        }
        TextView textView = this.o;
        if (textView != null) {
            textView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.view.c.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    q.c("mAdLogo", "mAdLogo,,,,,,,onClick,,,,,");
                    try {
                        TTWebsiteActivity.a(c.this.s, c.this.t, c.this.v);
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                }
            });
        }
    }

    public void b() {
        ah.a((View) this.k, 8);
        ah.a((View) this.l, 8);
        ah.a((View) this.m, 8);
        ah.a((View) this.d, 8);
        ah.a((View) this.h, 8);
        ah.a((View) this.g, 8);
        ah.a((View) this.i, 8);
        ah.a((View) this.n, 8);
        ah.a((View) this.e, 8);
        ah.a((View) this.f, 8);
        ah.a((View) this.j, 8);
        ah.a((View) this.o, 8);
    }

    void c() {
        int iP = this.t.p();
        this.a = iP;
        if (iP == -200) {
            this.a = n.h().l(ag.d(this.t.S()) + "");
        }
        if (this.a == -1 && this.p) {
            ah.a((View) this.d, 0);
        }
    }

    void d() {
        if (this.t.l() == 3) {
            int[] iArr = {Color.parseColor("#0070FF")};
            com.bytedance.sdk.openadsdk.core.widget.c.a aVarE = new com.bytedance.sdk.openadsdk.core.widget.c.a().a(iArr[0]).b(Color.parseColor("#80000000")).a(iArr).c(ah.d(this.s, 17.0f)).d(0).e(ah.d(this.s, 3.0f));
            Activity activity = this.s;
            com.bytedance.sdk.openadsdk.core.widget.c.a((LinearLayout) activity.findViewById(y.e(activity, "tt_reward_ad_download_layout")), aVarE);
        }
    }

    void a(boolean z) {
        if (this.w == 1) {
            TextView textView = this.h;
            if (textView != null) {
                textView.setMaxWidth((int) ah.b(this.s, 153.0f));
            }
        } else {
            TextView textView2 = this.h;
            if (textView2 != null) {
                textView2.setMaxWidth((int) ah.b(this.s, 404.0f));
            }
            RelativeLayout relativeLayout = this.f;
            if (relativeLayout != null && z) {
                ViewGroup.LayoutParams layoutParams = relativeLayout.getLayoutParams();
                if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                    int iB = b("status_bar_height");
                    int iB2 = b("navigation_bar_height");
                    if (iB > 0) {
                        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                        if (iB > marginLayoutParams.topMargin) {
                            marginLayoutParams.topMargin = iB;
                            this.b.a(iB);
                        }
                    }
                    if (iB2 > 0) {
                        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams;
                        if (iB2 > marginLayoutParams2.rightMargin) {
                            marginLayoutParams2.rightMargin = iB2;
                        }
                    }
                }
            }
        }
        if (this.u) {
            return;
        }
        ah.a((View) this.d, 0);
    }

    private int b(String str) {
        Resources resources = this.s.getResources();
        if (resources != null) {
            return resources.getDimensionPixelSize(resources.getIdentifier(str, "dimen", TapjoyConstants.TJC_DEVICE_PLATFORM_TYPE));
        }
        return 0;
    }

    protected void a(String str) {
        TextView textView = this.j;
        if (textView != null) {
            if (this.t.l() == 3) {
                str = e();
            }
            textView.setText(str);
        }
    }

    protected String e() {
        String strJ = ag.j(this.s);
        if (strJ == null) {
            strJ = "";
        }
        boolean zEquals = false;
        boolean z = true;
        try {
            if (!strJ.equals(Locale.CHINESE.getLanguage()) && !strJ.equals(Locale.CHINA.getLanguage()) && !strJ.equals(Locale.TRADITIONAL_CHINESE.getLanguage())) {
                z = false;
            }
            zEquals = strJ.equals(Locale.ENGLISH.getLanguage());
        } catch (Throwable unused) {
        }
        i iVar = this.t;
        String strO = "Install";
        if (iVar == null) {
            return "Install";
        }
        if (TextUtils.isEmpty(iVar.O())) {
            if (this.t.D() != 4) {
                strO = "View";
            }
        } else {
            strO = this.t.O();
            if (strO == null || !ag.j(strO) || strO.length() <= 2) {
                if (strO != null && !ag.j(strO) && strO.length() > 7 && (z || zEquals)) {
                    strO = m();
                }
            } else if (z || zEquals) {
                strO = m();
            }
        }
        if (zEquals && !ag.j(strO)) {
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.j.getLayoutParams();
            layoutParams.bottomMargin = ah.d(this.s, 4.0f);
            this.j.setLayoutParams(layoutParams);
        }
        return strO;
    }

    private String m() {
        i iVar = this.t;
        if (iVar == null) {
            return null;
        }
        return iVar.D() != 4 ? "View" : "Install";
    }

    protected void f() {
        StringBuilder sb;
        String str;
        if (this.i == null) {
            return;
        }
        int iE = this.t.Q() != null ? this.t.Q().e() : 6870;
        String strA = y.a(this.s, "tt_comment_num");
        if (iE > 10000) {
            sb = new StringBuilder();
            sb.append(iE / 1000);
            str = "k";
        } else {
            sb = new StringBuilder();
            sb.append(iE);
            str = "";
        }
        sb.append(str);
        this.i.setText(String.format(strA, sb.toString()));
    }

    protected void g() {
        if (this.g != null) {
            if (this.t.E() != null && !TextUtils.isEmpty(this.t.E().a())) {
                e.c().a(this.t.E().a(), this.g);
            } else {
                this.g.setImageResource(y.d(this.s, "tt_ad_logo_small"));
            }
        }
        if (this.h != null) {
            if (this.w == 1 && this.t.Q() != null && !TextUtils.isEmpty(this.t.Q().b())) {
                this.h.setText(this.t.Q().b());
            } else {
                this.h.setText(this.t.M());
            }
        }
    }

    public void b(boolean z) {
        this.p = z;
    }

    public void a(int i) {
        ah.a((View) this.d, i);
    }

    public int a(i iVar) {
        if (this.u) {
            int iF = y.f(this.s, "tt_activity_rewardvideo");
            int iL = iVar.l();
            if (iL == 0) {
                return y.f(this.s, "tt_activity_rewardvideo");
            }
            if (iL != 1) {
                return iL != 3 ? iF : y.f(this.s, "tt_activity_rewardvideo_new_bar_3_style");
            }
            return y.f(this.s, "tt_activity_reward_video_newstyle");
        }
        int iF2 = y.f(this.s, "tt_activity_full_video");
        int iL2 = iVar.l();
        if (iL2 == 0) {
            return y.f(this.s, "tt_activity_full_video");
        }
        if (iL2 != 1) {
            return iL2 != 3 ? iF2 : y.f(this.s, "tt_activity_full_video_new_bar_3_style");
        }
        return y.f(this.s, "tt_activity_full_video_newstyle");
    }

    public FrameLayout h() {
        return this.k;
    }

    public void b(int i) {
        ah.a((View) this.o, i);
    }

    public void c(int i) {
        int i2 = this.a;
        if (i2 == -1 || i != i2 || this.r.get()) {
            return;
        }
        this.d.setVisibility(0);
        this.r.set(true);
        i();
    }

    protected void i() {
        if (this.d == null) {
            return;
        }
        Keyframe keyframeOfFloat = Keyframe.ofFloat(0.0f, 0.0f);
        Keyframe keyframeOfFloat2 = Keyframe.ofFloat(0.65f, 1.0f);
        Keyframe keyframeOfFloat3 = Keyframe.ofFloat(0.765f, 0.9f);
        Keyframe keyframeOfFloat4 = Keyframe.ofFloat(0.88f, 1.0f);
        Keyframe keyframeOfFloat5 = Keyframe.ofFloat(0.95f, 0.95f);
        Keyframe keyframeOfFloat6 = Keyframe.ofFloat(1.0f, 1.0f);
        ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(this.d, PropertyValuesHolder.ofKeyframe("scaleX", keyframeOfFloat, keyframeOfFloat2, keyframeOfFloat3, keyframeOfFloat4, keyframeOfFloat5, keyframeOfFloat6), PropertyValuesHolder.ofKeyframe("scaleY", keyframeOfFloat, keyframeOfFloat2, keyframeOfFloat3, keyframeOfFloat4, keyframeOfFloat5, keyframeOfFloat6));
        objectAnimatorOfPropertyValuesHolder.setDuration(1000L);
        objectAnimatorOfPropertyValuesHolder.start();
    }

    public void d(int i) {
        ah.a((View) this.e, i);
        ah.a((View) this.f, i);
    }

    public void a(View.OnClickListener onClickListener) {
        ah.a(this.k, onClickListener, "TTBaseVideoActivity#mVideoNativeFrame");
    }

    public View j() {
        return this.f;
    }

    public View k() {
        return this.d;
    }

    public void a(float f) {
        ah.a(this.e, f);
        ah.a(this.f, f);
    }
}
