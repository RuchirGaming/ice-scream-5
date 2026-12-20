package com.bytedance.sdk.openadsdk.component.reward.view;

import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.bytedance.sdk.openadsdk.core.b.e;
import com.bytedance.sdk.openadsdk.core.e.i;
import com.bytedance.sdk.openadsdk.core.widget.TTRatingBar;
import com.bytedance.sdk.openadsdk.core.widget.TTRoundRectImageView;
import com.bytedance.sdk.openadsdk.utils.ah;
import com.bytedance.sdk.openadsdk.utils.y;

/* JADX INFO: compiled from: RewardFullBackUpEndCard.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public class a {
    LinearLayout a;
    TTRoundRectImageView b;
    TextView c;
    TTRatingBar d;
    TextView e;
    TextView f;
    private final Activity g;
    private boolean h;

    public a(Activity activity) {
        this.g = activity;
    }

    public void a() {
        if (this.h) {
            return;
        }
        this.h = true;
        d();
    }

    private void d() {
        Activity activity = this.g;
        this.a = (LinearLayout) activity.findViewById(y.e(activity, "tt_reward_full_endcard_backup"));
        Activity activity2 = this.g;
        this.b = (TTRoundRectImageView) activity2.findViewById(y.e(activity2, "tt_reward_ad_icon_backup"));
        Activity activity3 = this.g;
        this.c = (TextView) activity3.findViewById(y.e(activity3, "tt_reward_ad_appname_backup"));
        Activity activity4 = this.g;
        this.d = (TTRatingBar) activity4.findViewById(y.e(activity4, "tt_rb_score_backup"));
        Activity activity5 = this.g;
        this.e = (TextView) activity5.findViewById(y.e(activity5, "tt_comment_backup"));
        Activity activity6 = this.g;
        this.f = (TextView) activity6.findViewById(y.e(activity6, "tt_reward_ad_download_backup"));
        TTRatingBar tTRatingBar = this.d;
        if (tTRatingBar != null) {
            tTRatingBar.setStarEmptyNum(1);
            this.d.setStarFillNum(4);
            this.d.setStarImageWidth(ah.d(this.g, 16.0f));
            this.d.setStarImageHeight(ah.d(this.g, 16.0f));
            this.d.setStarImagePadding(ah.d(this.g, 4.0f));
            this.d.a();
        }
    }

    public void a(e eVar) {
        ah.a(this.a, new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.view.a.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
            }
        }, "TTBaseVideoActivity#mLLEndCardBackup");
        this.f.setOnClickListener(eVar);
        this.f.setOnTouchListener(eVar);
    }

    public void b() {
        ah.a((View) this.a, 0);
    }

    public void c() {
        TTRoundRectImageView tTRoundRectImageView = this.b;
        if (tTRoundRectImageView != null) {
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) tTRoundRectImageView.getLayoutParams();
            layoutParams.setMargins(0, (int) ah.b(this.g, 50.0f), 0, 0);
            this.b.setLayoutParams(layoutParams);
        }
    }

    public void a(i iVar) {
        StringBuilder sb;
        String str;
        if (this.b != null) {
            if (iVar.E() != null && !TextUtils.isEmpty(iVar.E().a())) {
                com.bytedance.sdk.openadsdk.j.e.c().a(iVar.E().a(), this.b);
            } else {
                this.b.setImageResource(y.d(this.g, "tt_ad_logo_small"));
            }
        }
        if (this.c != null) {
            if (iVar.Q() != null && !TextUtils.isEmpty(iVar.Q().b())) {
                this.c.setText(iVar.Q().b());
            } else {
                this.c.setText(iVar.M());
            }
        }
        if (this.e != null) {
            int iE = iVar.Q() != null ? iVar.Q().e() : 6870;
            String strA = y.a(this.g, "tt_comment_num_backup");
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
            this.e.setText(String.format(strA, sb.toString()));
        }
    }

    public void a(String str) {
        TextView textView;
        if (TextUtils.isEmpty(str) || (textView = this.f) == null) {
            return;
        }
        textView.setText(str);
    }
}
