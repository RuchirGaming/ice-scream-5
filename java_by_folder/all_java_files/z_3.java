package com.yandex.mobile.ads.impl;

import android.R;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.ClipDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.StateListDrawable;
import android.widget.ImageView;
import android.widget.LinearLayout;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class z {

    public static final class a {
        public static final int a = Color.parseColor("#fffeec95");
        static final int b = Color.parseColor("#fff5cf60");
        static final int c = Color.parseColor("#ffd8d8d8");
    }

    /* JADX INFO: Access modifiers changed from: private */
    enum e {
        BROWSER_CONTROL_PANEL_HEIGHT,
        BROWSER_CONTROL_PANEL_BUTTON_PADDING,
        BROWSER_CONTROL_PANEL_TITLE_TEXT_SIZE;

        private static final Map<String, Object> d;

        static {
            HashMap map = new HashMap();
            d = map;
            map.put(BROWSER_CONTROL_PANEL_HEIGHT.a("values_dimen_%s"), 48);
            d.put(BROWSER_CONTROL_PANEL_HEIGHT.a("values_dimen_%s_sw600dp"), 56);
            d.put(BROWSER_CONTROL_PANEL_BUTTON_PADDING.a("values_dimen_%s"), 15);
            d.put(BROWSER_CONTROL_PANEL_BUTTON_PADDING.a("values_dimen_%s_sw600dp"), 17);
            d.put(BROWSER_CONTROL_PANEL_TITLE_TEXT_SIZE.a("values_dimen_%s"), 19);
            d.put(BROWSER_CONTROL_PANEL_TITLE_TEXT_SIZE.a("values_dimen_%s_sw600dp"), 23);
        }

        private static String a(String str, String str2) {
            return String.format(Locale.US, str, str2);
        }

        private String a(String str) {
            return a(str, name());
        }

        final int b(Context context) {
            return fo.a(context, a(context));
        }

        @Override // java.lang.Enum
        public final String toString() {
            return name();
        }

        final int a(Context context) {
            try {
                StringBuilder sb = new StringBuilder(name());
                if (fo.g(context) >= 600) {
                    sb.append("_sw600dp");
                }
                Integer num = (Integer) d.get(a("values_dimen_%s", sb.toString()));
                if (num != null) {
                    return num.intValue();
                }
            } catch (Exception unused) {
            }
            try {
                Integer num2 = (Integer) d.get(a("values_dimen_%s", name()));
                if (num2 != null) {
                    return num2.intValue();
                }
                return 0;
            } catch (Exception unused2) {
                return 0;
            }
        }
    }

    static final class b {
        static final ColorDrawable a = new ColorDrawable(Color.parseColor("#80ffffff"));
        static final LayerDrawable b;

        static {
            GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, new int[]{0, 0});
            gradientDrawable.setCornerRadius(0.0f);
            GradientDrawable gradientDrawable2 = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, new int[]{a.b, a.b});
            gradientDrawable2.setCornerRadius(0.0f);
            LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{gradientDrawable, new ClipDrawable(gradientDrawable2, 3, 1)});
            layerDrawable.setId(0, R.id.background);
            layerDrawable.setId(1, R.id.progress);
            b = layerDrawable;
        }

        static StateListDrawable a() {
            ColorDrawable colorDrawable = new ColorDrawable(a.a);
            ColorDrawable colorDrawable2 = new ColorDrawable(0);
            int[] iArr = {R.attr.state_pressed};
            StateListDrawable stateListDrawable = new StateListDrawable();
            stateListDrawable.addState(iArr, colorDrawable);
            stateListDrawable.addState(new int[0], colorDrawable2);
            return stateListDrawable;
        }
    }

    static final class d {
        static ImageView a(Context context, String str, int i) {
            ImageView imageView = new ImageView(context);
            imageView.setImageBitmap(fc.a(str));
            imageView.setAdjustViewBounds(true);
            imageView.setPadding(i, i, i, i);
            imageView.setBackgroundDrawable(b.a());
            return imageView;
        }
    }

    static final class c {
        static LinearLayout.LayoutParams a() {
            return new LinearLayout.LayoutParams(-2, -1);
        }
    }
}
