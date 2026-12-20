package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzfmx {
    private static final Logger zza = Logger.getLogger(zzfmx.class.getName());
    private static final ConcurrentMap<String, zzfmw> zzb = new ConcurrentHashMap();
    private static final ConcurrentMap<String, zzfmv> zzc = new ConcurrentHashMap();
    private static final ConcurrentMap<String, Boolean> zzd = new ConcurrentHashMap();
    private static final ConcurrentMap<String, zzflv<?>> zze = new ConcurrentHashMap();
    private static final ConcurrentMap<Class<?>, zzfmp<?, ?>> zzf = new ConcurrentHashMap();

    private zzfmx() {
    }

    @Deprecated
    public static zzflv<?> zza(String str) throws GeneralSecurityException {
        if (str == null) {
            throw new IllegalArgumentException("catalogueName must be non-null.");
        }
        zzflv<?> zzflvVar = zze.get(str.toLowerCase(Locale.US));
        if (zzflvVar != null) {
            return zzflvVar;
        }
        String strConcat = String.format("no catalogue found for %s. ", str);
        if (str.toLowerCase(Locale.US).startsWith("tinkaead")) {
            strConcat = String.valueOf(strConcat).concat("Maybe call AeadConfig.register().");
        }
        if (str.toLowerCase(Locale.US).startsWith("tinkdeterministicaead")) {
            strConcat = String.valueOf(strConcat).concat("Maybe call DeterministicAeadConfig.register().");
        } else if (str.toLowerCase(Locale.US).startsWith("tinkstreamingaead")) {
            strConcat = String.valueOf(strConcat).concat("Maybe call StreamingAeadConfig.register().");
        } else if (str.toLowerCase(Locale.US).startsWith("tinkhybriddecrypt") || str.toLowerCase(Locale.US).startsWith("tinkhybridencrypt")) {
            strConcat = String.valueOf(strConcat).concat("Maybe call HybridConfig.register().");
        } else if (str.toLowerCase(Locale.US).startsWith("tinkmac")) {
            strConcat = String.valueOf(strConcat).concat("Maybe call MacConfig.register().");
        } else if (str.toLowerCase(Locale.US).startsWith("tinkpublickeysign") || str.toLowerCase(Locale.US).startsWith("tinkpublickeyverify")) {
            strConcat = String.valueOf(strConcat).concat("Maybe call SignatureConfig.register().");
        } else if (str.toLowerCase(Locale.US).startsWith("tink")) {
            strConcat = String.valueOf(strConcat).concat("Maybe call TinkConfig.register().");
        }
        throw new GeneralSecurityException(strConcat);
    }

    public static synchronized <KeyProtoT extends zzfzu> void zzc(zzfmf<KeyProtoT> zzfmfVar, boolean z) throws GeneralSecurityException {
        String strZzb = zzfmfVar.zzb();
        zzo(strZzb, zzfmfVar.getClass(), true);
        if (!zzb.containsKey(strZzb)) {
            zzb.put(strZzb, new zzfmt(zzfmfVar));
            zzc.put(strZzb, new zzfmv(zzfmfVar));
        }
        zzd.put(strZzb, true);
    }

    public static synchronized <KeyProtoT extends zzfzu, PublicKeyProtoT extends zzfzu> void zzd(zzfmr<KeyProtoT, PublicKeyProtoT> zzfmrVar, zzfmf<PublicKeyProtoT> zzfmfVar, boolean z) throws GeneralSecurityException {
        Class<?> clsZze;
        zzo("type.googleapis.com/google.crypto.tink.EciesAeadHkdfPrivateKey", zzfmrVar.getClass(), true);
        zzo("type.googleapis.com/google.crypto.tink.EciesAeadHkdfPublicKey", zzfmfVar.getClass(), false);
        if (zzb.containsKey("type.googleapis.com/google.crypto.tink.EciesAeadHkdfPrivateKey") && (clsZze = zzb.get("type.googleapis.com/google.crypto.tink.EciesAeadHkdfPrivateKey").zze()) != null && !clsZze.getName().equals(zzfmfVar.getClass().getName())) {
            zza.logp(Level.WARNING, "com.google.crypto.tink.Registry", "registerAsymmetricKeyManagers", "Attempted overwrite of a registered key manager for key type type.googleapis.com/google.crypto.tink.EciesAeadHkdfPrivateKey with inconsistent public key type type.googleapis.com/google.crypto.tink.EciesAeadHkdfPublicKey");
            throw new GeneralSecurityException(String.format("public key manager corresponding to %s is already registered with %s, cannot be re-registered with %s", zzfmrVar.getClass().getName(), clsZze.getName(), zzfmfVar.getClass().getName()));
        }
        if (!zzb.containsKey("type.googleapis.com/google.crypto.tink.EciesAeadHkdfPrivateKey") || zzb.get("type.googleapis.com/google.crypto.tink.EciesAeadHkdfPrivateKey").zze() == null) {
            zzb.put("type.googleapis.com/google.crypto.tink.EciesAeadHkdfPrivateKey", new zzfmu(zzfmrVar, zzfmfVar));
            zzc.put("type.googleapis.com/google.crypto.tink.EciesAeadHkdfPrivateKey", new zzfmv(zzfmrVar));
        }
        zzd.put("type.googleapis.com/google.crypto.tink.EciesAeadHkdfPrivateKey", true);
        if (!zzb.containsKey("type.googleapis.com/google.crypto.tink.EciesAeadHkdfPublicKey")) {
            zzb.put("type.googleapis.com/google.crypto.tink.EciesAeadHkdfPublicKey", new zzfmt(zzfmfVar));
        }
        zzd.put("type.googleapis.com/google.crypto.tink.EciesAeadHkdfPublicKey", false);
    }

    public static synchronized <B, P> void zze(zzfmp<B, P> zzfmpVar) throws GeneralSecurityException {
        try {
            if (zzfmpVar == null) {
                throw new IllegalArgumentException("wrapper must be non-null");
            }
            Class<P> clsZzb = zzfmpVar.zzb();
            if (zzf.containsKey(clsZzb)) {
                zzfmp<?, ?> zzfmpVar2 = zzf.get(clsZzb);
                if (!zzfmpVar.getClass().getName().equals(zzfmpVar2.getClass().getName())) {
                    Logger logger = zza;
                    Level level = Level.WARNING;
                    String strValueOf = String.valueOf(clsZzb);
                    StringBuilder sb = new StringBuilder(String.valueOf(strValueOf).length() + 62);
                    sb.append("Attempted overwrite of a registered PrimitiveWrapper for type ");
                    sb.append(strValueOf);
                    logger.logp(level, "com.google.crypto.tink.Registry", "registerPrimitiveWrapper", sb.toString());
                    throw new GeneralSecurityException(String.format("PrimitiveWrapper for primitive (%s) is already registered to be %s, cannot be re-registered with %s", clsZzb.getName(), zzfmpVar2.getClass().getName(), zzfmpVar.getClass().getName()));
                }
            }
            zzf.put(clsZzb, zzfmpVar);
        } catch (Throwable th) {
            throw th;
        }
    }

    public static zzfma<?> zzf(String str) throws GeneralSecurityException {
        return zzn(str).zzb();
    }

    public static synchronized zzftc zzg(zzfth zzfthVar) throws GeneralSecurityException {
        zzfma<?> zzfmaVarZzf;
        zzfmaVarZzf = zzf(zzfthVar.zza());
        if (!zzd.get(zzfthVar.zza()).booleanValue()) {
            String strValueOf = String.valueOf(zzfthVar.zza());
            throw new GeneralSecurityException(strValueOf.length() != 0 ? "newKey-operation not permitted for key type ".concat(strValueOf) : new String("newKey-operation not permitted for key type "));
        }
        return zzfmaVarZzf.zzf(zzfthVar.zzc());
    }

    public static synchronized zzfzu zzh(zzfth zzfthVar) throws GeneralSecurityException {
        zzfma<?> zzfmaVarZzf;
        zzfmaVarZzf = zzf(zzfthVar.zza());
        if (!zzd.get(zzfthVar.zza()).booleanValue()) {
            String strValueOf = String.valueOf(zzfthVar.zza());
            throw new GeneralSecurityException(strValueOf.length() != 0 ? "newKey-operation not permitted for key type ".concat(strValueOf) : new String("newKey-operation not permitted for key type "));
        }
        return zzfmaVarZzf.zzc(zzfthVar.zzc());
    }

    public static <P> P zzi(String str, zzfzu zzfzuVar, Class<P> cls) throws GeneralSecurityException {
        return (P) zzp(str, cls).zzb(zzfzuVar);
    }

    public static <P> P zzj(String str, byte[] bArr, Class<P> cls) throws GeneralSecurityException {
        return (P) zzq(str, zzfxj.zzt(bArr), cls);
    }

    public static <P> P zzk(zzftc zzftcVar, Class<P> cls) throws GeneralSecurityException {
        return (P) zzq(zzftcVar.zza(), zzftcVar.zzc(), cls);
    }

    public static <B, P> P zzl(zzfmo<B> zzfmoVar, Class<P> cls) throws GeneralSecurityException {
        zzfmp<?, ?> zzfmpVar = zzf.get(cls);
        if (zzfmpVar == null) {
            String strValueOf = String.valueOf(zzfmoVar.zze().getName());
            throw new GeneralSecurityException(strValueOf.length() != 0 ? "No wrapper found for ".concat(strValueOf) : new String("No wrapper found for "));
        }
        if (zzfmpVar.zzc().equals(zzfmoVar.zze())) {
            return (P) zzfmpVar.zza(zzfmoVar);
        }
        String strValueOf2 = String.valueOf(zzfmpVar.zzc());
        String strValueOf3 = String.valueOf(zzfmoVar.zze());
        StringBuilder sb = new StringBuilder(String.valueOf(strValueOf2).length() + 44 + String.valueOf(strValueOf3).length());
        sb.append("Wrong input primitive class, expected ");
        sb.append(strValueOf2);
        sb.append(", got ");
        sb.append(strValueOf3);
        throw new GeneralSecurityException(sb.toString());
    }

    public static Class<?> zzm(Class<?> cls) {
        zzfmp<?, ?> zzfmpVar = zzf.get(cls);
        if (zzfmpVar == null) {
            return null;
        }
        return zzfmpVar.zzc();
    }

    private static synchronized zzfmw zzn(String str) throws GeneralSecurityException {
        if (!zzb.containsKey(str)) {
            String strValueOf = String.valueOf(str);
            throw new GeneralSecurityException(strValueOf.length() != 0 ? "No key manager found for key type ".concat(strValueOf) : new String("No key manager found for key type "));
        }
        return zzb.get(str);
    }

    private static synchronized void zzo(String str, Class<?> cls, boolean z) throws GeneralSecurityException {
        if (zzb.containsKey(str)) {
            zzfmw zzfmwVar = zzb.get(str);
            if (!zzfmwVar.zzc().equals(cls)) {
                zza.logp(Level.WARNING, "com.google.crypto.tink.Registry", "ensureKeyManagerInsertable", str.length() != 0 ? "Attempted overwrite of a registered key manager for key type ".concat(str) : new String("Attempted overwrite of a registered key manager for key type "));
                throw new GeneralSecurityException(String.format("typeUrl (%s) is already registered with %s, cannot be re-registered with %s", str, zzfmwVar.zzc().getName(), cls.getName()));
            }
            if (!z || zzd.get(str).booleanValue()) {
            } else {
                throw new GeneralSecurityException(str.length() != 0 ? "New keys are already disallowed for key type ".concat(str) : new String("New keys are already disallowed for key type "));
            }
        }
    }

    private static <P> zzfma<P> zzp(String str, Class<P> cls) throws GeneralSecurityException {
        zzfmw zzfmwVarZzn = zzn(str);
        if (zzfmwVarZzn.zzd().contains(cls)) {
            return zzfmwVarZzn.zza(cls);
        }
        String name = cls.getName();
        String strValueOf = String.valueOf(zzfmwVarZzn.zzc());
        Set<Class<?>> setZzd = zzfmwVarZzn.zzd();
        StringBuilder sb = new StringBuilder();
        boolean z = true;
        for (Class<?> cls2 : setZzd) {
            if (!z) {
                sb.append(", ");
            }
            sb.append(cls2.getCanonicalName());
            z = false;
        }
        String string = sb.toString();
        int length = String.valueOf(name).length();
        StringBuilder sb2 = new StringBuilder(length + 77 + String.valueOf(strValueOf).length() + String.valueOf(string).length());
        sb2.append("Primitive type ");
        sb2.append(name);
        sb2.append(" not supported by key manager of type ");
        sb2.append(strValueOf);
        sb2.append(", supported primitives: ");
        sb2.append(string);
        throw new GeneralSecurityException(sb2.toString());
    }

    private static <P> P zzq(String str, zzfxj zzfxjVar, Class<P> cls) throws GeneralSecurityException {
        return (P) zzp(str, cls).zza(zzfxjVar);
    }

    public static synchronized <P> void zzb(zzfma<P> zzfmaVar, boolean z) throws GeneralSecurityException {
        try {
            if (zzfmaVar == null) {
                throw new IllegalArgumentException("key manager must be non-null.");
            }
            String strZzd = zzfmaVar.zzd();
            zzo(strZzd, zzfmaVar.getClass(), z);
            zzb.putIfAbsent(strZzd, new zzfms(zzfmaVar));
            zzd.put(strZzd, Boolean.valueOf(z));
        } catch (Throwable th) {
            throw th;
        }
    }
}
