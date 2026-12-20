package com.bytedance.sdk.openadsdk.core.e;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: AdInfo.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public class a {
    private String a;
    private int b;
    private String c;
    private List<i> d = new ArrayList();
    private String e;
    private long f;

    public void a(String str) {
        this.a = str;
    }

    public int a() {
        return this.b;
    }

    public void a(int i) {
        this.b = i;
    }

    public void b(String str) {
        this.c = str;
    }

    public List<i> b() {
        return this.d;
    }

    public void a(i iVar) {
        this.d.add(iVar);
    }

    public String c() {
        return this.e;
    }

    public void c(String str) {
        this.e = str;
    }

    public void a(long j) {
        this.f = j;
    }

    public static Map<String, i> a(a aVar) {
        if (aVar == null) {
            return null;
        }
        HashMap map = new HashMap();
        for (i iVar : aVar.b()) {
            if (!TextUtils.isEmpty(iVar.V())) {
                map.put(iVar.V(), iVar);
            }
        }
        if (map.size() != 0) {
            return map;
        }
        return null;
    }
}
