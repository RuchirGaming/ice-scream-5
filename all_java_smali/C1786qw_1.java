package com.yandex.metrica.impl.ob;

import android.app.Activity;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.qw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class C1786qw {
    C1786qw() {
    }

    com.yandex.metrica.uiaccessor.b a(InterfaceC1602jy<Activity> interfaceC1602jy) {
        com.yandex.metrica.uiaccessor.a aVar;
        try {
            aVar = new com.yandex.metrica.uiaccessor.a(new C1734ow(this, interfaceC1602jy));
        } catch (Throwable unused) {
            aVar = null;
        }
        return aVar == null ? new C1760pw(this) : aVar;
    }
}
