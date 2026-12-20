package com.yandex.metrica.impl.ob;

import android.content.Context;
import android.content.Intent;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.qm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1776qm implements InterfaceC1617km {
    private static final Intent a = new Intent("com.uodis.opendevice.OPENIDS_SERVICE").setPackage("com.huawei.hwid");
    private final C1537hm<InterfaceC1801rm> b;

    public C1776qm() {
        this(new C1537hm(a, new C1750pm(), "huawei"));
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1617km
    public C1590jm a(Context context) {
        try {
            try {
                InterfaceC1801rm interfaceC1801rmA = this.b.a(context);
                String strC = interfaceC1801rmA.c();
                boolean zB = interfaceC1801rmA.b();
                if ("00000000-0000-0000-0000-000000000000".equals(strC)) {
                    C1590jm c1590jm = new C1590jm(new C1563im(C1563im.a.HMS, null, Boolean.valueOf(zB)), Na.INVALID_ADV_ID, "Hoaid is invalid: 00000000-0000-0000-0000-000000000000");
                    try {
                        this.b.b(context);
                    } catch (Throwable unused) {
                    }
                    return c1590jm;
                }
                C1590jm c1590jm2 = new C1590jm(new C1563im(C1563im.a.HMS, strC, Boolean.valueOf(zB)), Na.OK, null);
                try {
                    this.b.b(context);
                } catch (Throwable unused2) {
                }
                return c1590jm2;
            } catch (Throwable th) {
                try {
                    this.b.b(context);
                } catch (Throwable unused3) {
                }
                throw th;
            }
        } catch (C1537hm.a e) {
            String message = e.getMessage();
            if (message == null) {
                message = "unknown exception during binding huawei services";
            }
            C1590jm c1590jmA = a(message);
            try {
                this.b.b(context);
            } catch (Throwable unused4) {
            }
            return c1590jmA;
        } catch (Throwable th2) {
            StringBuilder sb = new StringBuilder();
            sb.append("exception while fetching hoaid: ");
            sb.append(th2.getMessage());
            C1590jm c1590jmA2 = a(sb.toString());
            try {
                this.b.b(context);
            } catch (Throwable unused5) {
            }
            return c1590jmA2;
        }
    }

    C1776qm(C1537hm<InterfaceC1801rm> c1537hm) {
        this.b = c1537hm;
    }

    private C1590jm a(String str) {
        return new C1590jm(null, Na.IDENTIFIER_PROVIDER_UNAVAILABLE, str);
    }
}
