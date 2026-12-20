package com.yandex.metrica.impl.ob;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.DatabaseUtils;
import android.database.sqlite.SQLiteDatabase;
import android.os.Build;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Fx {
    public static void a(Cursor cursor, ContentValues contentValues) {
        try {
            if (Build.VERSION.SDK_INT >= 11) {
                b(cursor, contentValues);
            } else {
                DatabaseUtils.cursorRowToContentValues(cursor, contentValues);
            }
        } catch (Throwable unused) {
        }
    }

    public static void b(Cursor cursor, ContentValues contentValues) {
        String[] columnNames = cursor.getColumnNames();
        int length = columnNames.length;
        for (int i = 0; i < length; i++) {
            int type = cursor.getType(i);
            if (type == 0) {
                contentValues.put(columnNames[i], cursor.getString(i));
            } else if (type == 1) {
                contentValues.put(columnNames[i], Long.valueOf(cursor.getLong(i)));
            } else if (type == 2) {
                contentValues.put(columnNames[i], Double.valueOf(cursor.getDouble(i)));
            } else if (type == 3) {
                contentValues.put(columnNames[i], cursor.getString(i));
            } else if (type != 4) {
                contentValues.put(columnNames[i], cursor.getString(i));
            } else {
                contentValues.put(columnNames[i], cursor.getBlob(i));
            }
        }
    }

    public static long a(SQLiteDatabase sQLiteDatabase, String str) {
        Cursor cursorRawQuery = null;
        try {
            StringBuilder sb = new StringBuilder();
            sb.append("SELECT count() FROM ");
            sb.append(str);
            cursorRawQuery = sQLiteDatabase.rawQuery(sb.toString(), null);
            return cursorRawQuery.moveToFirst() ? cursorRawQuery.getLong(0) : 0L;
        } finally {
            C1818sd.a(cursorRawQuery);
        }
    }
}
