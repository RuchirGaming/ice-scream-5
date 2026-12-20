package com.adcolony.sdk;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import com.unity3d.ads.metadata.MediationMetaData;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
class l {

    static class a implements Runnable {
        final /* synthetic */ h0 a;
        final /* synthetic */ SQLiteDatabase b;
        final /* synthetic */ b c;
        final /* synthetic */ CountDownLatch d;

        a(h0 h0Var, SQLiteDatabase sQLiteDatabase, b bVar, CountDownLatch countDownLatch) {
            this.a = h0Var;
            this.b = sQLiteDatabase;
            this.c = bVar;
            this.d = countDownLatch;
        }

        @Override // java.lang.Runnable
        public void run() {
            for (h0.a aVar : this.a.a()) {
                for (Map.Entry<String, String> entry : aVar.f().entrySet()) {
                    c cVarA = l.a(entry.getValue(), this.b);
                    if (cVarA != null) {
                        this.c.a(aVar.e(), entry.getKey(), cVarA);
                    }
                }
            }
            i0.d().a(this.c);
            this.d.countDown();
        }
    }

    static class b {
        private final int a;
        private final Map<String, ArrayList<a>> b;

        static class a {
            private final String a;
            private final c b;

            /* synthetic */ a(String str, c cVar, a aVar) {
                this(str, cVar);
            }

            String a() {
                return this.a;
            }

            c b() {
                return this.b;
            }

            private a(String str, c cVar) {
                this.a = str;
                this.b = cVar;
            }
        }

        /* synthetic */ b(int i, a aVar) {
            this(i);
        }

        int b() {
            return this.a;
        }

        JSONObject c() {
            JSONObject jSONObjectB = x.b();
            x.b(jSONObjectB, MediationMetaData.KEY_VERSION, b());
            for (Map.Entry<String, ArrayList<a>> entry : this.b.entrySet()) {
                JSONObject jSONObjectB2 = x.b();
                for (a aVar : entry.getValue()) {
                    JSONArray jSONArrayA = x.a();
                    Iterator<String> it = aVar.b().a((Character) ',').iterator();
                    while (it.hasNext()) {
                        jSONArrayA.put(it.next());
                    }
                    x.a(jSONObjectB2, aVar.a(), jSONArrayA);
                }
                x.a(jSONObjectB, entry.getKey(), jSONObjectB2);
            }
            return jSONObjectB;
        }

        private b(int i) {
            this.b = new ConcurrentHashMap();
            this.a = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a(String str, String str2, c cVar) {
            ArrayList<a> arrayList;
            a aVar = new a(str2, cVar, null);
            if (!this.b.containsKey(str) || (arrayList = this.b.get(str)) == null) {
                this.b.put(str, new ArrayList<>(Collections.singletonList(aVar)));
            } else {
                arrayList.add(aVar);
            }
        }

        Map<String, ArrayList<a>> a() {
            return this.b;
        }
    }

    static class c {
        private final List<a> a = new ArrayList();
        private final List<ContentValues> b = new ArrayList();

        static class a {
            private final int a;
            private final String b;
            private final int c;

            /* synthetic */ a(int i, String str, int i2, a aVar) {
                this(i, str, i2);
            }

            int c() {
                return this.c;
            }

            private a(int i, String str, int i2) {
                this.a = i;
                this.b = str;
                this.c = i2;
            }

            int a() {
                return this.a;
            }

            String b() {
                return this.b;
            }
        }

        c() {
        }

        int b(int i) {
            if (i < 0 || i >= this.a.size()) {
                return -1;
            }
            return this.a.get(i).c();
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            int i = 0;
            while (true) {
                String str = "\n";
                if (i >= this.a.size()) {
                    break;
                }
                sb.append(this.a.get(i).b);
                if (i != this.a.size() - 1) {
                    str = " | ";
                }
                sb.append(str);
                i++;
            }
            for (ContentValues contentValues : this.b) {
                int i2 = 0;
                while (i2 < this.a.size()) {
                    sb.append(contentValues.getAsString(a(i2)));
                    sb.append(i2 == this.a.size() + (-1) ? "\n" : " | ");
                    i2++;
                }
            }
            return sb.toString();
        }

        List<ContentValues> b() {
            return this.b;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a(int i, String str, int i2) {
            this.a.add(new a(i, str, i2, null));
        }

        String a(int i) {
            if (i < 0 || i >= this.a.size()) {
                return null;
            }
            return this.a.get(i).b();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a(Cursor cursor) {
            ContentValues contentValues = new ContentValues();
            for (a aVar : this.a) {
                int i = aVar.c;
                if (i == 1) {
                    contentValues.put(aVar.b(), Long.valueOf(cursor.getLong(aVar.a())));
                } else if (i == 2) {
                    contentValues.put(aVar.b(), Double.valueOf(cursor.getDouble(aVar.a())));
                } else if (i != 4) {
                    contentValues.put(aVar.b(), cursor.getString(aVar.a()));
                } else {
                    contentValues.put(aVar.b(), cursor.getBlob(aVar.a()));
                }
            }
            this.b.add(contentValues);
        }

        String a(int i, Character ch) {
            if (i < 0 || i >= this.b.size()) {
                return null;
            }
            ContentValues contentValues = this.b.get(i);
            StringBuilder sb = new StringBuilder();
            int i2 = 0;
            while (i2 < this.a.size()) {
                if (b(i2) == 3) {
                    sb.append("\"");
                    sb.append(contentValues.get(a(i2)));
                    sb.append("\"");
                } else {
                    sb.append(contentValues.getAsString(a(i2)));
                }
                sb.append(i2 == this.a.size() + (-1) ? "" : ch);
                i2++;
            }
            return sb.toString();
        }

        List<String> a(Character ch) {
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < this.b.size(); i++) {
                arrayList.add(a(i, ch));
            }
            return arrayList;
        }

        List<a> a() {
            return this.a;
        }
    }

    l() {
    }

    static b a(h0 h0Var, SQLiteDatabase sQLiteDatabase, Executor executor) {
        return a(h0Var, sQLiteDatabase, executor, -1L);
    }

    static b a(h0 h0Var, SQLiteDatabase sQLiteDatabase, Executor executor, long j) {
        b bVar = new b(h0Var.b(), null);
        try {
            CountDownLatch countDownLatch = new CountDownLatch(1);
            executor.execute(new a(h0Var, sQLiteDatabase, bVar, countDownLatch));
            if (j > 0) {
                countDownLatch.await(j, TimeUnit.MILLISECONDS);
            } else {
                countDownLatch.await();
            }
        } catch (InterruptedException | RejectedExecutionException e) {
            new z.a().a("ADCDbReader.calculateFeatureVectors failed with: " + e.toString()).a(z.j);
        }
        return bVar;
    }

    static c a(String str, SQLiteDatabase sQLiteDatabase) {
        Throwable th;
        c cVar;
        c cVar2 = null;
        try {
            Cursor cursorRawQuery = sQLiteDatabase.rawQuery(str, null);
            if (cursorRawQuery != null) {
                try {
                    if (cursorRawQuery.moveToFirst()) {
                        cVar = new c();
                        for (int i = 0; i < cursorRawQuery.getColumnCount(); i++) {
                            try {
                                cVar.a(i, cursorRawQuery.getColumnName(i), cursorRawQuery.getType(i));
                            } catch (Throwable th2) {
                                th = th2;
                                try {
                                    throw th;
                                } catch (Throwable th3) {
                                    if (cursorRawQuery != null) {
                                        try {
                                            try {
                                                cursorRawQuery.close();
                                            } catch (Throwable th4) {
                                                th.addSuppressed(th4);
                                            }
                                        } catch (SQLException e) {
                                            e = e;
                                            cVar2 = cVar;
                                            e.printStackTrace();
                                            return cVar2;
                                        }
                                    }
                                    throw th3;
                                }
                            }
                        }
                        do {
                            cVar.a(cursorRawQuery);
                        } while (cursorRawQuery.moveToNext());
                        cVar2 = cVar;
                    }
                } catch (Throwable th5) {
                    th = th5;
                    cVar = null;
                }
            }
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
        } catch (SQLException e2) {
            e = e2;
        }
        return cVar2;
    }
}
