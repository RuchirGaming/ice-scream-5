package com.adcolony.sdk;

import android.content.ContentValues;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
class i0 {
    static final String e = "payload";
    static final String f = "request_type";
    private static i0 g;
    private h0 a;
    private final Executor b = Executors.newSingleThreadExecutor();
    private l.b c = null;
    private boolean d = false;

    class a implements ADCFunction.Consumer<l.b> {
        final /* synthetic */ l.b[] a;
        final /* synthetic */ CountDownLatch b;

        a(l.b[] bVarArr, CountDownLatch countDownLatch) {
            this.a = bVarArr;
            this.b = countDownLatch;
        }

        @Override // com.adcolony.sdk.ADCFunction.Consumer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(l.b bVar) {
            this.a[0] = bVar;
            this.b.countDown();
        }
    }

    class b implements ADCFunction.Consumer<l.b> {
        b() {
        }

        @Override // com.adcolony.sdk.ADCFunction.Consumer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(l.b bVar) {
        }
    }

    class c implements Runnable {
        final /* synthetic */ ADCFunction.Consumer a;
        final /* synthetic */ long b;

        c(ADCFunction.Consumer consumer, long j) {
            this.a = consumer;
            this.b = j;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.accept(i0.this.d ? i0.this.c : s.b().a(i0.this.a, this.b));
        }
    }

    i0() {
    }

    static i0 d() {
        if (g == null) {
            synchronized (i0.class) {
                if (g == null) {
                    g = new i0();
                }
            }
        }
        return g;
    }

    void e() {
        this.d = false;
    }

    void a(h0 h0Var) {
        this.a = h0Var;
    }

    l.b b() {
        return a(-1L);
    }

    l.b c() {
        return this.c;
    }

    void a(c0 c0Var) {
        JSONObject jSONObjectB;
        JSONObject jSONObjectOptJSONObject;
        String strOptString;
        h0.a aVarB;
        if (this.a == null || (jSONObjectB = c0Var.b()) == null || (jSONObjectOptJSONObject = jSONObjectB.optJSONObject(e)) == null || (aVarB = this.a.b((strOptString = jSONObjectOptJSONObject.optString(f)))) == null) {
            return;
        }
        a(strOptString, jSONObjectOptJSONObject, aVarB);
    }

    private void a(String str, JSONObject jSONObject, h0.a aVar) {
        try {
            ContentValues contentValuesA = a(jSONObject, aVar);
            s.b().a(aVar.h(), contentValuesA);
            s.b().a(aVar, contentValuesA);
            e();
        } catch (NullPointerException | NumberFormatException | JSONException e2) {
            e2.printStackTrace();
            new z.a().a("Error parsing event:" + str + " ").a(jSONObject.toString()).a("Schema version: " + this.a.b() + " ").a(" e: ").a(e2.toString()).a(z.h);
        }
    }

    static ContentValues a(JSONObject jSONObject, h0.a aVar) throws JSONException, NumberFormatException, NullPointerException {
        ContentValues contentValues = new ContentValues();
        for (h0.b bVar : aVar.a()) {
            if (jSONObject.has(bVar.b())) {
                Object obj = jSONObject.get(bVar.b());
                if (obj instanceof Boolean) {
                    contentValues.put(bVar.b(), (Boolean) obj);
                } else if (obj instanceof Long) {
                    contentValues.put(bVar.b(), (Long) obj);
                } else if (obj instanceof Double) {
                    contentValues.put(bVar.b(), (Double) obj);
                } else if (obj instanceof Number) {
                    Number number = (Number) obj;
                    if (number.doubleValue() == number.longValue() && "INTEGER".equalsIgnoreCase(bVar.c())) {
                        contentValues.put(bVar.b(), Long.valueOf(number.longValue()));
                    } else {
                        contentValues.put(bVar.b(), Double.valueOf(number.doubleValue()));
                    }
                } else if (obj instanceof String) {
                    contentValues.put(bVar.b(), (String) obj);
                }
            }
        }
        return contentValues;
    }

    l.b a(long j) {
        l.b[] bVarArr = new l.b[1];
        CountDownLatch countDownLatch = new CountDownLatch(1);
        a(new a(bVarArr, countDownLatch), j);
        try {
            countDownLatch.await();
        } catch (InterruptedException unused) {
        }
        return bVarArr[0];
    }

    void a() {
        a(new b());
    }

    void a(ADCFunction.Consumer<l.b> consumer) {
        a(consumer, -1L);
    }

    void a(ADCFunction.Consumer<l.b> consumer, long j) {
        if (this.a == null) {
            consumer.accept(null);
            return;
        }
        if (this.d) {
            consumer.accept(this.c);
            return;
        }
        try {
            this.b.execute(new c(consumer, j));
        } catch (RejectedExecutionException e2) {
            new z.a().a("ADCOdtEventsListener.calculateFeatureVectors failed with: " + e2.toString()).a(z.j);
        }
    }

    void a(l.b bVar) {
        this.c = bVar;
        this.d = true;
    }
}
