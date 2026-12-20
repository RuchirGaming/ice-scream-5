package com.adcolony.sdk;

import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import com.google.android.gms.common.internal.Objects;
import com.ironsource.sdk.constants.Events;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
class k {
    static final String c = "manager_tmp_table";
    private final SQLiteDatabase a;
    private final h0 b;

    static class b {
        static final int a = 2;
        static final int b = 1;

        b() {
        }
    }

    k(SQLiteDatabase sQLiteDatabase, h0 h0Var) {
        this.a = sQLiteDatabase;
        this.b = h0Var;
    }

    private void a(h0.a aVar, List<String> list) {
        a(aVar.h(), c);
        c(aVar);
        a(c, aVar.h(), list);
        b(c);
    }

    private void c(h0.c cVar, String str) {
        ArrayList<String[]> arrayListC = c(cVar.b());
        boolean z = true;
        if (cVar.a().length == arrayListC.size()) {
            boolean z2 = false;
            for (int i = 0; i < cVar.a().length; i++) {
                if (!Objects.equal(cVar.a()[i], arrayListC.get(i)[2])) {
                    z2 = true;
                }
            }
            z = z2;
        }
        if (z) {
            a(cVar.b());
            b(cVar, str);
        }
    }

    private void d(h0.a aVar) {
        List<h0.c> listC = aVar.c();
        ArrayList<String> arrayListD = d(aVar.h());
        for (h0.c cVar : listC) {
            if (arrayListD.contains(cVar.b())) {
                c(cVar, aVar.h());
            } else {
                b(cVar, aVar.h());
            }
            arrayListD.remove(cVar.b());
        }
        Iterator<String> it = arrayListD.iterator();
        while (it.hasNext()) {
            a(it.next());
        }
    }

    private void e(h0.a aVar) {
        boolean zA;
        boolean z;
        ArrayList<a> arrayListG = g(aVar.h());
        ArrayList arrayList = new ArrayList();
        boolean z2 = false;
        for (h0.b bVar : aVar.a()) {
            int size = arrayListG.size() - 1;
            while (true) {
                if (size < 0) {
                    zA = false;
                    z = false;
                    break;
                }
                a aVar2 = arrayListG.get(size);
                if (Objects.equal(aVar2.b(), bVar.b())) {
                    arrayList.add(bVar.b());
                    zA = aVar2.a(bVar);
                    arrayListG.remove(size);
                    z = true;
                    break;
                }
                size--;
            }
            if (!z || !zA) {
                z2 = true;
            }
        }
        if (!(arrayListG.size() <= 0 ? z2 : true)) {
            d(aVar);
        } else {
            a(aVar, arrayList);
            b(aVar);
        }
    }

    boolean b() {
        int version = this.a.getVersion();
        this.a.beginTransaction();
        boolean z = false;
        try {
            try {
                List<h0.a> listA = this.b.a();
                ArrayList<String> arrayListA = a();
                for (h0.a aVar : listA) {
                    if (arrayListA.contains(aVar.h())) {
                        e(aVar);
                    } else {
                        c(aVar);
                        b(aVar);
                    }
                    arrayListA.remove(aVar.h());
                }
                Iterator<String> it = arrayListA.iterator();
                while (it.hasNext()) {
                    b(it.next());
                }
                this.a.setVersion(this.b.b());
                this.a.setTransactionSuccessful();
                z = true;
                new z.a().a("Success upgrading database from ").a(version).a(" to ").a(this.b.b()).a(z.f);
            } catch (SQLException e) {
                new z.a().a("Upgrading database from ").a(version).a(" to ").a(this.b.b()).a("caused: ").a(e.toString()).a(z.h);
            }
            return z;
        } finally {
            this.a.endTransaction();
        }
    }

    ArrayList<String> f(String str) {
        Cursor cursorRawQuery = this.a.rawQuery("SELECT name FROM sqlite_master  WHERE type='" + str + "' ORDER BY name", null);
        ArrayList<String> arrayList = new ArrayList<>();
        if (cursorRawQuery != null && cursorRawQuery.moveToFirst()) {
            do {
                arrayList.add(cursorRawQuery.getString(0));
            } while (cursorRawQuery.moveToNext());
        }
        cursorRawQuery.close();
        return arrayList;
    }

    ArrayList<a> g(String str) {
        ArrayList<a> arrayList = new ArrayList<>();
        Iterator<String[]> it = e("PRAGMA table_info(" + str + ")").iterator();
        while (it.hasNext()) {
            a aVarA = a.a(it.next());
            if (aVarA != null) {
                arrayList.add(aVarA);
            }
        }
        return arrayList;
    }

    static class a {
        private static final int d = 1;
        private static final int e = 2;
        private static final int f = 4;
        private static final int g = 5;
        private final String a;
        private final String b;
        private final String c;

        private a(String[] strArr) {
            this.a = strArr[1];
            this.b = strArr[2];
            this.c = strArr[4];
        }

        static a a(String[] strArr) {
            if (strArr.length >= 5) {
                return new a(strArr);
            }
            return null;
        }

        String b() {
            return this.a;
        }

        String c() {
            return this.b;
        }

        boolean a(h0.b bVar) {
            return Objects.equal(this.a, bVar.b()) && Objects.equal(this.b, bVar.c()) && Objects.equal(this.c, bVar.a());
        }

        String a() {
            return this.c;
        }
    }

    private void a(String str) {
        this.a.execSQL("DROP INDEX " + str);
    }

    private String a(h0.a aVar) {
        String string;
        StringBuilder sb = new StringBuilder();
        sb.append("CREATE TABLE ");
        sb.append(aVar.h());
        sb.append(" (");
        for (int i = 0; i < aVar.a().size(); i++) {
            h0.b bVar = aVar.a().get(i);
            sb.append(bVar.b());
            sb.append(" ");
            sb.append(bVar.c());
            if (bVar.a() != null) {
                if (bVar.a() instanceof Boolean) {
                    string = ((Boolean) bVar.a()).booleanValue() ? "1" : "0";
                } else if (bVar.a() instanceof String) {
                    string = "'" + bVar.a() + "'";
                } else {
                    string = bVar.a().toString();
                }
                sb.append(" DEFAULT ");
                sb.append(string);
            }
            if (i < aVar.a().size() - 1) {
                sb.append(", ");
            }
        }
        sb.append(")");
        return sb.toString();
    }

    ArrayList<String> d(String str) {
        ArrayList<String[]> arrayListE = e("PRAGMA index_list(" + str + ")");
        ArrayList<String> arrayList = new ArrayList<>();
        for (String[] strArr : arrayListE) {
            if (strArr.length >= 3) {
                arrayList.add(strArr[1]);
            }
        }
        return arrayList;
    }

    private void c(h0.a aVar) {
        this.a.execSQL(a(aVar));
    }

    ArrayList<String[]> c(String str) {
        return e("PRAGMA index_info(" + str + ")");
    }

    private String a(h0.c cVar, String str) {
        return "CREATE INDEX " + cVar.b() + " ON " + str + "(" + TextUtils.join(", ", cVar.a()) + ")";
    }

    private void a(String str, String str2) {
        this.a.execSQL("ALTER TABLE " + str + " RENAME TO " + str2);
    }

    private void a(String str, String str2, List<String> list) {
        String strJoin = TextUtils.join(", ", list);
        this.a.execSQL("INSERT INTO " + str2 + " (" + strJoin + ") SELECT " + strJoin + " FROM " + str);
    }

    ArrayList<String[]> e(String str) {
        Cursor cursorRawQuery = this.a.rawQuery(str, null);
        ArrayList<String[]> arrayList = new ArrayList<>();
        if (cursorRawQuery != null && cursorRawQuery.moveToFirst()) {
            do {
                int columnCount = cursorRawQuery.getColumnCount();
                String[] strArr = new String[columnCount];
                for (int i = 0; i < columnCount; i++) {
                    strArr[i] = cursorRawQuery.getString(i);
                }
                arrayList.add(strArr);
            } while (cursorRawQuery.moveToNext());
        }
        cursorRawQuery.close();
        return arrayList;
    }

    ArrayList<String> a() {
        ArrayList<String> arrayListF = f(Events.TABLE);
        for (int size = arrayListF.size() - 1; size >= 0; size--) {
            String str = arrayListF.get(size);
            if (str.startsWith("android_") || str.startsWith("sqlite_")) {
                arrayListF.remove(size);
            }
        }
        return arrayListF;
    }

    private void b(h0.a aVar) {
        Iterator<h0.c> it = aVar.c().iterator();
        while (it.hasNext()) {
            b(it.next(), aVar.h());
        }
    }

    private void b(h0.c cVar, String str) {
        this.a.execSQL(a(cVar, str));
    }

    private void b(String str) {
        this.a.execSQL("DROP TABLE " + str);
    }
}
