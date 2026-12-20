package com.yandex.mobile.ads.impl;

import android.net.TrafficStats;
import android.os.Process;
import android.os.SystemClock;
import java.util.concurrent.BlockingQueue;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class ark extends Thread {
    private final BlockingQueue<arm<?>> a;
    private final arj b;
    private final arf c;
    private final arp d;
    private volatile boolean e = false;

    public ark(BlockingQueue<arm<?>> blockingQueue, arj arjVar, arf arfVar, arp arpVar) {
        this.a = blockingQueue;
        this.b = arjVar;
        this.c = arfVar;
        this.d = arpVar;
    }

    public final void a() {
        this.e = true;
        interrupt();
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        Process.setThreadPriority(10);
        while (true) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            try {
                arm<?> armVarTake = this.a.take();
                try {
                    if (armVarTake.j()) {
                        armVarTake.g();
                    } else {
                        TrafficStats.setThreadStatsTag(armVarTake.f());
                        arl arlVarA = this.b.a(armVarTake);
                        if (arlVarA.d && armVarTake.s()) {
                            armVarTake.g();
                        } else {
                            aro<?> aroVarA_ = armVarTake.a_(arlVarA);
                            if (armVarTake.m() && aroVarA_.b != null) {
                                this.c.a(armVarTake.b(), aroVarA_.b);
                            }
                            armVarTake.r();
                            this.d.a(armVarTake, aroVarA_);
                        }
                    }
                } catch (arz e) {
                    e.a(SystemClock.elapsedRealtime() - jElapsedRealtime);
                    this.d.a(armVarTake, armVarTake.a(e));
                } catch (Exception e2) {
                    arr.a(e2, "Unhandled exception %s", e2.toString());
                    arz arzVar = new arz(e2);
                    arzVar.a(SystemClock.elapsedRealtime() - jElapsedRealtime);
                    this.d.a(armVarTake, arzVar);
                }
            } catch (InterruptedException unused) {
                if (this.e) {
                    return;
                }
            }
        }
    }
}
