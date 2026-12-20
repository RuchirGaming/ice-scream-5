package com.my.target;

import android.content.Context;
import android.os.Looper;
import com.my.target.cn;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public abstract class b<T extends cn> {
    protected final com.my.target.a adConfig;
    protected final a<T> b;
    protected String c;
    private InterfaceC0165b<T> d;

    public interface a<T extends cn> {
        boolean a();

        c<T> b();

        d<T> c();

        e d();
    }

    /* JADX INFO: renamed from: com.my.target.b$b, reason: collision with other inner class name */
    public interface InterfaceC0165b<T extends cn> {
        void onResult(T t, String str);
    }

    public b(a<T> aVar, com.my.target.a aVar2) {
        this.b = aVar;
        this.adConfig = aVar2;
    }

    public b<T> a(Context context) {
        final Context applicationContext = context.getApplicationContext();
        af.a(new Runnable() { // from class: com.my.target.b.1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public void run() {
                cn cnVarB = b.this.b(applicationContext);
                b bVar = b.this;
                bVar.a(cnVarB, bVar.c);
            }
        });
        return this;
    }

    public final b<T> a(InterfaceC0165b<T> interfaceC0165b) {
        this.d = interfaceC0165b;
        return this;
    }

    protected T a(bp bpVar, T t, c<T> cVar, db dbVar, Context context) {
        T t2;
        dbVar.f(bpVar.getUrl(), context);
        if (!dbVar.cI()) {
            return t;
        }
        im.a(bpVar.q("serviceRequested"), context);
        int bannersCount = t != null ? t.getBannersCount() : 0;
        String strCJ = dbVar.cJ();
        if (strCJ != null) {
            t2 = (T) a(bpVar.bc(), cVar.a(strCJ, bpVar, t, this.adConfig, context), cVar, dbVar, context);
        } else {
            t2 = t;
        }
        if (bannersCount != (t2 != null ? t2.getBannersCount() : 0)) {
            return t2;
        }
        im.a(bpVar.q("serviceAnswerEmpty"), context);
        bp bpVarBb = bpVar.bb();
        return bpVarBb != null ? (T) a(bpVarBb, t2, cVar, dbVar, context) : t2;
    }

    protected T a(T t, Context context) {
        d<T> dVarC;
        return (t == null || (dVarC = this.b.c()) == null) ? t : (T) dVarC.a(t, this.adConfig, context);
    }

    protected T a(List<bp> list, T t, c<T> cVar, db dbVar, Context context) {
        if (list.size() <= 0) {
            return t;
        }
        Iterator<bp> it = list.iterator();
        cn cnVarA = t;
        while (it.hasNext()) {
            cnVarA = a(it.next(), cnVarA, cVar, dbVar, context);
        }
        return (T) cnVarA;
    }

    protected String a(bp bpVar, db dbVar, Context context) {
        dbVar.f(bpVar.getUrl(), context);
        if (dbVar.cI()) {
            return dbVar.cJ();
        }
        this.c = dbVar.cK();
        return null;
    }

    protected void a(final T t, final String str) {
        if (this.d == null) {
            return;
        }
        if (Looper.myLooper() != Looper.getMainLooper()) {
            af.c(new Runnable() { // from class: com.my.target.b.2
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.lang.Runnable
                public void run() {
                    if (b.this.d != null) {
                        b.this.d.onResult(t, str);
                        b.this.d = null;
                    }
                }
            });
        } else {
            this.d.onResult(t, str);
            this.d = null;
        }
    }

    protected T b(Context context) {
        ic.ab(context);
        bp bpVarA = this.b.d().a(this.adConfig, context);
        db dbVarCE = db.cE();
        String strA = a(bpVarA, dbVarCE, context);
        if (strA == null) {
            return null;
        }
        c<T> cVarB = this.b.b();
        cn cnVarA = cVarB.a(strA, bpVarA, null, this.adConfig, context);
        if (this.b.a()) {
            cnVarA = a(bpVarA.bc(), cnVarA, cVarB, dbVarCE, context);
        }
        return (T) a(cnVarA, context);
    }
}
