package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.io.InputStream;
import java.io.PushbackInputStream;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzauz extends PushbackInputStream {
    final /* synthetic */ zzava zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzauz(zzava zzavaVar, InputStream inputStream, int i) {
        super(inputStream, 1);
        this.zza = zzavaVar;
    }

    @Override // java.io.PushbackInputStream, java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() throws IOException {
        zzavc.zzb(this.zza.zzc);
        super.close();
    }
}
