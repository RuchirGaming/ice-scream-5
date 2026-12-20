package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import android.view.MotionEvent;
import android.view.View;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import javax.annotation.ParametersAreNonnullByDefault;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
@ParametersAreNonnullByDefault
public final class zzdiw implements zzdhh {
    private final zzbrt zza;
    private final zzcwx zzb;
    private final zzcwf zzc;
    private final Context zzd;
    private final zzess zze;
    private final zzcct zzf;
    private final zzetk zzg;
    private boolean zzh = false;
    private boolean zzi = false;
    private boolean zzj = true;
    private final zzbrp zzk;
    private final zzbrq zzl;

    public zzdiw(zzbrp zzbrpVar, zzbrq zzbrqVar, zzbrt zzbrtVar, zzcwx zzcwxVar, zzcwf zzcwfVar, Context context, zzess zzessVar, zzcct zzcctVar, zzetk zzetkVar, byte[] bArr) {
        this.zzk = zzbrpVar;
        this.zzl = zzbrqVar;
        this.zza = zzbrtVar;
        this.zzb = zzcwxVar;
        this.zzc = zzcwfVar;
        this.zzd = context;
        this.zze = zzessVar;
        this.zzf = zzcctVar;
        this.zzg = zzetkVar;
    }

    private final void zzi(View view) {
        try {
            zzbrt zzbrtVar = this.zza;
            if (zzbrtVar != null && !zzbrtVar.zzu()) {
                this.zza.zzw(ObjectWrapper.wrap(view));
                this.zzc.onAdClicked();
                return;
            }
            zzbrp zzbrpVar = this.zzk;
            if (zzbrpVar != null && !zzbrpVar.zzq()) {
                this.zzk.zzn(ObjectWrapper.wrap(view));
                this.zzc.onAdClicked();
                return;
            }
            zzbrq zzbrqVar = this.zzl;
            if (zzbrqVar == null || zzbrqVar.zzo()) {
                return;
            }
            this.zzl.zzl(ObjectWrapper.wrap(view));
            this.zzc.onAdClicked();
        } catch (RemoteException e) {
            com.google.android.gms.ads.internal.util.zze.zzj("Failed to call handleClick", e);
        }
    }

    private static final HashMap<String, View> zzx(Map<String, WeakReference<View>> map) {
        HashMap<String, View> map2 = new HashMap<>();
        if (map == null) {
            return map2;
        }
        synchronized (map) {
            for (Map.Entry<String, WeakReference<View>> entry : map.entrySet()) {
                View view = entry.getValue().get();
                if (view != null) {
                    map2.put(entry.getKey(), view);
                }
            }
        }
        return map2;
    }

    /* JADX WARN: Code duplicated, block: B:51:0x00ce A[Catch: JSONException -> 0x0045, RemoteException -> 0x0124, TRY_LEAVE, TryCatch #0 {JSONException -> 0x0045, blocks: (B:48:0x00b3, B:49:0x00c8, B:51:0x00ce), top: B:72:0x00b3 }] */
    /* JADX WARN: Code duplicated, block: B:84:0x005f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:87:0x0045 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:90:0x00c8 A[SYNTHETIC] */
    @Override // com.google.android.gms.internal.ads.zzdhh
    public final void zza(View view, Map<String, WeakReference<View>> map, Map<String, WeakReference<View>> map2, View.OnTouchListener onTouchListener, View.OnClickListener onClickListener) {
        Object obj;
        ClassLoader classLoader;
        Iterator it;
        IObjectWrapper iObjectWrapperZzq;
        try {
            IObjectWrapper iObjectWrapperWrap = ObjectWrapper.wrap(view);
            JSONObject jSONObject = this.zze.zzae;
            boolean z = true;
            if (((Boolean) zzbba.zzc().zzb(zzbfq.zzbb)).booleanValue() && jSONObject.length() != 0) {
                Map<String, WeakReference<View>> map3 = map == null ? new HashMap<>() : map;
                Map<String, WeakReference<View>> map4 = map2 == null ? new HashMap<>() : map2;
                HashMap map5 = new HashMap();
                map5.putAll(map3);
                map5.putAll(map4);
                Iterator<String> itKeys = jSONObject.keys();
                loop0: while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(next);
                    if (jSONArrayOptJSONArray != null) {
                        WeakReference weakReference = (WeakReference) map5.get(next);
                        if (weakReference != null && (obj = weakReference.get()) != null) {
                            Class<?> cls = obj.getClass();
                            if (((Boolean) zzbba.zzc().zzb(zzbfq.zzbc)).booleanValue() && next.equals("3010")) {
                                zzbrt zzbrtVar = this.zza;
                                Object objUnwrap = null;
                                if (zzbrtVar != null) {
                                    try {
                                        iObjectWrapperZzq = zzbrtVar.zzq();
                                    } catch (RemoteException | IllegalArgumentException unused) {
                                    }
                                } else {
                                    zzbrp zzbrpVar = this.zzk;
                                    if (zzbrpVar != null) {
                                        iObjectWrapperZzq = zzbrpVar.zzw();
                                    } else {
                                        zzbrq zzbrqVar = this.zzl;
                                        iObjectWrapperZzq = zzbrqVar != null ? zzbrqVar.zzu() : null;
                                    }
                                }
                                if (iObjectWrapperZzq != null) {
                                    objUnwrap = ObjectWrapper.unwrap(iObjectWrapperZzq);
                                }
                                if (objUnwrap != null) {
                                    cls = objUnwrap.getClass();
                                    ArrayList arrayList = new ArrayList();
                                    com.google.android.gms.ads.internal.util.zzbv.zza(jSONArrayOptJSONArray, arrayList);
                                    com.google.android.gms.ads.internal.zzs.zzc();
                                    classLoader = this.zzd.getClassLoader();
                                    it = arrayList.iterator();
                                    while (true) {
                                        if (it.hasNext()) {
                                            if (Class.forName((String) it.next(), false, classLoader).isAssignableFrom(cls)) {
                                            }
                                        }
                                    }
                                }
                            } else {
                                try {
                                    ArrayList arrayList2 = new ArrayList();
                                    com.google.android.gms.ads.internal.util.zzbv.zza(jSONArrayOptJSONArray, arrayList2);
                                    com.google.android.gms.ads.internal.zzs.zzc();
                                    classLoader = this.zzd.getClassLoader();
                                    it = arrayList2.iterator();
                                    while (true) {
                                        if (it.hasNext()) {
                                            if (Class.forName((String) it.next(), false, classLoader).isAssignableFrom(cls)) {
                                            }
                                        }
                                    }
                                } catch (JSONException unused2) {
                                    continue;
                                }
                            }
                        }
                        z = false;
                        break;
                    }
                }
            }
            this.zzj = z;
            HashMap<String, View> mapZzx = zzx(map);
            HashMap<String, View> mapZzx2 = zzx(map2);
            zzbrt zzbrtVar2 = this.zza;
            if (zzbrtVar2 != null) {
                zzbrtVar2.zzx(iObjectWrapperWrap, ObjectWrapper.wrap(mapZzx), ObjectWrapper.wrap(mapZzx2));
                return;
            }
            zzbrp zzbrpVar2 = this.zzk;
            if (zzbrpVar2 != null) {
                zzbrpVar2.zzy(iObjectWrapperWrap, ObjectWrapper.wrap(mapZzx), ObjectWrapper.wrap(mapZzx2));
                this.zzk.zzo(iObjectWrapperWrap);
                return;
            }
            zzbrq zzbrqVar2 = this.zzl;
            if (zzbrqVar2 != null) {
                zzbrqVar2.zzw(iObjectWrapperWrap, ObjectWrapper.wrap(mapZzx), ObjectWrapper.wrap(mapZzx2));
                this.zzl.zzm(iObjectWrapperWrap);
            }
        } catch (RemoteException e) {
            com.google.android.gms.ads.internal.util.zze.zzj("Failed to call trackView", e);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzdhh
    public final void zzb(View view, Map<String, WeakReference<View>> map) {
        try {
            IObjectWrapper iObjectWrapperWrap = ObjectWrapper.wrap(view);
            zzbrt zzbrtVar = this.zza;
            if (zzbrtVar != null) {
                zzbrtVar.zzy(iObjectWrapperWrap);
                return;
            }
            zzbrp zzbrpVar = this.zzk;
            if (zzbrpVar != null) {
                zzbrpVar.zzs(iObjectWrapperWrap);
                return;
            }
            zzbrq zzbrqVar = this.zzl;
            if (zzbrqVar != null) {
                zzbrqVar.zzq(iObjectWrapperWrap);
            }
        } catch (RemoteException e) {
            com.google.android.gms.ads.internal.util.zze.zzj("Failed to call untrackView", e);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzdhh
    public final void zzc(View view, View view2, Map<String, WeakReference<View>> map, Map<String, WeakReference<View>> map2, boolean z) {
        if (this.zzi && this.zze.zzG) {
            return;
        }
        zzi(view);
    }

    @Override // com.google.android.gms.internal.ads.zzdhh
    public final void zzd(String str) {
    }

    @Override // com.google.android.gms.internal.ads.zzdhh
    public final void zze(Bundle bundle) {
    }

    @Override // com.google.android.gms.internal.ads.zzdhh
    public final void zzf(View view, Map<String, WeakReference<View>> map, Map<String, WeakReference<View>> map2, boolean z) {
        if (!this.zzi) {
            com.google.android.gms.ads.internal.util.zze.zzi("Custom click reporting for 3p ads failed. enableCustomClickGesture is not set.");
        } else if (this.zze.zzG) {
            zzi(view);
        } else {
            com.google.android.gms.ads.internal.util.zze.zzi("Custom click reporting for 3p ads failed. Ad unit id not in allow list.");
        }
    }

    @Override // com.google.android.gms.internal.ads.zzdhh
    public final void zzg() {
        this.zzi = true;
    }

    @Override // com.google.android.gms.internal.ads.zzdhh
    public final boolean zzh() {
        return this.zze.zzG;
    }

    @Override // com.google.android.gms.internal.ads.zzdhh
    public final void zzj(View view, MotionEvent motionEvent, View view2) {
    }

    @Override // com.google.android.gms.internal.ads.zzdhh
    public final void zzk(Bundle bundle) {
    }

    @Override // com.google.android.gms.internal.ads.zzdhh
    public final JSONObject zzl(View view, Map<String, WeakReference<View>> map, Map<String, WeakReference<View>> map2) {
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzdhh
    public final void zzm() {
    }

    @Override // com.google.android.gms.internal.ads.zzdhh
    public final void zzn(View view) {
    }

    @Override // com.google.android.gms.internal.ads.zzdhh
    public final void zzo(zzbka zzbkaVar) {
    }

    @Override // com.google.android.gms.internal.ads.zzdhh
    public final void zzp() {
    }

    @Override // com.google.android.gms.internal.ads.zzdhh
    public final void zzq(zzbct zzbctVar) {
        com.google.android.gms.ads.internal.util.zze.zzi("Mute This Ad is not supported for 3rd party ads");
    }

    @Override // com.google.android.gms.internal.ads.zzdhh
    public final void zzr(zzbcp zzbcpVar) {
        com.google.android.gms.ads.internal.util.zze.zzi("Mute This Ad is not supported for 3rd party ads");
    }

    @Override // com.google.android.gms.internal.ads.zzdhh
    public final void zzs() {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzdhh
    public final void zzt(View view, Map<String, WeakReference<View>> map, Map<String, WeakReference<View>> map2) {
        try {
            if (!this.zzh) {
                this.zzh = com.google.android.gms.ads.internal.zzs.zzm().zzg(this.zzd, this.zzf.zza, this.zze.zzB.toString(), this.zzg.zzf);
            }
            if (this.zzj) {
                zzbrt zzbrtVar = this.zza;
                if (zzbrtVar != null && !zzbrtVar.zzt()) {
                    this.zza.zzv();
                    this.zzb.zza();
                    return;
                }
                zzbrp zzbrpVar = this.zzk;
                if (zzbrpVar != null && !zzbrpVar.zzp()) {
                    this.zzk.zzm();
                    this.zzb.zza();
                    return;
                }
                zzbrq zzbrqVar = this.zzl;
                if (zzbrqVar == null || zzbrqVar.zzn()) {
                    return;
                }
                this.zzl.zzk();
                this.zzb.zza();
            }
        } catch (RemoteException e) {
            com.google.android.gms.ads.internal.util.zze.zzj("Failed to call recordImpression", e);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzdhh
    public final void zzu() {
    }

    @Override // com.google.android.gms.internal.ads.zzdhh
    public final boolean zzv(Bundle bundle) {
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzdhh
    public final void zzw() {
    }
}
