package com.yandex.metrica;

import android.location.Location;
import com.yandex.metrica.impl.ob.C1818sd;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class u extends YandexMetricaConfig {
    public final String a;
    public final Map<String, String> b;
    public final String c;
    public final List<String> d;
    public final Integer e;
    public final Integer f;
    public final Integer g;
    public final Map<String, String> h;
    public final Boolean i;
    public final Boolean j;
    public final Boolean k;
    public final n l;
    public final i m;

    public static final class a {
        private YandexMetricaConfig.Builder a;
        private String b;
        private List<String> c;
        private Integer d;
        private Map<String, String> e;
        public String f;
        private Integer g;
        private Integer h;
        private LinkedHashMap<String, String> i = new LinkedHashMap<>();
        private Boolean j;
        private Boolean k;
        private n l;
        private Boolean m;
        private i n;

        protected a(String str) {
            this.a = YandexMetricaConfig.newConfigBuilder(str);
        }

        public a a(String str) {
            this.a.withAppVersion(str);
            return this;
        }

        public a b(boolean z) {
            this.m = Boolean.valueOf(z);
            return this;
        }

        public a c(String str) {
            this.f = str;
            return this;
        }

        public a d(boolean z) {
            this.a.withInstalledAppCollecting(z);
            return this;
        }

        public a e(int i) {
            this.a.withSessionTimeout(i);
            return this;
        }

        public a f(boolean z) {
            this.a.withNativeCrashReporting(z);
            return this;
        }

        public a g(boolean z) {
            this.k = Boolean.valueOf(z);
            return this;
        }

        public a h(boolean z) {
            this.a.withStatisticsSending(z);
            return this;
        }

        public a a(Location location) {
            this.a.withLocation(location);
            return this;
        }

        public a b() {
            this.a.withLogs();
            return this;
        }

        public a c(boolean z) {
            this.a.withCrashReporting(z);
            return this;
        }

        public a d(int i) {
            this.a.withMaxReportsInDatabaseCount(i);
            return this;
        }

        public a e(boolean z) {
            this.a.withLocationTracking(z);
            return this;
        }

        public a a(List<String> list) {
            this.c = list;
            return this;
        }

        public a b(String str, String str2) {
            this.a.withErrorEnvironmentValue(str, str2);
            return this;
        }

        public a c(int i) {
            this.h = Integer.valueOf(i);
            return this;
        }

        public a a(int i) {
            if (i >= 0) {
                this.d = Integer.valueOf(i);
                return this;
            }
            throw new IllegalArgumentException(String.format(Locale.US, "Invalid %1$s. %1$s should be positive.", "App Build Number"));
        }

        public a b(String str) {
            this.b = str;
            return this;
        }

        public a b(int i) {
            this.g = Integer.valueOf(i);
            return this;
        }

        public a a(Map<String, String> map, Boolean bool) {
            this.j = bool;
            this.e = map;
            return this;
        }

        public a a(PreloadInfo preloadInfo) {
            this.a.withPreloadInfo(preloadInfo);
            return this;
        }

        public a a(boolean z) {
            this.a.handleFirstActivationAsUpdate(z);
            return this;
        }

        public a a(String str, String str2) {
            this.i.put(str, str2);
            return this;
        }

        public a a(n nVar) {
            this.l = nVar;
            return this;
        }

        public a a(i iVar) {
            this.n = iVar;
            return this;
        }

        public u a() {
            return new u(this);
        }
    }

    public static a a(String str) {
        return new a(str);
    }

    public static u b(YandexMetricaConfig yandexMetricaConfig) {
        return yandexMetricaConfig instanceof u ? (u) yandexMetricaConfig : new u(yandexMetricaConfig);
    }

    public u(YandexMetricaConfig yandexMetricaConfig) {
        super(yandexMetricaConfig);
        this.a = null;
        this.b = null;
        this.e = null;
        this.f = null;
        this.g = null;
        this.c = null;
        this.h = null;
        this.i = null;
        this.j = null;
        this.d = null;
        this.l = null;
        this.k = null;
        this.m = null;
    }

    public static a a(u uVar) {
        a aVarA = a((YandexMetricaConfig) uVar).a(new ArrayList());
        if (C1818sd.a((Object) uVar.a)) {
            aVarA.b(uVar.a);
        }
        if (C1818sd.a((Object) uVar.b) && C1818sd.a(uVar.i)) {
            aVarA.a(uVar.b, uVar.i);
        }
        if (C1818sd.a(uVar.e)) {
            aVarA.a(uVar.e.intValue());
        }
        if (C1818sd.a(uVar.f)) {
            aVarA.b(uVar.f.intValue());
        }
        if (C1818sd.a(uVar.g)) {
            aVarA.c(uVar.g.intValue());
        }
        if (C1818sd.a((Object) uVar.c)) {
            aVarA.c(uVar.c);
        }
        if (C1818sd.a((Object) uVar.h)) {
            for (Map.Entry<String, String> entry : uVar.h.entrySet()) {
                aVarA.a(entry.getKey(), entry.getValue());
            }
        }
        if (C1818sd.a(uVar.j)) {
            aVarA.g(uVar.j.booleanValue());
        }
        if (C1818sd.a((Object) uVar.d)) {
            aVarA.a(uVar.d);
        }
        if (C1818sd.a(uVar.l)) {
            aVarA.a(uVar.l);
        }
        if (C1818sd.a(uVar.k)) {
            aVarA.b(uVar.k.booleanValue());
        }
        return aVarA;
    }

    private u(a aVar) {
        super(aVar.a);
        this.e = aVar.d;
        List list = aVar.c;
        this.d = list == null ? null : Collections.unmodifiableList(list);
        this.a = aVar.b;
        Map map = aVar.e;
        this.b = map != null ? Collections.unmodifiableMap(map) : null;
        this.g = aVar.h;
        this.f = aVar.g;
        this.c = aVar.f;
        this.h = Collections.unmodifiableMap(aVar.i);
        this.i = aVar.j;
        this.j = aVar.k;
        this.l = aVar.l;
        this.k = aVar.m;
        this.m = aVar.n;
    }

    public static a a(YandexMetricaConfig yandexMetricaConfig) {
        a aVarA = a(yandexMetricaConfig.apiKey);
        if (C1818sd.a((Object) yandexMetricaConfig.appVersion)) {
            aVarA.a(yandexMetricaConfig.appVersion);
        }
        if (C1818sd.a(yandexMetricaConfig.sessionTimeout)) {
            aVarA.e(yandexMetricaConfig.sessionTimeout.intValue());
        }
        if (C1818sd.a(yandexMetricaConfig.crashReporting)) {
            aVarA.c(yandexMetricaConfig.crashReporting.booleanValue());
        }
        if (C1818sd.a(yandexMetricaConfig.nativeCrashReporting)) {
            aVarA.f(yandexMetricaConfig.nativeCrashReporting.booleanValue());
        }
        if (C1818sd.a(yandexMetricaConfig.location)) {
            aVarA.a(yandexMetricaConfig.location);
        }
        if (C1818sd.a(yandexMetricaConfig.locationTracking)) {
            aVarA.e(yandexMetricaConfig.locationTracking.booleanValue());
        }
        if (C1818sd.a(yandexMetricaConfig.installedAppCollecting)) {
            aVarA.d(yandexMetricaConfig.installedAppCollecting.booleanValue());
        }
        if (C1818sd.a(yandexMetricaConfig.logs) && yandexMetricaConfig.logs.booleanValue()) {
            aVarA.b();
        }
        if (C1818sd.a(yandexMetricaConfig.preloadInfo)) {
            aVarA.a(yandexMetricaConfig.preloadInfo);
        }
        if (C1818sd.a(yandexMetricaConfig.firstActivationAsUpdate)) {
            aVarA.a(yandexMetricaConfig.firstActivationAsUpdate.booleanValue());
        }
        if (C1818sd.a(yandexMetricaConfig.statisticsSending)) {
            aVarA.h(yandexMetricaConfig.statisticsSending.booleanValue());
        }
        if (C1818sd.a(yandexMetricaConfig.maxReportsInDatabaseCount)) {
            aVarA.d(yandexMetricaConfig.maxReportsInDatabaseCount.intValue());
        }
        if (C1818sd.a((Object) yandexMetricaConfig.errorEnvironment)) {
            for (Map.Entry<String, String> entry : yandexMetricaConfig.errorEnvironment.entrySet()) {
                aVarA.b(entry.getKey(), entry.getValue());
            }
        }
        a(yandexMetricaConfig, aVarA);
        return aVarA;
    }

    private static void a(YandexMetricaConfig yandexMetricaConfig, a aVar) {
        if (yandexMetricaConfig instanceof u) {
            u uVar = (u) yandexMetricaConfig;
            if (C1818sd.a((Object) uVar.d)) {
                aVar.a(uVar.d);
            }
            if (C1818sd.a(uVar.m)) {
                aVar.a(uVar.m);
            }
        }
    }
}
