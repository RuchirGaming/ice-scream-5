package com.fyber.inneractive.sdk.j;

import android.text.TextUtils;
import com.fyber.inneractive.sdk.config.t;
import com.fyber.inneractive.sdk.util.l;
import com.fyber.inneractive.sdk.util.x;
import java.io.IOException;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class c extends b {
    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.fyber.inneractive.sdk.j.b
    public final boolean b() {
        return true;
    }

    @Override // com.fyber.inneractive.sdk.j.b
    public final void a(String str, t tVar) throws IOException {
        f fVar = (f) this.a;
        String strA = str == null ? null : x.e.a(str);
        String strF = com.fyber.inneractive.sdk.config.f.f();
        if (!TextUtils.isEmpty(strF)) {
            String strD = l.d(strF);
            if (!TextUtils.isEmpty(strD)) {
                strA = strD;
            }
        }
        fVar.a = strA;
    }

    @Override // com.fyber.inneractive.sdk.j.b
    public final e a() {
        this.a = new f();
        return this.a;
    }
}
