package com.google.android.gms.internal.ads;

import com.google.android.gms.internal.ads.zzfws;
import com.google.android.gms.internal.ads.zzfwt;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public abstract class zzfwt<MessageType extends zzfwt<MessageType, BuilderType>, BuilderType extends zzfws<MessageType, BuilderType>> implements zzfzu {
    protected int zza = 0;

    /* JADX WARN: Multi-variable type inference failed */
    protected static <T> void zzar(Iterable<T> iterable, List<? super T> list) {
        zzfyw.zza(iterable);
        if (list instanceof ArrayList) {
            ((ArrayList) list).ensureCapacity(list.size() + iterable.size());
        }
        int size = list.size();
        for (T t : iterable) {
            if (t == null) {
                int size2 = list.size();
                StringBuilder sb = new StringBuilder(37);
                sb.append("Element at index ");
                sb.append(size2 - size);
                sb.append(" is null.");
                String string = sb.toString();
                int size3 = list.size();
                while (true) {
                    size3--;
                    if (size3 < size) {
                        throw new NullPointerException(string);
                    }
                    list.remove(size3);
                }
            } else {
                list.add(t);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzfzu
    public final zzfxj zzan() {
        try {
            int iZzaw = zzaw();
            zzfxj zzfxjVar = zzfxj.zzb;
            byte[] bArr = new byte[iZzaw];
            zzfxt zzfxtVarZzt = zzfxt.zzt(bArr);
            zzav(zzfxtVarZzt);
            zzfxtVarZzt.zzC();
            return new zzfxg(bArr);
        } catch (IOException e) {
            String name = getClass().getName();
            StringBuilder sb = new StringBuilder(String.valueOf(name).length() + 72);
            sb.append("Serializing ");
            sb.append(name);
            sb.append(" to a ByteString threw an IOException (should never happen).");
            throw new RuntimeException(sb.toString(), e);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzfzu
    public final byte[] zzao() {
        try {
            byte[] bArr = new byte[zzaw()];
            zzfxt zzfxtVarZzt = zzfxt.zzt(bArr);
            zzav(zzfxtVarZzt);
            zzfxtVarZzt.zzC();
            return bArr;
        } catch (IOException e) {
            String name = getClass().getName();
            StringBuilder sb = new StringBuilder(String.valueOf(name).length() + 72);
            sb.append("Serializing ");
            sb.append(name);
            sb.append(" to a byte array threw an IOException (should never happen).");
            throw new RuntimeException(sb.toString(), e);
        }
    }

    int zzap() {
        throw null;
    }

    void zzaq(int i) {
        throw null;
    }
}
