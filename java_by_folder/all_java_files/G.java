package com.yandex.metrica.impl.ob;

import android.os.Bundle;
import android.text.TextUtils;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class G {
    private final Ra a;
    private final Ra b;
    private final Ra c;
    private final Ra d;
    private final Ra e;
    private final Ra f;
    private final Ra g;
    private final Ra h;
    private final Ra i;
    private final long j;
    private final Xw k;

    G(C1411cu c1411cu, C1724om c1724om, Map<String, String> map) {
        this(a(c1411cu.a), a(c1411cu.b), a(c1411cu.d), a(c1411cu.g), a(c1411cu.f), a(Lx.a(C1388by.a(c1411cu.n))), a(Lx.a(map)), new Ra(c1724om.a().a == null ? null : c1724om.a().a.b, c1724om.a().b, c1724om.a().c), new Ra(c1724om.b().a != null ? c1724om.b().a.b : null, c1724om.b().b, c1724om.b().c), new Xw(c1411cu), C1495fy.d());
    }

    public Ra a() {
        return this.g;
    }

    public Ra b() {
        return this.b;
    }

    public Ra c() {
        return this.c;
    }

    public Ra d() {
        return this.h;
    }

    public Ra e() {
        return this.e;
    }

    public Ra f() {
        return this.i;
    }

    public Ra g() {
        return this.d;
    }

    public Ra h() {
        return this.f;
    }

    public long i() {
        return this.j;
    }

    public Xw j() {
        return this.k;
    }

    public Ra k() {
        return this.a;
    }

    public String toString() {
        return "ClientIdentifiersHolder{mUuidData=" + this.a + ", mDeviceIdData=" + this.b + ", mDeviceIdHashData=" + this.c + ", mReportAdUrlData=" + this.d + ", mGetAdUrlData=" + this.e + ", mResponseClidsData=" + this.f + ", mClientClidsForRequestData=" + this.g + ", mGaidData=" + this.h + ", mHoaidData=" + this.i + ", mServerTimeOffset=" + this.j + ", mUiAccessConfig=" + this.k + '}';
    }

    private static Xw b(Bundle bundle) {
        return (Xw) bundle.getParcelable("UiAccessConfig");
    }

    public void a(Bundle bundle) {
        bundle.putParcelable("Uuid", this.a);
        bundle.putParcelable("DeviceId", this.b);
        bundle.putParcelable("DeviceIdHash", this.c);
        bundle.putParcelable("AdUrlReport", this.d);
        bundle.putParcelable("AdUrlGet", this.e);
        bundle.putParcelable("Clids", this.f);
        bundle.putParcelable("RequestClids", this.g);
        bundle.putParcelable(IronSourceConstants.TYPE_GAID, this.h);
        bundle.putParcelable("HOAID", this.i);
        bundle.putParcelable("UiAccessConfig", this.k);
        bundle.putLong("ServerTimeOffset", this.j);
    }

    private static Ra a(Bundle bundle, String str) {
        Ra ra = (Ra) bundle.getParcelable(str);
        return ra == null ? new Ra(null, Na.UNKNOWN, "bundle serialization error") : ra;
    }

    private static Ra a(String str) {
        boolean zIsEmpty = TextUtils.isEmpty(str);
        return new Ra(str, zIsEmpty ? Na.UNKNOWN : Na.OK, zIsEmpty ? "no identifier in startup state" : null);
    }

    public G(Bundle bundle) {
        this(a(bundle, "Uuid"), a(bundle, "DeviceId"), a(bundle, "DeviceIdHash"), a(bundle, "AdUrlReport"), a(bundle, "AdUrlGet"), a(bundle, "Clids"), a(bundle, "RequestClids"), a(bundle, IronSourceConstants.TYPE_GAID), a(bundle, "HOAID"), b(bundle), bundle.getLong("ServerTimeOffset"));
    }

    public G(Ra ra, Ra ra2, Ra ra3, Ra ra4, Ra ra5, Ra ra6, Ra ra7, Ra ra8, Ra ra9, Xw xw, long j) {
        this.a = ra;
        this.b = ra2;
        this.c = ra3;
        this.d = ra4;
        this.e = ra5;
        this.f = ra6;
        this.g = ra7;
        this.h = ra8;
        this.i = ra9;
        this.k = xw;
        this.j = j;
    }
}
