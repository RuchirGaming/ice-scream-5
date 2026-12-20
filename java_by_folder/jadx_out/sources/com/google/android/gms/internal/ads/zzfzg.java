package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzfzg extends zzfzi {
    private static final Class<?> zza = Collections.unmodifiableList(Collections.emptyList()).getClass();

    private zzfzg() {
        super(null);
    }

    /* synthetic */ zzfzg(zzfzf zzfzfVar) {
        super(null);
    }

    private static <L> List<L> zzf(Object obj, long j, int i) {
        Object obj2;
        List<L> listZze;
        List<L> list = (List) zzgbi.zzn(obj, j);
        if (list.isEmpty()) {
            if (list instanceof zzfze) {
                listZze = new zzfzd(i);
            } else {
                listZze = ((list instanceof zzgab) && (list instanceof zzfyv)) ? ((zzfyv) list).zze(i) : new ArrayList<>(i);
            }
            zzgbi.zzo(obj, j, listZze);
            return listZze;
        }
        if (zza.isAssignableFrom(list.getClass())) {
            ArrayList arrayList = new ArrayList(list.size() + i);
            arrayList.addAll(list);
            zzgbi.zzo(obj, j, arrayList);
            obj2 = arrayList;
        } else {
            if (!(list instanceof zzgbd)) {
                if (!(list instanceof zzgab) || !(list instanceof zzfyv)) {
                    return list;
                }
                zzfyv zzfyvVar = (zzfyv) list;
                if (zzfyvVar.zza()) {
                    return list;
                }
                zzfyv zzfyvVarZze = zzfyvVar.zze(list.size() + i);
                zzgbi.zzo(obj, j, zzfyvVarZze);
                return zzfyvVarZze;
            }
            zzfzd zzfzdVar = new zzfzd(list.size() + i);
            zzfzdVar.addAll(zzfzdVar.size(), (zzgbd) list);
            zzgbi.zzo(obj, j, zzfzdVar);
            obj2 = zzfzdVar;
        }
        return (List<L>) obj2;
    }

    @Override // com.google.android.gms.internal.ads.zzfzi
    final <L> List<L> zza(Object obj, long j) {
        return zzf(obj, j, 10);
    }

    @Override // com.google.android.gms.internal.ads.zzfzi
    final void zzb(Object obj, long j) {
        Object objUnmodifiableList;
        List list = (List) zzgbi.zzn(obj, j);
        if (list instanceof zzfze) {
            objUnmodifiableList = ((zzfze) list).zzi();
        } else {
            if (zza.isAssignableFrom(list.getClass())) {
                return;
            }
            if ((list instanceof zzgab) && (list instanceof zzfyv)) {
                zzfyv zzfyvVar = (zzfyv) list;
                if (zzfyvVar.zza()) {
                    zzfyvVar.zzb();
                    return;
                }
                return;
            }
            objUnmodifiableList = Collections.unmodifiableList(list);
        }
        zzgbi.zzo(obj, j, objUnmodifiableList);
    }

    @Override // com.google.android.gms.internal.ads.zzfzi
    final <E> void zzc(Object obj, Object obj2, long j) {
        List list = (List) zzgbi.zzn(obj2, j);
        List listZzf = zzf(obj, j, list.size());
        int size = listZzf.size();
        int size2 = list.size();
        if (size > 0 && size2 > 0) {
            listZzf.addAll(list);
        }
        if (size > 0) {
            list = listZzf;
        }
        zzgbi.zzo(obj, j, list);
    }
}
