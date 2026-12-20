package com.bytedance.sdk.adnet.b;

import com.bytedance.sdk.adnet.core.Request;
import com.bytedance.sdk.adnet.core.m;
import java.io.UnsupportedEncodingException;

/* JADX INFO: compiled from: StringRequest.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public class j extends Request<String> {
    private final Object c;
    private m.a<String> d;

    public j(int i, String str, m.a<String> aVar) {
        super(i, str, aVar);
        this.c = new Object();
        this.d = aVar;
    }

    @Override // com.bytedance.sdk.adnet.core.Request
    public void cancel() {
        super.cancel();
        synchronized (this.c) {
            this.d = null;
        }
    }

    @Override // com.bytedance.sdk.adnet.core.Request
    protected void a(m<String> mVar) {
        m.a<String> aVar;
        synchronized (this.c) {
            aVar = this.d;
        }
        if (aVar != null) {
            aVar.a(mVar);
        }
    }

    @Override // com.bytedance.sdk.adnet.core.Request
    protected m<String> a(com.bytedance.sdk.adnet.core.i iVar) {
        String str;
        try {
            str = new String(iVar.b, com.bytedance.sdk.adnet.d.c.a(iVar.c));
        } catch (UnsupportedEncodingException unused) {
            str = new String(iVar.b);
        }
        return m.a(str, com.bytedance.sdk.adnet.d.c.a(iVar));
    }
}
