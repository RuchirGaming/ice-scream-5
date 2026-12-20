package com.google.android.gms.ads.internal.util;

import android.app.Activity;
import android.content.res.Configuration;
import android.util.DisplayMetrics;
import android.view.WindowManager;
import com.google.android.gms.internal.ads.zzbay;
import com.google.android.gms.internal.ads.zzbba;
import com.google.android.gms.internal.ads.zzbfq;
import com.google.android.gms.internal.ads.zzccg;
import com.tapjoy.TapjoyConstants;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public class zzy extends zzx {
    static final boolean zzp(int i, int i2, int i3) {
        return Math.abs(i - i2) <= i3;
    }

    @Override // com.google.android.gms.ads.internal.util.zzac
    public final boolean zzo(Activity activity, Configuration configuration) {
        if (!((Boolean) zzbba.zzc().zzb(zzbfq.zzda)).booleanValue()) {
            return false;
        }
        if (((Boolean) zzbba.zzc().zzb(zzbfq.zzdc)).booleanValue()) {
            return activity.isInMultiWindowMode();
        }
        zzbay.zza();
        int iZzs = zzccg.zzs(activity, configuration.screenHeightDp);
        int iZzs2 = zzccg.zzs(activity, configuration.screenWidthDp);
        WindowManager windowManager = (WindowManager) activity.getApplicationContext().getSystemService("window");
        com.google.android.gms.ads.internal.zzs.zzc();
        DisplayMetrics displayMetricsZzy = zzr.zzy(windowManager);
        int i = displayMetricsZzy.heightPixels;
        int i2 = displayMetricsZzy.widthPixels;
        int identifier = activity.getResources().getIdentifier("status_bar_height", "dimen", TapjoyConstants.TJC_DEVICE_PLATFORM_TYPE);
        int dimensionPixelSize = identifier > 0 ? activity.getResources().getDimensionPixelSize(identifier) : 0;
        double d = activity.getResources().getDisplayMetrics().density;
        Double.isNaN(d);
        int iRound = ((int) Math.round(d + 0.5d)) * ((Integer) zzbba.zzc().zzb(zzbfq.zzcY)).intValue();
        return (zzp(i, iZzs + dimensionPixelSize, iRound) && zzp(i2, iZzs2, iRound)) ? false : true;
    }
}
