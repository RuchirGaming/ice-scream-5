package com.google.android.gms.internal.ads;

import com.google.android.gms.internal.ads.zzfyi;
import com.google.android.gms.internal.ads.zzfym;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public abstract class zzfym<MessageType extends zzfym<MessageType, BuilderType>, BuilderType extends zzfyi<MessageType, BuilderType>> extends zzfwt<MessageType, BuilderType> {
    private static final Map<Object, zzfym<?, ?>> zzb = new ConcurrentHashMap();
    protected zzgaz zzc = zzgaz.zza();
    protected int zzd = -1;

    private static <T extends zzfym<T, ?>> T zza(T t) throws zzfyy {
        if (t == null || t.zzat()) {
            return t;
        }
        zzfyy zzfyyVar = new zzfyy(new zzgax(t).getMessage());
        zzfyyVar.zza(t);
        throw zzfyyVar;
    }

    static Object zzaA(Method method, Object obj, Object... objArr) {
        try {
            return method.invoke(obj, objArr);
        } catch (IllegalAccessException e) {
            throw new RuntimeException("Couldn't use Java reflection to implement protocol message reflection.", e);
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            throw new RuntimeException("Unexpected exception thrown by generated accessor method.", cause);
        }
    }

    protected static zzfyr zzaB() {
        return zzfyn.zzd();
    }

    protected static zzfyr zzaC(zzfyr zzfyrVar) {
        int size = zzfyrVar.size();
        return zzfyrVar.zze(size == 0 ? 10 : size + size);
    }

    protected static zzfyu zzaD() {
        return zzfzj.zzd();
    }

    protected static <E> zzfyv<E> zzaE() {
        return zzgad.zzd();
    }

    protected static <E> zzfyv<E> zzaF(zzfyv<E> zzfyvVar) {
        int size = zzfyvVar.size();
        return zzfyvVar.zze(size == 0 ? 10 : size + size);
    }

    static <T extends zzfym<T, ?>> T zzaG(T t, byte[] bArr, int i, int i2, zzfxy zzfxyVar) throws zzfyy {
        T t2 = (T) t.zzb(4, null, null);
        try {
            zzgak zzgakVarZzb = zzgac.zza().zzb(t2.getClass());
            zzgakVarZzb.zzi(t2, bArr, 0, i2, new zzfww(zzfxyVar));
            zzgakVarZzb.zzj(t2);
            if (t2.zza == 0) {
                return t2;
            }
            throw new RuntimeException();
        } catch (zzfyy e) {
            e = e;
            if (e.zzc()) {
                e = new zzfyy(e);
            }
            e.zza(t2);
            throw e;
        } catch (IOException e2) {
            if (e2.getCause() instanceof zzfyy) {
                throw ((zzfyy) e2.getCause());
            }
            zzfyy zzfyyVar = new zzfyy(e2);
            zzfyyVar.zza(t2);
            throw zzfyyVar;
        } catch (IndexOutOfBoundsException unused) {
            zzfyy zzfyyVarZzd = zzfyy.zzd();
            zzfyyVarZzd.zza(t2);
            throw zzfyyVarZzd;
        }
    }

    protected static <T extends zzfym<T, ?>> T zzaH(T t, zzfxj zzfxjVar) throws zzfyy {
        zzfxy zzfxyVarZza = zzfxy.zza();
        try {
            zzfxo zzfxoVarZzp = zzfxjVar.zzp();
            T t2 = (T) t.zzb(4, null, null);
            try {
                try {
                    zzgak zzgakVarZzb = zzgac.zza().zzb(t2.getClass());
                    zzgakVarZzb.zzf(t2, zzfxp.zza(zzfxoVarZzp), zzfxyVarZza);
                    zzgakVarZzb.zzj(t2);
                    try {
                        zzfxoVarZzp.zzb(0);
                        zza(t2);
                        zza(t2);
                        return t2;
                    } catch (zzfyy e) {
                        e.zza(t2);
                        throw e;
                    }
                } catch (zzfyy e2) {
                    e = e2;
                    if (e.zzc()) {
                        e = new zzfyy(e);
                    }
                    e.zza(t2);
                    throw e;
                }
            } catch (IOException e3) {
                if (e3.getCause() instanceof zzfyy) {
                    throw ((zzfyy) e3.getCause());
                }
                zzfyy zzfyyVar = new zzfyy(e3);
                zzfyyVar.zza(t2);
                throw zzfyyVar;
            } catch (RuntimeException e4) {
                if (e4.getCause() instanceof zzfyy) {
                    throw ((zzfyy) e4.getCause());
                }
                throw e4;
            }
        } catch (zzfyy e5) {
            throw e5;
        }
    }

    protected static <T extends zzfym<T, ?>> T zzaI(T t, zzfxj zzfxjVar, zzfxy zzfxyVar) throws zzfyy {
        try {
            zzfxo zzfxoVarZzp = zzfxjVar.zzp();
            T t2 = (T) t.zzb(4, null, null);
            try {
                try {
                    zzgak zzgakVarZzb = zzgac.zza().zzb(t2.getClass());
                    zzgakVarZzb.zzf(t2, zzfxp.zza(zzfxoVarZzp), zzfxyVar);
                    zzgakVarZzb.zzj(t2);
                    try {
                        zzfxoVarZzp.zzb(0);
                        zza(t2);
                        return t2;
                    } catch (zzfyy e) {
                        e.zza(t2);
                        throw e;
                    }
                } catch (RuntimeException e2) {
                    if (e2.getCause() instanceof zzfyy) {
                        throw ((zzfyy) e2.getCause());
                    }
                    throw e2;
                }
            } catch (zzfyy e3) {
                e = e3;
                if (e.zzc()) {
                    e = new zzfyy(e);
                }
                e.zza(t2);
                throw e;
            } catch (IOException e4) {
                if (e4.getCause() instanceof zzfyy) {
                    throw ((zzfyy) e4.getCause());
                }
                zzfyy zzfyyVar = new zzfyy(e4);
                zzfyyVar.zza(t2);
                throw zzfyyVar;
            }
        } catch (zzfyy e5) {
            throw e5;
        }
    }

    protected static <T extends zzfym<T, ?>> T zzaJ(T t, byte[] bArr) throws zzfyy {
        T t2 = (T) zzaG(t, bArr, 0, bArr.length, zzfxy.zza());
        zza(t2);
        return t2;
    }

    protected static <T extends zzfym<T, ?>> T zzaK(T t, byte[] bArr, zzfxy zzfxyVar) throws zzfyy {
        T t2 = (T) zzaG(t, bArr, 0, bArr.length, zzfxyVar);
        zza(t2);
        return t2;
    }

    static <T extends zzfym> T zzax(Class<T> cls) {
        zzfym<?, ?> zzfymVar = zzb.get(cls);
        if (zzfymVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                zzfymVar = zzb.get(cls);
            } catch (ClassNotFoundException e) {
                throw new IllegalStateException("Class initialization cannot fail.", e);
            }
        }
        if (zzfymVar == null) {
            zzfymVar = (zzfym) ((zzfym) zzgbi.zzc(cls)).zzb(6, null, null);
            if (zzfymVar == null) {
                throw new IllegalStateException();
            }
            zzb.put(cls, zzfymVar);
        }
        return zzfymVar;
    }

    protected static <T extends zzfym> void zzay(Class<T> cls, T t) {
        zzb.put(cls, t);
    }

    protected static Object zzaz(zzfzu zzfzuVar, String str, Object[] objArr) {
        return new zzgae(zzfzuVar, str, objArr);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            return zzgac.zza().zzb(getClass()).zzb(this, (zzfym) obj);
        }
        return false;
    }

    public final int hashCode() {
        int i = this.zza;
        if (i != 0) {
            return i;
        }
        int iZzc = zzgac.zza().zzb(getClass()).zzc(this);
        this.zza = iZzc;
        return iZzc;
    }

    public final String toString() {
        return zzfzw.zza(this, super.toString());
    }

    @Override // com.google.android.gms.internal.ads.zzfzu
    public final /* bridge */ /* synthetic */ zzfzt zzaL() {
        zzfyi zzfyiVar = (zzfyi) zzb(5, null, null);
        zzfyiVar.zzai(this);
        return zzfyiVar;
    }

    @Override // com.google.android.gms.internal.ads.zzfzu
    public final /* bridge */ /* synthetic */ zzfzt zzaM() {
        return (zzfyi) zzb(5, null, null);
    }

    @Override // com.google.android.gms.internal.ads.zzfwt
    final int zzap() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.ads.zzfwt
    final void zzaq(int i) {
        this.zzd = i;
    }

    protected final <MessageType extends zzfym<MessageType, BuilderType>, BuilderType extends zzfyi<MessageType, BuilderType>> BuilderType zzas() {
        return (BuilderType) zzb(5, null, null);
    }

    public final boolean zzat() {
        boolean zBooleanValue = Boolean.TRUE.booleanValue();
        byte bByteValue = ((Byte) zzb(1, null, null)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        boolean zZzk = zzgac.zza().zzb(getClass()).zzk(this);
        if (!zBooleanValue) {
            return zZzk;
        }
        zzb(2, true != zZzk ? null : this, null);
        return zZzk;
    }

    public final BuilderType zzau() {
        BuilderType buildertype = (BuilderType) zzb(5, null, null);
        buildertype.zzai(this);
        return buildertype;
    }

    @Override // com.google.android.gms.internal.ads.zzfzu
    public final void zzav(zzfxt zzfxtVar) throws IOException {
        zzgac.zza().zzb(getClass()).zzn(this, zzfxu.zza(zzfxtVar));
    }

    @Override // com.google.android.gms.internal.ads.zzfzu
    public final int zzaw() {
        int i = this.zzd;
        if (i != -1) {
            return i;
        }
        int iZze = zzgac.zza().zzb(getClass()).zze(this);
        this.zzd = iZze;
        return iZze;
    }

    protected abstract Object zzb(int i, Object obj, Object obj2);

    @Override // com.google.android.gms.internal.ads.zzfzv
    public final /* bridge */ /* synthetic */ zzfzu zzbe() {
        return (zzfym) zzb(6, null, null);
    }
}
