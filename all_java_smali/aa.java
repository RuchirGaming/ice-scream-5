package com.my.target;

import android.content.Context;
import android.view.View;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class aa {
    private long u;
    private WeakReference<View> viewWeakReference;
    private float s = -1.0f;
    private final ArrayList<bw> r = new ArrayList<>();

    private aa(cz czVar) {
        for (cv cvVar : czVar.cz()) {
            if (cvVar instanceof bw) {
                this.r.add((bw) cvVar);
            }
        }
    }

    private void a(double d, int i, Context context) {
        if (this.r.isEmpty()) {
            return;
        }
        if (context != null) {
            b(d, i, context);
            return;
        }
        Iterator<bw> it = this.r.iterator();
        while (it.hasNext()) {
            it.next().k(-1.0f);
        }
    }

    public static aa b(cz czVar) {
        return new aa(czVar);
    }

    private void b(double d, int i, Context context) {
        ArrayList arrayList = new ArrayList();
        Iterator<bw> it = this.r.iterator();
        while (it.hasNext()) {
            bw next = it.next();
            int iBB = next.bB();
            int iBC = next.bC();
            if (!(iBB <= i && (iBC == 0 || iBC >= i)) || next.cD() > d) {
                next.k(-1.0f);
            } else {
                if (next.cs() >= 0.0f) {
                    float f = i;
                    if (f > next.cs()) {
                        if (f - next.cs() >= next.getDuration()) {
                            arrayList.add(next);
                            it.remove();
                        }
                    }
                }
                next.k(i);
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        im.a(arrayList, context);
    }

    private boolean d(int i) {
        float f = i;
        float f2 = this.s;
        if (f < f2) {
            return false;
        }
        return this.u <= 0 || (((long) (f - f2)) * 1000) - (System.currentTimeMillis() - this.u) <= 1000;
    }

    private void rewind() {
        Iterator<bw> it = this.r.iterator();
        while (it.hasNext()) {
            it.next().k(-1.0f);
        }
    }

    public void c(int i) {
        View view;
        float f = i;
        if (f == this.s) {
            return;
        }
        if (!d(i)) {
            rewind();
        }
        Context context = null;
        double dL = 0.0d;
        WeakReference<View> weakReference = this.viewWeakReference;
        if (weakReference != null && (view = weakReference.get()) != null) {
            dL = iq.l(view);
            context = view.getContext();
        }
        a(dL, i, context);
        this.s = f;
        this.u = System.currentTimeMillis();
    }

    public void setView(View view) {
        WeakReference<View> weakReference;
        if (view != null || (weakReference = this.viewWeakReference) == null) {
            this.viewWeakReference = new WeakReference<>(view);
        } else {
            weakReference.clear();
        }
    }
}
