package com.yandex.metrica.impl.ob;

import android.net.Uri;
import com.tapjoy.TapjoyConstants;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.rs, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1807rs extends AbstractC1833ss<C1351ao> {
    private final C1730os b;
    private long c;

    public C1807rs() {
        this(new C1730os());
    }

    public void a(Uri.Builder builder, C1351ao c1351ao) {
        super.a(builder, c1351ao);
        builder.appendPath("location");
        builder.appendQueryParameter("deviceid", c1351ao.h());
        builder.appendQueryParameter(TapjoyConstants.TJC_DEVICE_TYPE_NAME, c1351ao.k());
        builder.appendQueryParameter("uuid", c1351ao.B());
        builder.appendQueryParameter("analytics_sdk_version_name", c1351ao.b());
        builder.appendQueryParameter("analytics_sdk_build_number", c1351ao.l());
        builder.appendQueryParameter("analytics_sdk_build_type", c1351ao.m());
        a(c1351ao.m(), c1351ao.g(), builder);
        builder.appendQueryParameter("app_version_name", c1351ao.f());
        builder.appendQueryParameter("app_build_number", c1351ao.c());
        builder.appendQueryParameter(TapjoyConstants.TJC_DEVICE_OS_VERSION_NAME, c1351ao.r());
        builder.appendQueryParameter("os_api_level", String.valueOf(c1351ao.q()));
        builder.appendQueryParameter("is_rooted", c1351ao.j());
        builder.appendQueryParameter("app_framework", c1351ao.d());
        builder.appendQueryParameter("app_id", c1351ao.s());
        builder.appendQueryParameter("app_platform", c1351ao.e());
        builder.appendQueryParameter(TapjoyConstants.TJC_ANDROID_ID, c1351ao.t());
        builder.appendQueryParameter("request_id", String.valueOf(this.c));
        this.b.a(builder, c1351ao.a());
    }

    C1807rs(C1730os c1730os) {
        this.b = c1730os;
    }

    public void a(long j) {
        this.c = j;
    }
}
