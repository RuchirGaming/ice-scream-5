package com.applovin.impl.sdk;

import java.util.LinkedList;
import java.util.Queue;

/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
class t {
    private final Queue<AppLovinAdBase> a = new LinkedList();
    private final Object b = new Object();

    t() {
    }

    int a() {
        int size;
        synchronized (this.b) {
            size = this.a.size();
        }
        return size;
    }

    void a(AppLovinAdBase appLovinAdBase) {
        synchronized (this.b) {
            if (a() <= 25) {
                this.a.offer(appLovinAdBase);
            } else {
                r.i("AppLovinSdk", "Maximum queue capacity reached - discarding ad...");
            }
        }
    }

    boolean b() {
        boolean z;
        synchronized (this.b) {
            z = a() == 0;
        }
        return z;
    }

    AppLovinAdBase c() {
        AppLovinAdBase appLovinAdBasePoll;
        synchronized (this.b) {
            appLovinAdBasePoll = !b() ? this.a.poll() : null;
        }
        return appLovinAdBasePoll;
    }

    AppLovinAdBase d() {
        AppLovinAdBase appLovinAdBasePeek;
        synchronized (this.b) {
            appLovinAdBasePeek = this.a.peek();
        }
        return appLovinAdBasePeek;
    }
}
