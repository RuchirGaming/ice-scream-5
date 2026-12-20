package com.google.android.gms.internal.ads;

import android.content.Context;
import android.text.TextUtils;
import android.webkit.CookieManager;
import com.ironsource.sdk.constants.Events;
import com.vungle.warren.model.CookieDBAdapter;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzcoc implements zzcnp {
    private final CookieManager zza;

    public zzcoc(Context context) {
        this.zza = com.google.android.gms.ads.internal.zzs.zze().zzk(context);
    }

    @Override // com.google.android.gms.internal.ads.zzcnp
    public final void zza(Map<String, String> map) {
        if (this.zza == null) {
            return;
        }
        if (map.get("clear") == null) {
            String str = map.get(CookieDBAdapter.CookieColumns.TABLE_NAME);
            if (TextUtils.isEmpty(str)) {
                return;
            }
            this.zza.setCookie((String) zzbba.zzc().zzb(zzbfq.zzaz), str);
            return;
        }
        String str2 = (String) zzbba.zzc().zzb(zzbfq.zzaz);
        String cookie = this.zza.getCookie(str2);
        if (cookie == null) {
            return;
        }
        List<String> listZzc = zzfey.zza(zzfef.zzb(';')).zzc(cookie);
        for (int i = 0; i < listZzc.size(); i++) {
            CookieManager cookieManager = this.zza;
            Iterator<String> it = zzfey.zza(zzfef.zzb(Events.EQUAL)).zzb(listZzc.get(i)).iterator();
            if (it == null) {
                throw null;
            }
            if (!it.hasNext()) {
                StringBuilder sb = new StringBuilder(91);
                sb.append("position (0) must be less than the number of elements that remained (");
                sb.append(0);
                sb.append(")");
                throw new IndexOutOfBoundsException(sb.toString());
            }
            String strValueOf = String.valueOf(it.next());
            String strValueOf2 = String.valueOf((String) zzbba.zzc().zzb(zzbfq.zzaq));
            cookieManager.setCookie(str2, strValueOf2.length() != 0 ? strValueOf.concat(strValueOf2) : new String(strValueOf));
        }
    }
}
