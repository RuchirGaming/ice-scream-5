package com.yandex.metrica.impl.ob;

import android.text.TextUtils;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Collection;
import java.util.Map;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.rq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class RunnableC1805rq implements Runnable {
    final /* synthetic */ C1831sq.a.C0198a a;
    final /* synthetic */ C1831sq b;

    RunnableC1805rq(C1831sq c1831sq, C1831sq.a.C0198a c0198a) {
        this.b = c1831sq;
        this.a = c0198a;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.b.f.d()) {
            return;
        }
        this.b.e.b(this.a);
        C1831sq.a.b bVar = new C1831sq.a.b(this.a);
        C1843tc.a aVarA = this.b.g.a(this.b.b);
        bVar.a(aVarA);
        if (aVarA == C1843tc.a.OFFLINE) {
            bVar.a(C1831sq.a.b.EnumC0199a.OFFLINE);
        } else if (this.a.f.contains(aVarA)) {
            bVar.a(C1831sq.a.b.EnumC0199a.ERROR);
            try {
                HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(this.a.b).openConnection();
                for (Map.Entry<String, ? extends Collection<String>> entry : this.a.d.a()) {
                    httpURLConnection.setRequestProperty(entry.getKey(), TextUtils.join(",", entry.getValue()));
                }
                httpURLConnection.setInstanceFollowRedirects(true);
                httpURLConnection.setRequestMethod(this.a.c);
                httpURLConnection.setConnectTimeout(AbstractC1485fo.a.a);
                httpURLConnection.setReadTimeout(AbstractC1485fo.a.a);
                httpURLConnection.connect();
                int responseCode = httpURLConnection.getResponseCode();
                bVar.a(C1831sq.a.b.EnumC0199a.COMPLETE);
                bVar.a(Integer.valueOf(responseCode));
                Ia.a(httpURLConnection, bVar, "[ProvidedRequestService]", 102400);
                bVar.a(httpURLConnection.getHeaderFields());
            } catch (Throwable th) {
                bVar.a(th);
            }
        } else {
            bVar.a(C1831sq.a.b.EnumC0199a.INCOMPATIBLE_NETWORK_TYPE);
        }
        this.b.a(bVar);
    }
}
