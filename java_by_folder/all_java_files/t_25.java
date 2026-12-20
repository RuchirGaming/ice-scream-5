package com.applovin.impl.sdk.e;

import android.text.TextUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.AppLovinErrorCodes;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public abstract class t<T> extends a implements com.applovin.impl.sdk.network.b.c<T> {
    private final com.applovin.impl.sdk.network.c<T> a;
    private final com.applovin.impl.sdk.network.b.c<T> c;
    protected com.applovin.impl.sdk.network.b.a d;
    private o.a e;
    private com.applovin.impl.sdk.c.b<String> f;
    private com.applovin.impl.sdk.c.b<String> g;

    public t(com.applovin.impl.sdk.network.c<T> cVar, com.applovin.impl.sdk.k kVar) {
        this(cVar, kVar, false);
    }

    public t(com.applovin.impl.sdk.network.c<T> cVar, final com.applovin.impl.sdk.k kVar, boolean z) {
        super("TaskRepeatRequest", kVar, z);
        this.e = o.a.BACKGROUND;
        this.f = null;
        this.g = null;
        if (cVar == null) {
            throw new IllegalArgumentException("No request specified");
        }
        this.a = cVar;
        this.d = new com.applovin.impl.sdk.network.b.a();
        this.c = new com.applovin.impl.sdk.network.b.c<T>() { // from class: com.applovin.impl.sdk.e.t.1
            @Override // com.applovin.impl.sdk.network.b.c
            public void a(int i, String str) {
                t tVar;
                com.applovin.impl.sdk.c.b bVar;
                long millis;
                boolean z2 = false;
                boolean z3 = i < 200 || i >= 500;
                boolean z4 = i == 429;
                if ((i != -1009) && (z3 || z4 || t.this.a.m())) {
                    String strF = t.this.a.f();
                    if (t.this.a.h() > 0) {
                        t.this.c("Unable to send request due to server failure (code " + i + "). " + t.this.a.h() + " attempts left, retrying in " + TimeUnit.MILLISECONDS.toSeconds(t.this.a.k()) + " seconds...");
                        int iH = t.this.a.h() - 1;
                        t.this.a.a(iH);
                        if (iH == 0) {
                            t tVar2 = t.this;
                            tVar2.c(tVar2.f);
                            if (StringUtils.isValidString(strF) && strF.length() >= 4) {
                                t.this.b("Switching to backup endpoint " + strF);
                                t.this.a.a(strF);
                                z2 = true;
                            }
                        }
                        if (((Boolean) kVar.a(com.applovin.impl.sdk.c.b.df)).booleanValue() && z2) {
                            millis = 0;
                        } else {
                            millis = t.this.a.l() ? TimeUnit.SECONDS.toMillis((long) Math.pow(2.0d, t.this.a.i())) : t.this.a.k();
                        }
                        o oVarQ = kVar.Q();
                        t tVar3 = t.this;
                        oVarQ.a(tVar3, tVar3.e, millis);
                        return;
                    }
                    if (strF == null || !strF.equals(t.this.a.a())) {
                        tVar = t.this;
                        bVar = tVar.f;
                    } else {
                        tVar = t.this;
                        bVar = tVar.g;
                    }
                    tVar.c(bVar);
                }
                t.this.a(i, str);
            }

            @Override // com.applovin.impl.sdk.network.b.c
            public void a(T t, int i) {
                t.this.a.a(0);
                t.this.a(t, i);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public <ST> void c(com.applovin.impl.sdk.c.b<ST> bVar) {
        if (bVar != null) {
            com.applovin.impl.sdk.c.c cVarI = d().I();
            cVarI.a((com.applovin.impl.sdk.c.b<?>) bVar, (Object) bVar.b());
            cVarI.a();
        }
    }

    public abstract void a(int i, String str);

    public void a(com.applovin.impl.sdk.c.b<String> bVar) {
        this.f = bVar;
    }

    public void a(o.a aVar) {
        this.e = aVar;
    }

    public abstract void a(T t, int i);

    public void b(com.applovin.impl.sdk.c.b<String> bVar) {
        this.g = bVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        int i;
        com.applovin.impl.sdk.network.b bVarP = d().P();
        if (!d().c() && !d().d()) {
            com.applovin.impl.sdk.r.i("AppLovinSdk", "AppLovin SDK is disabled");
            i = -22;
        } else {
            if (StringUtils.isValidString(this.a.a()) && this.a.a().length() >= 4) {
                if (TextUtils.isEmpty(this.a.b())) {
                    this.a.b(this.a.e() != null ? "POST" : "GET");
                }
                bVarP.a(this.a, this.d, this.c);
                return;
            }
            d("Task has an invalid or null request endpoint.");
            i = AppLovinErrorCodes.INVALID_URL;
        }
        a(i, (String) null);
    }
}
