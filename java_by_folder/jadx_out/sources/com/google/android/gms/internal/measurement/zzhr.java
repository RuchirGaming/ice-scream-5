package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.zzht;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@18.0.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzhr<T extends zzht<T>> {
    private static final zzhr zzd = new zzhr(true);
    final zzkc<T, Object> zza;
    private boolean zzb;
    private boolean zzc;

    private zzhr() {
        this.zza = zzkc.zza(16);
    }

    private zzhr(boolean z) {
        this(zzkc.zza(0));
        zzb();
    }

    private zzhr(zzkc<T, Object> zzkcVar) {
        this.zza = zzkcVar;
        zzb();
    }

    public static <T extends zzht<T>> zzhr<T> zza() {
        return zzd;
    }

    public final void zzb() {
        if (this.zzb) {
            return;
        }
        this.zza.zza();
        this.zzb = true;
    }

    public final boolean zzc() {
        return this.zzb;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof zzhr) {
            return this.zza.equals(((zzhr) obj).zza);
        }
        return false;
    }

    public final int hashCode() {
        return this.zza.hashCode();
    }

    public final Iterator<Map.Entry<T, Object>> zzd() {
        if (this.zzc) {
            return new zzip(this.zza.entrySet().iterator());
        }
        return this.zza.entrySet().iterator();
    }

    final Iterator<Map.Entry<T, Object>> zze() {
        if (this.zzc) {
            return new zzip(this.zza.zze().iterator());
        }
        return this.zza.zze().iterator();
    }

    private final Object zza(T t) {
        Object obj = this.zza.get(t);
        if (!(obj instanceof zzik)) {
            return obj;
        }
        return zzik.zza();
    }

    private final void zzb(T t, Object obj) {
        if (t.zzd()) {
            if (!(obj instanceof List)) {
                throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
            }
            ArrayList arrayList = new ArrayList();
            arrayList.addAll((List) obj);
            ArrayList arrayList2 = arrayList;
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj2 = arrayList2.get(i);
                i++;
                zza(t.zzb(), obj2);
            }
            obj = arrayList;
        } else {
            zza(t.zzb(), obj);
        }
        if (obj instanceof zzik) {
            this.zzc = true;
        }
        this.zza.put(t, obj);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:4:0x0014  */
    private static void zza(zzlg zzlgVar, Object obj) {
        zzia.zza(obj);
        boolean z = true;
        switch (zzhq.zza[zzlgVar.zza().ordinal()]) {
            case 1:
                z = obj instanceof Integer;
                break;
            case 2:
                z = obj instanceof Long;
                break;
            case 3:
                z = obj instanceof Float;
                break;
            case 4:
                z = obj instanceof Double;
                break;
            case 5:
                z = obj instanceof Boolean;
                break;
            case 6:
                z = obj instanceof String;
                break;
            case 7:
                if (!(obj instanceof zzgp) && !(obj instanceof byte[])) {
                    z = false;
                }
                break;
            case 8:
                if (!(obj instanceof Integer) && !(obj instanceof zzid)) {
                    z = false;
                }
                break;
            case 9:
                if (!(obj instanceof zzjj) && !(obj instanceof zzik)) {
                    z = false;
                }
                break;
            default:
                z = false;
                break;
        }
        if (!z) {
            throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
        }
    }

    public final boolean zzf() {
        for (int i = 0; i < this.zza.zzc(); i++) {
            if (!zza((Map.Entry) this.zza.zzb(i))) {
                return false;
            }
        }
        Iterator it = this.zza.zzd().iterator();
        while (it.hasNext()) {
            if (!zza((Map.Entry) it.next())) {
                return false;
            }
        }
        return true;
    }

    private static <T extends zzht<T>> boolean zza(Map.Entry<T, Object> entry) {
        T key = entry.getKey();
        if (key.zzc() == zzln.MESSAGE) {
            if (key.zzd()) {
                Iterator it = ((List) entry.getValue()).iterator();
                while (it.hasNext()) {
                    if (!((zzjj) it.next()).zzbn()) {
                        return false;
                    }
                }
            } else {
                Object value = entry.getValue();
                if (value instanceof zzjj) {
                    if (!((zzjj) value).zzbn()) {
                        return false;
                    }
                } else {
                    if (value instanceof zzik) {
                        return true;
                    }
                    throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
                }
            }
        }
        return true;
    }

    public final void zza(zzhr<T> zzhrVar) {
        for (int i = 0; i < zzhrVar.zza.zzc(); i++) {
            zzb(zzhrVar.zza.zzb(i));
        }
        Iterator it = zzhrVar.zza.zzd().iterator();
        while (it.hasNext()) {
            zzb((Map.Entry) it.next());
        }
    }

    private static Object zza(Object obj) {
        if (obj instanceof zzjo) {
            return ((zzjo) obj).clone();
        }
        if (!(obj instanceof byte[])) {
            return obj;
        }
        byte[] bArr = (byte[]) obj;
        byte[] bArr2 = new byte[bArr.length];
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        return bArr2;
    }

    private final void zzb(Map.Entry<T, Object> entry) {
        zzjj zzjjVarZzy;
        T key = entry.getKey();
        Object value = entry.getValue();
        if (value instanceof zzik) {
            value = zzik.zza();
        }
        if (key.zzd()) {
            Object objZza = zza((zzht) key);
            if (objZza == null) {
                objZza = new ArrayList();
            }
            Iterator it = ((List) value).iterator();
            while (it.hasNext()) {
                ((List) objZza).add(zza(it.next()));
            }
            this.zza.put(key, objZza);
            return;
        }
        if (key.zzc() == zzln.MESSAGE) {
            Object objZza2 = zza((zzht) key);
            if (objZza2 == null) {
                this.zza.put(key, zza(value));
                return;
            }
            if (objZza2 instanceof zzjo) {
                zzjjVarZzy = key.zza((zzjo) objZza2, (zzjo) value);
            } else {
                zzjjVarZzy = key.zza(((zzjj) objZza2).zzbt(), (zzjj) value).zzy();
            }
            this.zza.put(key, zzjjVarZzy);
            return;
        }
        this.zza.put(key, zza(value));
    }

    static void zza(zzhi zzhiVar, zzlg zzlgVar, int i, Object obj) throws IOException {
        if (zzlgVar == zzlg.zzj) {
            zzjj zzjjVar = (zzjj) obj;
            zzia.zza(zzjjVar);
            zzhiVar.zza(i, 3);
            zzjjVar.zza(zzhiVar);
            zzhiVar.zza(i, 4);
        }
        zzhiVar.zza(i, zzlgVar.zzb());
        switch (zzhq.zzb[zzlgVar.ordinal()]) {
            case 1:
                zzhiVar.zza(((Double) obj).doubleValue());
                break;
            case 2:
                zzhiVar.zza(((Float) obj).floatValue());
                break;
            case 3:
                zzhiVar.zza(((Long) obj).longValue());
                break;
            case 4:
                zzhiVar.zza(((Long) obj).longValue());
                break;
            case 5:
                zzhiVar.zza(((Integer) obj).intValue());
                break;
            case 6:
                zzhiVar.zzc(((Long) obj).longValue());
                break;
            case 7:
                zzhiVar.zzd(((Integer) obj).intValue());
                break;
            case 8:
                zzhiVar.zza(((Boolean) obj).booleanValue());
                break;
            case 9:
                ((zzjj) obj).zza(zzhiVar);
                break;
            case 10:
                zzhiVar.zza((zzjj) obj);
                break;
            case 11:
                if (obj instanceof zzgp) {
                    zzhiVar.zza((zzgp) obj);
                } else {
                    zzhiVar.zza((String) obj);
                }
                break;
            case 12:
                if (obj instanceof zzgp) {
                    zzhiVar.zza((zzgp) obj);
                } else {
                    byte[] bArr = (byte[]) obj;
                    zzhiVar.zzb(bArr, 0, bArr.length);
                }
                break;
            case 13:
                zzhiVar.zzb(((Integer) obj).intValue());
                break;
            case 14:
                zzhiVar.zzd(((Integer) obj).intValue());
                break;
            case 15:
                zzhiVar.zzc(((Long) obj).longValue());
                break;
            case 16:
                zzhiVar.zzc(((Integer) obj).intValue());
                break;
            case 17:
                zzhiVar.zzb(((Long) obj).longValue());
                break;
            case 18:
                if (obj instanceof zzid) {
                    zzhiVar.zza(((zzid) obj).zza());
                } else {
                    zzhiVar.zza(((Integer) obj).intValue());
                }
                break;
        }
    }

    public final int zzg() {
        int iZzc = 0;
        for (int i = 0; i < this.zza.zzc(); i++) {
            iZzc += zzc(this.zza.zzb(i));
        }
        Iterator it = this.zza.zzd().iterator();
        while (it.hasNext()) {
            iZzc += zzc((Map.Entry) it.next());
        }
        return iZzc;
    }

    private static int zzc(Map.Entry<T, Object> entry) {
        T key = entry.getKey();
        Object value = entry.getValue();
        if (key.zzc() == zzln.MESSAGE && !key.zzd() && !key.zze()) {
            if (value instanceof zzik) {
                return zzhi.zzb(entry.getKey().zza(), (zzik) value);
            }
            return zzhi.zzb(entry.getKey().zza(), (zzjj) value);
        }
        return zza((zzht<?>) key, value);
    }

    static int zza(zzlg zzlgVar, int i, Object obj) {
        int iZze = zzhi.zze(i);
        if (zzlgVar == zzlg.zzj) {
            zzia.zza((zzjj) obj);
            iZze <<= 1;
        }
        return iZze + zzb(zzlgVar, obj);
    }

    private static int zzb(zzlg zzlgVar, Object obj) {
        switch (zzhq.zzb[zzlgVar.ordinal()]) {
            case 1:
                return zzhi.zzb(((Double) obj).doubleValue());
            case 2:
                return zzhi.zzb(((Float) obj).floatValue());
            case 3:
                return zzhi.zzd(((Long) obj).longValue());
            case 4:
                return zzhi.zze(((Long) obj).longValue());
            case 5:
                return zzhi.zzf(((Integer) obj).intValue());
            case 6:
                return zzhi.zzg(((Long) obj).longValue());
            case 7:
                return zzhi.zzi(((Integer) obj).intValue());
            case 8:
                return zzhi.zzb(((Boolean) obj).booleanValue());
            case 9:
                return zzhi.zzc((zzjj) obj);
            case 10:
                if (obj instanceof zzik) {
                    return zzhi.zza((zzik) obj);
                }
                return zzhi.zzb((zzjj) obj);
            case 11:
                if (obj instanceof zzgp) {
                    return zzhi.zzb((zzgp) obj);
                }
                return zzhi.zzb((String) obj);
            case 12:
                if (obj instanceof zzgp) {
                    return zzhi.zzb((zzgp) obj);
                }
                return zzhi.zzb((byte[]) obj);
            case 13:
                return zzhi.zzg(((Integer) obj).intValue());
            case 14:
                return zzhi.zzj(((Integer) obj).intValue());
            case 15:
                return zzhi.zzh(((Long) obj).longValue());
            case 16:
                return zzhi.zzh(((Integer) obj).intValue());
            case 17:
                return zzhi.zzf(((Long) obj).longValue());
            case 18:
                if (obj instanceof zzid) {
                    return zzhi.zzk(((zzid) obj).zza());
                }
                return zzhi.zzk(((Integer) obj).intValue());
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
    }

    public static int zza(zzht<?> zzhtVar, Object obj) {
        zzlg zzlgVarZzb = zzhtVar.zzb();
        int iZza = zzhtVar.zza();
        if (zzhtVar.zzd()) {
            int iZza2 = 0;
            if (zzhtVar.zze()) {
                Iterator it = ((List) obj).iterator();
                while (it.hasNext()) {
                    iZza2 += zzb(zzlgVarZzb, it.next());
                }
                return zzhi.zze(iZza) + iZza2 + zzhi.zzl(iZza2);
            }
            Iterator it2 = ((List) obj).iterator();
            while (it2.hasNext()) {
                iZza2 += zza(zzlgVarZzb, iZza, it2.next());
            }
            return iZza2;
        }
        return zza(zzlgVarZzb, iZza, obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final /* synthetic */ Object clone() throws CloneNotSupportedException {
        zzhr zzhrVar = new zzhr();
        for (int i = 0; i < this.zza.zzc(); i++) {
            Map.Entry<K, Object> entryZzb = this.zza.zzb(i);
            zzhrVar.zzb((zzht) entryZzb.getKey(), entryZzb.getValue());
        }
        Iterator it = this.zza.zzd().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            zzhrVar.zzb((zzht) entry.getKey(), entry.getValue());
        }
        zzhrVar.zzc = this.zzc;
        return zzhrVar;
    }
}
