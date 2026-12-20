package com.yandex.metrica.impl.ob;

import android.content.Context;
import android.graphics.Point;
import android.os.Build;
import android.provider.Settings;
import android.text.TextUtils;
import com.tapjoy.TapjoyConstants;
import java.util.Collections;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class S {
    private static final Object a = new Object();
    private static volatile S b;
    private final a c;
    public final b i;
    public final String j;
    public final String d = TapjoyConstants.TJC_DEVICE_PLATFORM_TYPE;
    public final String e = Build.MANUFACTURER;
    public final String f = Build.MODEL;
    public final String g = Build.VERSION.RELEASE;
    public final int h = Build.VERSION.SDK_INT;
    public final String k = String.valueOf(C1843tc.b.a());
    public final List<String> l = Collections.unmodifiableList(new P(this));

    public static class a {
        private String a;
        private Context b;
        private C1411cu c;

        a(Context context) {
            this.b = context;
            C1742pe.a().b(new C1923we(this.a));
            C1742pe.a().a(this, Ae.class, C1871ue.a(new Q(this)).a());
            this.a = c(this.c) ? a(context) : null;
        }

        private boolean b(C1411cu c1411cu) {
            return c1411cu != null && c1411cu.q.p;
        }

        private synchronized boolean c(C1411cu c1411cu) {
            if (c1411cu == null) {
                c1411cu = this.c;
            }
            return b(c1411cu);
        }

        private String a(Context context) {
            try {
                return Settings.Secure.getString(context.getContentResolver(), TapjoyConstants.TJC_ANDROID_ID);
            } catch (Throwable unused) {
                return null;
            }
        }

        public String a(C1411cu c1411cu) {
            if (TextUtils.isEmpty(this.a) && c(c1411cu)) {
                this.a = a(this.b);
            }
            return this.a;
        }
    }

    public static final class b {
        public final int a;
        public final int b;
        public final int c;
        public final float d;

        b(Point point, int i, float f) {
            this.a = Math.max(point.x, point.y);
            this.b = Math.min(point.x, point.y);
            this.c = i;
            this.d = f;
        }
    }

    private S(Context context) {
        this.c = new a(context);
        this.i = new b(C1843tc.e(context), context.getResources().getDisplayMetrics().densityDpi, context.getResources().getDisplayMetrics().density);
        this.j = C1843tc.d(context).name().toLowerCase(Locale.US);
    }

    public static S a(Context context) {
        if (b == null) {
            synchronized (a) {
                if (b == null) {
                    b = new S(context.getApplicationContext());
                }
            }
        }
        return b;
    }

    public String a() {
        return this.c.a((C1411cu) null);
    }

    public String a(C1411cu c1411cu) {
        return this.c.a(c1411cu);
    }
}
