package com.yandex.metrica.impl.ob;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.y, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class C1970y extends BroadcastReceiver {
    final /* synthetic */ C1996z a;

    C1970y(C1996z c1996z) {
        this.a = c1996z;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        C1996z.a aVar = this.a.d;
        C1996z.a.EnumC0200a enumC0200a = aVar == null ? null : aVar.b;
        C1996z.a aVarA = this.a.a(intent);
        this.a.d = aVarA;
        if (enumC0200a != aVarA.b) {
            this.a.c.execute(new C1944x(this, aVarA));
        }
    }
}
