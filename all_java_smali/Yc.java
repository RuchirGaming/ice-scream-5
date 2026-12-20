package com.yandex.metrica.impl.ob;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Yc {
    private final Context a;

    public Yc(Context context) {
        this.a = context;
    }

    public Map<String, String> a() {
        HashMap map;
        Cursor cursor = null;
        try {
            Cursor cursorQuery = this.a.getContentResolver().query(Uri.parse("content://com.yandex.preinstallsatellite.appmetrica.provider/clids"), null, null, null, null);
            if (cursorQuery != null) {
                try {
                    map = new HashMap();
                    while (cursorQuery.moveToNext()) {
                        try {
                            try {
                                String string = cursorQuery.getString(cursorQuery.getColumnIndex("clid_key"));
                                String string2 = cursorQuery.getString(cursorQuery.getColumnIndex("clid_value"));
                                if (!TextUtils.isEmpty(string) && !TextUtils.isEmpty(string2)) {
                                    map.put(string, string2);
                                }
                            } catch (Throwable unused) {
                            }
                        } catch (Throwable unused2) {
                        }
                    }
                } catch (Throwable unused3) {
                    map = null;
                }
            } else {
                map = null;
            }
            cursor = cursorQuery;
        } catch (Throwable unused4) {
            map = null;
        }
        C1818sd.a(cursor);
        return map;
    }
}
