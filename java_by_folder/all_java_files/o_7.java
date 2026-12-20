package com.yandex.metrica;

import com.yandex.metrica.impl.ob.C1818sd;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class o extends ReporterConfig {
    public final Integer a;
    public final Integer b;
    public final Map<String, String> c;

    public static class a {
        ReporterConfig.Builder a;
        Integer b;
        Integer c;
        LinkedHashMap<String, String> d = new LinkedHashMap<>();

        public a(String str) {
            this.a = ReporterConfig.newConfigBuilder(str);
        }

        public a a(int i) {
            this.c = Integer.valueOf(i);
            return this;
        }

        public a b() {
            this.a.withLogs();
            return this;
        }

        public a c(int i) {
            this.a.withMaxReportsInDatabaseCount(i);
            return this;
        }

        public a d(int i) {
            this.a.withSessionTimeout(i);
            return this;
        }

        public a a(String str, String str2) {
            this.d.put(str, str2);
            return this;
        }

        public a b(int i) {
            this.b = Integer.valueOf(i);
            return this;
        }

        public a a(boolean z) {
            this.a.withStatisticsSending(z);
            return this;
        }

        public o a() {
            return new o(this);
        }
    }

    o(a aVar) {
        super(aVar.a);
        this.b = aVar.b;
        this.a = aVar.c;
        LinkedHashMap<String, String> linkedHashMap = aVar.d;
        this.c = linkedHashMap == null ? null : Collections.unmodifiableMap(linkedHashMap);
    }

    public static o a(ReporterConfig reporterConfig) {
        return new o(reporterConfig);
    }

    public static a a(o oVar) {
        a aVarA = a(oVar.apiKey);
        if (C1818sd.a(oVar.sessionTimeout)) {
            aVarA.d(oVar.sessionTimeout.intValue());
        }
        if (C1818sd.a(oVar.logs) && oVar.logs.booleanValue()) {
            aVarA.b();
        }
        if (C1818sd.a(oVar.statisticsSending)) {
            aVarA.a(oVar.statisticsSending.booleanValue());
        }
        if (C1818sd.a(oVar.maxReportsInDatabaseCount)) {
            aVarA.c(oVar.maxReportsInDatabaseCount.intValue());
        }
        if (C1818sd.a(oVar.a)) {
            aVarA.a(oVar.a.intValue());
        }
        if (C1818sd.a(oVar.b)) {
            aVarA.b(oVar.b.intValue());
        }
        if (C1818sd.a((Object) oVar.c)) {
            for (Map.Entry<String, String> entry : oVar.c.entrySet()) {
                aVarA.a(entry.getKey(), entry.getValue());
            }
        }
        return aVarA;
    }

    private o(ReporterConfig reporterConfig) {
        super(reporterConfig);
        if (reporterConfig instanceof o) {
            o oVar = (o) reporterConfig;
            this.a = oVar.a;
            this.b = oVar.b;
            this.c = oVar.c;
            return;
        }
        this.a = null;
        this.b = null;
        this.c = null;
    }

    public static a a(String str) {
        return new a(str);
    }
}
