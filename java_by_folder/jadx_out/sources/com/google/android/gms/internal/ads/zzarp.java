package com.google.android.gms.internal.ads;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.view.Surface;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzarp extends Surface {
    private static boolean zza;
    private static boolean zzb;
    private final zzaro zzc;
    private boolean zzd;

    /* synthetic */ zzarp(zzaro zzaroVar, SurfaceTexture surfaceTexture, boolean z, zzarn zzarnVar) {
        super(surfaceTexture);
        this.zzc = zzaroVar;
    }

    public static synchronized boolean zza(Context context) {
        if (!zzb) {
            if (zzarj.zza >= 17) {
                boolean z = false;
                String strEglQueryString = EGL14.eglQueryString(EGL14.eglGetDisplay(0), 12373);
                if (strEglQueryString != null && strEglQueryString.contains("EGL_EXT_protected_content") && (zzarj.zza != 24 || ((!zzarj.zzd.startsWith("SM-G950") && !zzarj.zzd.startsWith("SM-G955")) || context.getPackageManager().hasSystemFeature("android.hardware.vr.high_performance")))) {
                    z = true;
                }
                zza = z;
            }
            zzb = true;
        }
        return zza;
    }

    public static zzarp zzb(Context context, boolean z) {
        if (zzarj.zza < 17) {
            throw new UnsupportedOperationException("Unsupported prior to API level 17");
        }
        boolean z2 = true;
        if (z && !zza(context)) {
            z2 = false;
        }
        zzaqu.zzd(z2);
        return new zzaro().zza(z);
    }

    @Override // android.view.Surface
    public final void release() {
        super.release();
        synchronized (this.zzc) {
            if (!this.zzd) {
                this.zzc.zzb();
                this.zzd = true;
            }
        }
    }
}
