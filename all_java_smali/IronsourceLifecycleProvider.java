package com.ironsource.lifecycle;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class IronsourceLifecycleProvider extends ContentProvider {
    private static boolean sCreated = false;

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        return 0;
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        return null;
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        return null;
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        return null;
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return 0;
    }

    static boolean isCreated() {
        return sCreated;
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        sCreated = true;
        IronsourceLifecycleManager.getInstance().init(getContext());
        return true;
    }
}
