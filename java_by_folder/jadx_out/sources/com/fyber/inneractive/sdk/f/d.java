package com.fyber.inneractive.sdk.f;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class d implements f {
    private Long a = null;
    private Long b = null;
    private Long c = null;
    private Long d = null;
    private Long e = null;
    private Long f = null;
    private Long g = null;

    @Override // com.fyber.inneractive.sdk.f.f
    public final boolean h() {
        return true;
    }

    d() {
    }

    @Override // com.fyber.inneractive.sdk.f.f
    public final Long a() {
        Long lValueOf = Long.valueOf(System.currentTimeMillis());
        this.a = lValueOf;
        return lValueOf;
    }

    @Override // com.fyber.inneractive.sdk.f.f
    public final Long b() {
        Long lValueOf = Long.valueOf(System.currentTimeMillis());
        this.b = lValueOf;
        return lValueOf;
    }

    @Override // com.fyber.inneractive.sdk.f.f
    public final Long c() {
        Long lValueOf = Long.valueOf(System.currentTimeMillis());
        this.c = lValueOf;
        return lValueOf;
    }

    @Override // com.fyber.inneractive.sdk.f.f
    public final Long d() {
        Long lValueOf = Long.valueOf(System.currentTimeMillis());
        this.d = lValueOf;
        return lValueOf;
    }

    @Override // com.fyber.inneractive.sdk.f.f
    public final Long e() {
        Long lValueOf = Long.valueOf(System.currentTimeMillis());
        this.e = lValueOf;
        return lValueOf;
    }

    @Override // com.fyber.inneractive.sdk.f.f
    public final Long f() {
        Long lValueOf = Long.valueOf(System.currentTimeMillis());
        this.f = lValueOf;
        return lValueOf;
    }

    @Override // com.fyber.inneractive.sdk.f.f
    public final Long g() {
        Long lValueOf = Long.valueOf(System.currentTimeMillis());
        this.g = lValueOf;
        return lValueOf;
    }

    @Override // com.fyber.inneractive.sdk.f.f
    public final Map<String, Long> i() {
        HashMap map = new HashMap();
        Long l = this.b;
        if (l != null && this.a != null) {
            map.put("sdk_init_network_req", Long.valueOf(l.longValue() - this.a.longValue()));
        }
        Long l2 = this.c;
        if (l2 != null && this.b != null) {
            map.put("sdk_got_server_res", Long.valueOf(l2.longValue() - this.b.longValue()));
        }
        Long l3 = this.d;
        if (l3 != null && this.c != null) {
            map.put("sdk_parsed_res", Long.valueOf(l3.longValue() - this.c.longValue()));
        }
        Long l4 = this.e;
        if (l4 != null && this.d != null) {
            map.put("ad_loaded_result", Long.valueOf(l4.longValue() - this.d.longValue()));
        }
        Long l5 = this.f;
        if (l5 != null && this.e != null) {
            map.put("publisher_notified", Long.valueOf(l5.longValue() - this.e.longValue()));
        }
        Long l6 = this.g;
        if (l6 != null && this.a != null) {
            map.put("roundtrip", Long.valueOf(l6.longValue() - this.a.longValue()));
        }
        return map;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("MetricsCollectorData{");
        if (this.a != null && this.b != null) {
            sb.append(" sdk_init_network_req=");
            sb.append(this.b.longValue() - this.a.longValue());
        }
        if (this.c != null && this.b != null) {
            sb.append(", sdk_got_server_res=");
            sb.append(this.c.longValue() - this.b.longValue());
        }
        if (this.d != null && this.c != null) {
            sb.append(", sdk_parsed_res=");
            sb.append(this.d.longValue() - this.c.longValue());
        }
        if (this.e != null && this.d != null) {
            sb.append(", ad_loaded_result=");
            sb.append(this.e.longValue() - this.d.longValue());
        }
        if (this.f != null && this.e != null) {
            sb.append(", publisher_notified=");
            sb.append(this.f.longValue() - this.e.longValue());
        }
        if (this.g != null && this.a != null) {
            sb.append(", roundtrip=");
            sb.append(this.g.longValue() - this.a.longValue());
        }
        sb.append(" }");
        return sb.toString();
    }
}
