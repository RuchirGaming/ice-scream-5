package com.google.android.gms.internal.ads;

import java.util.logging.Logger;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads-lite@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
final class zzfer {
    private static final Logger zza = Logger.getLogger(zzfer.class.getName());
    private static final zzfeq zzb = new zzfeq(null);

    private zzfer() {
    }

    static boolean zza(@NullableDecl String str) {
        return str == null || str.isEmpty();
    }

    static String zzb(@NullableDecl String str) {
        return str == null ? "" : str;
    }
}
