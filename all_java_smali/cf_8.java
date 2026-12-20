package com.tapjoy.internal;

import android.app.Application;
import android.content.Context;
import android.os.Handler;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class cf {
    private static db a = new db();

    public static String a() {
        return "1.3.16-tapjoy";
    }

    public static void a(Context context) {
        db dbVar = a;
        Context applicationContext = context.getApplicationContext();
        dp.a(applicationContext, "Application Context cannot be null");
        if (dbVar.a) {
            return;
        }
        dbVar.a = true;
        dh dhVarA = dh.a();
        dhVarA.b = new ck(new Handler(), applicationContext, new ch(), dhVarA);
        dd ddVarA = dd.a();
        if (applicationContext instanceof Application) {
            ((Application) applicationContext).registerActivityLifecycleCallbacks(ddVarA);
        }
        dn.a(applicationContext);
        df.a().a = applicationContext != null ? applicationContext.getApplicationContext() : null;
    }

    public static boolean b() {
        return a.a;
    }
}
