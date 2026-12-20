package com.yandex.metrica;

import android.content.ContentValues;
import android.location.Location;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.ironsource.sdk.constants.Constants;
import com.yandex.metrica.impl.ob.C1618kn;
import com.yandex.metrica.impl.ob.C1818sd;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
@Deprecated
public class CounterConfiguration implements Parcelable {
    public static final Parcelable.Creator<CounterConfiguration> CREATOR = new f();
    private final ContentValues a;

    public enum a {
        MAIN(Constants.ParametersKeys.MAIN),
        MANUAL("manual"),
        APPMETRICA("appmetrica"),
        COMMUTATION("commutation"),
        SELF_DIAGNOSTIC_MAIN("self_diagnostic_main"),
        SELF_DIAGNOSTIC_MANUAL("self_diagnostic_manual"),
        CRASH("crash");

        private final String i;

        a(String str) {
            this.i = str;
        }

        public String a() {
            return this.i;
        }

        public static a a(String str) {
            for (a aVar : values()) {
                if (aVar.i.equals(str)) {
                    return aVar;
                }
            }
            return MAIN;
        }
    }

    public CounterConfiguration(CounterConfiguration counterConfiguration) {
        synchronized (counterConfiguration) {
            this.a = new ContentValues(counterConfiguration.a);
            r();
        }
    }

    private void a(Integer num) {
        if (C1818sd.a(num)) {
            b(num.intValue());
        }
    }

    private void b(Integer num) {
        if (C1818sd.a(num)) {
            c(num.intValue());
        }
    }

    private void c(u uVar) {
        if (C1818sd.a(uVar.installedAppCollecting)) {
            a(uVar.installedAppCollecting.booleanValue());
        }
    }

    private void d(Integer num) {
        if (C1818sd.a(num)) {
            d(num.intValue());
        }
    }

    private void e(String str) {
        if (C1818sd.a((Object) str)) {
            a(str);
        }
    }

    private void f(String str) {
        if ("20799a27-fa80-4b36-b2db-0f8141f24180".equals(str)) {
            a(a.APPMETRICA);
        } else {
            a(a.MANUAL);
        }
    }

    private void g(u uVar) {
        if (C1818sd.a(uVar.location)) {
            a(uVar.location);
        }
    }

    private void h(u uVar) {
        if (C1818sd.a(uVar.j)) {
            f(uVar.j.booleanValue());
        }
    }

    private void r() {
        if (this.a.containsKey("CFG_REPORTER_TYPE")) {
            return;
        }
        if (this.a.containsKey("CFG_MAIN_REPORTER")) {
            if (this.a.getAsBoolean("CFG_MAIN_REPORTER").booleanValue()) {
                a(a.MAIN);
                return;
            } else {
                f(a());
                return;
            }
        }
        if (this.a.containsKey("CFG_COMMUTATION_REPORTER") && this.a.getAsBoolean("CFG_COMMUTATION_REPORTER").booleanValue()) {
            a(a.COMMUTATION);
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public Integer i() {
        return this.a.getAsInteger("CFG_MAX_REPORTS_COUNT");
    }

    public Integer j() {
        return this.a.getAsInteger("MAX_REPORTS_IN_DB_COUNT");
    }

    public Boolean k() {
        return this.a.getAsBoolean("CFG_NATIVE_CRASHES_ENABLED");
    }

    public a l() {
        return a.a(this.a.getAsString("CFG_REPORTER_TYPE"));
    }

    public Integer m() {
        return this.a.getAsInteger("CFG_SESSION_TIMEOUT");
    }

    public Boolean n() {
        return this.a.getAsBoolean("CFG_STATISTICS_SENDING");
    }

    public Boolean o() {
        return this.a.getAsBoolean("CFG_IS_FIRST_ACTIVATION_AS_UPDATE");
    }

    public Boolean p() {
        return this.a.getAsBoolean("CFG_LOCATION_TRACKING");
    }

    public Boolean q() {
        return this.a.getAsBoolean("CFG_IS_LOG_ENABLED");
    }

    public synchronized String toString() {
        return "CounterConfiguration{mParamsMapping=" + this.a + '}';
    }

    @Override // android.os.Parcelable
    public synchronized void writeToParcel(Parcel parcel, int i) {
        Bundle bundle = new Bundle();
        bundle.putParcelable("com.yandex.metrica.CounterConfiguration.data", this.a);
        parcel.writeBundle(bundle);
    }

    private void a(Boolean bool) {
        if (C1818sd.a(bool)) {
            e(bool.booleanValue());
        }
    }

    private void b(u uVar) {
        if (TextUtils.isEmpty(uVar.appVersion)) {
            return;
        }
        b(uVar.appVersion);
    }

    private void c(Boolean bool) {
        if (C1818sd.a(bool)) {
            g(bool.booleanValue());
        }
    }

    private void d(u uVar) {
        if (C1818sd.a((Object) uVar.a)) {
            c(uVar.a);
        }
    }

    private void e(u uVar) {
        if (C1818sd.a(uVar.firstActivationAsUpdate)) {
            b(uVar.firstActivationAsUpdate.booleanValue());
        }
    }

    public Boolean g() {
        return this.a.getAsBoolean("CFG_LOCATION_ALLOWED_BY_BRIDGE");
    }

    public Location h() {
        if (this.a.containsKey("CFG_MANUAL_LOCATION")) {
            return C1618kn.a(this.a.getAsByteArray("CFG_MANUAL_LOCATION"));
        }
        return null;
    }

    private void f(u uVar) {
        if (C1818sd.a(uVar.locationTracking)) {
            d(uVar.locationTracking.booleanValue());
        }
    }

    public final synchronized void g(boolean z) {
        this.a.put("CFG_STATISTICS_SENDING", Boolean.valueOf(z));
    }

    private void a(u uVar) {
        if (C1818sd.a(uVar.e)) {
            a(uVar.e.intValue());
        }
    }

    private void c(Integer num) {
        if (C1818sd.a(num)) {
            this.a.put("MAX_REPORTS_IN_DB_COUNT", num);
        }
    }

    public synchronized void d(int i) {
        this.a.put("CFG_SESSION_TIMEOUT", Integer.valueOf(i));
    }

    public String e() {
        return this.a.getAsString("CFG_DEVICE_SIZE_TYPE");
    }

    public CounterConfiguration() {
        this.a = new ContentValues();
    }

    private void b(Boolean bool) {
        if (C1818sd.a(bool)) {
            this.a.put("CFG_NATIVE_CRASHES_ENABLED", bool);
        }
    }

    public synchronized void d(String str) {
        this.a.put("CFG_UUID", str);
    }

    public synchronized void e(boolean z) {
        this.a.put("CFG_IS_LOG_ENABLED", Boolean.valueOf(z));
    }

    public Integer f() {
        return this.a.getAsInteger("CFG_DISPATCH_PERIOD");
    }

    public synchronized void a(String str) {
        this.a.put("CFG_API_KEY", str);
    }

    public synchronized void c(int i) {
        ContentValues contentValues = this.a;
        if (i <= 0) {
            i = Integer.MAX_VALUE;
        }
        contentValues.put("CFG_MAX_REPORTS_COUNT", Integer.valueOf(i));
    }

    public synchronized void d(boolean z) {
        this.a.put("CFG_LOCATION_TRACKING", Boolean.valueOf(z));
    }

    public synchronized void f(boolean z) {
        this.a.put("CFG_PERMISSIONS_COLLECTING", Boolean.valueOf(z));
    }

    public CounterConfiguration(String str) {
        this();
        synchronized (this) {
            a(str);
        }
    }

    public String a() {
        return this.a.getAsString("CFG_API_KEY");
    }

    public synchronized void b(int i) {
        this.a.put("CFG_DISPATCH_PERIOD", Integer.valueOf(i));
    }

    public final synchronized void c(String str) {
        ContentValues contentValues = this.a;
        if (TextUtils.isEmpty(str)) {
            str = null;
        }
        contentValues.put("CFG_DEVICE_SIZE_TYPE", str);
    }

    public Boolean d() {
        return this.a.getAsBoolean("CFG_COLLECT_INSTALLED_APPS");
    }

    public synchronized void a(int i) {
        this.a.put("CFG_APP_VERSION_CODE", String.valueOf(i));
    }

    public final synchronized void b(String str) {
        this.a.put("CFG_APP_VERSION", str);
    }

    public synchronized void c(boolean z) {
        this.a.put("CFG_LOCATION_ALLOWED_BY_BRIDGE", Boolean.valueOf(z));
    }

    public synchronized void a(boolean z) {
        this.a.put("CFG_COLLECT_INSTALLED_APPS", Boolean.valueOf(z));
    }

    public String b() {
        return this.a.getAsString("CFG_APP_VERSION_CODE");
    }

    public String c() {
        return this.a.getAsString("CFG_APP_VERSION");
    }

    public final synchronized void a(Location location) {
        this.a.put("CFG_MANUAL_LOCATION", C1618kn.a(location));
    }

    public final synchronized void b(boolean z) {
        this.a.put("CFG_IS_FIRST_ACTIVATION_AS_UPDATE", Boolean.valueOf(z));
    }

    public synchronized void c(Bundle bundle) {
        bundle.putParcelable("COUNTER_CFG_OBJ", this);
    }

    public CounterConfiguration(u uVar, a aVar) {
        this();
        synchronized (this) {
            e(uVar.apiKey);
            d(uVar.sessionTimeout);
            g(uVar);
            f(uVar);
            c(uVar);
            d(uVar);
            a(uVar.f);
            b(uVar.g);
            b(uVar);
            a(uVar);
            h(uVar);
            e(uVar);
            c(uVar.statisticsSending);
            c(uVar.maxReportsInDatabaseCount);
            b(uVar.nativeCrashReporting);
            a(aVar);
        }
    }

    public synchronized void a(a aVar) {
        this.a.put("CFG_REPORTER_TYPE", aVar.a());
    }

    public synchronized void b(Bundle bundle) {
        if (bundle == null) {
            return;
        }
        if (bundle.getInt("CFG_DISPATCH_PERIOD") != 0) {
            b(bundle.getInt("CFG_DISPATCH_PERIOD"));
        }
        if (bundle.getInt("CFG_SESSION_TIMEOUT") != 0) {
            d(bundle.getInt("CFG_SESSION_TIMEOUT"));
        }
        if (bundle.getInt("CFG_MAX_REPORTS_COUNT") != 0) {
            c(bundle.getInt("CFG_MAX_REPORTS_COUNT"));
        }
        if (bundle.getString("CFG_API_KEY") != null && !"-1".equals(bundle.getString("CFG_API_KEY"))) {
            a(bundle.getString("CFG_API_KEY"));
        }
    }

    public static CounterConfiguration a(Bundle bundle) {
        CounterConfiguration counterConfiguration = null;
        if (bundle != null) {
            try {
                counterConfiguration = (CounterConfiguration) bundle.getParcelable("COUNTER_CFG_OBJ");
            } catch (Throwable unused) {
                return null;
            }
        }
        if (counterConfiguration == null) {
            counterConfiguration = new CounterConfiguration();
        }
        counterConfiguration.b(bundle);
        return counterConfiguration;
    }

    public CounterConfiguration(o oVar) {
        this();
        synchronized (this) {
            e(oVar.apiKey);
            d(oVar.sessionTimeout);
            a(oVar.a);
            b(oVar.b);
            a(oVar.logs);
            c(oVar.statisticsSending);
            c(oVar.maxReportsInDatabaseCount);
            f(oVar.apiKey);
        }
    }

    CounterConfiguration(ContentValues contentValues) {
        this.a = contentValues;
        r();
    }
}
