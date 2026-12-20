package com.google.android.gms.internal.ads;

import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.KeyPair;
import java.security.PublicKey;
import java.security.interfaces.ECPrivateKey;
import java.security.interfaces.ECPublicKey;
import java.security.spec.ECParameterSpec;
import java.security.spec.ECPoint;
import java.security.spec.ECPublicKeySpec;
import java.security.spec.EllipticCurve;
import java.util.Arrays;
import javax.crypto.KeyAgreement;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzfvl {
    private final ECPublicKey zza;

    public zzfvl(ECPublicKey eCPublicKey) {
        this.zza = eCPublicKey;
    }

    public final zzfvk zza(String str, byte[] bArr, byte[] bArr2, int i, int i2) throws GeneralSecurityException {
        BigInteger bigInteger;
        char c;
        int i3;
        byte[] bArr3;
        int i4;
        byte[] bArr4;
        KeyPair keyPairZzc = zzfvm.zzc(this.zza.getParams());
        ECPublicKey eCPublicKey = (ECPublicKey) keyPairZzc.getPublic();
        ECPrivateKey eCPrivateKey = (ECPrivateKey) keyPairZzc.getPrivate();
        ECPublicKey eCPublicKey2 = this.zza;
        try {
            ECParameterSpec params = eCPublicKey2.getParams();
            ECParameterSpec params2 = eCPrivateKey.getParams();
            if (!params.getCurve().equals(params2.getCurve()) || !params.getGenerator().equals(params2.getGenerator()) || !params.getOrder().equals(params2.getOrder()) || params.getCofactor() != params2.getCofactor()) {
                throw new GeneralSecurityException("invalid public key spec");
            }
            ECPoint w = eCPublicKey2.getW();
            zzfvm.zza(w, eCPrivateKey.getParams().getCurve());
            PublicKey publicKeyGeneratePublic = zzfvo.zzg.zza("EC").generatePublic(new ECPublicKeySpec(w, eCPrivateKey.getParams()));
            KeyAgreement keyAgreementZza = zzfvo.zze.zza("ECDH");
            keyAgreementZza.init(eCPrivateKey);
            int i5 = 1;
            try {
                keyAgreementZza.doPhase(publicKeyGeneratePublic, true);
                byte[] bArrGenerateSecret = keyAgreementZza.generateSecret();
                EllipticCurve curve = eCPrivateKey.getParams().getCurve();
                BigInteger bigInteger2 = new BigInteger(1, bArrGenerateSecret);
                if (bigInteger2.signum() == -1 || bigInteger2.compareTo(zzfvm.zzb(curve)) >= 0) {
                    throw new GeneralSecurityException("shared secret is out of range");
                }
                BigInteger bigIntegerZzb = zzfvm.zzb(curve);
                BigInteger bigIntegerMod = bigInteger2.multiply(bigInteger2).add(curve.getA()).multiply(bigInteger2).add(curve.getB()).mod(bigIntegerZzb);
                if (bigIntegerZzb.signum() != 1) {
                    throw new InvalidAlgorithmParameterException("p must be positive");
                }
                BigInteger bigIntegerMod2 = bigIntegerMod.mod(bigIntegerZzb);
                if (bigIntegerMod2.equals(BigInteger.ZERO)) {
                    bigInteger = BigInteger.ZERO;
                } else {
                    BigInteger bigIntegerModPow = null;
                    if (bigIntegerZzb.testBit(0) && bigIntegerZzb.testBit(1)) {
                        bigIntegerModPow = bigIntegerMod2.modPow(bigIntegerZzb.add(BigInteger.ONE).shiftRight(2), bigIntegerZzb);
                    } else if (bigIntegerZzb.testBit(0) && !bigIntegerZzb.testBit(1)) {
                        BigInteger bigIntegerAdd = BigInteger.ONE;
                        BigInteger bigIntegerShiftRight = bigIntegerZzb.subtract(BigInteger.ONE).shiftRight(1);
                        int i6 = 0;
                        while (true) {
                            BigInteger bigIntegerMod3 = bigIntegerAdd.multiply(bigIntegerAdd).subtract(bigIntegerMod2).mod(bigIntegerZzb);
                            if (bigIntegerMod3.equals(BigInteger.ZERO)) {
                                bigInteger = bigIntegerAdd;
                            } else {
                                BigInteger bigIntegerModPow2 = bigIntegerMod3.modPow(bigIntegerShiftRight, bigIntegerZzb);
                                if (bigIntegerModPow2.add(BigInteger.ONE).equals(bigIntegerZzb)) {
                                    BigInteger bigIntegerShiftRight2 = bigIntegerZzb.add(BigInteger.ONE).shiftRight(i5);
                                    BigInteger bigIntegerMod4 = BigInteger.ONE;
                                    BigInteger bigInteger3 = bigIntegerAdd;
                                    for (int iBitLength = bigIntegerShiftRight2.bitLength() - 2; iBitLength >= 0; iBitLength--) {
                                        BigInteger bigIntegerMultiply = bigInteger3.multiply(bigIntegerMod4);
                                        BigInteger bigIntegerMod5 = bigInteger3.multiply(bigInteger3).add(bigIntegerMod4.multiply(bigIntegerMod4).mod(bigIntegerZzb).multiply(bigIntegerMod3)).mod(bigIntegerZzb);
                                        BigInteger bigIntegerMod6 = bigIntegerMultiply.add(bigIntegerMultiply).mod(bigIntegerZzb);
                                        if (bigIntegerShiftRight2.testBit(iBitLength)) {
                                            BigInteger bigIntegerMod7 = bigIntegerMod5.multiply(bigIntegerAdd).add(bigIntegerMod6.multiply(bigIntegerMod3)).mod(bigIntegerZzb);
                                            bigIntegerMod4 = bigIntegerAdd.multiply(bigIntegerMod6).add(bigIntegerMod5).mod(bigIntegerZzb);
                                            bigInteger3 = bigIntegerMod7;
                                        } else {
                                            bigInteger3 = bigIntegerMod5;
                                            bigIntegerMod4 = bigIntegerMod6;
                                        }
                                    }
                                    bigIntegerModPow = bigInteger3;
                                } else {
                                    if (!bigIntegerModPow2.equals(BigInteger.ONE)) {
                                        throw new InvalidAlgorithmParameterException("p is not prime");
                                    }
                                    bigIntegerAdd = bigIntegerAdd.add(BigInteger.ONE);
                                    i6++;
                                    if (i6 == 128 && !bigIntegerZzb.isProbablePrime(80)) {
                                        throw new InvalidAlgorithmParameterException("p is not prime");
                                    }
                                    i5 = 1;
                                }
                            }
                        }
                    }
                    if (bigIntegerModPow != null && bigIntegerModPow.multiply(bigIntegerModPow).mod(bigIntegerZzb).compareTo(bigIntegerMod2) != 0) {
                        throw new GeneralSecurityException("Could not find a modular square root");
                    }
                    bigInteger = bigIntegerModPow;
                }
                if (!bigInteger.testBit(0)) {
                    bigIntegerZzb.subtract(bigInteger).mod(bigIntegerZzb);
                }
                EllipticCurve curve2 = eCPublicKey.getParams().getCurve();
                ECPoint w2 = eCPublicKey.getW();
                zzfvm.zza(w2, curve2);
                int iBitLength2 = (zzfvm.zzb(curve2).subtract(BigInteger.ONE).bitLength() + 7) / 8;
                int i7 = i2 - 1;
                if (i7 != 0) {
                    if (i7 != 2) {
                        int i8 = iBitLength2 + 1;
                        bArr4 = new byte[i8];
                        byte[] byteArray = w2.getAffineX().toByteArray();
                        int length = byteArray.length;
                        c = 0;
                        System.arraycopy(byteArray, 0, bArr4, i8 - length, length);
                        bArr4[0] = true != w2.getAffineY().testBit(0) ? (byte) 2 : (byte) 3;
                    } else {
                        int i9 = iBitLength2 + iBitLength2;
                        bArr4 = new byte[i9];
                        byte[] byteArray2 = w2.getAffineX().toByteArray();
                        int length2 = byteArray2.length;
                        if (length2 > iBitLength2) {
                            byteArray2 = Arrays.copyOfRange(byteArray2, length2 - iBitLength2, length2);
                        }
                        byte[] byteArray3 = w2.getAffineY().toByteArray();
                        int length3 = byteArray3.length;
                        if (length3 > iBitLength2) {
                            byteArray3 = Arrays.copyOfRange(byteArray3, length3 - iBitLength2, length3);
                        }
                        int length4 = byteArray3.length;
                        c = 0;
                        System.arraycopy(byteArray3, 0, bArr4, i9 - length4, length4);
                        int length5 = byteArray2.length;
                        System.arraycopy(byteArray2, 0, bArr4, iBitLength2 - length5, length5);
                    }
                    bArr3 = bArr4;
                    i4 = 2;
                    i3 = 1;
                } else {
                    c = 0;
                    i3 = 1;
                    int i10 = iBitLength2 + iBitLength2 + 1;
                    bArr3 = new byte[i10];
                    byte[] byteArray4 = w2.getAffineX().toByteArray();
                    byte[] byteArray5 = w2.getAffineY().toByteArray();
                    int length6 = byteArray5.length;
                    System.arraycopy(byteArray5, 0, bArr3, i10 - length6, length6);
                    int length7 = byteArray4.length;
                    System.arraycopy(byteArray4, 0, bArr3, (iBitLength2 + 1) - length7, length7);
                    bArr3[0] = 4;
                    i4 = 2;
                }
                byte[][] bArr5 = new byte[i4][];
                bArr5[c] = bArr3;
                bArr5[i3] = bArrGenerateSecret;
                byte[] bArrZza = zzfvb.zza(bArr5);
                Mac macZza = zzfvo.zzb.zza(str);
                if (i > macZza.getMacLength() * 255) {
                    throw new GeneralSecurityException("size too large");
                }
                if (bArr == null || bArr.length == 0) {
                    macZza.init(new SecretKeySpec(new byte[macZza.getMacLength()], str));
                } else {
                    macZza.init(new SecretKeySpec(bArr, str));
                }
                byte[] bArrDoFinal = macZza.doFinal(bArrZza);
                byte[] bArr6 = new byte[i];
                macZza.init(new SecretKeySpec(bArrDoFinal, str));
                byte[] bArr7 = new byte[0];
                int i11 = 0;
                while (true) {
                    macZza.update(bArr7);
                    macZza.update(bArr2);
                    macZza.update((byte) i3);
                    byte[] bArrDoFinal2 = macZza.doFinal();
                    int length8 = bArrDoFinal2.length;
                    int i12 = i11 + length8;
                    if (i12 >= i) {
                        System.arraycopy(bArrDoFinal2, 0, bArr6, i11, i - i11);
                        return new zzfvk(bArr3, bArr6);
                    }
                    System.arraycopy(bArrDoFinal2, 0, bArr6, i11, length8);
                    i3++;
                    bArr7 = bArrDoFinal2;
                    i11 = i12;
                }
            } catch (IllegalStateException e) {
                throw new GeneralSecurityException(e.toString());
            }
        } catch (IllegalArgumentException | NullPointerException e2) {
            throw new GeneralSecurityException(e2.toString());
        }
    }
}
