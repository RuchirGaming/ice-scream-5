package com.my.target;

import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class cm {
    private final String bO;
    private String bP;
    private final String ep;
    private cn er;
    private final String name;
    private final cz statHolder = cz.cx();
    private final HashMap<String, String> eq = new HashMap<>();
    private int timeout = 10000;
    private float es = 0.0f;

    private cm(String str, String str2, String str3) {
        this.name = str;
        this.bO = str2;
        this.ep = str3;
    }

    public static cm a(String str, String str2, String str3) {
        return new cm(str, str2, str3);
    }

    public void a(cn cnVar) {
        this.er = cnVar;
    }

    public void b(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (str2 == null) {
            this.eq.remove(str);
        } else {
            this.eq.put(str, str2);
        }
    }

    public String bM() {
        return this.ep;
    }

    public Map<String, String> bN() {
        return new HashMap(this.eq);
    }

    public float bO() {
        return this.es;
    }

    public cn bP() {
        return this.er;
    }

    public String getName() {
        return this.name;
    }

    public String getPayload() {
        return this.bP;
    }

    public String getPlacementId() {
        return this.bO;
    }

    public cz getStatHolder() {
        return this.statHolder;
    }

    public int getTimeout() {
        return this.timeout;
    }

    public void i(float f) {
        this.es = f;
    }

    public void setTimeout(int i) {
        this.timeout = i;
    }

    public void u(String str) {
        this.bP = str;
    }
}
