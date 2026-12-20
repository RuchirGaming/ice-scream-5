package com.yandex.metrica.impl.ob;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Ky extends Thread implements Iy {
    private volatile boolean a;

    public Ky() {
        this.a = true;
    }

    public synchronized void a() {
        this.a = false;
        interrupt();
    }

    @Override // com.yandex.metrica.impl.ob.Iy
    public synchronized boolean isRunning() {
        return this.a;
    }

    public Ky(Runnable runnable, String str) {
        super(runnable, str);
        this.a = true;
    }

    public Ky(String str) {
        super(str);
        this.a = true;
    }
}
