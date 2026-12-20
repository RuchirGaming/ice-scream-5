package com.bytedance.sdk.openadsdk.preload.geckox.i;

import com.bytedance.sdk.a.b.aa;
import com.bytedance.sdk.a.b.r;
import com.bytedance.sdk.a.b.u;
import com.bytedance.sdk.a.b.v;
import com.bytedance.sdk.a.b.y;
import com.bytedance.sdk.a.b.z;
import java.io.BufferedInputStream;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: DefaultNetWork.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public class a implements b {
    protected v a = new v.a().a(10, TimeUnit.SECONDS).b(10, TimeUnit.SECONDS).c(10, TimeUnit.SECONDS).a();
    protected v b = new v.a().a(10, TimeUnit.SECONDS).b(30, TimeUnit.SECONDS).c(30, TimeUnit.SECONDS).a();

    @Override // com.bytedance.sdk.openadsdk.preload.geckox.i.b
    public c a(String str, String str2) throws Exception {
        aa aaVarA = this.a.a(new y.a().a(str).a(z.a(u.a("application/json; charset=utf-8"), str2)).d()).a();
        return new c(a(aaVarA.g()), aaVarA.c() == 200 ? aaVarA.h().e() : null, aaVarA.c(), aaVarA.e());
    }

    @Override // com.bytedance.sdk.openadsdk.preload.geckox.i.b
    public void a(String str, long j, com.bytedance.sdk.openadsdk.preload.geckox.buffer.a.b bVar) throws Exception {
        Exception e;
        int iC;
        BufferedInputStream bufferedInputStream = null;
        try {
            try {
                aa aaVarA = this.b.a(new y.a().a().a(str).d()).a();
                iC = aaVarA.c();
                try {
                    BufferedInputStream bufferedInputStream2 = new BufferedInputStream(aaVarA.h().c());
                    try {
                        byte[] bArr = new byte[2048];
                        while (true) {
                            int i = bufferedInputStream2.read(bArr, 0, 2048);
                            if (i != -1) {
                                bVar.write(bArr, 0, i);
                            } else {
                                com.bytedance.sdk.openadsdk.preload.geckox.utils.b.a(bufferedInputStream2);
                                return;
                            }
                        }
                    } catch (Exception e2) {
                        e = e2;
                        bufferedInputStream = bufferedInputStream2;
                        throw new RuntimeException("downloadFile failed, code: " + iC + ", url:" + str + ", caused by:" + e.getMessage(), e);
                    } catch (Throwable th) {
                        th = th;
                        bufferedInputStream = bufferedInputStream2;
                        com.bytedance.sdk.openadsdk.preload.geckox.utils.b.a(bufferedInputStream);
                        throw th;
                    }
                } catch (Exception e3) {
                    e = e3;
                }
            } catch (Exception e4) {
                e = e4;
                iC = 0;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    private Map<String, String> a(r rVar) {
        if (rVar == null) {
            return null;
        }
        HashMap map = new HashMap();
        for (String str : rVar.b()) {
            map.put(str, rVar.a(str));
        }
        return map;
    }
}
