package com.inmobi.media;

import org.json.JSONObject;

/* JADX INFO: compiled from: CrashConfig.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class fj extends fa {
    private static final boolean DEFAULT_CATCH_ENABLED = false;
    private static final boolean DEFAULT_CRASH_ENABLED = false;
    private static final long DEFAULT_EVENT_TTL_SEC = 259200;
    private static final long DEFAULT_INGESTION_LATENCY_SEC = 86400;
    private static final int DEFAULT_MAX_BATCH_SIZE = 2;
    private static final int DEFAULT_MAX_EVENTS_TO_PERSIST = 50;
    private static final int DEFAULT_MAX_RETRIES = 3;
    private static final int DEFAULT_MIN_BATCH_SIZE = 1;
    private static final long DEFAULT_PROCESSING_INTERVAL_SEC = 60;
    private static final long DEFAULT_RETRY_INTERVAL_SEC = 10;
    private static final String DEFAULT_URL = "https://crash-metrics.sdk.inmobi.com/trace";
    public boolean catchEnabled;
    public boolean crashEnabled;
    public long eventTTL;
    public int maxEventsToPersist;
    public int maxRetryCount;
    public fl networkType;
    public long processingInterval;
    public long txLatency;
    public String url;

    @Override // com.inmobi.media.fa
    public String b() {
        return "crashReporting";
    }

    public static hq<fj> a() {
        return new hq<>();
    }

    fj(String str) {
        super(str);
        this.url = DEFAULT_URL;
        this.processingInterval = DEFAULT_PROCESSING_INTERVAL_SEC;
        this.maxRetryCount = 3;
        this.maxEventsToPersist = 50;
        this.eventTTL = DEFAULT_EVENT_TTL_SEC;
        this.txLatency = DEFAULT_INGESTION_LATENCY_SEC;
        this.crashEnabled = false;
        this.catchEnabled = false;
        fl flVar = new fl();
        this.networkType = flVar;
        flVar.wifi = new fl.a();
        this.networkType.wifi.retryInterval = DEFAULT_RETRY_INTERVAL_SEC;
        this.networkType.wifi.minBatchSize = 1;
        this.networkType.wifi.maxBatchSize = 2;
        this.networkType.others = new fl.a();
        this.networkType.others.retryInterval = DEFAULT_RETRY_INTERVAL_SEC;
        this.networkType.others.minBatchSize = 1;
        this.networkType.others.maxBatchSize = 2;
    }

    @Override // com.inmobi.media.fa
    public boolean d() {
        if (this.url.trim().length() != 0 && (this.url.startsWith("http://") || this.url.startsWith("https://"))) {
            long j = this.txLatency;
            if (j >= this.processingInterval && j <= this.eventTTL && this.networkType.a(this.maxEventsToPersist) && this.processingInterval > 0 && this.maxRetryCount >= 0 && this.txLatency > 0 && this.eventTTL > 0 && this.maxEventsToPersist > 0) {
                return true;
            }
        }
        return false;
    }

    @Override // com.inmobi.media.fa
    public JSONObject c() {
        return new hq().a(this);
    }
}
