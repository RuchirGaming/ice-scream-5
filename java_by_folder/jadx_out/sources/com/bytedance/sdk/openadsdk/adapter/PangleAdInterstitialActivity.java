package com.bytedance.sdk.openadsdk.adapter;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.bytedance.sdk.openadsdk.CustomEventInterstitialListener;
import com.bytedance.sdk.openadsdk.TTImage;
import com.bytedance.sdk.openadsdk.TTNativeAd;
import com.bytedance.sdk.openadsdk.core.widget.TTRatingBar;
import com.bytedance.sdk.openadsdk.j.e;
import com.bytedance.sdk.openadsdk.utils.ah;
import com.bytedance.sdk.openadsdk.utils.c;
import com.bytedance.sdk.openadsdk.utils.q;
import com.bytedance.sdk.openadsdk.utils.y;
import java.util.ArrayList;

/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public class PangleAdInterstitialActivity extends Activity {
    public static final String INTENT_TYPE = "intent_type";
    public static final int INTENT_TYPE_IMAGE_2_3 = 2;
    public static final int INTENT_TYPE_IMAGE_3_2 = 1;
    private static CustomEventInterstitialListener n;
    private static TTNativeAd o;
    private ImageView a;
    private RelativeLayout b;
    private NiceImageView c;
    private TextView d;
    private TextView e;
    private Button f;
    private TTRatingBar g;
    private Intent h;
    private ViewGroup i;
    private RelativeLayout j;
    private ViewGroup k;
    private float l;
    private float m;

    @Override // android.app.Activity
    public void onBackPressed() {
    }

    public static void showAd(Context context, TTNativeAd tTNativeAd, int i, CustomEventInterstitialListener customEventInterstitialListener) {
        o = tTNativeAd;
        n = customEventInterstitialListener;
        Intent intent = new Intent(context, (Class<?>) PangleAdInterstitialActivity.class);
        intent.addFlags(268435456);
        intent.putExtra(INTENT_TYPE, i);
        c.a(context, intent, new c.a() { // from class: com.bytedance.sdk.openadsdk.adapter.PangleAdInterstitialActivity.1
            @Override // com.bytedance.sdk.openadsdk.utils.c.a
            public void a() {
            }

            @Override // com.bytedance.sdk.openadsdk.utils.c.a
            public void a(Throwable th) {
                if (PangleAdInterstitialActivity.n != null) {
                    PangleAdInterstitialActivity.n.onInterstitialShowFail();
                }
            }
        });
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.h = getIntent();
        try {
            requestWindowFeature(1);
            getWindow().addFlags(1024);
            getWindow().addFlags(16777216);
        } catch (Throwable unused) {
        }
    }

    @Override // android.app.Activity
    protected void onResume() {
        super.onResume();
        this.l = ah.c((Context) this);
        this.m = ah.d(this);
        if (this.h.getIntExtra(INTENT_TYPE, 0) == 2) {
            setRequestedOrientation(1);
        } else {
            setRequestedOrientation(0);
        }
        if (this.h != null) {
            b();
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:27:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:28:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:29:0x00d8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x00da  */
    /* JADX WARN: Code duplicated, block: B:32:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:34:0x0101  */
    /* JADX WARN: Code duplicated, block: B:36:0x0128  */
    /* JADX WARN: Code duplicated, block: B:37:0x012b  */
    /* JADX WARN: Code duplicated, block: B:40:0x0132  */
    private void b() {
        int iD;
        boolean z;
        int intExtra;
        float fD;
        float f;
        float f2;
        int i;
        float f3;
        float fD2;
        float f4;
        float f5;
        TTImage tTImage;
        int i2 = (int) this.l;
        TTNativeAd tTNativeAd = o;
        if (tTNativeAd == null || tTNativeAd.getImageList() == null || o.getImageList().isEmpty() || (tTImage = o.getImageList().get(0)) == null || !tTImage.isValid()) {
            iD = i2;
        } else {
            float width = (tTImage.getWidth() / tTImage.getHeight()) * 1000.0f;
            q.b("PangleAdInterstitial", "ratio...." + width);
            if (width > 1000.0f && width <= 1780.0f) {
                iD = ((int) (i2 / 1.78f)) + 30;
                q.b("PangleAdInterstitial", "RATIO_1_7_8....");
            } else {
                if (width > 1780.0f) {
                    iD = ((int) (i2 / 1.91f)) + 30;
                    q.b("PangleAdInterstitial", "RATIO_1_9_1....");
                } else {
                    q.b("PangleAdInterstitial", "RATIO_1_1....");
                    iD = i2;
                    z = true;
                }
                intExtra = this.h.getIntExtra(INTENT_TYPE, 0);
                q.b("PangleAdInterstitial", "intentType=" + intExtra + ",isImageRatio_1_1=" + z + ", imageHeight = " + iD + "，imageWidth=" + i2);
                if (intExtra != 1) {
                    if (intExtra != 2) {
                        setContentView(y.f(this, "tt_pangle_ad_instersitial_layout_2_3"));
                        d();
                        a(iD);
                    } else {
                        finish();
                    }
                } else if (!z) {
                    setContentView(y.f(this, "tt_pangle_ad_instersitial_layout_3_2"));
                    d();
                    fD2 = ah.d(this, 75.0f);
                    f4 = this.m;
                    f5 = iD;
                    if (f4 - f5 < fD2) {
                        this.m = f4 + (fD2 - (this.l - f5));
                    }
                    a(iD);
                } else {
                    setContentView(y.f(this, "tt_pangle_ad_instersitial_layout_3_2_1_1"));
                    d();
                    fD = ah.d(this, 170.0f);
                    int iD2 = (int) (this.m - ah.d(this, 20.0f));
                    f = this.l;
                    f2 = iD;
                    if (f - f2 < fD) {
                        i = (int) (f - fD);
                    } else {
                        i = iD;
                    }
                    f3 = this.m;
                    if (f3 < f2) {
                        iD = ((int) f3) - ah.d(this, 48.0f);
                    }
                    ViewGroup.LayoutParams layoutParams = this.j.getLayoutParams();
                    layoutParams.height = iD;
                    layoutParams.width = i;
                    this.j.setLayoutParams(layoutParams);
                    ViewGroup.LayoutParams layoutParams2 = this.i.getLayoutParams();
                    layoutParams2.height = iD2;
                    this.i.setLayoutParams(layoutParams2);
                }
                a(o);
            }
        }
        z = false;
        intExtra = this.h.getIntExtra(INTENT_TYPE, 0);
        q.b("PangleAdInterstitial", "intentType=" + intExtra + ",isImageRatio_1_1=" + z + ", imageHeight = " + iD + "，imageWidth=" + i2);
        if (intExtra != 1) {
            if (intExtra != 2) {
                setContentView(y.f(this, "tt_pangle_ad_instersitial_layout_2_3"));
                d();
                a(iD);
            } else {
                finish();
            }
        } else if (!z) {
            setContentView(y.f(this, "tt_pangle_ad_instersitial_layout_3_2"));
            d();
            fD2 = ah.d(this, 75.0f);
            f4 = this.m;
            f5 = iD;
            if (f4 - f5 < fD2) {
                this.m = f4 + (fD2 - (this.l - f5));
            }
            a(iD);
        } else {
            setContentView(y.f(this, "tt_pangle_ad_instersitial_layout_3_2_1_1"));
            d();
            fD = ah.d(this, 170.0f);
            int iD3 = (int) (this.m - ah.d(this, 20.0f));
            f = this.l;
            f2 = iD;
            if (f - f2 < fD) {
                i = (int) (f - fD);
            } else {
                i = iD;
            }
            f3 = this.m;
            if (f3 < f2) {
                iD = ((int) f3) - ah.d(this, 48.0f);
            }
            ViewGroup.LayoutParams layoutParams3 = this.j.getLayoutParams();
            layoutParams3.height = iD;
            layoutParams3.width = i;
            this.j.setLayoutParams(layoutParams3);
            ViewGroup.LayoutParams layoutParams4 = this.i.getLayoutParams();
            layoutParams4.height = iD3;
            this.i.setLayoutParams(layoutParams4);
        }
        a(o);
    }

    private void a(int i) {
        ViewGroup.LayoutParams layoutParams = this.j.getLayoutParams();
        layoutParams.height = i;
        this.j.setLayoutParams(layoutParams);
        ViewGroup.LayoutParams layoutParams2 = this.i.getLayoutParams();
        layoutParams2.height = (int) (this.m - i);
        this.i.setLayoutParams(layoutParams2);
    }

    private void a(TTNativeAd tTNativeAd) {
        TTImage tTImage;
        if (tTNativeAd != null) {
            if (o.getImageList() != null && !o.getImageList().isEmpty() && (tTImage = o.getImageList().get(0)) != null && tTImage.isValid()) {
                e.c().a(tTImage.getImageUrl(), this.a);
            }
            if (o.getIcon() != null && o.getIcon().isValid() && o.getIcon().getImageUrl() != null) {
                e.c().a(o.getIcon().getImageUrl(), this.c);
            }
            this.d.setText(o.getTitle());
            this.e.setText(o.getDescription());
            this.f.setText(o.getButtonText());
            c();
            b(tTNativeAd);
        }
    }

    private void b(TTNativeAd tTNativeAd) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.a);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(this.f);
        tTNativeAd.registerViewForInteraction(this.k, arrayList, arrayList2, this.b, new TTNativeAd.AdInteractionListener() { // from class: com.bytedance.sdk.openadsdk.adapter.PangleAdInterstitialActivity.2
            @Override // com.bytedance.sdk.openadsdk.TTNativeAd.AdInteractionListener
            public void onAdClicked(View view, TTNativeAd tTNativeAd2) {
                q.b("PangleAdInterstitial", "PangleAdInterstitialActivity-onAdClicked....");
                if (PangleAdInterstitialActivity.n != null) {
                    PangleAdInterstitialActivity.n.onInterstitialClicked();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.TTNativeAd.AdInteractionListener
            public void onAdCreativeClick(View view, TTNativeAd tTNativeAd2) {
                q.b("PangleAdInterstitial", "PangleAdInterstitialActivity-onAdClicked....");
                if (PangleAdInterstitialActivity.n != null) {
                    PangleAdInterstitialActivity.n.onInterstitialClicked();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.TTNativeAd.AdInteractionListener
            public void onAdShow(TTNativeAd tTNativeAd2) {
                q.b("PangleAdInterstitial", "PangleAdInterstitialActivity-onAdShow....");
                if (PangleAdInterstitialActivity.n != null) {
                    PangleAdInterstitialActivity.n.onInterstitialShown();
                }
            }
        });
    }

    private void c() {
        this.b.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.adapter.PangleAdInterstitialActivity.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                PangleAdInterstitialActivity.this.finish();
                if (PangleAdInterstitialActivity.n != null) {
                    PangleAdInterstitialActivity.n.onInterstitialDismissed();
                }
            }
        });
    }

    private void d() {
        TTRatingBar tTRatingBar = (TTRatingBar) findViewById(y.e(this, "tt_pangle_ad_score"));
        this.g = tTRatingBar;
        if (tTRatingBar != null) {
            tTRatingBar.setStarEmptyNum(1);
            this.g.setStarFillNum(4);
            this.g.setStarImageWidth(ah.d(getApplicationContext(), 15.0f));
            this.g.setStarImageHeight(ah.d(getApplicationContext(), 14.0f));
            this.g.setStarImagePadding(ah.d(getApplicationContext(), 4.0f));
            this.g.a();
        }
        this.a = (ImageView) findViewById(y.e(this, "tt_pangle_ad_main_img"));
        this.b = (RelativeLayout) findViewById(y.e(this, "tt_pangle_ad_close_layout"));
        this.c = (NiceImageView) findViewById(y.e(this, "tt_pangle_ad_icon"));
        this.d = (TextView) findViewById(y.e(this, "tt_pangle_ad_title"));
        this.e = (TextView) findViewById(y.e(this, "tt_pangle_ad_content"));
        this.f = (Button) findViewById(y.e(this, "tt_pangle_ad_btn"));
        this.i = (ViewGroup) findViewById(y.e(this, "tt_pangle_ad_content_layout"));
        this.j = (RelativeLayout) findViewById(y.e(this, "tt_pangle_ad_image_layout"));
        this.k = (ViewGroup) findViewById(y.e(this, "tt_pangle_ad_root"));
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        o = null;
        n = null;
    }
}
