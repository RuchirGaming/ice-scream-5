package com.google.android.gms.internal.ads;

import android.content.Context;
import android.graphics.Rect;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.EditText;
import android.widget.TextView;
import com.google.android.gms.common.util.PlatformVersion;
import javax.annotation.ParametersAreNonnullByDefault;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
@ParametersAreNonnullByDefault
public final class zzath extends Thread {
    private boolean zza;
    private boolean zzb;
    private final Object zzc;
    private final zzasy zzd;
    private final int zze;
    private final int zzf;
    private final int zzg;
    private final int zzh;
    private final int zzi;
    private final int zzj;
    private final int zzk;
    private final int zzl;
    private final String zzm;
    private final boolean zzn;
    private final boolean zzo;
    private final boolean zzp;

    public zzath() {
        zzasy zzasyVar = new zzasy();
        this.zza = false;
        this.zzb = false;
        this.zzd = zzasyVar;
        this.zzc = new Object();
        this.zzf = zzbgx.zzd.zze().intValue();
        this.zzg = zzbgx.zza.zze().intValue();
        this.zzh = zzbgx.zze.zze().intValue();
        this.zzi = zzbgx.zzc.zze().intValue();
        this.zzj = ((Integer) zzbba.zzc().zzb(zzbfq.zzN)).intValue();
        this.zzk = ((Integer) zzbba.zzc().zzb(zzbfq.zzO)).intValue();
        this.zzl = ((Integer) zzbba.zzc().zzb(zzbfq.zzP)).intValue();
        this.zze = zzbgx.zzf.zze().intValue();
        this.zzm = (String) zzbba.zzc().zzb(zzbfq.zzR);
        this.zzn = ((Boolean) zzbba.zzc().zzb(zzbfq.zzS)).booleanValue();
        this.zzo = ((Boolean) zzbba.zzc().zzb(zzbfq.zzT)).booleanValue();
        this.zzp = ((Boolean) zzbba.zzc().zzb(zzbfq.zzU)).booleanValue();
        setName("ContentFetchTask");
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x00ee */
    /* JADX WARN: Code duplicated, block: B:65:0x00e0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:67:0x00dc A[EXC_TOP_SPLITTER, LOOP:1: B:67:0x00dc->B:72:0x00dc, LOOP_START, SYNTHETIC] */
    @Override // java.lang.Thread, java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void run() {
        /*
            Method dump skipped, instruction units count: 243
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzath.run():void");
    }

    public final void zza() {
        synchronized (this.zzc) {
            if (this.zza) {
                com.google.android.gms.ads.internal.util.zze.zzd("Content hash thread already started, quiting...");
            } else {
                this.zza = true;
                start();
            }
        }
    }

    final void zzb(View view) {
        try {
            zzasx zzasxVar = new zzasx(this.zzf, this.zzg, this.zzh, this.zzi, this.zzj, this.zzk, this.zzl, this.zzo);
            Context contextZze = com.google.android.gms.ads.internal.zzs.zzf().zze();
            if (contextZze != null && !TextUtils.isEmpty(this.zzm)) {
                String str = (String) view.getTag(contextZze.getResources().getIdentifier((String) zzbba.zzc().zzb(zzbfq.zzQ), "id", contextZze.getPackageName()));
                if (str != null && str.equals(this.zzm)) {
                    return;
                }
            }
            zzatg zzatgVarZzc = zzc(view, zzasxVar);
            zzasxVar.zzk();
            if (zzatgVarZzc.zza == 0 && zzatgVarZzc.zzb == 0) {
                return;
            }
            if (zzatgVarZzc.zzb == 0 && zzasxVar.zzo() == 0) {
                return;
            }
            if (zzatgVarZzc.zzb == 0 && this.zzd.zzb(zzasxVar)) {
                return;
            }
            this.zzd.zzd(zzasxVar);
        } catch (Exception e) {
            com.google.android.gms.ads.internal.util.zze.zzg("Exception in fetchContentOnUIThread", e);
            com.google.android.gms.ads.internal.zzs.zzg().zzg(e, "ContentFetchTask.fetchContent");
        }
    }

    final zzatg zzc(View view, zzasx zzasxVar) {
        if (view == null) {
            return new zzatg(this, 0, 0);
        }
        boolean globalVisibleRect = view.getGlobalVisibleRect(new Rect());
        if ((view instanceof TextView) && !(view instanceof EditText)) {
            CharSequence text = ((TextView) view).getText();
            if (TextUtils.isEmpty(text)) {
                return new zzatg(this, 0, 0);
            }
            zzasxVar.zzi(text.toString(), globalVisibleRect, view.getX(), view.getY(), view.getWidth(), view.getHeight());
            return new zzatg(this, 1, 0);
        }
        if ((view instanceof WebView) && !(view instanceof zzcib)) {
            WebView webView = (WebView) view;
            if (!PlatformVersion.isAtLeastKitKat()) {
                return new zzatg(this, 0, 0);
            }
            zzasxVar.zzg();
            webView.post(new zzatf(this, zzasxVar, webView, globalVisibleRect));
            return new zzatg(this, 0, 1);
        }
        if (!(view instanceof ViewGroup)) {
            return new zzatg(this, 0, 0);
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int i = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < viewGroup.getChildCount(); i3++) {
            zzatg zzatgVarZzc = zzc(viewGroup.getChildAt(i3), zzasxVar);
            i += zzatgVarZzc.zza;
            i2 += zzatgVarZzc.zzb;
        }
        return new zzatg(this, i, i2);
    }

    final void zzd(zzasx zzasxVar, WebView webView, String str, boolean z) {
        zzasxVar.zzf();
        try {
            if (!TextUtils.isEmpty(str)) {
                String strOptString = new JSONObject(str).optString("text");
                if (this.zzn || TextUtils.isEmpty(webView.getTitle())) {
                    zzasxVar.zzh(strOptString, z, webView.getX(), webView.getY(), webView.getWidth(), webView.getHeight());
                } else {
                    String title = webView.getTitle();
                    StringBuilder sb = new StringBuilder(String.valueOf(title).length() + 1 + String.valueOf(strOptString).length());
                    sb.append(title);
                    sb.append("\n");
                    sb.append(strOptString);
                    zzasxVar.zzh(sb.toString(), z, webView.getX(), webView.getY(), webView.getWidth(), webView.getHeight());
                }
            }
            if (zzasxVar.zza()) {
                this.zzd.zzc(zzasxVar);
            }
        } catch (JSONException unused) {
            com.google.android.gms.ads.internal.util.zze.zzd("Json string may be malformed.");
        } catch (Throwable th) {
            com.google.android.gms.ads.internal.util.zze.zze("Failed to get webview content.", th);
            com.google.android.gms.ads.internal.zzs.zzg().zzg(th, "ContentFetchTask.processWebViewContent");
        }
    }

    public final zzasx zze() {
        return this.zzd.zza(this.zzp);
    }

    public final void zzf() {
        synchronized (this.zzc) {
            this.zzb = false;
            this.zzc.notifyAll();
            com.google.android.gms.ads.internal.util.zze.zzd("ContentFetchThread: wakeup");
        }
    }

    public final void zzg() {
        synchronized (this.zzc) {
            this.zzb = true;
            StringBuilder sb = new StringBuilder(42);
            sb.append("ContentFetchThread: paused, mPause = ");
            sb.append(true);
            com.google.android.gms.ads.internal.util.zze.zzd(sb.toString());
        }
    }

    public final boolean zzh() {
        return this.zzb;
    }
}
