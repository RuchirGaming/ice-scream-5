package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class fo {
    private static final fz a = new fz();

    @Deprecated
    public static int a(Context context, float f) {
        return fe.a(context, f);
    }

    public static int a(Context context) {
        return context.getResources().getDisplayMetrics().widthPixels;
    }

    public static int b(Context context) {
        return context.getResources().getDisplayMetrics().heightPixels;
    }

    public static int c(Context context) {
        return (int) (((a(context) + 0.0f) / e(context)) + 0.5f);
    }

    public static int d(Context context) {
        return (int) (((b(context) + 0.0f) / e(context)) + 0.5f);
    }

    public static float e(Context context) {
        return context.getResources().getDisplayMetrics().density;
    }

    public static int f(Context context) {
        return context.getResources().getDisplayMetrics().densityDpi;
    }

    public static int g(Context context) {
        return Math.min(c(context), d(context));
    }

    public static void a(View view) {
        if (view != null) {
            try {
                if (view.getParent() instanceof ViewGroup) {
                    ((ViewGroup) view.getParent()).removeView(view);
                }
            } catch (Exception unused) {
            }
            try {
                if (view instanceof ViewGroup) {
                    ((ViewGroup) view).removeAllViews();
                }
            } catch (Exception unused2) {
            }
        }
    }

    public static Bitmap c(View view) {
        if (view == null) {
            return null;
        }
        try {
            view.setDrawingCacheEnabled(true);
            float fE = (1.0f / e(view.getContext())) / 5.0f;
            Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(view.getDrawingCache(), Math.round(view.getWidth() * fE), Math.round(view.getHeight() * fE), true);
            view.setDrawingCacheEnabled(false);
            return bitmapCreateScaledBitmap;
        } catch (Exception unused) {
            return null;
        }
    }

    public static boolean a(int i) {
        float[] fArr = new float[3];
        Color.colorToHSV(i, fArr);
        return fArr[2] < 0.5f;
    }

    public static int a(int i, float f) {
        return Color.argb(Math.max(0, Math.min(255, (int) (((100.0f - f) * 255.0f) / 100.0f))), Color.red(i), Color.green(i), Color.blue(i));
    }

    public static void a(final View view, final ViewTreeObserver.OnPreDrawListener onPreDrawListener) {
        view.getViewTreeObserver().addOnPreDrawListener(new ViewTreeObserver.OnPreDrawListener() { // from class: com.yandex.mobile.ads.impl.fo.1
            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public final boolean onPreDraw() {
                onPreDrawListener.onPreDraw();
                view.getViewTreeObserver().removeOnPreDrawListener(this);
                return true;
            }
        });
    }

    public static boolean d(View view) {
        if (view.isShown()) {
            if (Build.VERSION.SDK_INT < 11 || view.getAlpha() != 0.0f) {
                return false;
            }
        }
        return true;
    }

    public static boolean a(View view, int i) {
        return view.getWidth() < i || view.getHeight() < i;
    }

    public static boolean b(View view, int i) {
        return e(view) >= i;
    }

    public static int e(View view) {
        int iF;
        int width;
        int height;
        if (view == null || !view.isShown() || (iF = f(view)) <= 0) {
            return 0;
        }
        if (view.getLayoutParams().width > 0) {
            width = view.getLayoutParams().width;
        } else {
            width = view.getWidth();
        }
        if (view.getLayoutParams().height > 0) {
            height = view.getLayoutParams().height;
        } else {
            height = view.getHeight();
        }
        if (height <= 0 || width <= 0) {
            return 0;
        }
        return (iF * 100) / (height * width);
    }

    public static int f(View view) {
        if (view.isShown()) {
            return a.a(view);
        }
        return 0;
    }

    public static ViewGroup g(View view) {
        ViewParent parent = view.getParent();
        if (parent instanceof ViewGroup) {
            return (ViewGroup) parent;
        }
        return null;
    }

    public static boolean h(View view) {
        Drawable background = view.getBackground();
        return background != null && (Build.VERSION.SDK_INT < 19 || ((float) background.getAlpha()) != 0.0f);
    }

    @Deprecated
    public static int a(Context context, int i) {
        return Math.round(i / context.getResources().getDisplayMetrics().density);
    }

    public static boolean b(View view) {
        if (view != null) {
            int[] iArr = new int[2];
            view.getLocationInWindow(iArr);
            int i = iArr[0];
            int width = view.getWidth() + i;
            int i2 = iArr[1];
            Rect rect = new Rect(i, i2, width, view.getHeight() + i2);
            Rect rect2 = new Rect();
            view.getWindowVisibleDisplayFrame(rect2);
            if (!((rect.bottom <= rect2.top || rect.top >= rect2.bottom) || (rect.right <= rect2.left || rect.left >= rect2.right))) {
                return true;
            }
        }
        return false;
    }
}
