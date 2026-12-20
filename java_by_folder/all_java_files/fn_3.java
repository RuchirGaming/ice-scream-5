package com.inmobi.media;

import com.inmobi.commons.utils.json.Constructor;
import com.ironsource.environment.TokenConstants;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: compiled from: RootConfig.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class fn extends fa {
    private static final long DEFAULT_EXPIRY = 86400;
    private static final String DEFAULT_FALLBACK_URL = "https://config.inmobi.com/config-server/v1/config/secure.cfg";
    private static final int DEFAULT_MAX_RETRIES = 3;
    private static final int DEFAULT_RETRY_INTERVAL = 60;
    private static final String DEFAULT_URL = "";
    private static final int DEFAULT_WAIT_TIME = 3;
    private static final Object sAcquisitionLock = new Object();
    private List<a> components;
    private b gdpr;
    c latestSdkInfo;
    private int maxRetries;
    private boolean monetizationDisabled;
    private int retryInterval;
    int waitTime;

    /* JADX INFO: compiled from: RootConfig.java */
    public static final class b {
        boolean transmitRequest = true;
    }

    /* JADX INFO: compiled from: RootConfig.java */
    public static final class c {
        String version = gv.b();
        String url = gv.e();
    }

    @Override // com.inmobi.media.fa
    public String b() {
        return TokenConstants.MINIMIZED_IS_ROOT_DEVICE;
    }

    public static hq<fn> a() {
        return new hq().a(new hv("components", fn.class), (hu) new hs(new Constructor<List<a>>() { // from class: com.inmobi.media.fn.1
            @Override // com.inmobi.commons.utils.json.Constructor
            public final /* synthetic */ List<a> construct() {
                return new ArrayList();
            }
        }, a.class));
    }

    fn(String str) {
        super(str);
        this.maxRetries = 3;
        this.retryInterval = 60;
        this.waitTime = 3;
        this.monetizationDisabled = false;
        this.components = new ArrayList();
        this.latestSdkInfo = new c();
        this.gdpr = new b();
    }

    public boolean a(fn fnVar) {
        return ((g() == null && fnVar.g() == null) || (g() != null && g().equals(fnVar.g()))) && fnVar.maxRetries == this.maxRetries && fnVar.retryInterval == this.retryInterval && fnVar.waitTime == this.waitTime && fnVar.monetizationDisabled == this.monetizationDisabled;
    }

    @Override // com.inmobi.media.fa
    public JSONObject c() {
        return a().a(this);
    }

    @Override // com.inmobi.media.fa
    public boolean d() {
        if (this.components == null || this.maxRetries < 0 || this.retryInterval < 0 || this.waitTime < 0 || this.latestSdkInfo.version.trim().length() == 0 || (!this.latestSdkInfo.url.startsWith("http://") && !this.latestSdkInfo.url.startsWith("https://"))) {
            return false;
        }
        synchronized (sAcquisitionLock) {
            for (int i = 0; i < this.components.size(); i++) {
                a aVar = this.components.get(i);
                if (aVar.type.trim().length() == 0) {
                    return false;
                }
                if (aVar.expiry >= 0 && aVar.expiry <= 864000) {
                    if (c(aVar.url)) {
                        return false;
                    }
                    if (TokenConstants.MINIMIZED_IS_ROOT_DEVICE.equals(aVar.type) && c(aVar.fallbackUrl)) {
                        return false;
                    }
                }
                return false;
            }
            return this.gdpr != null;
        }
    }

    private static boolean c(String str) {
        if (str == null || str.trim().length() == 0) {
            return true;
        }
        return (str.startsWith("http://") || str.startsWith("https://")) ? false : true;
    }

    public long a(String str) {
        synchronized (sAcquisitionLock) {
            for (int i = 0; i < this.components.size(); i++) {
                a aVar = this.components.get(i);
                if (str.equals(aVar.type)) {
                    return aVar.expiry;
                }
            }
            return DEFAULT_EXPIRY;
        }
    }

    public int e() {
        return this.maxRetries;
    }

    public int h() {
        return this.retryInterval;
    }

    public boolean i() {
        return this.monetizationDisabled;
    }

    public boolean j() {
        b bVar = this.gdpr;
        return bVar == null || bVar.transmitRequest;
    }

    public String b(String str) {
        synchronized (sAcquisitionLock) {
            for (int i = 0; i < this.components.size(); i++) {
                a aVar = this.components.get(i);
                if (str.equals(aVar.type)) {
                    return aVar.url;
                }
            }
            return "";
        }
    }

    final String k() {
        synchronized (sAcquisitionLock) {
            for (a aVar : this.components) {
                if (TokenConstants.MINIMIZED_IS_ROOT_DEVICE.equals(aVar.type)) {
                    return aVar.fallbackUrl;
                }
            }
            return DEFAULT_FALLBACK_URL;
        }
    }

    /* JADX INFO: compiled from: RootConfig.java */
    public static final class a {
        long expiry;
        String fallbackUrl = fn.DEFAULT_FALLBACK_URL;
        String type;
        String url;
    }
}
