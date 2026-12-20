package com.adcolony.sdk;

import android.content.ContentValues;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
class s {
    private static s f = null;
    private static final String g = "adc_events_db";
    private SQLiteDatabase b;
    private c d;
    private final Executor a = Executors.newSingleThreadExecutor();
    private boolean c = false;
    private Set<String> e = new HashSet();

    class a implements Runnable {
        final /* synthetic */ JSONObject a;
        final /* synthetic */ ADCFunction.Consumer b;
        final /* synthetic */ Context c;

        a(JSONObject jSONObject, ADCFunction.Consumer consumer, Context context) {
            this.a = jSONObject;
            this.b = consumer;
            this.c = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            h0 h0VarA = h0.a(this.a);
            if (h0VarA != null) {
                s.this.a(h0VarA, (ADCFunction.Consumer<h0>) this.b, this.c);
            }
        }
    }

    class b implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ ContentValues b;

        b(String str, ContentValues contentValues) {
            this.a = str;
            this.b = contentValues;
        }

        @Override // java.lang.Runnable
        public void run() {
            s.this.b(this.a, this.b);
        }
    }

    interface c {
        void a();
    }

    s() {
    }

    public static s b() {
        if (f == null) {
            synchronized (s.class) {
                if (f == null) {
                    f = new s();
                }
            }
        }
        return f;
    }

    void c() {
        this.e.clear();
    }

    void a(c cVar) {
        this.d = cVar;
    }

    void a(JSONObject jSONObject, ADCFunction.Consumer<h0> consumer) {
        Context applicationContext = com.adcolony.sdk.a.d() ? com.adcolony.sdk.a.b().getApplicationContext() : null;
        if (applicationContext == null || jSONObject == null) {
            return;
        }
        try {
            this.a.execute(new a(jSONObject, consumer, applicationContext));
        } catch (RejectedExecutionException e) {
            new z.a().a("ADCEventsRepository.open failed with: " + e.toString()).a(z.j);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void b(String str, ContentValues contentValues) {
        m.a(str, contentValues, this.b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void a(h0 h0Var, ADCFunction.Consumer<h0> consumer, Context context) {
        try {
            SQLiteDatabase sQLiteDatabase = this.b;
            if (sQLiteDatabase == null || !sQLiteDatabase.isOpen()) {
                this.b = context.openOrCreateDatabase(g, 0, null);
            }
            if (this.b.needUpgrade(h0Var.b())) {
                boolean zA = a(h0Var);
                this.c = zA;
                if (zA) {
                    this.d.a();
                }
            } else {
                this.c = true;
            }
            if (this.c) {
                consumer.accept(h0Var);
            }
        } catch (SQLiteException e) {
            new z.a().a("Database cannot be opened").a(e.toString()).a(z.h);
        }
    }

    private boolean a(h0 h0Var) {
        return new k(this.b, h0Var).b();
    }

    void a(h0.a aVar, ContentValues contentValues) {
        String strA;
        if (aVar == null || this.e.contains(aVar.h())) {
            return;
        }
        this.e.add(aVar.h());
        int iD = aVar.d();
        long jLongValue = -1;
        h0.d dVarI = aVar.i();
        if (dVarI != null) {
            jLongValue = contentValues.getAsLong(dVarI.a()).longValue() - dVarI.b();
            strA = dVarI.a();
        } else {
            strA = null;
        }
        m.a(iD, jLongValue, strA, aVar.h(), this.b);
    }

    void a(String str, ContentValues contentValues) {
        if (this.c) {
            try {
                this.a.execute(new b(str, contentValues));
            } catch (RejectedExecutionException e) {
                new z.a().a("ADCEventsRepository.saveEvent failed with: " + e.toString()).a(z.j);
            }
        }
    }

    l.b a(h0 h0Var, long j) {
        if (this.c) {
            return l.a(h0Var, this.b, this.a, j);
        }
        return null;
    }

    synchronized void a() {
        this.c = false;
        this.b.close();
    }
}
