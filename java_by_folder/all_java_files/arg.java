package com.yandex.mobile.ads.impl;

import android.os.Process;
import java.util.concurrent.BlockingQueue;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class arg extends Thread {
    private static final boolean a = arr.b;
    private final BlockingQueue<arm<?>> b;
    private final BlockingQueue<arm<?>> c;
    private final arf d;
    private final arp e;
    private volatile boolean f = false;

    public arg(BlockingQueue<arm<?>> blockingQueue, BlockingQueue<arm<?>> blockingQueue2, arf arfVar, arp arpVar) {
        this.b = blockingQueue;
        this.c = blockingQueue2;
        this.d = arfVar;
        this.e = arpVar;
    }

    public final void a() {
        this.f = true;
        interrupt();
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        if (a) {
            arr.a("start new dispatcher", new Object[0]);
        }
        Process.setThreadPriority(10);
        this.d.a();
        while (true) {
            try {
                final arm<?> armVarTake = this.b.take();
                if (armVarTake.j()) {
                    armVarTake.g();
                } else {
                    arf.a aVarA = this.d.a(armVarTake.b());
                    if (aVarA == null) {
                        this.c.put(armVarTake);
                    } else {
                        if (aVarA.e < System.currentTimeMillis()) {
                            armVarTake.a(aVarA);
                            this.c.put(armVarTake);
                        } else {
                            aro<?> aroVarA_ = armVarTake.a_(new arl(aVarA.a, aVarA.g));
                            if (!(aVarA.f < System.currentTimeMillis())) {
                                this.e.a(armVarTake, aroVarA_);
                            } else {
                                armVarTake.a(aVarA);
                                aroVarA_.d = true;
                                this.e.a(armVarTake, aroVarA_, new Runnable() { // from class: com.yandex.mobile.ads.impl.arg.1
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        try {
                                            arg.this.c.put(armVarTake);
                                        } catch (InterruptedException unused) {
                                        }
                                    }
                                });
                            }
                        }
                    }
                }
            } catch (InterruptedException unused) {
                if (this.f) {
                    return;
                }
            }
        }
    }
}
