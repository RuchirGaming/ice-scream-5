package com.my.target;

import android.content.Context;
import com.tapjoy.TapjoyConstants;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class il {
    private static int dX;

    static {
        if (id.eG()) {
            dX |= 2;
        }
        if (fg()) {
            dX |= 1;
        }
    }

    public static void Q(boolean z) {
        dX = z ? dX | 16 : dX & (-17);
    }

    public static void R(boolean z) {
        dX = z ? dX | 32 : dX & (-33);
    }

    public static void ad(final Context context) {
        af.b(new Runnable() { // from class: com.my.target.il.1
            @Override // java.lang.Runnable
            public void run() {
                ij.ac(context).setFlags(il.dX);
            }
        });
    }

    public static int bp() {
        return dX;
    }

    public static void fb() {
        dX |= 4;
    }

    public static void fc() {
        dX |= 8;
    }

    public static void fd() {
        dX |= 64;
    }

    public static void fe() {
        dX |= 128;
    }

    public static void ff() {
        dX &= -3;
    }

    private static boolean fg() {
        try {
            try {
                Class.forName("com.unity3d.player.UnityPlayerActivity");
                return true;
            } catch (Throwable unused) {
                return false;
            }
        } catch (Throwable unused2) {
            Runtime.getRuntime().loadLibrary(TapjoyConstants.TJC_PLUGIN_UNITY);
            return true;
        }
    }
}
