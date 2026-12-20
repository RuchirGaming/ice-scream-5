package com.yandex.metrica.impl.ob;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import java.io.Closeable;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Ki extends SQLiteOpenHelper implements Closeable {
    private final String a;
    private final Wx b;
    protected final Ti c;

    public Ki(Context context, String str, Ti ti) {
        this(context, str, ti, Mx.b());
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public SQLiteDatabase getReadableDatabase() {
        try {
            return super.getReadableDatabase();
        } catch (Throwable th) {
            this.b.a(th, "", new Object[0]);
            this.b.c("Could not get readable database %s due to an exception. AppMetrica SDK may behave unexpectedly.", this.a);
            C1490ft.a().reportError("db_read_error", th);
            return null;
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public SQLiteDatabase getWritableDatabase() {
        try {
            return super.getWritableDatabase();
        } catch (Throwable th) {
            this.b.a(th, "", new Object[0]);
            this.b.c("Could not get writable database %s due to an exception. AppMetrica SDK may behave unexpectedly.", this.a);
            C1490ft.a().reportError("db_write_error", th);
            return null;
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        this.c.a(sQLiteDatabase);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onOpen(SQLiteDatabase sQLiteDatabase) {
        super.onOpen(sQLiteDatabase);
        this.c.b(sQLiteDatabase);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        this.c.a(sQLiteDatabase, i, i2);
    }

    Ki(Context context, String str, Ti ti, Wx wx) {
        super(context, str, (SQLiteDatabase.CursorFactory) null, _i.b);
        this.c = ti;
        this.a = str;
        this.b = wx;
    }
}
