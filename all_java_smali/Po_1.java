package com.yandex.metrica.impl.ob;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Po {
    private final Context a;

    public Po(Context context) {
        this.a = context;
    }

    public To a() {
        Cursor cursorQuery;
        JSONObject jSONObject;
        try {
            cursorQuery = this.a.getContentResolver().query(Uri.parse("content://com.yandex.preinstallsatellite.appmetrica.provider/preload_info"), null, null, null, null);
            if (cursorQuery != null) {
                try {
                    if (cursorQuery.moveToFirst()) {
                        String string = cursorQuery.getString(cursorQuery.getColumnIndex("tracking_id"));
                        String string2 = cursorQuery.getString(cursorQuery.getColumnIndex("additional_parameters"));
                        try {
                            jSONObject = !TextUtils.isEmpty(string2) ? new JSONObject(string2) : new JSONObject();
                        } catch (Throwable unused) {
                        }
                        To to = new To(string, jSONObject, !TextUtils.isEmpty(string), false, Qo.SATELLITE);
                        C1818sd.a(cursorQuery);
                        return to;
                    }
                } catch (Throwable unused2) {
                }
            }
        } catch (Throwable unused3) {
            cursorQuery = null;
        }
        C1818sd.a(cursorQuery);
        return null;
    }
}
