package com.yandex.metrica.impl.ob;

import android.database.sqlite.SQLiteDatabase;
import com.tapjoy.TapjoyConstants;
import java.sql.SQLException;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.qj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1773qj extends AbstractC1346aj {
    @Override // com.yandex.metrica.impl.ob.AbstractC1346aj
    public void a(SQLiteDatabase sQLiteDatabase) throws SQLException {
        sQLiteDatabase.execSQL("ALTER TABLE reports ADD COLUMN environment TEXT ");
        sQLiteDatabase.execSQL("ALTER TABLE reports ADD COLUMN user_info TEXT ");
        sQLiteDatabase.execSQL("ALTER TABLE reports ADD COLUMN session_type INTEGER DEFAULT " + EnumC1952xh.FOREGROUND.a());
        sQLiteDatabase.execSQL("UPDATE reports SET session_type = " + EnumC1952xh.BACKGROUND.a() + " WHERE " + TapjoyConstants.TJC_SESSION_ID + " = -2");
        StringBuilder sb = new StringBuilder();
        sb.append("ALTER TABLE ");
        sb.append("sessions");
        sb.append(" ADD COLUMN ");
        sb.append("server_time_offset");
        sb.append(" INTEGER ");
        sQLiteDatabase.execSQL(sb.toString());
        sQLiteDatabase.execSQL("ALTER TABLE sessions ADD COLUMN type INTEGER DEFAULT " + EnumC1952xh.FOREGROUND.a());
        sQLiteDatabase.execSQL("UPDATE sessions SET type = " + EnumC1952xh.BACKGROUND.a() + " WHERE id = -2");
    }
}
