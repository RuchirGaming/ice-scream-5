package com.inmobi.media;

import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;

/* JADX INFO: compiled from: IceCollector.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class ia {
    private static final String b = ia.class.getSimpleName();
    a a;

    ia() {
        HandlerThread handlerThread = new HandlerThread("DataCollectionHandler");
        handlerThread.start();
        this.a = new a(handlerThread.getLooper());
    }

    /* JADX INFO: compiled from: IceCollector.java */
    static class a extends Handler {
        private boolean a;

        a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            int i = message.what;
            if (i == 1) {
                String unused = ia.b;
                sendEmptyMessage(3);
                return;
            }
            if (i == 2) {
                String unused2 = ia.b;
                removeMessages(3);
                return;
            }
            if (i != 3) {
                String unused3 = ia.b;
                int i2 = message.what;
                return;
            }
            String unused4 = ia.b;
            if (this.a) {
                sendEmptyMessage(2);
                return;
            }
            ij.a();
            id.a();
            sendEmptyMessageDelayed(3, id.e().sampleInterval * 1000);
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x003e  */
    public final synchronized void a() {
        boolean z;
        if (gu.a()) {
            String[] strArr = {"android.permission.ACCESS_WIFI_STATE", "android.permission.CHANGE_WIFI_STATE", "android.permission.ACCESS_COARSE_LOCATION"};
            boolean zA = hc.a(gu.c(), "android.permission.ACCESS_FINE_LOCATION");
            boolean z2 = true;
            for (int i = 0; i < 3; i++) {
                if (!hc.a(gu.c(), strArr[i])) {
                    z2 = false;
                }
            }
            if (!z2 || (Build.VERSION.SDK_INT >= 29 && !zA)) {
                z = false;
            } else {
                z = true;
            }
        } else {
            z = false;
        }
        if (z) {
            this.a.a = false;
            if (!this.a.hasMessages(3)) {
                this.a.removeMessages(2);
                this.a.sendEmptyMessage(1);
            }
        }
    }
}
