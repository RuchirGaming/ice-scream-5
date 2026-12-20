package com.yandex.mobile.ads.impl;

import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public abstract class tf implements tk {
    private final ArrayList<tk.b> a = new ArrayList<>(1);
    private final HashSet<tk.b> b = new HashSet<>(1);
    private final tl.a c = new tl.a();
    private Looper d;
    private lv e;

    protected abstract void a();

    protected abstract void a(wz wzVar);

    protected final void a(lv lvVar) {
        this.e = lvVar;
        Iterator<tk.b> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().a(this, lvVar);
        }
    }

    protected final tl.a a(tk.a aVar) {
        return this.c.a(aVar);
    }

    @Override // com.yandex.mobile.ads.impl.tk
    public final void a(Handler handler, tl tlVar) {
        this.c.a(handler, tlVar);
    }

    @Override // com.yandex.mobile.ads.impl.tk
    public final void a(tl tlVar) {
        this.c.a(tlVar);
    }

    @Override // com.yandex.mobile.ads.impl.tk
    public final void a(tk.b bVar, wz wzVar) {
        Looper looperMyLooper = Looper.myLooper();
        Looper looper = this.d;
        xu.a(looper == null || looper == looperMyLooper);
        lv lvVar = this.e;
        this.a.add(bVar);
        Looper looper2 = this.d;
        if (looper2 == null) {
            this.d = looperMyLooper;
            this.b.add(bVar);
            a(wzVar);
        } else if (lvVar != null) {
            xu.b(looper2);
            this.b.isEmpty();
            this.b.add(bVar);
            bVar.a(this, lvVar);
        }
    }

    @Override // com.yandex.mobile.ads.impl.tk
    public final void a(tk.b bVar) {
        this.a.remove(bVar);
        if (this.a.isEmpty()) {
            this.d = null;
            this.e = null;
            this.b.clear();
            a();
            return;
        }
        boolean z = !this.b.isEmpty();
        this.b.remove(bVar);
        if (z) {
            this.b.isEmpty();
        }
    }
}
