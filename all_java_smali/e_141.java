package com.adcolony.sdk;

/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
class e {
    private boolean a;

    e() {
    }

    public synchronized void a(long j) {
        if (!this.a) {
            try {
                wait(j);
            } catch (InterruptedException unused) {
            }
        }
    }

    public synchronized void a(boolean z) {
        this.a = z;
        if (z) {
            notifyAll();
        }
    }

    public boolean a() {
        return this.a;
    }
}
