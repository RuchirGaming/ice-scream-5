package com.bytedance.sdk.openadsdk.i.b;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.n;
import com.bytedance.sdk.openadsdk.d.j;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.json.JSONObject;

/* JADX INFO: compiled from: LogUploaderImpl.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public class c implements com.bytedance.sdk.openadsdk.i.b.a {
    private final List<a> b = Collections.synchronizedList(new LinkedList());
    private final ExecutorService c = Executors.newSingleThreadExecutor();
    private final b a = b.a();

    @Override // com.bytedance.sdk.openadsdk.i.b.a
    public void a() {
        this.c.execute(new Runnable() { // from class: com.bytedance.sdk.openadsdk.i.b.c.1
            @Override // java.lang.Runnable
            public void run() {
                List<a> listD = c.this.a.d();
                if (listD != null) {
                    c.this.b.addAll(listD);
                }
                c.this.a.c();
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.i.b.a
    public void a(com.bytedance.sdk.openadsdk.i.a.a aVar) {
        a(aVar, false);
    }

    @Override // com.bytedance.sdk.openadsdk.i.b.a
    public void a(com.bytedance.sdk.openadsdk.i.a.a aVar, boolean z) {
        if (aVar == null || !com.bytedance.sdk.openadsdk.core.h.d.a()) {
            return;
        }
        a aVar2 = new a(UUID.randomUUID().toString(), aVar.a());
        if (z) {
            n.e().a(aVar2);
        } else {
            n.d().a(aVar2);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.i.b.a
    public void b() {
        ExecutorService executorService = this.c;
        if (executorService != null) {
            executorService.shutdownNow();
        }
    }

    /* JADX INFO: compiled from: LogUploaderImpl.java */
    public static class a implements j {
        public final String a;
        public final JSONObject b;

        public a(String str, JSONObject jSONObject) {
            this.a = str;
            this.b = jSONObject;
        }

        public static a a(String str) {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            try {
                JSONObject jSONObject = new JSONObject(str);
                String strOptString = jSONObject.optString("localId", null);
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("event");
                if (!TextUtils.isEmpty(strOptString) && jSONObjectOptJSONObject != null) {
                    return new a(strOptString, jSONObjectOptJSONObject);
                }
            } catch (Throwable unused) {
            }
            return null;
        }

        public String a() {
            if (TextUtils.isEmpty(this.a) || this.b == null) {
                return null;
            }
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("localId", this.a);
                jSONObject.put("event", this.b);
            } catch (Throwable unused) {
            }
            return jSONObject.toString();
        }

        @Override // com.bytedance.sdk.openadsdk.d.j
        public String b() {
            return this.a;
        }
    }

    public static com.bytedance.sdk.openadsdk.i.b.a c() {
        return e.c();
    }
}
