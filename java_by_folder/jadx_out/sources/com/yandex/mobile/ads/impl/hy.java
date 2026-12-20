package com.yandex.mobile.ads.impl;

import android.app.UiModeManager;
import android.content.Context;
import android.graphics.Point;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class hy {
    private final kn a = new kn();
    private final hz b = new hz();

    public final hx a(Context context) {
        UiModeManager uiModeManager;
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        hz hzVar = this.b;
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        Display display = (Display) ia.a(new Callable<Display>() { // from class: com.yandex.mobile.ads.impl.hz.1
            final /* synthetic */ WindowManager a;

            AnonymousClass1() {
                windowManager = windowManager;
            }

            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Display call() throws Exception {
                return windowManager.getDefaultDisplay();
            }
        }, windowManager);
        hz.AnonymousClass2 anonymousClass2 = new Callable<Point>() { // from class: com.yandex.mobile.ads.impl.hz.2
            final /* synthetic */ Display a;

            AnonymousClass2() {
                display = display;
            }

            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Point call() throws Exception {
                return hz.a(display);
            }
        };
        boolean z = false;
        Object point = new Point(0, 0);
        Object objA = ia.a(anonymousClass2, display);
        if (objA != null) {
            point = objA;
        }
        Point point2 = (Point) point;
        int i = point2.x;
        int i2 = point2.y;
        float f = displayMetrics.density;
        float f2 = i;
        float f3 = i2;
        float fMin = Math.min(f2 / f, f3 / f);
        float f4 = f * 160.0f;
        float f5 = f2 / f4;
        float f6 = f3 / f4;
        double dSqrt = Math.sqrt((f5 * f5) + (f6 * f6));
        if (!kk.a(13) ? !(dSqrt < 15.0d || kn.a(context, "android.hardware.touchscreen")) : !((uiModeManager = (UiModeManager) context.getSystemService("uimode")) == null || uiModeManager.getCurrentModeType() != 4)) {
            z = true;
        }
        if (z) {
            return hx.TV;
        }
        if (dSqrt >= 7.0d || fMin >= 600.0f) {
            return hx.TABLET;
        }
        return hx.PHONE;
    }
}
