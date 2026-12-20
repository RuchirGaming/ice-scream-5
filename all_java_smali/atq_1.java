package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.location.Location;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import com.tapjoy.TapjoyConstants;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class atq {
    private final hq a;
    private final hr b;
    private final fr c = new fr();
    private final hi d = new hi();
    private final hu e = new hu();
    private final jk f;

    atq(Context context, hg hgVar) {
        this.a = hgVar.e();
        this.b = hgVar.f();
        this.f = jk.a(context);
    }

    private static void a(Uri.Builder builder, String str, im imVar) {
        if (imVar == null || imVar.b()) {
            return;
        }
        a(builder, str, imVar.a());
    }

    private static void a(Uri.Builder builder, String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        builder.appendQueryParameter(str, str2);
    }

    final void a(Context context, Uri.Builder builder) {
        Location locationA;
        a(builder, "app_id", context.getPackageName());
        a(builder, "app_version_code", fd.a(context));
        a(builder, "app_version_name", fd.b(context));
        a(builder, "sdk_version", fr.a());
        a(builder, "sdk_version_name", fr.b());
        a(builder, TapjoyConstants.TJC_DEVICE_TYPE_NAME, this.e.a(context));
        a(builder, "locale", hw.a(context));
        a(builder, "manufacturer", Build.MANUFACTURER);
        a(builder, "model", Build.MODEL);
        a(builder, "os_name", TapjoyConstants.TJC_DEVICE_PLATFORM_TYPE);
        a(builder, TapjoyConstants.TJC_DEVICE_OS_VERSION_NAME, Build.VERSION.RELEASE);
        if (!hi.a(context) && (locationA = this.f.a()) != null) {
            a(builder, "location_timestamp", String.valueOf(locationA.getTime()));
            a(builder, "lat", String.valueOf(locationA.getLatitude()));
            a(builder, "lon", String.valueOf(locationA.getLongitude()));
            a(builder, "precision", String.valueOf(locationA.getAccuracy()));
        }
        if (hi.a(context)) {
            return;
        }
        a(builder, "device-id", this.b.a());
        a(builder, "google_aid", this.a.a());
        a(builder, "huawei_oaid", this.a.b());
    }
}
