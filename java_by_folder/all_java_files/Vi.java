package com.yandex.metrica.impl.ob;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Vi implements Ui {
    private final String a;
    private final HashMap<String, List<String>> b;

    public Vi(String str, HashMap<String, List<String>> map) {
        this.a = str;
        this.b = map;
    }

    @Override // com.yandex.metrica.impl.ob.Ui
    public boolean a(SQLiteDatabase sQLiteDatabase) {
        try {
            boolean zA = true;
            for (Map.Entry<String, List<String>> entry : this.b.entrySet()) {
                try {
                    Cursor cursorQuery = sQLiteDatabase.query(entry.getKey(), null, null, null, null, null, null);
                    if (cursorQuery == null) {
                        C1818sd.a(cursorQuery);
                        return false;
                    }
                    zA &= a(cursorQuery, entry.getKey(), entry.getValue());
                    C1818sd.a(cursorQuery);
                } catch (Throwable th) {
                    C1818sd.a((Cursor) null);
                    throw th;
                }
            }
            return zA;
        } catch (Throwable unused) {
            return false;
        }
    }

    boolean a(Cursor cursor, String str, List<String> list) {
        List listAsList = Arrays.asList(cursor.getColumnNames());
        Collections.sort(listAsList);
        return list.equals(listAsList);
    }
}
