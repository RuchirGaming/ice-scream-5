package com.google.android.gms.ads.internal;

import android.os.AsyncTask;
import com.google.android.gms.internal.ads.zzccn;
import com.google.android.gms.internal.ads.zzfb;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzp extends AsyncTask<Void, Void, String> {
    final /* synthetic */ zzr zza;

    /* synthetic */ zzp(zzr zzrVar, zzm zzmVar) {
        this.zza = zzrVar;
    }

    @Override // android.os.AsyncTask
    protected final /* bridge */ /* synthetic */ void onPostExecute(String str) {
        String str2 = str;
        if (this.zza.zzf == null || str2 == null) {
            return;
        }
        this.zza.zzf.loadUrl(str2);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final String doInBackground(Void... voidArr) {
        try {
            zzr zzrVar = this.zza;
            zzrVar.zzh = (zzfb) zzrVar.zzc.get(1000L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException e) {
            e = e;
            zzccn.zzj("", e);
        } catch (ExecutionException e2) {
            e = e2;
            zzccn.zzj("", e);
        } catch (TimeoutException e3) {
            zzccn.zzj("", e3);
        }
        return this.zza.zzM();
    }
}
