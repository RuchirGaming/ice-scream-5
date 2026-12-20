package com.yodo1.nohttp.cookie;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.ironsource.sdk.constants.Constants;
import com.unity3d.ads.metadata.MediationMetaData;
import com.yodo1.nohttp.db.BaseDao;
import com.yodo1.nohttp.db.BasicSQLHelper;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes4.dex */
public class CookieEntityDao extends BaseDao<CookieEntity> {
    public CookieEntityDao(Context context) {
        super(new CookieSQLHelper(context));
    }

    @Override // com.yodo1.nohttp.db.BaseDao
    protected List<CookieEntity> getList(String str) {
        SQLiteDatabase reader = getReader();
        ArrayList arrayList = new ArrayList();
        Cursor cursorRawQuery = reader.rawQuery(str, null);
        while (!cursorRawQuery.isClosed() && cursorRawQuery.moveToNext()) {
            CookieEntity cookieEntity = new CookieEntity();
            cookieEntity.setId(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex(BasicSQLHelper.ID)));
            cookieEntity.setUri(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("uri")));
            cookieEntity.setName(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("name")));
            cookieEntity.setValue(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("value")));
            cookieEntity.setComment(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("comment")));
            cookieEntity.setCommentURL(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("comment_url")));
            cookieEntity.setDiscard("true".equals(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("discard"))));
            cookieEntity.setDomain(cursorRawQuery.getString(cursorRawQuery.getColumnIndex(Constants.RequestParameters.DOMAIN)));
            cookieEntity.setExpiry(cursorRawQuery.getLong(cursorRawQuery.getColumnIndex("expiry")));
            cookieEntity.setPath(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("path")));
            cookieEntity.setPortList(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("port_list")));
            cookieEntity.setSecure("true".equals(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("secure"))));
            cookieEntity.setVersion(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex(MediationMetaData.KEY_VERSION)));
            arrayList.add(cookieEntity);
        }
        closeCursor(cursorRawQuery);
        closeDateBase(reader);
        return arrayList;
    }

    @Override // com.yodo1.nohttp.db.BaseDao
    protected String getTableName() {
        return "cookies_table";
    }

    @Override // com.yodo1.nohttp.db.BaseDao
    public long replace(CookieEntity cookieEntity) {
        SQLiteDatabase writer = getWriter();
        writer.beginTransaction();
        ContentValues contentValues = new ContentValues();
        contentValues.put("uri", cookieEntity.getUri());
        contentValues.put("name", cookieEntity.getName());
        contentValues.put("value", cookieEntity.getValue());
        contentValues.put("comment", cookieEntity.getComment());
        contentValues.put("comment_url", cookieEntity.getCommentURL());
        contentValues.put("discard", String.valueOf(cookieEntity.isDiscard()));
        contentValues.put(Constants.RequestParameters.DOMAIN, cookieEntity.getDomain());
        contentValues.put("expiry", Long.valueOf(cookieEntity.getExpiry()));
        contentValues.put("path", cookieEntity.getPath());
        contentValues.put("port_list", cookieEntity.getPortList());
        contentValues.put("secure", String.valueOf(cookieEntity.isSecure()));
        contentValues.put(MediationMetaData.KEY_VERSION, Integer.valueOf(cookieEntity.getVersion()));
        try {
            long jReplace = writer.replace("cookies_table", null, contentValues);
            writer.setTransactionSuccessful();
            return jReplace;
        } catch (Exception unused) {
            return -1L;
        } finally {
            writer.endTransaction();
            closeDateBase(writer);
        }
    }
}
