package com.yandex.mobile.ads.impl;

import android.graphics.Point;
import android.os.Build;
import android.util.DisplayMetrics;
import android.view.Display;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class hz {
    private final ia a = new ia();

    hz() {
    }

    private static Point b(Display display) {
        try {
            return new Point(((Integer) Display.class.getMethod("getRawWidth", new Class[0]).invoke(display, new Object[0])).intValue(), ((Integer) Display.class.getMethod("getRawHeight", new Class[0]).invoke(display, new Object[0])).intValue());
        } catch (Throwable unused) {
            return null;
        }
    }

    static /* synthetic */ Point a(Display display) {
        if (Build.VERSION.SDK_INT < 17) {
            Point pointB = b(display);
            return pointB == null ? new Point(display.getWidth(), display.getHeight()) : pointB;
        }
        DisplayMetrics displayMetrics = new DisplayMetrics();
        display.getRealMetrics(displayMetrics);
        return new Point(displayMetrics.widthPixels, displayMetrics.heightPixels);
    }
}
