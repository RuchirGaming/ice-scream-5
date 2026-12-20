package com.facebook.ads.redexgen.X;

import com.facebook.ads.internal.exoplayer2.offline.DownloadAction;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ed, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class RunnableC0556Ed implements Runnable {
    public final /* synthetic */ RunnableC0557Ee A00;
    public final /* synthetic */ DownloadAction[] A01;

    public RunnableC0556Ed(RunnableC0557Ee runnableC0557Ee, DownloadAction[] downloadActionArr) {
        this.A00 = runnableC0557Ee;
        this.A01 = downloadActionArr;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        if (C0715Kn.A02(this)) {
            return;
        }
        try {
            if (this.A00.A00.A03) {
                return;
            }
            ArrayList arrayList = new ArrayList(this.A00.A00.A0C);
            this.A00.A00.A0C.clear();
            for (DownloadAction downloadAction : this.A01) {
                this.A00.A00.A02(downloadAction);
            }
            this.A00.A00.A02 = true;
            Iterator it = this.A00.A00.A0D.iterator();
            while (it.hasNext()) {
                ((InterfaceC0559Eg) it.next()).AAl(this.A00.A00);
            }
            if (!arrayList.isEmpty()) {
                this.A00.A00.A0C.addAll(arrayList);
                this.A00.A00.A0B();
            }
            this.A00.A00.A0A();
            for (int i = 0; i < this.A00.A00.A0C.size(); i++) {
                RunnableC0563Ek runnableC0563Ek = (RunnableC0563Ek) this.A00.A00.A0C.get(i);
                if (runnableC0563Ek.A06 == 0) {
                    this.A00.A00.A0D(runnableC0563Ek);
                }
            }
        } catch (Throwable th) {
            C0715Kn.A00(th, this);
        }
    }
}
