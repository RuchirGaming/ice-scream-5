package com.google.android.gms.internal.ads;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.os.RemoteException;
import com.google.android.gms.dynamic.ObjectWrapper;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzdxo extends SQLiteOpenHelper {
    private final Context zza;
    private final zzflb zzb;

    public zzdxo(Context context, zzflb zzflbVar) {
        super(context, "AdMobOfflineBufferedPings.db", (SQLiteDatabase.CursorFactory) null, ((Integer) zzbba.zzc().zzb(zzbfq.zzfE)).intValue());
        this.zza = context;
        this.zzb = zzflbVar;
    }

    static final /* synthetic */ void zzg(SQLiteDatabase sQLiteDatabase, String str, zzccs zzccsVar) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("event_state", (Integer) 1);
        sQLiteDatabase.update("offline_buffered_pings", contentValues, "gws_query_id = ?", new String[]{str});
        zzj(sQLiteDatabase, zzccsVar);
    }

    static final /* synthetic */ Void zzh(zzccs zzccsVar, SQLiteDatabase sQLiteDatabase) throws Exception {
        zzj(sQLiteDatabase, zzccsVar);
        return null;
    }

    static final void zzi(SQLiteDatabase sQLiteDatabase, String str) {
        sQLiteDatabase.delete("offline_buffered_pings", "gws_query_id = ? AND event_state = ?", new String[]{str, Integer.toString(0)});
    }

    private static void zzj(SQLiteDatabase sQLiteDatabase, zzccs zzccsVar) {
        sQLiteDatabase.beginTransaction();
        try {
            StringBuilder sb = new StringBuilder(25);
            sb.append("event_state = ");
            sb.append(1);
            Cursor cursorQuery = sQLiteDatabase.query("offline_buffered_pings", new String[]{"url"}, sb.toString(), null, null, null, "timestamp ASC", null);
            int count = cursorQuery.getCount();
            String[] strArr = new String[count];
            int i = 0;
            while (cursorQuery.moveToNext()) {
                int columnIndex = cursorQuery.getColumnIndex("url");
                if (columnIndex != -1) {
                    strArr[i] = cursorQuery.getString(columnIndex);
                }
                i++;
            }
            cursorQuery.close();
            sQLiteDatabase.delete("offline_buffered_pings", "event_state = ?", new String[]{Integer.toString(1)});
            sQLiteDatabase.setTransactionSuccessful();
            sQLiteDatabase.endTransaction();
            for (int i2 = 0; i2 < count; i2++) {
                zzccsVar.zza(strArr[i2]);
            }
        } catch (Throwable th) {
            sQLiteDatabase.endTransaction();
            throw th;
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onCreate(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("CREATE TABLE offline_buffered_pings (timestamp INTEGER PRIMARY_KEY, gws_query_id TEXT, url TEXT, event_state INTEGER)");
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onDowngrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS offline_buffered_pings");
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS offline_buffered_pings");
    }

    final void zza(zzewp<SQLiteDatabase, Void> zzewpVar) {
        zzfks.zzp(this.zzb.zzb(new Callable(this) { // from class: com.google.android.gms.internal.ads.zzdxh
            private final zzdxo zza;

            {
                this.zza = this;
            }

            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.zza.getWritableDatabase();
            }
        }), new zzdxn(this, zzewpVar), this.zzb);
    }

    final void zzb(final SQLiteDatabase sQLiteDatabase, final zzccs zzccsVar, final String str) {
        this.zzb.execute(new Runnable(sQLiteDatabase, str, zzccsVar) { // from class: com.google.android.gms.internal.ads.zzdxj
            private final SQLiteDatabase zza;
            private final String zzb;
            private final zzccs zzc;

            {
                this.zza = sQLiteDatabase;
                this.zzb = str;
                this.zzc = zzccsVar;
            }

            @Override // java.lang.Runnable
            public final void run() {
                zzdxo.zzg(this.zza, this.zzb, this.zzc);
            }
        });
    }

    public final void zzc(final zzccs zzccsVar, final String str) {
        zza(new zzewp(this, zzccsVar, str) { // from class: com.google.android.gms.internal.ads.zzdxk
            private final zzdxo zza;
            private final zzccs zzb;
            private final String zzc;

            {
                this.zza = this;
                this.zzb = zzccsVar;
                this.zzc = str;
            }

            @Override // com.google.android.gms.internal.ads.zzewp
            public final Object zza(Object obj) {
                this.zza.zzb((SQLiteDatabase) obj, this.zzb, this.zzc);
                return null;
            }
        });
    }

    public final void zzd(final String str) {
        zza(new zzewp(this, str) { // from class: com.google.android.gms.internal.ads.zzdxl
            private final zzdxo zza;
            private final String zzb;

            {
                this.zza = this;
                this.zzb = str;
            }

            @Override // com.google.android.gms.internal.ads.zzewp
            public final Object zza(Object obj) {
                zzdxo.zzi((SQLiteDatabase) obj, this.zzb);
                return null;
            }
        });
    }

    public final void zze(final zzdxq zzdxqVar) {
        zza(new zzewp(this, zzdxqVar) { // from class: com.google.android.gms.internal.ads.zzdxm
            private final zzdxo zza;
            private final zzdxq zzb;

            {
                this.zza = this;
                this.zzb = zzdxqVar;
            }

            @Override // com.google.android.gms.internal.ads.zzewp
            public final Object zza(Object obj) throws Exception {
                this.zza.zzf(this.zzb, (SQLiteDatabase) obj);
                return null;
            }
        });
    }

    final /* synthetic */ Void zzf(zzdxq zzdxqVar, SQLiteDatabase sQLiteDatabase) throws Exception {
        ContentValues contentValues = new ContentValues();
        contentValues.put("timestamp", Long.valueOf(zzdxqVar.zza));
        contentValues.put("gws_query_id", zzdxqVar.zzb);
        contentValues.put("url", zzdxqVar.zzc);
        contentValues.put("event_state", Integer.valueOf(zzdxqVar.zzd - 1));
        sQLiteDatabase.insert("offline_buffered_pings", null, contentValues);
        com.google.android.gms.ads.internal.zzs.zzc();
        com.google.android.gms.ads.internal.util.zzbs zzbsVarZzD = com.google.android.gms.ads.internal.util.zzr.zzD(this.zza);
        if (zzbsVarZzD != null) {
            try {
                zzbsVarZzD.zzf(ObjectWrapper.wrap(this.zza));
            } catch (RemoteException e) {
                com.google.android.gms.ads.internal.util.zze.zzb("Failed to schedule offline ping sender.", e);
            }
        }
        return null;
    }
}
