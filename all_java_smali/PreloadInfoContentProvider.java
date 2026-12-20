package com.yandex.metrica;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.content.UriMatcher;
import android.database.Cursor;
import android.net.Uri;
import com.yandex.metrica.impl.ob.Lo;
import com.yandex.metrica.impl.ob.Mx;
import com.yandex.metrica.impl.ob.Wx;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class PreloadInfoContentProvider extends ContentProvider {
    private final Wx a;
    private final Lo b;
    private final UriMatcher c;

    public PreloadInfoContentProvider() {
        this(Mx.b());
    }

    private Context a() {
        Context context = getContext();
        if (context == null) {
            return null;
        }
        return context.getApplicationContext();
    }

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        this.a.c("Deleting is not supported", new Object[0]);
        return -1;
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        return null;
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        if (contentValues == null) {
            return null;
        }
        if (this.c.match(uri) != 1) {
            this.a.c("Bad content provider uri: %s", uri);
            return null;
        }
        Context contextA = a();
        if (contextA == null) {
            return null;
        }
        this.b.a(contextA, contentValues);
        return null;
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        Context contextA = a();
        this.c.addURI((contextA != null ? contextA.getPackageName() : "") + ".appmetrica.preloadinfo.retail", "preloadinfo", 1);
        return true;
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        this.a.c("Query is not supported", new Object[0]);
        return null;
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        this.a.c("Updating is not supported", new Object[0]);
        return -1;
    }

    private PreloadInfoContentProvider(Wx wx) {
        this(wx, new Lo(wx));
    }

    PreloadInfoContentProvider(Wx wx, Lo lo) {
        this.c = new UriMatcher(-1);
        this.a = wx;
        this.b = lo;
    }
}
