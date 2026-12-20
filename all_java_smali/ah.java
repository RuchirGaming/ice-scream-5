package com.my.target;

import android.content.Context;
import android.widget.FrameLayout;
import java.lang.ref.WeakReference;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class ah implements fk.a, fn.a {
    private final List<bo.a> D;
    private ag.b E;
    private WeakReference<fk> F;

    private ah(List<bo.a> list) {
        this.D = list;
    }

    public static ah a(List<bo.a> list) {
        return new ah(list);
    }

    private void dismiss() {
        fk fkVar;
        WeakReference<fk> weakReference = this.F;
        if (weakReference == null || (fkVar = weakReference.get()) == null) {
            return;
        }
        fkVar.dismiss();
    }

    public void a(ag.b bVar) {
        this.E = bVar;
    }

    @Override // com.my.target.fn.a
    public void a(bo.a aVar, Context context) {
        ag.b bVar;
        String str = aVar.dn;
        if (str != null && str.length() != 0) {
            im.o(str, context);
        }
        String str2 = aVar.B;
        if (str2 != null && str2.length() != 0) {
            ib.m(str2, context);
        }
        if (aVar.f1do && (bVar = this.E) != null) {
            bVar.i(context);
        }
        dismiss();
    }

    @Override // com.my.target.fk.a
    public void a(fk fkVar, FrameLayout frameLayout) {
        fn fnVar = new fn(frameLayout.getContext());
        frameLayout.addView(fnVar, -1, -1);
        fnVar.a(this.D, this);
        fnVar.dS();
    }

    @Override // com.my.target.fk.a
    public void a(boolean z) {
    }

    public boolean isOpened() {
        WeakReference<fk> weakReference = this.F;
        return (weakReference == null || weakReference.get() == null) ? false : true;
    }

    public void j(Context context) {
        try {
            fk fkVarA = fk.a(this, context);
            this.F = new WeakReference<>(fkVarA);
            fkVarA.show();
        } catch (Throwable th) {
            th.printStackTrace();
            ae.b("Unable to start adchoices dialog");
            o();
        }
    }

    @Override // com.my.target.fk.a
    public void o() {
        WeakReference<fk> weakReference = this.F;
        if (weakReference != null) {
            weakReference.clear();
            this.F = null;
        }
    }

    @Override // com.my.target.fn.a
    public void p() {
        dismiss();
    }
}
