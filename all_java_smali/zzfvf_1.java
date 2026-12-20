package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
abstract class zzfvf implements zzflu {
    private final zzfvd zza;
    private final zzfvd zzb;

    public zzfvf(byte[] bArr) throws GeneralSecurityException {
        this.zza = zzb(bArr, 1);
        this.zzb = zzb(bArr, 0);
    }

    @Override // com.google.android.gms.internal.ads.zzflu
    public final byte[] zza(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        int length = bArr.length;
        if (length > (Integer.MAX_VALUE - this.zza.zzc()) - 16) {
            throw new GeneralSecurityException("plaintext too long");
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(this.zza.zzc() + length + 16);
        if (byteBufferAllocate.remaining() < length + this.zza.zzc() + 16) {
            throw new IllegalArgumentException("Given ByteBuffer output is too small");
        }
        int iPosition = byteBufferAllocate.position();
        this.zza.zzd(byteBufferAllocate, bArr);
        byteBufferAllocate.position(iPosition);
        byte[] bArr3 = new byte[this.zza.zzc()];
        byteBufferAllocate.get(bArr3);
        byteBufferAllocate.limit(byteBufferAllocate.limit() - 16);
        byte[] bArr4 = new byte[32];
        this.zzb.zze(bArr3, 0).get(bArr4);
        int length2 = bArr2.length;
        int i = length2 & 15;
        int i2 = i == 0 ? length2 : (length2 + 16) - i;
        int iRemaining = byteBufferAllocate.remaining();
        int i3 = iRemaining % 16;
        int i4 = (i3 == 0 ? iRemaining : (iRemaining + 16) - i3) + i2;
        ByteBuffer byteBufferOrder = ByteBuffer.allocate(i4 + 16).order(ByteOrder.LITTLE_ENDIAN);
        byteBufferOrder.put(bArr2);
        byteBufferOrder.position(i2);
        byteBufferOrder.put(byteBufferAllocate);
        byteBufferOrder.position(i4);
        byteBufferOrder.putLong(length2);
        byteBufferOrder.putLong(iRemaining);
        byte[] bArrZza = zzfvz.zza(bArr4, byteBufferOrder.array());
        byteBufferAllocate.limit(byteBufferAllocate.limit() + 16);
        byteBufferAllocate.put(bArrZza);
        return byteBufferAllocate.array();
    }

    abstract zzfvd zzb(byte[] bArr, int i) throws InvalidKeyException;
}
