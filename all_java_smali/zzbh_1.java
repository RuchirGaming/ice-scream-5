package com.google.android.gms.internal.ads;

import com.google.android.exoplayer2.C;
import com.ironsource.sdk.constants.Constants;
import com.ironsource.sdk.constants.Events;
import java.io.UnsupportedEncodingException;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public class zzbh extends zzac<String> {
    private final Object zza;
    private final zzah<String> zzb;

    public zzbh(int i, String str, zzah<String> zzahVar, zzag zzagVar) {
        super(i, str, zzagVar);
        this.zza = new Object();
        this.zzb = zzahVar;
    }

    @Override // com.google.android.gms.internal.ads.zzac
    protected final zzai<String> zzr(zzy zzyVar) {
        String str;
        String str2;
        try {
            byte[] bArr = zzyVar.zzb;
            Map<String, String> map = zzyVar.zzc;
            String str3 = C.ISO88591_NAME;
            if (map != null && (str2 = map.get("Content-Type")) != null) {
                String[] strArrSplit = str2.split(";", 0);
                for (int i = 1; i < strArrSplit.length; i++) {
                    String[] strArrSplit2 = strArrSplit[i].trim().split(Constants.RequestParameters.EQUAL, 0);
                    if (strArrSplit2.length == 2 && strArrSplit2[0].equals(Events.CHARSET)) {
                        str3 = strArrSplit2[1];
                        break;
                    }
                }
            }
            str = new String(bArr, str3);
        } catch (UnsupportedEncodingException unused) {
            str = new String(zzyVar.zzb);
        }
        return zzai.zza(str, zzaz.zza(zzyVar));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.internal.ads.zzac
    /* JADX INFO: renamed from: zzz, reason: merged with bridge method [inline-methods] */
    public void zzs(String str) {
        zzah<String> zzahVar;
        synchronized (this.zza) {
            zzahVar = this.zzb;
        }
        zzahVar.zza(str);
    }
}
