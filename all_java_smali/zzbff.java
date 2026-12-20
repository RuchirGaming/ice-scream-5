package com.google.android.gms.internal.ads;

import android.content.SharedPreferences;
import android.os.Bundle;
import org.json.JSONObject;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads-lite@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzbff extends zzbfi<Long> {
    zzbff(int i, String str, Long l) {
        super(1, str, l, null);
    }

    @Override // com.google.android.gms.internal.ads.zzbfi
    public final /* bridge */ /* synthetic */ Long zza(Bundle bundle) {
        String strZze = zze();
        if (!bundle.containsKey(strZze.length() != 0 ? "com.google.android.gms.ads.flag.".concat(strZze) : new String("com.google.android.gms.ads.flag."))) {
            return zzf();
        }
        String strZze2 = zze();
        return Long.valueOf(bundle.getLong(strZze2.length() != 0 ? "com.google.android.gms.ads.flag.".concat(strZze2) : new String("com.google.android.gms.ads.flag.")));
    }

    @Override // com.google.android.gms.internal.ads.zzbfi
    public final /* bridge */ /* synthetic */ void zzb(SharedPreferences.Editor editor, Long l) {
        editor.putLong(zze(), l.longValue());
    }

    @Override // com.google.android.gms.internal.ads.zzbfi
    public final /* bridge */ /* synthetic */ Long zzc(JSONObject jSONObject) {
        return Long.valueOf(jSONObject.optLong(zze(), zzf().longValue()));
    }

    @Override // com.google.android.gms.internal.ads.zzbfi
    public final /* bridge */ /* synthetic */ Long zzd(SharedPreferences sharedPreferences) {
        return Long.valueOf(sharedPreferences.getLong(zze(), zzf().longValue()));
    }
}
