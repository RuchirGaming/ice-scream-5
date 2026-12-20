package com.yandex.metrica.impl.ob;

import android.net.Uri;
import java.net.Socket;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.qt, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class C1783qt implements InterfaceC1624kt {
    final /* synthetic */ C1808rt a;

    C1783qt(C1808rt c1808rt) {
        this.a = c1808rt;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1624kt
    public AbstractC1597jt a(Socket socket, Uri uri) {
        RunnableC1990yt runnableC1990yt = this.a.a;
        return new C1544ht(socket, uri, runnableC1990yt, runnableC1990yt.h, this.a.a.g);
    }
}
