package com.yandex.metrica.impl.ob;

import android.os.HandlerThread;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Jy extends HandlerThread implements Iy {
    private volatile boolean a;

    public Jy(String str) {
        super(str);
        this.a = true;
    }

    @Override // com.yandex.metrica.impl.ob.Iy
    public synchronized boolean isRunning() {
        return this.a;
    }
}
