package com.inmobi.media;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

/* JADX INFO: compiled from: DbHelper.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class gn extends SQLiteOpenHelper {
    public static final String a = "com.im_" + gv.b() + ".db";

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onCreate(SQLiteDatabase sQLiteDatabase) {
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
    }

    public gn(Context context) {
        super(context, a, (SQLiteDatabase.CursorFactory) null, 1);
    }
}
