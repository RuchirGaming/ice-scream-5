package com.google.android.gms.internal.ads;

import android.os.Build;
import android.view.View;
import java.util.ArrayList;
import java.util.Collection;
import java.util.IdentityHashMap;
import java.util.Iterator;
import org.json.JSONObject;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzezv implements zzezt {
    private final zzezt zza;

    public zzezv(zzezt zzeztVar) {
        this.zza = zzeztVar;
    }

    @Override // com.google.android.gms.internal.ads.zzezt
    public final JSONObject zza(View view) {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzezt
    public final void zzb(View view, JSONObject jSONObject, zzezs zzezsVar, boolean z) {
        ArrayList arrayList = new ArrayList();
        zzezk zzezkVarZza = zzezk.zza();
        if (zzezkVarZza != null) {
            Collection<zzeyz> collectionZzf = zzezkVarZza.zzf();
            int size = collectionZzf.size();
            IdentityHashMap identityHashMap = new IdentityHashMap(size + size + 3);
            Iterator<zzeyz> it = collectionZzf.iterator();
            while (it.hasNext()) {
                View viewZzj = it.next().zzj();
                if (viewZzj != null && (Build.VERSION.SDK_INT < 19 || viewZzj.isAttachedToWindow())) {
                    if (viewZzj.isShown()) {
                        View view2 = viewZzj;
                        while (true) {
                            if (view2 == null) {
                                View rootView = viewZzj.getRootView();
                                if (rootView != null && !identityHashMap.containsKey(rootView)) {
                                    identityHashMap.put(rootView, rootView);
                                    float fZza = zzfae.zza(rootView);
                                    int size2 = arrayList.size();
                                    while (size2 > 0) {
                                        int i = size2 - 1;
                                        if (zzfae.zza((View) arrayList.get(i)) <= fZza) {
                                            break;
                                        } else {
                                            size2 = i;
                                        }
                                    }
                                    arrayList.add(size2, rootView);
                                    break;
                                }
                                break;
                            }
                            if (view2.getAlpha() == 0.0f) {
                                break;
                            }
                            Object parent = view2.getParent();
                            view2 = parent instanceof View ? (View) parent : null;
                        }
                    }
                }
            }
        }
        int size3 = arrayList.size();
        for (int i2 = 0; i2 < size3; i2++) {
            zzezsVar.zza((View) arrayList.get(i2), this.zza, jSONObject);
        }
    }
}
