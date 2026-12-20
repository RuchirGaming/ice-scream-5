package com.yodo1.mas.helper;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.yodo1.mas.helper.model.Yodo1MasAdBuildConfig;
import com.yodo1.mas.mediation.Yodo1MasAdapterBase;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Yodo1MasBanner {
    private static ConstraintLayout getRoot(Activity activity) {
        FrameLayout frameLayout = (FrameLayout) activity.findViewById(R.id.content);
        ConstraintLayout constraintLayout = (ConstraintLayout) frameLayout.findViewById(com.yodo1.mas.R.id.yodo1_mas_root);
        if (constraintLayout != null) {
            return constraintLayout;
        }
        ConstraintLayout constraintLayout2 = new ConstraintLayout(activity);
        constraintLayout2.setId(com.yodo1.mas.R.id.yodo1_mas_root);
        frameLayout.addView(constraintLayout2);
        return constraintLayout2;
    }

    private static ConstraintLayout.LayoutParams getLayoutParams(int i, int i2, int i3, int i4, int i5) {
        ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(i2, i3);
        if ((i & 2) == 2) {
            layoutParams.leftToLeft = com.yodo1.mas.R.id.yodo1_mas_root;
            layoutParams.rightToRight = com.yodo1.mas.R.id.yodo1_mas_root;
        } else if ((i & 4) == 4) {
            layoutParams.leftToLeft = -1;
            layoutParams.rightToRight = com.yodo1.mas.R.id.yodo1_mas_root;
        } else {
            layoutParams.leftToLeft = com.yodo1.mas.R.id.yodo1_mas_root;
            layoutParams.rightToRight = -1;
        }
        if ((i & 16) == 16) {
            layoutParams.topToTop = com.yodo1.mas.R.id.yodo1_mas_root;
            layoutParams.bottomToBottom = com.yodo1.mas.R.id.yodo1_mas_root;
        } else if ((i & 32) == 32) {
            layoutParams.topToTop = -1;
            layoutParams.bottomToBottom = com.yodo1.mas.R.id.yodo1_mas_root;
        } else {
            layoutParams.topToTop = com.yodo1.mas.R.id.yodo1_mas_root;
            layoutParams.bottomToBottom = -1;
        }
        if (i4 > 0) {
            layoutParams.leftMargin = i4;
        } else {
            layoutParams.rightMargin = -i4;
        }
        if (i5 > 0) {
            layoutParams.topMargin = i5;
        } else {
            layoutParams.bottomMargin = -i5;
        }
        return layoutParams;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x004f A[PHI: r2 r3
      0x004f: PHI (r2v8 int) = (r2v2 int), (r2v4 int), (r2v5 int), (r2v5 int) binds: [B:6:0x0018, B:21:0x004b, B:11:0x0029, B:13:0x0037] A[DONT_GENERATE, DONT_INLINE]
      0x004f: PHI (r3v4 int) = (r3v0 int), (r3v1 int), (r3v0 int), (r3v0 int) binds: [B:6:0x0018, B:21:0x004b, B:11:0x0029, B:13:0x0037] A[DONT_GENERATE, DONT_INLINE]] */
    public static void showBanner(Activity activity, View view, JSONObject jSONObject) {
        int i;
        int i2;
        if (view.getParent() instanceof ViewGroup) {
            ((ViewGroup) view.getParent()).removeView(view);
        }
        int i3 = 34;
        int i4 = 0;
        if (jSONObject != null) {
            try {
                i3 = jSONObject.has(Yodo1MasAdapterBase.KEY_ARGUMENT_BANNER_ALIGN) ? jSONObject.getInt(Yodo1MasAdapterBase.KEY_ARGUMENT_BANNER_ALIGN) : 34;
                if (jSONObject.has(Yodo1MasAdapterBase.KEY_ARGUMENT_BANNER_OFFSET)) {
                    String[] strArrSplit = jSONObject.getString(Yodo1MasAdapterBase.KEY_ARGUMENT_BANNER_OFFSET).split(",");
                    if (strArrSplit.length > 1) {
                        i = Integer.parseInt(strArrSplit[0]);
                        try {
                            i2 = Integer.parseInt(strArrSplit[1]);
                            i4 = i;
                        } catch (JSONException e) {
                            e = e;
                            e.printStackTrace();
                            i4 = i;
                            i2 = 0;
                        }
                    } else {
                        i2 = 0;
                    }
                } else {
                    i2 = 0;
                }
            } catch (JSONException e2) {
                e = e2;
                i = 0;
            }
        } else {
            i2 = 0;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        ConstraintLayout.LayoutParams layoutParams2 = getLayoutParams(i3, layoutParams != null ? layoutParams.width : -1, layoutParams != null ? layoutParams.height : -2, i4, i2);
        Yodo1MasAdBuildConfig adBuildConfig = Yodo1MasHelper.getInstance().getAdBuildConfig();
        if (adBuildConfig == null || !adBuildConfig.isEnableAdaptiveBanner()) {
            ((ViewGroup.LayoutParams) layoutParams2).height = dp2px(activity, 50.0f);
            ((ViewGroup.LayoutParams) layoutParams2).width = dp2px(activity, 320.0f);
        }
        ConstraintLayout root = getRoot(activity);
        view.setLayoutParams(layoutParams2);
        root.removeAllViews();
        root.addView(view);
    }

    private static int dp2px(Context context, float f) {
        return (int) ((f * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public static void removeBanner(Activity activity) {
        getRoot(activity).removeAllViews();
    }

    public static void removeBanner(View view) {
        if (view.getParent() instanceof ConstraintLayout) {
            ((ConstraintLayout) view.getParent()).removeAllViews();
        }
    }
}
