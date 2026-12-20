package com.yandex.metrica.impl.ob;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.DatabaseUtils;
import android.database.sqlite.SQLiteDatabase;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.tapjoy.TapjoyConstants;
import com.yandex.metrica.CounterConfiguration;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Gi {
    private final CounterConfiguration.a a;
    private final C1394cd b;

    static class a {
        public final List<ContentValues> a;
        public final int b;

        a(List<ContentValues> list, int i) {
            this.a = list;
            this.b = i;
        }
    }

    public enum b {
        BAD_REQUEST("bad_request"),
        DB_OVERFLOW("db_overflow");

        private final String d;

        b(String str) {
            this.d = str;
        }
    }

    public Gi(CounterConfiguration.a aVar) {
        this(aVar, Ba.g().o());
    }

    private List<ContentValues> a(Cursor cursor) {
        if (cursor == null || cursor.getCount() <= 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList(cursor.getCount());
        while (cursor.moveToNext()) {
            ContentValues contentValues = new ContentValues();
            DatabaseUtils.cursorRowToContentValues(cursor, contentValues);
            arrayList.add(contentValues);
        }
        return arrayList;
    }

    private void b(List<ContentValues> list, b bVar, String str, int i) {
        C1394cd c1394cd;
        if (str == null || (c1394cd = this.b) == null) {
            return;
        }
        C1367bd c1367bdA = c1394cd.a(str, this.a);
        W wA = a(list, bVar, str, i);
        if (wA != null) {
            c1367bdA.a(wA);
        }
    }

    Gi(CounterConfiguration.a aVar, C1394cd c1394cd) {
        this.a = aVar;
        this.b = c1394cd;
    }

    public a a(SQLiteDatabase sQLiteDatabase, String str, String str2, b bVar, String str3, boolean z) {
        List<ContentValues> listA = a(sQLiteDatabase, str, str2);
        int iDelete = 0;
        if (!C1818sd.b(listA)) {
            try {
                iDelete = sQLiteDatabase.delete(str, str2, null);
            } catch (Throwable unused) {
            }
            if (z) {
                b(listA, bVar, str3, iDelete);
            }
            listA.size();
        } else {
            HashMap map = new HashMap();
            map.put("table_name", str);
            map.put(TapjoyConstants.TJC_API_KEY, String.valueOf(str3));
            C1490ft.a().reportEvent("select_rows_to_delete_failed", map);
        }
        return new a(listA, iDelete);
    }

    private List<ContentValues> a(SQLiteDatabase sQLiteDatabase, String str, String str2) {
        Throwable th;
        Cursor cursorRawQuery;
        List<ContentValues> listA = null;
        try {
            Object[] objArr = new Object[5];
            objArr[0] = "global_number";
            objArr[1] = "type";
            objArr[2] = "number_of_type";
            objArr[3] = "reports";
            objArr[4] = str2;
            cursorRawQuery = sQLiteDatabase.rawQuery(String.format("SELECT %s, %s, %s FROM %s WHERE %s", objArr), null);
            try {
                listA = a(cursorRawQuery);
                C1818sd.a(cursorRawQuery);
            } catch (Throwable th2) {
                th = th2;
                try {
                    C1490ft.a().reportError("select_rows_to_delete_exception", th);
                } finally {
                    C1818sd.a(cursorRawQuery);
                }
            }
        } catch (Throwable th3) {
            th = th3;
            cursorRawQuery = null;
        }
        return listA;
    }

    private W a(List<ContentValues> list, b bVar, String str, int i) {
        Wx wxB;
        try {
            JSONObject jSONObject = new JSONObject();
            JSONArray jSONArray = new JSONArray();
            JSONArray jSONArray2 = new JSONArray();
            JSONArray jSONArray3 = new JSONArray();
            for (ContentValues contentValues : list) {
                Integer asInteger = contentValues.getAsInteger("global_number");
                Integer asInteger2 = contentValues.getAsInteger("type");
                Integer asInteger3 = contentValues.getAsInteger("number_of_type");
                if (asInteger != null && asInteger2 != null && asInteger3 != null) {
                    jSONArray.put(asInteger);
                    jSONArray2.put(C1947xc.b(C1789ra.a.a(asInteger2.intValue())));
                    jSONArray3.put(asInteger3);
                }
            }
            jSONObject.put("global_number", jSONArray).put("event_type", jSONArray2).put("number_of_type", jSONArray3);
            JSONObject jSONObjectPut = new JSONObject().put("details", new JSONObject().put(IronSourceConstants.EVENTS_ERROR_REASON, bVar.d).put("cleared", jSONObject).put("actual_deleted_number", i));
            if (str == null) {
                wxB = Mx.b();
            } else {
                wxB = Mx.b(str);
            }
            return C1789ra.b(jSONObjectPut.toString(), wxB);
        } catch (Throwable unused) {
            return null;
        }
    }
}
