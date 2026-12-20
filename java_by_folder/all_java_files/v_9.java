package com.bytedance.sdk.openadsdk.g.a;

import android.text.TextUtils;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import org.json.JSONObject;

/* JADX INFO: compiled from: PermissionConfigRepository.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
class v {
    private final Collection<String> a;
    private final Map<String, u> b;
    private final k c;
    private final Set<a> d;

    /* JADX INFO: compiled from: PermissionConfigRepository.java */
    interface a {
    }

    u a(String str) {
        if (!this.a.contains(str) && !TextUtils.equals(str, "host")) {
            throw new IllegalArgumentException("Namespace: " + str + " not registered.");
        }
        return a(str, null);
    }

    void a(a aVar) {
        this.d.add(aVar);
    }

    private u a(String str, JSONObject jSONObject) {
        u uVar = this.b.get(str);
        if (uVar == null) {
            u uVar2 = new u(str, this.c.c(), this.c.a(), this.c.b(), jSONObject);
            this.b.put(str, uVar2);
            return uVar2;
        }
        if (jSONObject == null) {
            return uVar;
        }
        uVar.a(jSONObject);
        return uVar;
    }
}
