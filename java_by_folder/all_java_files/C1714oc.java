package com.yandex.metrica.impl.ob;

import android.graphics.Point;
import android.os.Build;
import android.util.DisplayMetrics;
import android.view.Display;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.oc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class C1714oc implements InterfaceC1683my<Display, Point> {
    C1714oc() {
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1683my
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Point apply(Display display) throws Throwable {
        int width;
        int height;
        int iIntValue;
        int i;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 17) {
            DisplayMetrics displayMetrics = new DisplayMetrics();
            display.getRealMetrics(displayMetrics);
            i = displayMetrics.widthPixels;
            iIntValue = displayMetrics.heightPixels;
        } else {
            if (i2 >= 14) {
                try {
                    Method method = Display.class.getMethod("getRawHeight", new Class[0]);
                    int iIntValue2 = ((Integer) Display.class.getMethod("getRawWidth", new Class[0]).invoke(display, new Object[0])).intValue();
                    iIntValue = ((Integer) method.invoke(display, new Object[0])).intValue();
                    i = iIntValue2;
                } catch (Throwable unused) {
                    width = display.getWidth();
                    height = display.getHeight();
                    int i3 = width;
                    iIntValue = height;
                    i = i3;
                }
            } else {
                width = display.getWidth();
                height = display.getHeight();
            }
            int i4 = width;
            iIntValue = height;
            i = i4;
        }
        return new Point(i, iIntValue);
    }
}
