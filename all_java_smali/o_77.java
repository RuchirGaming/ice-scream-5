package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.content.Intent;
import android.os.ResultReceiver;
import android.os.SystemClock;
import android.webkit.URLUtil;
import com.my.target.ads.Reward;
import com.yandex.mobile.ads.AdActivity;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class o {

    static final class a {
        static final AtomicLong a = new AtomicLong(SystemClock.elapsedRealtime() - 2000);

        static boolean a() {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            long andSet = jElapsedRealtime - a.getAndSet(jElapsedRealtime);
            return andSet < 0 || andSet > 1000;
        }
    }

    private static void a(Context context, String str, ResultReceiver resultReceiver) {
        if (context != null) {
            try {
                context.startActivity(b(context, str, resultReceiver));
            } catch (Exception unused) {
            }
        }
    }

    private static Intent b(Context context, String str, ResultReceiver resultReceiver) {
        Intent intent = new Intent(context, (Class<?>) AdActivity.class);
        intent.putExtra("window_type", "window_type_browser");
        intent.putExtra("extra_receiver", fc.a(resultReceiver));
        intent.putExtra("extra_browser_url", str);
        intent.addFlags(268435456);
        return intent;
    }

    public static void a(Context context, zl zlVar, ab abVar) {
        long jA = ff.a();
        Intent intent = new Intent(context, (Class<?>) AdActivity.class);
        intent.putExtra("window_type", "window_type_fullscreen");
        intent.putExtra("extra_receiver", fc.a((ResultReceiver) abVar));
        intent.putExtra("data_identifier", jA);
        intent.addFlags(268435456);
        zm.a().a(jA, zlVar);
        try {
            context.startActivity(intent);
        } catch (Exception e) {
            kq.c("Failed to show Interstitial Ad. Exception: ".concat(String.valueOf(e)), new Object[0]);
        }
    }

    public static void a(Context context, dc dcVar, String str, ResultReceiver resultReceiver, boolean z) {
        HashMap map = new HashMap();
        map.put("click_type", Reward.DEFAULT);
        dcVar.a(kc.b.CLICK, map);
        if (resultReceiver != null) {
            resultReceiver.send(9, null);
        }
        if (context == null || !a.a()) {
            return;
        }
        if (z && fm.d(str)) {
            a(context, str, resultReceiver);
            return;
        }
        if (fm.a(context, str, true)) {
            if (resultReceiver != null) {
                resultReceiver.send(7, null);
            }
        } else if (URLUtil.isNetworkUrl(str)) {
            a(context, str, resultReceiver);
        }
    }
}
