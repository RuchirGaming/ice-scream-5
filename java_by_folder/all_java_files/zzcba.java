package com.google.android.gms.internal.ads;

import android.content.SharedPreferences;
import java.util.Iterator;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzcba implements SharedPreferences.OnSharedPreferenceChangeListener {
    final /* synthetic */ zzcbc zza;
    private final String zzb;

    public zzcba(zzcbc zzcbcVar, String str) {
        this.zza = zzcbcVar;
        this.zzb = str;
    }

    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
    public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
        synchronized (this.zza) {
            Iterator it = this.zza.zzb.iterator();
            while (it.hasNext()) {
                ((zzcbb) it.next()).zza(sharedPreferences, this.zzb, str);
            }
        }
    }
}
