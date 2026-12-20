package com.fyber.inneractive.sdk.h;

import android.text.TextUtils;
import com.fyber.inneractive.sdk.config.IAConfigManager;
import java.security.InvalidParameterException;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
abstract class h {
    Map<String, Object> a;
    private String b;
    private String c = null;

    public abstract boolean d();

    h(String str) {
        if (TextUtils.isEmpty(str)) {
            throw new InvalidParameterException();
        }
        this.a = new HashMap();
        this.b = str;
    }

    public String a() {
        return this.b;
    }

    protected final void a(String str, Object obj) {
        if (TextUtils.isEmpty(str) || obj == null) {
            return;
        }
        this.a.put(str, obj);
    }

    public void b() {
        if (d()) {
            c cVarR = IAConfigManager.r();
            cVarR.a.offer(c.a(this));
            if (cVarR.a.size() > 30) {
                cVarR.a();
                if (cVarR.c != null) {
                    cVarR.c.sendEmptyMessage(12312329);
                }
            }
        }
    }

    public void a(String str) {
        this.c = str;
    }

    public String c() {
        return this.c;
    }
}
