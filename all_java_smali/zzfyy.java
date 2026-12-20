package com.google.android.gms.internal.ads;

import java.io.IOException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public class zzfyy extends IOException {
    private zzfzu zza;
    private boolean zzb;

    public zzfyy(IOException iOException) {
        super(iOException.getMessage(), iOException);
        this.zza = null;
    }

    static zzfyy zzd() {
        return new zzfyy("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    static zzfyy zze() {
        return new zzfyy("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    static zzfyy zzf() {
        return new zzfyy("CodedInputStream encountered a malformed varint.");
    }

    static zzfyy zzg() {
        return new zzfyy("Protocol message contained an invalid tag (zero).");
    }

    static zzfyy zzh() {
        return new zzfyy("Protocol message end-group tag did not match expected tag.");
    }

    static zzfyx zzi() {
        return new zzfyx("Protocol message tag had invalid wire type.");
    }

    static zzfyy zzj() {
        return new zzfyy("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit.");
    }

    static zzfyy zzk() {
        return new zzfyy("Failed to parse the message.");
    }

    static zzfyy zzl() {
        return new zzfyy("Protocol message had invalid UTF-8.");
    }

    public final zzfyy zza(zzfzu zzfzuVar) {
        this.zza = zzfzuVar;
        return this;
    }

    final void zzb() {
        this.zzb = true;
    }

    final boolean zzc() {
        return this.zzb;
    }

    public zzfyy(String str) {
        super(str);
        this.zza = null;
    }
}
