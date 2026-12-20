package com.google.android.gms.internal.ads;

import android.content.ContentValues;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.os.Build;
import java.util.ArrayList;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzdxg {
    private final zzavg zza;
    private final Context zzb;
    private final zzdwo zzc;
    private final zzcct zzd;
    private final String zze;
    private final zzexv zzf;
    private final com.google.android.gms.ads.internal.util.zzg zzg = com.google.android.gms.ads.internal.zzs.zzg().zzl();

    public zzdxg(Context context, zzcct zzcctVar, zzavg zzavgVar, zzdwo zzdwoVar, String str, zzexv zzexvVar) {
        this.zzb = context;
        this.zzd = zzcctVar;
        this.zza = zzavgVar;
        this.zzc = zzdwoVar;
        this.zze = str;
        this.zzf = zzexvVar;
    }

    private static final void zzc(SQLiteDatabase sQLiteDatabase, ArrayList<zzaxt> arrayList) {
        int size = arrayList.size();
        long jZza = 0;
        for (int i = 0; i < size; i++) {
            zzaxt zzaxtVar = arrayList.get(i);
            if (zzaxtVar.zzc() == zzawy.ENUM_TRUE && zzaxtVar.zza() > jZza) {
                jZza = zzaxtVar.zza();
            }
        }
        if (jZza != 0) {
            ContentValues contentValues = new ContentValues();
            contentValues.put("value", Long.valueOf(jZza));
            sQLiteDatabase.update("offline_signal_statistics", contentValues, "statistic_name = 'last_successful_request_time'", null);
        }
    }

    public final void zza(final boolean z) {
        try {
            this.zzc.zza(new zzewp(this, z) { // from class: com.google.android.gms.internal.ads.zzdxc
                private final zzdxg zza;
                private final boolean zzb;

                {
                    this.zza = this;
                    this.zzb = z;
                }

                @Override // com.google.android.gms.internal.ads.zzewp
                public final Object zza(Object obj) throws Exception {
                    this.zza.zzb(this.zzb, (SQLiteDatabase) obj);
                    return null;
                }
            });
        } catch (Exception e) {
            String strValueOf = String.valueOf(e.getMessage());
            com.google.android.gms.ads.internal.util.zze.zzf(strValueOf.length() != 0 ? "Error in offline signals database startup: ".concat(strValueOf) : new String("Error in offline signals database startup: "));
        }
    }

    final /* synthetic */ Void zzb(boolean z, SQLiteDatabase sQLiteDatabase) throws Exception {
        if (z) {
            this.zzb.deleteDatabase("OfflineUpload.db");
        } else {
            if (((Boolean) zzbba.zzc().zzb(zzbfq.zzfN)).booleanValue()) {
                zzexu zzexuVarZza = zzexu.zza("oa_upload");
                zzexuVarZza.zzc("oa_failed_reqs", String.valueOf(zzdxb.zzb(sQLiteDatabase, 0)));
                zzexuVarZza.zzc("oa_total_reqs", String.valueOf(zzdxb.zzb(sQLiteDatabase, 1)));
                zzexuVarZza.zzc("oa_upload_time", String.valueOf(com.google.android.gms.ads.internal.zzs.zzj().currentTimeMillis()));
                zzexuVarZza.zzc("oa_last_successful_time", String.valueOf(zzdxb.zzc(sQLiteDatabase, 2)));
                zzexuVarZza.zzc("oa_session_id", this.zzg.zzB() ? "" : this.zze);
                this.zzf.zza(zzexuVarZza);
                ArrayList<zzaxt> arrayListZza = zzdxb.zza(sQLiteDatabase);
                zzc(sQLiteDatabase, arrayListZza);
                int size = arrayListZza.size();
                for (int i = 0; i < size; i++) {
                    zzaxt zzaxtVar = arrayListZza.get(i);
                    zzexu zzexuVarZza2 = zzexu.zza("oa_signals");
                    zzexuVarZza2.zzc("oa_session_id", this.zzg.zzB() ? "" : this.zze);
                    zzaxo zzaxoVarZzg = zzaxtVar.zzg();
                    String strValueOf = zzaxoVarZzg.zza() ? String.valueOf(zzaxoVarZzg.zzc().zza()) : "-1";
                    String string = zzfhr.zzb(zzaxtVar.zzf(), zzdxf.zza).toString();
                    zzexuVarZza2.zzc("oa_sig_ts", String.valueOf(zzaxtVar.zza()));
                    zzexuVarZza2.zzc("oa_sig_status", String.valueOf(zzaxtVar.zzc().zza()));
                    zzexuVarZza2.zzc("oa_sig_resp_lat", String.valueOf(zzaxtVar.zzd()));
                    zzexuVarZza2.zzc("oa_sig_render_lat", String.valueOf(zzaxtVar.zze()));
                    zzexuVarZza2.zzc("oa_sig_formats", string);
                    zzexuVarZza2.zzc("oa_sig_nw_type", strValueOf);
                    zzexuVarZza2.zzc("oa_sig_wifi", String.valueOf(zzaxtVar.zzh().zza()));
                    zzexuVarZza2.zzc("oa_sig_airplane", String.valueOf(zzaxtVar.zzi().zza()));
                    zzexuVarZza2.zzc("oa_sig_data", String.valueOf(zzaxtVar.zzj().zza()));
                    zzexuVarZza2.zzc("oa_sig_nw_resp", String.valueOf(zzaxtVar.zzk()));
                    zzexuVarZza2.zzc("oa_sig_offline", String.valueOf(zzaxtVar.zzl().zza()));
                    zzexuVarZza2.zzc("oa_sig_nw_state", String.valueOf(zzaxtVar.zzm().zza()));
                    if (zzaxoVarZzg.zzd() && zzaxoVarZzg.zza() && zzaxoVarZzg.zzc().equals(zzaxn.CELL)) {
                        zzexuVarZza2.zzc("oa_sig_cell_type", String.valueOf(zzaxoVarZzg.zze().zza()));
                    }
                    this.zzf.zza(zzexuVarZza2);
                }
            } else {
                ArrayList<zzaxt> arrayListZza2 = zzdxb.zza(sQLiteDatabase);
                zzaxu zzaxuVarZza = zzaxy.zza();
                zzaxuVarZza.zze(this.zzb.getPackageName());
                zzaxuVarZza.zzf(Build.MODEL);
                zzaxuVarZza.zzb(zzdxb.zzb(sQLiteDatabase, 0));
                zzaxuVarZza.zza(arrayListZza2);
                zzaxuVarZza.zzc(zzdxb.zzb(sQLiteDatabase, 1));
                zzaxuVarZza.zzd(com.google.android.gms.ads.internal.zzs.zzj().currentTimeMillis());
                zzaxuVarZza.zzg(zzdxb.zzc(sQLiteDatabase, 2));
                final zzaxy zzaxyVarZzah = zzaxuVarZza.zzah();
                zzc(sQLiteDatabase, arrayListZza2);
                this.zza.zzc(new zzavf(zzaxyVarZzah) { // from class: com.google.android.gms.internal.ads.zzdxd
                    private final zzaxy zza;

                    {
                        this.zza = zzaxyVarZzah;
                    }

                    @Override // com.google.android.gms.internal.ads.zzavf
                    public final void zza(zzawz zzawzVar) {
                        zzawzVar.zzi(this.zza);
                    }
                });
                zzayj zzayjVarZza = zzayk.zza();
                zzayjVarZza.zza(this.zzd.zzb);
                zzayjVarZza.zzb(this.zzd.zzc);
                zzayjVarZza.zzc(true == this.zzd.zzd ? 0 : 2);
                final zzayk zzaykVarZzah = zzayjVarZza.zzah();
                this.zza.zzc(new zzavf(zzaykVarZzah) { // from class: com.google.android.gms.internal.ads.zzdxe
                    private final zzayk zza;

                    {
                        this.zza = zzaykVarZzah;
                    }

                    @Override // com.google.android.gms.internal.ads.zzavf
                    public final void zza(zzawz zzawzVar) {
                        zzayk zzaykVar = this.zza;
                        zzawp zzawpVarZzau = zzawzVar.zze().zzau();
                        zzawpVarZzau.zzb(zzaykVar);
                        zzawzVar.zzf(zzawpVarZzau);
                    }
                });
                this.zza.zzb(zzavi.OFFLINE_UPLOAD);
            }
            sQLiteDatabase.delete("offline_signal_contents", null, null);
            ContentValues contentValues = new ContentValues();
            contentValues.put("value", (Integer) 0);
            sQLiteDatabase.update("offline_signal_statistics", contentValues, "statistic_name = ?", new String[]{"failed_requests"});
            ContentValues contentValues2 = new ContentValues();
            contentValues2.put("value", (Integer) 0);
            sQLiteDatabase.update("offline_signal_statistics", contentValues2, "statistic_name = ?", new String[]{"total_requests"});
        }
        return null;
    }
}
