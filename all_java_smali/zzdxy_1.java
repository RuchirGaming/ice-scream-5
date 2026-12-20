package com.google.android.gms.internal.ads;

import android.content.Context;
import android.view.View;
import android.webkit.WebView;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.tapjoy.TapjoyConstants;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzdxy implements zzbvi {
    private static zzezd zzb(String str) {
        if (TapjoyConstants.TJC_PLUGIN_NATIVE.equals(str)) {
            return zzezd.NATIVE;
        }
        return "javascript".equals(str) ? zzezd.JAVASCRIPT : zzezd.NONE;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0034  */
    private static zzezc zzl(String str) {
        byte b;
        int iHashCode = str.hashCode();
        if (iHashCode != -1104128070) {
            if (iHashCode != 1318088141) {
                if (iHashCode == 1988248512 && str.equals("onePixel")) {
                    b = 2;
                } else {
                    b = -1;
                }
            } else if (str.equals("definedByJavascript")) {
                b = 1;
            } else {
                b = -1;
            }
        } else if (str.equals("beginToRender")) {
            b = 0;
        } else {
            b = -1;
        }
        if (b == 0) {
            return zzezc.BEGIN_TO_RENDER;
        }
        if (b != 1) {
            return b != 2 ? zzezc.UNSPECIFIED : zzezc.ONE_PIXEL;
        }
        return zzezc.DEFINED_BY_JAVASCRIPT;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0034  */
    private static zzeza zzm(String str) {
        byte b;
        int iHashCode = str.hashCode();
        if (iHashCode != -382745961) {
            if (iHashCode != 112202875) {
                if (iHashCode == 714893483 && str.equals("nativeDisplay")) {
                    b = 1;
                } else {
                    b = -1;
                }
            } else if (str.equals("video")) {
                b = 2;
            } else {
                b = -1;
            }
        } else if (str.equals("htmlDisplay")) {
            b = 0;
        } else {
            b = -1;
        }
        if (b == 0) {
            return zzeza.HTML_DISPLAY;
        }
        if (b == 1) {
            return zzeza.NATIVE_DISPLAY;
        }
        if (b != 2) {
            return null;
        }
        return zzeza.VIDEO;
    }

    @Override // com.google.android.gms.internal.ads.zzbvi
    public final boolean zza(Context context) {
        if (!((Boolean) zzbba.zzc().zzb(zzbfq.zzdk)).booleanValue()) {
            com.google.android.gms.ads.internal.util.zze.zzi("Omid flag is disabled");
            return false;
        }
        if (zzeyt.zzb()) {
            return true;
        }
        if (((Boolean) zzbba.zzc().zzb(zzbfq.zzdm)).booleanValue()) {
            zzeyt.zza(context);
            return zzeyt.zzb();
        }
        zzeyt.zzc("1.3.3-google_20200416", context);
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzbvi
    public final String zzc(Context context) {
        if (((Boolean) zzbba.zzc().zzb(zzbfq.zzdk)).booleanValue()) {
            return "a.1.3.3-google_20200416";
        }
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzbvi
    public final IObjectWrapper zzd(String str, WebView webView, String str2, String str3, String str4) {
        return zze(str, webView, "", "javascript", str4, "Google");
    }

    @Override // com.google.android.gms.internal.ads.zzbvi
    public final IObjectWrapper zze(String str, WebView webView, String str2, String str3, String str4, String str5) {
        if (!((Boolean) zzbba.zzc().zzb(zzbfq.zzdk)).booleanValue() || !zzeyt.zzb()) {
            return null;
        }
        zzeze zzezeVarZza = zzeze.zza(str5, str);
        zzezd zzezdVarZzb = zzb("javascript");
        zzezd zzezdVarZzb2 = zzb(str4);
        if (zzezdVarZzb == zzezd.NONE) {
            return null;
        }
        return ObjectWrapper.wrap(zzeyv.zzf(zzeyw.zzb(zzezdVarZzb, zzezdVarZzb2, true), zzeyx.zza(zzezeVarZza, webView, "")));
    }

    @Override // com.google.android.gms.internal.ads.zzbvi
    public final IObjectWrapper zzf(String str, WebView webView, String str2, String str3, String str4, zzbvk zzbvkVar, zzbvj zzbvjVar, String str5) {
        if (!((Boolean) zzbba.zzc().zzb(zzbfq.zzdk)).booleanValue() || !zzeyt.zzb()) {
            return null;
        }
        zzeze zzezeVarZza = zzeze.zza("Google", str);
        zzezd zzezdVarZzb = zzb("javascript");
        zzeza zzezaVarZzm = zzm(zzbvjVar.toString());
        if (zzezdVarZzb == zzezd.NONE) {
            com.google.android.gms.ads.internal.util.zze.zzi("Omid html session error; Unable to parse impression owner: javascript");
            return null;
        }
        if (zzezaVarZzm == null) {
            String strValueOf = String.valueOf(zzbvjVar);
            StringBuilder sb = new StringBuilder(String.valueOf(strValueOf).length() + 56);
            sb.append("Omid html session error; Unable to parse creative type: ");
            sb.append(strValueOf);
            com.google.android.gms.ads.internal.util.zze.zzi(sb.toString());
            return null;
        }
        zzezd zzezdVarZzb2 = zzb(str4);
        if (zzezaVarZzm != zzeza.VIDEO || zzezdVarZzb2 != zzezd.NONE) {
            return ObjectWrapper.wrap(zzeyv.zzf(zzeyw.zza(zzezaVarZzm, zzl(zzbvkVar.toString()), zzezdVarZzb, zzezdVarZzb2, true), zzeyx.zzb(zzezeVarZza, webView, str5, "")));
        }
        String strValueOf2 = String.valueOf(str4);
        com.google.android.gms.ads.internal.util.zze.zzi(strValueOf2.length() != 0 ? "Omid html session error; Video events owner unknown for video creative: ".concat(strValueOf2) : new String("Omid html session error; Video events owner unknown for video creative: "));
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzbvi
    public final IObjectWrapper zzg(String str, WebView webView, String str2, String str3, String str4, String str5, zzbvk zzbvkVar, zzbvj zzbvjVar, String str6) {
        if (!((Boolean) zzbba.zzc().zzb(zzbfq.zzdk)).booleanValue() || !zzeyt.zzb()) {
            return null;
        }
        zzeze zzezeVarZza = zzeze.zza(str5, str);
        zzezd zzezdVarZzb = zzb("javascript");
        zzezd zzezdVarZzb2 = zzb(str4);
        zzeza zzezaVarZzm = zzm(zzbvjVar.toString());
        if (zzezdVarZzb == zzezd.NONE) {
            com.google.android.gms.ads.internal.util.zze.zzi("Omid js session error; Unable to parse impression owner: javascript");
            return null;
        }
        if (zzezaVarZzm == null) {
            String strValueOf = String.valueOf(zzbvjVar);
            StringBuilder sb = new StringBuilder(String.valueOf(strValueOf).length() + 54);
            sb.append("Omid js session error; Unable to parse creative type: ");
            sb.append(strValueOf);
            com.google.android.gms.ads.internal.util.zze.zzi(sb.toString());
            return null;
        }
        if (zzezaVarZzm != zzeza.VIDEO || zzezdVarZzb2 != zzezd.NONE) {
            return ObjectWrapper.wrap(zzeyv.zzf(zzeyw.zza(zzezaVarZzm, zzl(zzbvkVar.toString()), zzezdVarZzb, zzezdVarZzb2, true), zzeyx.zzc(zzezeVarZza, webView, str6, "")));
        }
        String strValueOf2 = String.valueOf(str4);
        com.google.android.gms.ads.internal.util.zze.zzi(strValueOf2.length() != 0 ? "Omid js session error; Video events owner unknown for video creative: ".concat(strValueOf2) : new String("Omid js session error; Video events owner unknown for video creative: "));
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzbvi
    public final void zzh(IObjectWrapper iObjectWrapper) {
        if (((Boolean) zzbba.zzc().zzb(zzbfq.zzdk)).booleanValue() && zzeyt.zzb()) {
            Object objUnwrap = ObjectWrapper.unwrap(iObjectWrapper);
            if (objUnwrap instanceof zzeyv) {
                ((zzeyv) objUnwrap).zza();
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbvi
    public final void zzi(IObjectWrapper iObjectWrapper) {
        if (((Boolean) zzbba.zzc().zzb(zzbfq.zzdk)).booleanValue() && zzeyt.zzb()) {
            Object objUnwrap = ObjectWrapper.unwrap(iObjectWrapper);
            if (objUnwrap instanceof zzeyv) {
                ((zzeyv) objUnwrap).zzc();
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbvi
    public final void zzj(IObjectWrapper iObjectWrapper, View view) {
        if (((Boolean) zzbba.zzc().zzb(zzbfq.zzdk)).booleanValue() && zzeyt.zzb()) {
            Object objUnwrap = ObjectWrapper.unwrap(iObjectWrapper);
            if (objUnwrap instanceof zzeyv) {
                ((zzeyv) objUnwrap).zzb(view);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbvi
    public final void zzk(IObjectWrapper iObjectWrapper, View view) {
        if (((Boolean) zzbba.zzc().zzb(zzbfq.zzdk)).booleanValue() && zzeyt.zzb()) {
            Object objUnwrap = ObjectWrapper.unwrap(iObjectWrapper);
            if (objUnwrap instanceof zzeyv) {
                zzeyv zzeyvVar = (zzeyv) objUnwrap;
                if (((Boolean) zzbba.zzc().zzb(zzbfq.zzdp)).booleanValue()) {
                    zzeyvVar.zzd(view, zzezb.NOT_VISIBLE, "Ad overlay");
                } else {
                    zzeyvVar.zze(view);
                }
            }
        }
    }
}
