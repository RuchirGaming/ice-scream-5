package com.yandex.metrica.impl.ob;

import android.database.sqlite.SQLiteDatabase;
import java.sql.SQLException;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ej, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1453ej extends AbstractC1346aj {
    @Override // com.yandex.metrica.impl.ob.AbstractC1346aj
    public void a(SQLiteDatabase sQLiteDatabase) throws SQLException {
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS reports");
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS sessions");
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS preferences");
    }
}
