package com.yodo1.sdk.kit;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: /content/extracted_dex/classes4.dex */
@Deprecated
public final class RR {
    private static String a;
    private static Resources b;

    private static final int a(Context context, String str, String str2) {
        if (b == null) {
            b = context.getResources();
        }
        return b.getIdentifier(str, str2, a(context));
    }

    private static final String a(Context context) {
        if (a == null) {
            a = context.getPackageName();
        }
        return a;
    }

    public static final int anim(Context context, String str) {
        return a(context, str, "anim");
    }

    public static final int attr(Context context, String str) {
        return a(context, str, "attr");
    }

    public static final int color(Context context, String str) {
        return a(context, str, "color");
    }

    public static final int colorTo(Context context, String str) {
        return context.getResources().getColor(color(context, str));
    }

    public static final int dimen(Context context, String str) {
        return a(context, str, "dimen");
    }

    public static final int drawable(Context context, String str) {
        return a(context, str, "drawable");
    }

    public static final Drawable drawableTo(Context context, String str) {
        return context.getResources().getDrawable(drawable(context, str));
    }

    public static final int id(Context context, String str) {
        return a(context, str, "id");
    }

    public static final int layout(Context context, String str) {
        return a(context, str, TtmlNode.TAG_LAYOUT);
    }

    public static final int menu(Context context, String str) {
        return a(context, str, "menu");
    }

    public static final int mipmap(Context context, String str) {
        return a(context, str, "mipmap");
    }

    public static final int raw(Context context, String str) {
        return a(context, str, "raw");
    }

    public static final int string(Context context, String str) {
        return a(context, str, "string");
    }

    public static final String stringTo(Context context, String str) {
        return context.getResources().getString(string(context, str));
    }

    public static final int style(Context context, String str) {
        return a(context, str, "style");
    }

    public static final int[] styleable(Class cls, String str) {
        for (Field field : cls.getFields()) {
            if (str.equals(field.getName())) {
                try {
                    return (int[]) field.get(cls);
                } catch (IllegalAccessException unused) {
                    continue;
                }
            }
        }
        return null;
    }

    public static final int styleableAttr(Class cls, String str) {
        for (Field field : cls.getFields()) {
            if (str.equals(field.getName())) {
                try {
                    return ((Integer) field.get(cls)).intValue();
                } catch (IllegalAccessException unused) {
                    continue;
                }
            }
        }
        return 0;
    }
}
