package com.tapjoy.internal;

import com.my.target.ads.Reward;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public final class ga extends gl {
    static final Map<String, String> a = Collections.unmodifiableMap(new HashMap());
    private final gl.a c = a("BuildConfig");
    private final gl.a d = a("ServerFinal");
    private final gl.a e;
    private final gl.a f;
    private final gl.a g;

    ga() {
        gl.a aVarA = a("AppRuntime");
        this.e = aVarA;
        aVarA.b = new ConcurrentHashMap();
        this.f = a("ConnectFlags");
        this.g = a("ServerDefault");
        gl.a aVarA2 = a("SDKDefault");
        HashMap map = new HashMap();
        map.put("placement_request_content_retry_timeout", -1);
        map.put("placement_request_content_retry_backoff", Arrays.asList(0L, 500L, 10000L, Double.valueOf(2.0d)));
        aVarA2.b = map;
    }

    public final void a(@Nullable Map map) {
        Map<String, Object> map2;
        Map<String, Object> map3 = null;
        if (map != null) {
            map3 = (Map) map.get("final");
            map2 = (Map) map.get(Reward.DEFAULT);
        } else {
            map2 = null;
        }
        this.d.b = map3;
        this.g.b = map2;
        setChanged();
    }

    public final void a(Hashtable<String, ?> hashtable) {
        HashMap map = new HashMap();
        for (Map.Entry<String, ?> entry : hashtable.entrySet()) {
            String key = a.get(entry.getKey());
            if (key == null) {
                key = entry.getKey();
            }
            this.e.b.remove(key);
            map.put(key, entry.getValue());
        }
        this.f.b = map;
        setChanged();
    }
}
