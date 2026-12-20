package com.yandex.metrica.impl.ob;

import android.database.sqlite.SQLiteDatabase;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Zi implements Wi {
    private final Ki a;

    public Zi(Ki ki) {
        this.a = ki;
    }

    @Override // com.yandex.metrica.impl.ob.Wi
    public SQLiteDatabase a() {
        try {
            return this.a.getWritableDatabase();
        } catch (Throwable unused) {
            return null;
        }
    }

    @Override // com.yandex.metrica.impl.ob.Wi
    public void a(SQLiteDatabase sQLiteDatabase) {
    }
}
