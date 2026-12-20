package com.yandex.metrica.impl.ob;

import android.net.Uri;
import android.text.TextUtils;
import com.tapjoy.TapjoyConstants;
import com.vungle.warren.model.ReportDBAdapter;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ts, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1859ts extends AbstractC1833ss<C1650ls> {
    private final C1730os b;
    private C1596js c;
    private int d;

    public C1859ts() {
        this(new C1730os());
    }

    private void b(Uri.Builder builder, C1650ls c1650ls) {
        builder.appendQueryParameter("api_key_128", c1650ls.F());
        builder.appendQueryParameter("app_id", c1650ls.s());
        builder.appendQueryParameter("app_platform", c1650ls.e());
        builder.appendQueryParameter("model", c1650ls.p());
        builder.appendQueryParameter("manufacturer", c1650ls.o());
        builder.appendQueryParameter("screen_width", String.valueOf(c1650ls.z()));
        builder.appendQueryParameter("screen_height", String.valueOf(c1650ls.y()));
        builder.appendQueryParameter("screen_dpi", String.valueOf(c1650ls.x()));
        builder.appendQueryParameter("scalefactor", String.valueOf(c1650ls.w()));
        builder.appendQueryParameter(TapjoyConstants.TJC_DEVICE_TYPE_NAME, c1650ls.k());
        builder.appendQueryParameter(TapjoyConstants.TJC_ANDROID_ID, c1650ls.t());
        a(builder, "clids_set", c1650ls.J());
        this.b.a(builder, c1650ls.a());
    }

    private void c(Uri.Builder builder, C1650ls c1650ls) {
        C1596js c1596js = this.c;
        if (c1596js != null) {
            a(builder, "deviceid", c1596js.a, c1650ls.h());
            a(builder, "uuid", this.c.b, c1650ls.B());
            a(builder, "analytics_sdk_version", this.c.c);
            a(builder, "analytics_sdk_version_name", this.c.d);
            a(builder, "app_version_name", this.c.g, c1650ls.f());
            a(builder, "app_build_number", this.c.i, c1650ls.c());
            a(builder, TapjoyConstants.TJC_DEVICE_OS_VERSION_NAME, this.c.j, c1650ls.r());
            a(builder, "os_api_level", this.c.k);
            a(builder, "analytics_sdk_build_number", this.c.e);
            a(builder, "analytics_sdk_build_type", this.c.f);
            a(builder, "app_debuggable", this.c.h);
            a(builder, "locale", this.c.l, c1650ls.n());
            a(builder, "is_rooted", this.c.m, c1650ls.j());
            a(builder, "app_framework", this.c.n, c1650ls.d());
            a(builder, "attribution_id", this.c.o);
            C1596js c1596js2 = this.c;
            a(c1596js2.f, c1596js2.p, builder);
        }
    }

    public void a(C1596js c1596js) {
        this.c = c1596js;
    }

    C1859ts(C1730os c1730os) {
        this.b = c1730os;
    }

    public void a(int i) {
        this.d = i;
    }

    public void a(Uri.Builder builder, C1650ls c1650ls) {
        super.a(builder, c1650ls);
        builder.path(ReportDBAdapter.ReportColumns.TABLE_NAME);
        c(builder, c1650ls);
        b(builder, c1650ls);
        builder.appendQueryParameter("request_id", String.valueOf(this.d));
    }

    private void a(Uri.Builder builder, String str, String str2, String str3) {
        builder.appendQueryParameter(str, C1662md.c(str2, str3));
    }

    private void a(Uri.Builder builder, String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        builder.appendQueryParameter(str, str2);
    }
}
