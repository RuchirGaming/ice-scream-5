package com.facebook.ads.redexgen.X;

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Callable;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.7E, reason: invalid class name */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class C7E implements Callable<Boolean> {
    public final BlockingQueue<Boolean> A00 = new LinkedBlockingQueue();
    public final /* synthetic */ C7J A01;

    public C7E(C7J c7j, C7I c7i) {
        this.A01 = c7j;
        new Handler(Looper.getMainLooper()).post(new XV(this, c7j, c7i));
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // java.util.concurrent.Callable
    /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
    public final Boolean call() throws Exception {
        return this.A00.take();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A03(C7I c7i) {
        QN qnA05 = QN.A05(this.A01.A04);
        Uri uri = Uri.parse(c7i.A08);
        long jA0M = c7i.A00;
        if (jA0M == -1) {
            jA0M = JD.A0M(this.A01.A04);
        }
        qnA05.A0F(uri, new XU(this), jA0M);
    }
}
