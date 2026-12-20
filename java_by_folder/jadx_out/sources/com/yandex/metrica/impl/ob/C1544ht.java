package com.yandex.metrica.impl.ob;

import android.net.Uri;
import android.util.Base64;
import java.net.Socket;
import org.json.JSONException;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ht, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class C1544ht extends AbstractC1597jt {
    private Pt d;
    private C1570it e;

    C1544ht(Socket socket, Uri uri, InterfaceC1678mt interfaceC1678mt, Pt pt, C1570it c1570it) {
        super(socket, uri, interfaceC1678mt);
        this.d = pt;
        this.e = c1570it;
    }

    @Override // com.yandex.metrica.impl.ob.AbstractC1597jt
    public void a() {
        if (!this.d.b.equals(this.c.getQueryParameter("t"))) {
            this.b.a("request_with_wrong_token");
            return;
        }
        try {
            byte[] bArrB = b();
            a("HTTP/1.1 200 OK", new C1517gt(this, bArrB), bArrB);
        } catch (Throwable unused) {
        }
    }

    protected byte[] b() throws JSONException {
        return Base64.encode(new C1839sy().a(this.e.a().getBytes()), 0);
    }
}
