package com.google.android.gms.internal.ads;

import android.webkit.ValueCallback;
import android.webkit.WebView;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzatf implements Runnable {
    final ValueCallback<String> zza = new zzate(this);
    final /* synthetic */ zzasx zzb;
    final /* synthetic */ WebView zzc;
    final /* synthetic */ boolean zzd;
    final /* synthetic */ zzath zze;

    zzatf(zzath zzathVar, zzasx zzasxVar, WebView webView, boolean z) {
        this.zze = zzathVar;
        this.zzb = zzasxVar;
        this.zzc = webView;
        this.zzd = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.zzc.getSettings().getJavaScriptEnabled()) {
            try {
                this.zzc.evaluateJavascript("(function() { return  {text:document.body.innerText}})();", this.zza);
            } catch (Throwable unused) {
                ((zzate) this.zza).onReceiveValue("");
            }
        }
    }
}
