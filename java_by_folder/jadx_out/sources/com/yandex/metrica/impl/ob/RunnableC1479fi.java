package com.yandex.metrica.impl.ob;

import android.content.Context;
import android.text.TextUtils;
import java.io.File;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.fi, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class RunnableC1479fi implements Runnable {
    private final Context a;
    private final File b;
    private final InterfaceC1602jy<Ei> c;

    public RunnableC1479fi(Context context, File file, InterfaceC1602jy<Ei> interfaceC1602jy) {
        this.a = context;
        this.b = file;
        this.c = interfaceC1602jy;
    }

    void a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            this.c.a(new Ei(str));
        } catch (Throwable unused) {
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        File file;
        if (this.b.exists()) {
            try {
                try {
                    a(Ia.a(this.a, this.b));
                    file = this.b;
                } catch (Throwable unused) {
                    file = this.b;
                }
                file.delete();
            } catch (Throwable unused2) {
            }
        }
    }
}
