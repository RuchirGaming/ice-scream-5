package com.yandex.metrica;

import com.yandex.metrica.impl.ob.C1818sd;
import com.yandex.metrica.impl.ob.Ez;
import com.yandex.metrica.impl.ob.Iz;
import com.yandex.metrica.impl.ob.Jz;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class ReporterConfig {
    public final String apiKey;
    public final Boolean logs;
    public final Integer maxReportsInDatabaseCount;
    public final Integer sessionTimeout;
    public final Boolean statisticsSending;

    public static class Builder {
        private static final Iz<String> a = new Ez(new Jz());
        private final String b;
        private Integer c;
        private Boolean d;
        private Boolean e;
        private Integer f;

        Builder(String str) {
            a.a(str);
            this.b = str;
        }

        public ReporterConfig build() {
            return new ReporterConfig(this);
        }

        public Builder withLogs() {
            this.d = true;
            return this;
        }

        public Builder withMaxReportsInDatabaseCount(int i) {
            this.f = Integer.valueOf(i);
            return this;
        }

        public Builder withSessionTimeout(int i) {
            this.c = Integer.valueOf(i);
            return this;
        }

        public Builder withStatisticsSending(boolean z) {
            this.e = Boolean.valueOf(z);
            return this;
        }
    }

    ReporterConfig(Builder builder) {
        this.apiKey = builder.b;
        this.sessionTimeout = builder.c;
        this.logs = builder.d;
        this.statisticsSending = builder.e;
        this.maxReportsInDatabaseCount = builder.f;
    }

    public static Builder createBuilderFromConfig(ReporterConfig reporterConfig) {
        Builder builderNewConfigBuilder = newConfigBuilder(reporterConfig.apiKey);
        if (C1818sd.a(reporterConfig.sessionTimeout)) {
            builderNewConfigBuilder.withSessionTimeout(reporterConfig.sessionTimeout.intValue());
        }
        if (C1818sd.a(reporterConfig.logs) && reporterConfig.logs.booleanValue()) {
            builderNewConfigBuilder.withLogs();
        }
        if (C1818sd.a(reporterConfig.statisticsSending)) {
            builderNewConfigBuilder.withStatisticsSending(reporterConfig.statisticsSending.booleanValue());
        }
        if (C1818sd.a(reporterConfig.maxReportsInDatabaseCount)) {
            builderNewConfigBuilder.withMaxReportsInDatabaseCount(reporterConfig.maxReportsInDatabaseCount.intValue());
        }
        return builderNewConfigBuilder;
    }

    public static Builder newConfigBuilder(String str) {
        return new Builder(str);
    }

    ReporterConfig(ReporterConfig reporterConfig) {
        this.apiKey = reporterConfig.apiKey;
        this.sessionTimeout = reporterConfig.sessionTimeout;
        this.logs = reporterConfig.logs;
        this.statisticsSending = reporterConfig.statisticsSending;
        this.maxReportsInDatabaseCount = reporterConfig.maxReportsInDatabaseCount;
    }
}
