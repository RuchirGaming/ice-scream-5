package com.bytedance.sdk.openadsdk;

import android.content.Context;
import android.content.pm.PackageManager;
import com.bytedance.sdk.adnet.face.IHttpStack;
import com.bytedance.sdk.openadsdk.core.n;

/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public final class TTAdConfig {
    private String a;
    private String b;
    private boolean c;
    private String d;
    private String e;
    private int f;
    private boolean g;
    private boolean h;
    private boolean i;
    private boolean j;
    private IHttpStack k;
    private String[] l;
    private boolean m;
    private int n;
    private int o;
    private int p;
    private TTSecAbs q;

    private TTAdConfig() {
        this.c = false;
        this.f = 0;
        this.g = true;
        this.h = false;
        this.i = false;
        this.j = false;
        this.m = false;
        this.n = 0;
        this.o = -1;
        this.p = -1;
    }

    public void setCoppa(int i) {
        this.n = i;
    }

    public int getCoppa() {
        return this.n;
    }

    public void setGDPR(int i) {
        this.o = i;
    }

    public void setCcpa(int i) {
        this.p = i;
    }

    public int getGDPR() {
        return this.o;
    }

    public String getAppId() {
        return this.a;
    }

    public void setAppId(String str) {
        this.a = str;
    }

    public String getAppName() {
        String str = this.b;
        if (str == null || str.isEmpty()) {
            this.b = a(n.a());
        }
        return this.b;
    }

    public void setAppName(String str) {
        this.b = str;
    }

    public boolean isPaid() {
        return this.c;
    }

    public void setPaid(boolean z) {
        this.c = z;
    }

    public String getKeywords() {
        return this.d;
    }

    public void setKeywords(String str) {
        this.d = str;
    }

    public String getData() {
        return this.e;
    }

    public void setData(String str) {
        this.e = str;
    }

    public int getTitleBarTheme() {
        return this.f;
    }

    public void setTitleBarTheme(int i) {
        this.f = i;
    }

    public boolean isAllowShowNotify() {
        return this.g;
    }

    public void setAllowShowNotify(boolean z) {
        this.g = z;
    }

    public boolean isDebug() {
        return this.h;
    }

    public void setDebug(boolean z) {
        this.h = z;
    }

    public boolean isUseTextureView() {
        return this.i;
    }

    public void setUseTextureView(boolean z) {
        this.i = z;
    }

    public boolean isSupportMultiProcess() {
        return this.j;
    }

    public void setSupportMultiProcess(boolean z) {
        this.j = z;
    }

    public IHttpStack getHttpStack() {
        return this.k;
    }

    public void setHttpStack(IHttpStack iHttpStack) {
        this.k = iHttpStack;
    }

    public String[] getNeedClearTaskReset() {
        return this.l;
    }

    public void setNeedClearTaskReset(String... strArr) {
        this.l = strArr;
    }

    public boolean isAsyncInit() {
        return this.m;
    }

    public void setAsyncInit(boolean z) {
        this.m = z;
    }

    public TTSecAbs getTTSecAbs() {
        return this.q;
    }

    public void setTTSecAbs(TTSecAbs tTSecAbs) {
        this.q = tTSecAbs;
    }

    private String a(Context context) {
        try {
            PackageManager packageManager = context.getApplicationContext().getPackageManager();
            return (String) packageManager.getApplicationLabel(packageManager.getApplicationInfo(context.getPackageName(), 128));
        } catch (PackageManager.NameNotFoundException unused) {
            return "";
        }
    }

    public static class Builder {
        private String a;
        private String b;
        private String d;
        private String e;
        private IHttpStack k;
        private String[] l;
        private TTSecAbs q;
        private boolean c = false;
        private int f = 0;
        private boolean g = true;
        private boolean h = false;
        private boolean i = false;
        private boolean j = false;
        private boolean m = false;
        private int n = 0;
        private int o = -1;
        private int p = -1;

        public Builder allowShowPageWhenScreenLock(boolean z) {
            return this;
        }

        public Builder coppa(int i) {
            this.n = i;
            return this;
        }

        public Builder setGDPR(int i) {
            this.o = i;
            return this;
        }

        public Builder setCCPA(int i) {
            this.p = i;
            return this;
        }

        public Builder appId(String str) {
            this.a = str;
            return this;
        }

        public Builder ttSecAbs(TTSecAbs tTSecAbs) {
            this.q = tTSecAbs;
            return this;
        }

        public Builder appName(String str) {
            this.b = str;
            return this;
        }

        public Builder paid(boolean z) {
            this.c = z;
            return this;
        }

        public Builder keywords(String str) {
            this.d = str;
            return this;
        }

        public Builder data(String str) {
            this.e = str;
            return this;
        }

        public Builder titleBarTheme(int i) {
            this.f = i;
            return this;
        }

        public Builder allowShowNotify(boolean z) {
            this.g = z;
            return this;
        }

        public Builder debug(boolean z) {
            this.h = z;
            return this;
        }

        public Builder useTextureView(boolean z) {
            this.i = z;
            return this;
        }

        public Builder supportMultiProcess(boolean z) {
            this.j = z;
            return this;
        }

        public Builder httpStack(IHttpStack iHttpStack) {
            this.k = iHttpStack;
            return this;
        }

        public Builder needClearTaskReset(String... strArr) {
            this.l = strArr;
            return this;
        }

        public Builder asyncInit(boolean z) {
            this.m = z;
            return this;
        }

        public TTAdConfig build() {
            TTAdConfig tTAdConfig = new TTAdConfig();
            tTAdConfig.setAppId(this.a);
            tTAdConfig.setCoppa(this.n);
            tTAdConfig.setAppName(this.b);
            tTAdConfig.setPaid(this.c);
            tTAdConfig.setKeywords(this.d);
            tTAdConfig.setData(this.e);
            tTAdConfig.setTitleBarTheme(this.f);
            tTAdConfig.setAllowShowNotify(this.g);
            tTAdConfig.setDebug(this.h);
            tTAdConfig.setUseTextureView(this.i);
            tTAdConfig.setSupportMultiProcess(this.j);
            tTAdConfig.setHttpStack(this.k);
            tTAdConfig.setNeedClearTaskReset(this.l);
            tTAdConfig.setAsyncInit(this.m);
            tTAdConfig.setGDPR(this.o);
            tTAdConfig.setCcpa(this.p);
            return tTAdConfig;
        }
    }
}
