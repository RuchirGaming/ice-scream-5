package com.yodo1.nohttp.db;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

/* JADX INFO: loaded from: /content/extracted_dex/classes4.dex */
public abstract class BasicSQLHelper extends SQLiteOpenHelper {
    public static final String ALL = "*";
    public static final String ID = "_id";

    public BasicSQLHelper(Context context, String str, SQLiteDatabase.CursorFactory cursorFactory, int i) {
        super(context, str, cursorFactory, i);
    }
}
