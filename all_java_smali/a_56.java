package com.bytedance.sdk.a.b.a.c;

import com.bytedance.sdk.a.b.aa;
import com.bytedance.sdk.a.b.m;
import com.bytedance.sdk.a.b.t;
import com.bytedance.sdk.a.b.u;
import com.bytedance.sdk.a.b.y;
import com.bytedance.sdk.a.b.z;
import com.google.common.net.HttpHeaders;
import com.ironsource.sdk.constants.Events;
import java.io.IOException;
import java.util.List;

/* JADX INFO: compiled from: BridgeInterceptor.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public final class a implements t {
    private final m a;

    public a(m mVar) {
        this.a = mVar;
    }

    @Override // com.bytedance.sdk.a.b.t
    public aa a(t.a aVar) throws IOException {
        y yVarA = aVar.a();
        y.a aVarE = yVarA.e();
        z zVarD = yVarA.d();
        if (zVarD != null) {
            u uVarA = zVarD.a();
            if (uVarA != null) {
                aVarE.a("Content-Type", uVarA.toString());
            }
            long jB = zVarD.b();
            if (jB != -1) {
                aVarE.a("Content-Length", Long.toString(jB));
                aVarE.b(HttpHeaders.TRANSFER_ENCODING);
            } else {
                aVarE.a(HttpHeaders.TRANSFER_ENCODING, "chunked");
                aVarE.b("Content-Length");
            }
        }
        boolean z = false;
        if (yVarA.a(HttpHeaders.HOST) == null) {
            aVarE.a(HttpHeaders.HOST, com.bytedance.sdk.a.b.a.c.a(yVarA.a(), false));
        }
        if (yVarA.a("Connection") == null) {
            aVarE.a("Connection", "Keep-Alive");
        }
        if (yVarA.a("Accept-Encoding") == null && yVarA.a(HttpHeaders.RANGE) == null) {
            z = true;
            aVarE.a("Accept-Encoding", "gzip");
        }
        List<com.bytedance.sdk.a.b.l> listA = this.a.a(yVarA.a());
        if (!listA.isEmpty()) {
            aVarE.a("Cookie", a(listA));
        }
        if (yVarA.a("User-Agent") == null) {
            aVarE.a("User-Agent", com.bytedance.sdk.a.b.a.d.a());
        }
        aa aaVarA = aVar.a(aVarE.d());
        e.a(this.a, yVarA.a(), aaVarA.g());
        aa.a aVarA = aaVarA.i().a(yVarA);
        if (z && "gzip".equalsIgnoreCase(aaVarA.a("Content-Encoding")) && e.b(aaVarA)) {
            com.bytedance.sdk.a.a.j jVar = new com.bytedance.sdk.a.a.j(aaVarA.h().d());
            aVarA.a(aaVarA.g().c().b("Content-Encoding").b("Content-Length").a());
            aVarA.a(new h(aaVarA.a("Content-Type"), -1L, com.bytedance.sdk.a.a.l.a(jVar)));
        }
        return aVarA.a();
    }

    private String a(List<com.bytedance.sdk.a.b.l> list) {
        StringBuilder sb = new StringBuilder();
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (i > 0) {
                sb.append("; ");
            }
            com.bytedance.sdk.a.b.l lVar = list.get(i);
            sb.append(lVar.a());
            sb.append(Events.EQUAL);
            sb.append(lVar.b());
        }
        return sb.toString();
    }
}
