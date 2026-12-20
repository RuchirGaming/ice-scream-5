package com.google.android.gms.internal.ads;

import android.content.pm.PackageInfo;
import android.os.Bundle;
import android.text.TextUtils;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.concurrent.Callable;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzejo implements zzeld<zzejp> {
    private final zzflb zza;
    private final zzetk zzb;
    private final PackageInfo zzc;
    private final com.google.android.gms.ads.internal.util.zzg zzd;

    public zzejo(zzflb zzflbVar, zzetk zzetkVar, PackageInfo packageInfo, com.google.android.gms.ads.internal.util.zzg zzgVar) {
        this.zza = zzflbVar;
        this.zzb = zzetkVar;
        this.zzc = packageInfo;
        this.zzd = zzgVar;
    }

    @Override // com.google.android.gms.internal.ads.zzeld
    public final zzfla<zzejp> zza() {
        return this.zza.zzb(new Callable(this) { // from class: com.google.android.gms.internal.ads.zzejk
            private final zzejo zza;

            {
                this.zza = this;
            }

            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.zza.zzc();
            }
        });
    }

    /* JADX WARN: Code duplicated, block: B:60:0x0106  */
    final /* synthetic */ void zzb(ArrayList arrayList, Bundle bundle) {
        JSONArray jSONArrayOptJSONArray;
        String str;
        bundle.putInt("native_version", 3);
        bundle.putStringArrayList("native_templates", arrayList);
        bundle.putStringArrayList("native_custom_templates", this.zzb.zzh);
        String str2 = "landscape";
        if (this.zzb.zzi.zza > 3) {
            bundle.putBoolean("enable_native_media_orientation", true);
            int i = this.zzb.zzi.zzh;
            if (i == 1) {
                str = "any";
            } else if (i == 2) {
                str = "landscape";
            } else if (i != 3) {
                str = i != 4 ? "unknown" : "square";
            } else {
                str = "portrait";
            }
            if (!"unknown".equals(str)) {
                bundle.putString("native_media_orientation", str);
            }
        }
        int i2 = this.zzb.zzi.zzc;
        if (i2 == 0) {
            str2 = "any";
        } else if (i2 == 1) {
            str2 = "portrait";
        } else if (i2 != 2) {
            str2 = "unknown";
        }
        if (!"unknown".equals(str2)) {
            bundle.putString("native_image_orientation", str2);
        }
        bundle.putBoolean("native_multiple_images", this.zzb.zzi.zzd);
        bundle.putBoolean("use_custom_mute", this.zzb.zzi.zzg);
        PackageInfo packageInfo = this.zzc;
        int i3 = packageInfo == null ? 0 : packageInfo.versionCode;
        if (i3 > this.zzd.zzl()) {
            this.zzd.zzx();
            this.zzd.zzk(i3);
        }
        JSONObject jSONObjectZzw = this.zzd.zzw();
        String string = null;
        if (jSONObjectZzw != null && (jSONArrayOptJSONArray = jSONObjectZzw.optJSONArray(this.zzb.zzf)) != null) {
            string = jSONArrayOptJSONArray.toString();
        }
        if (!TextUtils.isEmpty(string)) {
            bundle.putString("native_advanced_settings", string);
        }
        int i4 = this.zzb.zzk;
        if (i4 > 1) {
            bundle.putInt("max_num_ads", i4);
        }
        zzbnv zzbnvVar = this.zzb.zzb;
        if (zzbnvVar != null) {
            if (TextUtils.isEmpty(zzbnvVar.zzc)) {
                int i5 = zzbnvVar.zza;
                String str3 = TtmlNode.TAG_P;
                if (i5 >= 2) {
                    int i6 = zzbnvVar.zzd;
                    if (i6 == 2 || i6 != 3) {
                        str3 = "l";
                    }
                } else {
                    int i7 = zzbnvVar.zzb;
                    if (i7 == 1) {
                        str3 = "l";
                    } else if (i7 != 2) {
                        StringBuilder sb = new StringBuilder(52);
                        sb.append("Instream ad video aspect ratio ");
                        sb.append(i7);
                        sb.append(" is wrong.");
                        zzccn.zzf(sb.toString());
                        str3 = "l";
                    }
                }
                bundle.putString("ia_var", str3);
            } else {
                bundle.putString("ad_tag", zzbnvVar.zzc);
            }
            bundle.putBoolean("instr", true);
        }
        if (this.zzb.zza() != null) {
            bundle.putBoolean("has_delayed_banner_listener", true);
        }
    }

    final /* bridge */ /* synthetic */ zzejp zzc() throws Exception {
        final ArrayList<String> arrayList = this.zzb.zzg;
        if (arrayList == null) {
            return zzejl.zza;
        }
        return arrayList.isEmpty() ? zzejm.zza : new zzejp(this, arrayList) { // from class: com.google.android.gms.internal.ads.zzejn
            private final zzejo zza;
            private final ArrayList zzb;

            {
                this.zza = this;
                this.zzb = arrayList;
            }

            @Override // com.google.android.gms.internal.ads.zzelc
            public final void zzd(Bundle bundle) {
                this.zza.zzb(this.zzb, bundle);
            }
        };
    }
}
