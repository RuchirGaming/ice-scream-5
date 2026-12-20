package com.my.target;

import android.content.Context;
import android.view.View;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class ir {
    private final ArrayList<cw> eQ;
    private final ArrayList<cv> eR;
    private float s = -1.0f;
    private WeakReference<View> viewWeakReference;

    protected ir(ArrayList<cw> arrayList, ArrayList<cv> arrayList2) {
        this.eR = arrayList2;
        this.eQ = arrayList;
    }

    public static ir c(cz czVar) {
        return new ir(czVar.cy(), czVar.cz());
    }

    protected void a(double d, float f, Context context) {
        if (this.eQ.isEmpty() && this.eR.isEmpty()) {
            return;
        }
        if (context == null) {
            Iterator<cv> it = this.eR.iterator();
            while (it.hasNext()) {
                it.next().k(-1.0f);
            }
            return;
        }
        ArrayList arrayList = new ArrayList();
        while (!this.eQ.isEmpty()) {
            ArrayList<cw> arrayList2 = this.eQ;
            if (arrayList2.get(arrayList2.size() - 1).cu() > f) {
                break;
            }
            ArrayList<cw> arrayList3 = this.eQ;
            cw cwVarRemove = arrayList3.remove(arrayList3.size() - 1);
            int iCD = cwVarRemove.cD();
            boolean zCt = cwVarRemove.ct();
            double d2 = iCD;
            if ((d2 <= d && zCt) || (d2 > d && !zCt)) {
                arrayList.add(cwVarRemove);
            }
        }
        Iterator<cv> it2 = this.eR.iterator();
        while (it2.hasNext()) {
            cv next = it2.next();
            if (next.cD() > d) {
                next.k(-1.0f);
            } else if (next.cs() < 0.0f || f <= next.cs()) {
                next.k(f);
            } else if (f - next.cs() >= next.getDuration()) {
                arrayList.add(next);
                it2.remove();
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        im.a(arrayList, context);
    }

    public void destroy() {
        WeakReference<View> weakReference = this.viewWeakReference;
        if (weakReference != null) {
            weakReference.clear();
        }
        this.eR.clear();
        this.eQ.clear();
        this.viewWeakReference = null;
    }

    public void p(float f) {
        View view;
        if (Math.abs(f - this.s) < 1.0f) {
            return;
        }
        Context context = null;
        double dL = 0.0d;
        WeakReference<View> weakReference = this.viewWeakReference;
        if (weakReference != null && (view = weakReference.get()) != null) {
            dL = iq.l(view);
            context = view.getContext();
        }
        a(dL, f, context);
        this.s = f;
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
