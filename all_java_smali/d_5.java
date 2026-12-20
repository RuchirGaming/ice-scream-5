package com.pgl.sys.ces;

import android.content.Context;
import com.pgl.a.b.f;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class d {
    public static int a = 0;
    public static long b = 3600;
    public static long c;

    public static synchronized void a(Context context) {
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        if (jCurrentTimeMillis - c >= b) {
            int i = 0;
            b.d = false;
            a = 0;
            c = jCurrentTimeMillis;
            while (i < 3) {
                if (!b.d && a < 3) {
                    b(context);
                    a++;
                }
                i++;
                f.a(i * 5000);
                if (b.d) {
                    break;
                }
            }
        }
    }

    private static void b(Context context) {
        new com.pgl.sys.ces.c.b(context, b.d()).a(2, 2, null);
    }
}
