package com.inmobi.media;

import android.webkit.URLUtil;
import org.json.JSONObject;

/* JADX INFO: compiled from: SignalsConfig.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class fo extends fa {
    public JSONObject ext;
    public b ice;
    public c unifiedIdServiceConfig;

    /* JADX INFO: compiled from: SignalsConfig.java */
    public static class c {
        public boolean enabled = false;
        public String url = "https://unif-id.ssp.inmobi.com/fetch";
        public int maxRetries = 0;
        public int retryInterval = 0;
        public int timeout = 10;
    }

    @Override // com.inmobi.media.fa
    public String b() {
        return "signals";
    }

    public static hq<fo> a() {
        return new hq<>();
    }

    fo(String str) {
        super(str);
        this.ice = new b();
        this.ext = null;
        this.unifiedIdServiceConfig = new c();
    }

    @Override // com.inmobi.media.fa
    public boolean d() {
        return this.ice.sampleInterval >= 0 && this.ice.stopRequestTimeout >= 0 && this.ice.w.wf >= 0 && this.ice.c.cof >= 0 && URLUtil.isValidUrl(this.unifiedIdServiceConfig.url) && this.unifiedIdServiceConfig.maxRetries >= 0 && this.unifiedIdServiceConfig.timeout >= 0 && this.unifiedIdServiceConfig.retryInterval >= 0;
    }

    /* JADX INFO: compiled from: SignalsConfig.java */
    public static class b {
        public a c;
        public d w;
        public int sampleInterval = 300;
        public int stopRequestTimeout = 3;
        public boolean locationEnabled = false;
        public boolean sessionEnabled = false;

        public b() {
            this.w = new d();
            this.c = new a();
        }
    }

    /* JADX INFO: compiled from: SignalsConfig.java */
    public static final class d {
        public boolean cwe;
        public boolean vwe;
        public int wf;

        private d() {
            this.wf = 0;
            this.vwe = false;
            this.cwe = false;
        }
    }

    /* JADX INFO: compiled from: SignalsConfig.java */
    public static final class a {
        public boolean cce;
        public int cof;
        public boolean oe;
        public boolean vce;

        private a() {
            this.cof = 0;
            this.oe = false;
            this.vce = false;
            this.cce = false;
        }
    }

    @Override // com.inmobi.media.fa
    public JSONObject c() {
        return new hq().a(this);
    }
}
