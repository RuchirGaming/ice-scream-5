package com.yodo1.nohttp.cache;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.util.Base64;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.ironsource.sdk.constants.Constants;
import com.yodo1.nohttp.Logger;
import com.yodo1.nohttp.db.BaseDao;
import com.yodo1.nohttp.db.BasicSQLHelper;
import com.yodo1.nohttp.tools.Encryption;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes4.dex */
public class CacheEntityDao extends BaseDao<CacheEntity> {
    private Encryption mEncryption;

    public CacheEntityDao(Context context) {
        super(new CacheSQLHelper(context));
        this.mEncryption = new Encryption(context.getApplicationInfo().packageName);
    }

    private String decrypt(String str) {
        return this.mEncryption.decrypt(str);
    }

    private String encrypt(String str) {
        return this.mEncryption.encrypt(str);
    }

    @Override // com.yodo1.nohttp.db.BaseDao
    protected List<CacheEntity> getList(String str) {
        SQLiteDatabase reader = getReader();
        ArrayList arrayList = new ArrayList();
        Cursor cursorRawQuery = null;
        try {
            cursorRawQuery = reader.rawQuery(str, null);
            while (!cursorRawQuery.isClosed() && cursorRawQuery.moveToNext()) {
                CacheEntity cacheEntity = new CacheEntity();
                cacheEntity.setId(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex(BasicSQLHelper.ID)));
                cacheEntity.setKey(cursorRawQuery.getString(cursorRawQuery.getColumnIndex(Constants.ParametersKeys.KEY)));
                cacheEntity.setResponseHeadersJson(decrypt(cursorRawQuery.getString(cursorRawQuery.getColumnIndex(TtmlNode.TAG_HEAD))));
                cacheEntity.setData(Base64.decode(decrypt(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("data"))), 0));
                cacheEntity.setLocalExpire(Long.parseLong(decrypt(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("local_expires")))));
                arrayList.add(cacheEntity);
            }
        } catch (Exception e) {
            Logger.e((Throwable) e);
        } finally {
            closeCursor(cursorRawQuery);
            closeDateBase(reader);
        }
        return arrayList;
    }

    @Override // com.yodo1.nohttp.db.BaseDao
    protected String getTableName() {
        return "cache_table";
    }

    @Override // com.yodo1.nohttp.db.BaseDao
    public long replace(CacheEntity cacheEntity) {
        SQLiteDatabase writer = getWriter();
        writer.beginTransaction();
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put(Constants.ParametersKeys.KEY, cacheEntity.getKey());
            contentValues.put(TtmlNode.TAG_HEAD, encrypt(cacheEntity.getResponseHeadersJson()));
            contentValues.put("data", encrypt(Base64.encodeToString(cacheEntity.getData(), 0)));
            contentValues.put("local_expires", encrypt(Long.toString(cacheEntity.getLocalExpire())));
            long jReplace = writer.replace(getTableName(), null, contentValues);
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
