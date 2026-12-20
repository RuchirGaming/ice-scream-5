package com.google.android.play.core.internal;

import android.support.v4.media.session.PlaybackStateCompat;
import android.util.Pair;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.channels.FileChannel;
import java.security.DigestException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.KeyFactory;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.Signature;
import java.security.SignatureException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.MGF1ParameterSpec;
import java.security.spec.PSSParameterSpec;
import java.security.spec.X509EncodedKeySpec;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public final class i {
    static Pair<ByteBuffer, Long> a(RandomAccessFile randomAccessFile) throws IOException {
        if (randomAccessFile.length() < 22) {
            return null;
        }
        Pair<ByteBuffer, Long> pairH = h(randomAccessFile, 0);
        return pairH != null ? pairH : h(randomAccessFile, 65535);
    }

    public static long b(ByteBuffer byteBuffer) {
        i(byteBuffer);
        return j(byteBuffer, byteBuffer.position() + 16);
    }

    public static void c(ByteBuffer byteBuffer, long j) {
        i(byteBuffer);
        int iPosition = byteBuffer.position() + 16;
        if (j >= 0 && j <= 4294967295L) {
            byteBuffer.putInt(byteBuffer.position() + iPosition, (int) j);
            return;
        }
        StringBuilder sb = new StringBuilder(47);
        sb.append("uint32 value of out range: ");
        sb.append(j);
        throw new IllegalArgumentException(sb.toString());
    }

    public static long d(ByteBuffer byteBuffer) {
        i(byteBuffer);
        return j(byteBuffer, byteBuffer.position() + 12);
    }

    public static String e(String str, String str2) {
        StringBuilder sb = new StringBuilder(str.length() + 1 + String.valueOf(str2).length());
        sb.append(str);
        sb.append(":");
        sb.append(str2);
        return sb.toString();
    }

    public static String f(String str, String str2, String str3) {
        int length = str.length();
        StringBuilder sb = new StringBuilder(length + 2 + String.valueOf(str2).length() + String.valueOf(str3).length());
        sb.append(str);
        sb.append(":");
        sb.append(str2);
        sb.append(":");
        sb.append(str3);
        return sb.toString();
    }

    public static X509Certificate[][] g(String str) throws f, SecurityException, IOException {
        RandomAccessFile randomAccessFile = new RandomAccessFile(str, "r");
        try {
            Pair<ByteBuffer, Long> pairA = a(randomAccessFile);
            if (pairA == null) {
                long length = randomAccessFile.length();
                StringBuilder sb = new StringBuilder(102);
                sb.append("Not an APK file: ZIP End of Central Directory record not found in file with ");
                sb.append(length);
                sb.append(" bytes");
                throw new f(sb.toString());
            }
            ByteBuffer byteBuffer = (ByteBuffer) pairA.first;
            long jLongValue = ((Long) pairA.second).longValue();
            long j = (-20) + jLongValue;
            if (j >= 0) {
                randomAccessFile.seek(j);
                if (randomAccessFile.readInt() == 1347094023) {
                    throw new f("ZIP64 APK not supported");
                }
            }
            long jB = b(byteBuffer);
            if (jB >= jLongValue) {
                StringBuilder sb2 = new StringBuilder(122);
                sb2.append("ZIP Central Directory offset out of range: ");
                sb2.append(jB);
                sb2.append(". ZIP End of Central Directory offset: ");
                sb2.append(jLongValue);
                throw new f(sb2.toString());
            }
            if (d(byteBuffer) + jB != jLongValue) {
                throw new f("ZIP Central Directory is not immediately followed by End of Central Directory");
            }
            if (jB < 32) {
                StringBuilder sb3 = new StringBuilder(87);
                sb3.append("APK too small for APK Signing Block. ZIP Central Directory offset: ");
                sb3.append(jB);
                throw new f(sb3.toString());
            }
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(24);
            byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
            randomAccessFile.seek(jB - ((long) byteBufferAllocate.capacity()));
            randomAccessFile.readFully(byteBufferAllocate.array(), byteBufferAllocate.arrayOffset(), byteBufferAllocate.capacity());
            int i = 8;
            if (byteBufferAllocate.getLong(8) != 2334950737559900225L || byteBufferAllocate.getLong(16) != 3617552046287187010L) {
                throw new f("No APK Signing Block before ZIP Central Directory");
            }
            int i2 = 0;
            long j2 = byteBufferAllocate.getLong(0);
            if (j2 < byteBufferAllocate.capacity() || j2 > 2147483639) {
                StringBuilder sb4 = new StringBuilder(57);
                sb4.append("APK Signing Block size out of range: ");
                sb4.append(j2);
                throw new f(sb4.toString());
            }
            int i3 = (int) (8 + j2);
            long j3 = jB - ((long) i3);
            if (j3 < 0) {
                StringBuilder sb5 = new StringBuilder(59);
                sb5.append("APK Signing Block offset out of range: ");
                sb5.append(j3);
                throw new f(sb5.toString());
            }
            ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(i3);
            byteBufferAllocate2.order(ByteOrder.LITTLE_ENDIAN);
            randomAccessFile.seek(j3);
            randomAccessFile.readFully(byteBufferAllocate2.array(), byteBufferAllocate2.arrayOffset(), byteBufferAllocate2.capacity());
            long j4 = byteBufferAllocate2.getLong(0);
            if (j4 != j2) {
                StringBuilder sb6 = new StringBuilder(103);
                sb6.append("APK Signing Block sizes in header and footer do not match: ");
                sb6.append(j4);
                sb6.append(" vs ");
                sb6.append(j2);
                throw new f(sb6.toString());
            }
            Pair pairCreate = Pair.create(byteBufferAllocate2, Long.valueOf(j3));
            ByteBuffer byteBuffer2 = (ByteBuffer) pairCreate.first;
            long jLongValue2 = ((Long) pairCreate.second).longValue();
            if (byteBuffer2.order() != ByteOrder.LITTLE_ENDIAN) {
                throw new IllegalArgumentException("ByteBuffer byte order must be little endian");
            }
            int iCapacity = byteBuffer2.capacity() - 24;
            if (iCapacity < 8) {
                StringBuilder sb7 = new StringBuilder(38);
                sb7.append("end < start: ");
                sb7.append(iCapacity);
                sb7.append(" < ");
                sb7.append(8);
                throw new IllegalArgumentException(sb7.toString());
            }
            int iCapacity2 = byteBuffer2.capacity();
            if (iCapacity > byteBuffer2.capacity()) {
                StringBuilder sb8 = new StringBuilder(41);
                sb8.append("end > capacity: ");
                sb8.append(iCapacity);
                sb8.append(" > ");
                sb8.append(iCapacity2);
                throw new IllegalArgumentException(sb8.toString());
            }
            int iLimit = byteBuffer2.limit();
            int iPosition = byteBuffer2.position();
            try {
                byteBuffer2.position(0);
                byteBuffer2.limit(iCapacity);
                byteBuffer2.position(8);
                ByteBuffer byteBufferSlice = byteBuffer2.slice();
                byteBufferSlice.order(byteBuffer2.order());
                byteBuffer2.position(0);
                byteBuffer2.limit(iLimit);
                byteBuffer2.position(iPosition);
                while (byteBufferSlice.hasRemaining()) {
                    i2++;
                    if (byteBufferSlice.remaining() < i) {
                        StringBuilder sb9 = new StringBuilder(70);
                        sb9.append("Insufficient data to read size of APK Signing Block entry #");
                        sb9.append(i2);
                        throw new f(sb9.toString());
                    }
                    long j5 = byteBufferSlice.getLong();
                    if (j5 < 4 || j5 > 2147483647L) {
                        StringBuilder sb10 = new StringBuilder(76);
                        sb10.append("APK Signing Block entry #");
                        sb10.append(i2);
                        sb10.append(" size out of range: ");
                        sb10.append(j5);
                        throw new f(sb10.toString());
                    }
                    int i4 = (int) j5;
                    int iPosition2 = byteBufferSlice.position() + i4;
                    if (i4 > byteBufferSlice.remaining()) {
                        int iRemaining = byteBufferSlice.remaining();
                        StringBuilder sb11 = new StringBuilder(91);
                        sb11.append("APK Signing Block entry #");
                        sb11.append(i2);
                        sb11.append(" size out of range: ");
                        sb11.append(i4);
                        sb11.append(", available: ");
                        sb11.append(iRemaining);
                        throw new f(sb11.toString());
                    }
                    if (byteBufferSlice.getInt() == 1896449818) {
                        X509Certificate[][] x509CertificateArrK = k(randomAccessFile.getChannel(), new e(r(byteBufferSlice, i4 - 4), jLongValue2, jB, jLongValue, byteBuffer));
                        randomAccessFile.close();
                        try {
                            randomAccessFile.close();
                        } catch (IOException unused) {
                        }
                        return x509CertificateArrK;
                    }
                    byteBufferSlice.position(iPosition2);
                    i = 8;
                }
                throw new f("No APK Signature Scheme v2 block in APK Signing Block");
            } catch (Throwable th) {
                byteBuffer2.position(0);
                byteBuffer2.limit(iLimit);
                byteBuffer2.position(iPosition);
                throw th;
            }
        } catch (Throwable th2) {
            try {
                randomAccessFile.close();
            } catch (IOException unused2) {
            }
            throw th2;
        }
    }

    private static Pair<ByteBuffer, Long> h(RandomAccessFile randomAccessFile, int i) throws IOException {
        int i2;
        long length = randomAccessFile.length();
        if (length < 22) {
            return null;
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(((int) Math.min(i, (-22) + length)) + 22);
        byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
        long jCapacity = length - ((long) byteBufferAllocate.capacity());
        randomAccessFile.seek(jCapacity);
        randomAccessFile.readFully(byteBufferAllocate.array(), byteBufferAllocate.arrayOffset(), byteBufferAllocate.capacity());
        i(byteBufferAllocate);
        int iCapacity = byteBufferAllocate.capacity();
        if (iCapacity >= 22) {
            int i3 = iCapacity - 22;
            int iMin = Math.min(i3, 65535);
            int i4 = 0;
            while (true) {
                if (i4 >= iMin) {
                    i2 = -1;
                    break;
                }
                i2 = i3 - i4;
                if (byteBufferAllocate.getInt(i2) == 101010256 && ((char) byteBufferAllocate.getShort(i2 + 20)) == i4) {
                    break;
                }
                i4++;
            }
        } else {
            i2 = -1;
            break;
        }
        if (i2 == -1) {
            return null;
        }
        byteBufferAllocate.position(i2);
        ByteBuffer byteBufferSlice = byteBufferAllocate.slice();
        byteBufferSlice.order(ByteOrder.LITTLE_ENDIAN);
        return Pair.create(byteBufferSlice, Long.valueOf(jCapacity + ((long) i2)));
    }

    private static void i(ByteBuffer byteBuffer) {
        if (byteBuffer.order() != ByteOrder.LITTLE_ENDIAN) {
            throw new IllegalArgumentException("ByteBuffer byte order must be little endian");
        }
    }

    private static long j(ByteBuffer byteBuffer, int i) {
        return ((long) byteBuffer.getInt(i)) & 4294967295L;
    }

    private static X509Certificate[][] k(FileChannel fileChannel, e eVar) throws SecurityException {
        HashMap map = new HashMap();
        ArrayList arrayList = new ArrayList();
        try {
            CertificateFactory certificateFactory = CertificateFactory.getInstance("X.509");
            try {
                ByteBuffer byteBufferS = s(eVar.a);
                int i = 0;
                while (byteBufferS.hasRemaining()) {
                    i++;
                    try {
                        arrayList.add(l(s(byteBufferS), map, certificateFactory));
                    } catch (IOException | SecurityException | BufferUnderflowException e) {
                        StringBuilder sb = new StringBuilder(48);
                        sb.append("Failed to parse/verify signer #");
                        sb.append(i);
                        sb.append(" block");
                        throw new SecurityException(sb.toString(), e);
                    }
                }
                if (i <= 0) {
                    throw new SecurityException("No signers found");
                }
                if (map.isEmpty()) {
                    throw new SecurityException("No content digests found");
                }
                m(map, fileChannel, eVar.b, eVar.c, eVar.d, eVar.e);
                return (X509Certificate[][]) arrayList.toArray(new X509Certificate[arrayList.size()][]);
            } catch (IOException e2) {
                throw new SecurityException("Failed to read list of signers", e2);
            }
        } catch (CertificateException e3) {
            throw new RuntimeException("Failed to obtain X.509 CertificateFactory", e3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:109:0x0225  */
    /* JADX WARN: Code duplicated, block: B:111:0x023a  */
    /* JADX WARN: Code duplicated, block: B:113:0x0247  */
    /* JADX WARN: Code duplicated, block: B:115:0x024f  */
    /* JADX WARN: Code duplicated, block: B:117:0x0257  */
    /* JADX WARN: Code duplicated, block: B:119:0x025f  */
    /* JADX WARN: Code duplicated, block: B:157:0x0182 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:159:0x0187 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:161:0x0164 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:70:0x014b A[Catch: SignatureException -> 0x026f, InvalidAlgorithmParameterException -> 0x0271, InvalidKeyException -> 0x0273, InvalidAlgorithmParameterException | InvalidKeyException | NoSuchAlgorithmException | SignatureException | InvalidKeySpecException -> 0x0275, NoSuchAlgorithmException -> 0x0277, TryCatch #5 {InvalidAlgorithmParameterException | InvalidKeyException | NoSuchAlgorithmException | SignatureException | InvalidKeySpecException -> 0x0275, blocks: (B:68:0x0135, B:70:0x014b, B:71:0x014e), top: B:139:0x0135 }] */
    /* JADX WARN: Code duplicated, block: B:73:0x0157  */
    /* JADX WARN: Code duplicated, block: B:76:0x016a  */
    /* JADX WARN: Code duplicated, block: B:79:0x0175 A[Catch: IOException | BufferUnderflowException -> 0x018f, IOException -> 0x0191, TryCatch #9 {IOException | BufferUnderflowException -> 0x018f, blocks: (B:77:0x016b, B:79:0x0175, B:81:0x0182, B:82:0x0187, B:83:0x018e), top: B:137:0x016b }] */
    /* JADX WARN: Code duplicated, block: B:91:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:93:0x01c3  */
    private static X509Certificate[] l(ByteBuffer byteBuffer, Map<Integer, byte[]> map, CertificateFactory certificateFactory) throws IOException, SecurityException {
        String str;
        String str2;
        Pair pairCreate;
        String str3;
        AlgorithmParameterSpec algorithmParameterSpec;
        Signature signature;
        ByteBuffer byteBufferS;
        ArrayList arrayList;
        int i;
        byte[] bArrPut;
        ByteBuffer byteBufferS2;
        ArrayList arrayList2;
        int i2;
        ByteBuffer byteBufferS3;
        int i3;
        PSSParameterSpec pSSParameterSpec;
        String str4;
        ByteBuffer byteBufferS4 = s(byteBuffer);
        ByteBuffer byteBufferS5 = s(byteBuffer);
        byte[] bArrT = t(byteBuffer);
        ArrayList arrayList3 = new ArrayList();
        byte[] bArrT2 = null;
        byte[] bArrT3 = null;
        int i4 = -1;
        int i5 = 0;
        while (byteBufferS5.hasRemaining()) {
            i5++;
            try {
                ByteBuffer byteBufferS6 = s(byteBufferS5);
                if (byteBufferS6.remaining() < 8) {
                    throw new SecurityException("Signature record too short");
                }
                int i6 = byteBufferS6.getInt();
                arrayList3.add(Integer.valueOf(i6));
                if (i6 != 513 && i6 != 514 && i6 != 769) {
                    switch (i6) {
                        case 257:
                        case 258:
                        case 259:
                        case 260:
                            break;
                        default:
                            continue;
                    }
                }
                if (i4 != -1) {
                    int iO = o(i6);
                    int iO2 = o(i4);
                    if (iO != 1 && iO2 == 1) {
                    }
                }
                bArrT3 = t(byteBufferS6);
                i4 = i6;
            } catch (IOException | BufferUnderflowException e) {
                StringBuilder sb = new StringBuilder(45);
                sb.append("Failed to parse signature record #");
                sb.append(i5);
                throw new SecurityException(sb.toString(), e);
            }
        }
        if (i4 == -1) {
            if (i5 == 0) {
                throw new SecurityException("No signatures found");
            }
            throw new SecurityException("No supported signatures found");
        }
        if (i4 == 513 || i4 == 514) {
            str = "EC";
        } else if (i4 != 769) {
            switch (i4) {
                case 257:
                case 258:
                case 259:
                case 260:
                    str = "RSA";
                    break;
                default:
                    String strValueOf = String.valueOf(Long.toHexString(i4));
                    throw new IllegalArgumentException(strValueOf.length() != 0 ? "Unknown signature algorithm: 0x".concat(strValueOf) : new String("Unknown signature algorithm: 0x"));
            }
        } else {
            str = "DSA";
        }
        try {
            if (i4 == 513) {
                str2 = "SHA256withECDSA";
            } else if (i4 == 514) {
                str2 = "SHA512withECDSA";
            } else if (i4 != 769) {
                switch (i4) {
                    case 257:
                        pSSParameterSpec = new PSSParameterSpec("SHA-256", "MGF1", MGF1ParameterSpec.SHA256, 32, 1);
                        str4 = "SHA256withRSA/PSS";
                        pairCreate = Pair.create(str4, pSSParameterSpec);
                        str3 = (String) pairCreate.first;
                        algorithmParameterSpec = (AlgorithmParameterSpec) pairCreate.second;
                        PublicKey publicKeyGeneratePublic = KeyFactory.getInstance(str).generatePublic(new X509EncodedKeySpec(bArrT));
                        signature = Signature.getInstance(str3);
                        signature.initVerify(publicKeyGeneratePublic);
                        if (algorithmParameterSpec != null) {
                            signature.setParameter(algorithmParameterSpec);
                        }
                        signature.update(byteBufferS4);
                        if (!signature.verify(bArrT3)) {
                            throw new SecurityException(String.valueOf(str3).concat(" signature did not verify"));
                        }
                        byteBufferS4.clear();
                        byteBufferS = s(byteBufferS4);
                        arrayList = new ArrayList();
                        i = 0;
                        while (byteBufferS.hasRemaining()) {
                            i++;
                            try {
                                byteBufferS3 = s(byteBufferS);
                                if (byteBufferS3.remaining() < 8) {
                                    throw new IOException("Record too short");
                                }
                                i3 = byteBufferS3.getInt();
                                arrayList.add(Integer.valueOf(i3));
                                if (i3 == i4) {
                                    bArrT2 = t(byteBufferS3);
                                }
                            } catch (IOException | BufferUnderflowException e2) {
                                StringBuilder sb2 = new StringBuilder(42);
                                sb2.append("Failed to parse digest record #");
                                sb2.append(i);
                                throw new IOException(sb2.toString(), e2);
                            }
                        }
                        if (!arrayList3.equals(arrayList)) {
                            throw new SecurityException("Signature algorithms don't match between digests and signatures records");
                        }
                        int iO3 = o(i4);
                        bArrPut = map.put(Integer.valueOf(iO3), bArrT2);
                        if (bArrPut == null && !MessageDigest.isEqual(bArrPut, bArrT2)) {
                            throw new SecurityException(p(iO3).concat(" contents digest does not match the digest specified by a preceding signer"));
                        }
                        byteBufferS2 = s(byteBufferS4);
                        arrayList2 = new ArrayList();
                        i2 = 0;
                        while (byteBufferS2.hasRemaining()) {
                            i2++;
                            byte[] bArrT4 = t(byteBufferS2);
                            try {
                                arrayList2.add(new g((X509Certificate) certificateFactory.generateCertificate(new ByteArrayInputStream(bArrT4)), bArrT4));
                            } catch (CertificateException e3) {
                                StringBuilder sb3 = new StringBuilder(41);
                                sb3.append("Failed to decode certificate #");
                                sb3.append(i2);
                                throw new SecurityException(sb3.toString(), e3);
                            }
                        }
                        if (arrayList2.isEmpty()) {
                            throw new SecurityException("No certificates listed");
                        }
                        if (Arrays.equals(bArrT, ((X509Certificate) arrayList2.get(0)).getPublicKey().getEncoded())) {
                            return (X509Certificate[]) arrayList2.toArray(new X509Certificate[arrayList2.size()]);
                        }
                        throw new SecurityException("Public key mismatch between certificate and signature record");
                    case 258:
                        pSSParameterSpec = new PSSParameterSpec("SHA-512", "MGF1", MGF1ParameterSpec.SHA512, 64, 1);
                        str4 = "SHA512withRSA/PSS";
                        pairCreate = Pair.create(str4, pSSParameterSpec);
                        str3 = (String) pairCreate.first;
                        algorithmParameterSpec = (AlgorithmParameterSpec) pairCreate.second;
                        PublicKey publicKeyGeneratePublic2 = KeyFactory.getInstance(str).generatePublic(new X509EncodedKeySpec(bArrT));
                        signature = Signature.getInstance(str3);
                        signature.initVerify(publicKeyGeneratePublic2);
                        if (algorithmParameterSpec != null) {
                            signature.setParameter(algorithmParameterSpec);
                        }
                        signature.update(byteBufferS4);
                        if (!signature.verify(bArrT3)) {
                            throw new SecurityException(String.valueOf(str3).concat(" signature did not verify"));
                        }
                        byteBufferS4.clear();
                        byteBufferS = s(byteBufferS4);
                        arrayList = new ArrayList();
                        i = 0;
                        while (byteBufferS.hasRemaining()) {
                            i++;
                            byteBufferS3 = s(byteBufferS);
                            if (byteBufferS3.remaining() < 8) {
                                throw new IOException("Record too short");
                            }
                            i3 = byteBufferS3.getInt();
                            arrayList.add(Integer.valueOf(i3));
                            if (i3 == i4) {
                                bArrT2 = t(byteBufferS3);
                            }
                        }
                        if (!arrayList3.equals(arrayList)) {
                            throw new SecurityException("Signature algorithms don't match between digests and signatures records");
                        }
                        int iO4 = o(i4);
                        bArrPut = map.put(Integer.valueOf(iO4), bArrT2);
                        if (bArrPut == null) {
                            break;
                        }
                        byteBufferS2 = s(byteBufferS4);
                        arrayList2 = new ArrayList();
                        i2 = 0;
                        while (byteBufferS2.hasRemaining()) {
                            i2++;
                            byte[] bArrT5 = t(byteBufferS2);
                            arrayList2.add(new g((X509Certificate) certificateFactory.generateCertificate(new ByteArrayInputStream(bArrT5)), bArrT5));
                        }
                        if (arrayList2.isEmpty()) {
                            throw new SecurityException("No certificates listed");
                        }
                        if (Arrays.equals(bArrT, ((X509Certificate) arrayList2.get(0)).getPublicKey().getEncoded())) {
                            return (X509Certificate[]) arrayList2.toArray(new X509Certificate[arrayList2.size()]);
                        }
                        throw new SecurityException("Public key mismatch between certificate and signature record");
                    case 259:
                        str2 = "SHA256withRSA";
                        break;
                    case 260:
                        str2 = "SHA512withRSA";
                        break;
                    default:
                        String strValueOf2 = String.valueOf(Long.toHexString(i4));
                        throw new IllegalArgumentException(strValueOf2.length() != 0 ? "Unknown signature algorithm: 0x".concat(strValueOf2) : new String("Unknown signature algorithm: 0x"));
                }
            } else {
                str2 = "SHA256withDSA";
            }
            PublicKey publicKeyGeneratePublic3 = KeyFactory.getInstance(str).generatePublic(new X509EncodedKeySpec(bArrT));
            signature = Signature.getInstance(str3);
            signature.initVerify(publicKeyGeneratePublic3);
            if (algorithmParameterSpec != null) {
                signature.setParameter(algorithmParameterSpec);
            }
            signature.update(byteBufferS4);
            if (!signature.verify(bArrT3)) {
                throw new SecurityException(String.valueOf(str3).concat(" signature did not verify"));
            }
            byteBufferS4.clear();
            byteBufferS = s(byteBufferS4);
            arrayList = new ArrayList();
            i = 0;
            while (byteBufferS.hasRemaining()) {
                i++;
                byteBufferS3 = s(byteBufferS);
                if (byteBufferS3.remaining() < 8) {
                    throw new IOException("Record too short");
                }
                i3 = byteBufferS3.getInt();
                arrayList.add(Integer.valueOf(i3));
                if (i3 == i4) {
                    bArrT2 = t(byteBufferS3);
                }
            }
            if (!arrayList3.equals(arrayList)) {
                throw new SecurityException("Signature algorithms don't match between digests and signatures records");
            }
            int iO5 = o(i4);
            bArrPut = map.put(Integer.valueOf(iO5), bArrT2);
            if (bArrPut == null) {
            }
            byteBufferS2 = s(byteBufferS4);
            arrayList2 = new ArrayList();
            i2 = 0;
            while (byteBufferS2.hasRemaining()) {
                i2++;
                byte[] bArrT6 = t(byteBufferS2);
                arrayList2.add(new g((X509Certificate) certificateFactory.generateCertificate(new ByteArrayInputStream(bArrT6)), bArrT6));
            }
            if (arrayList2.isEmpty()) {
                throw new SecurityException("No certificates listed");
            }
            if (Arrays.equals(bArrT, ((X509Certificate) arrayList2.get(0)).getPublicKey().getEncoded())) {
                return (X509Certificate[]) arrayList2.toArray(new X509Certificate[arrayList2.size()]);
            }
            throw new SecurityException("Public key mismatch between certificate and signature record");
        } catch (InvalidAlgorithmParameterException | InvalidKeyException | NoSuchAlgorithmException | SignatureException | InvalidKeySpecException e4) {
            StringBuilder sb4 = new StringBuilder(String.valueOf(str3).length() + 27);
            sb4.append("Failed to verify ");
            sb4.append(str3);
            sb4.append(" signature");
            throw new SecurityException(sb4.toString(), e4);
        }
        pairCreate = Pair.create(str2, null);
        str3 = (String) pairCreate.first;
        algorithmParameterSpec = (AlgorithmParameterSpec) pairCreate.second;
    }

    private static void m(Map<Integer, byte[]> map, FileChannel fileChannel, long j, long j2, long j3, ByteBuffer byteBuffer) throws SecurityException {
        if (map.isEmpty()) {
            throw new SecurityException("No digests provided");
        }
        d dVar = new d(fileChannel, 0L, j);
        d dVar2 = new d(fileChannel, j2, j3 - j2);
        ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
        byteBufferDuplicate.order(ByteOrder.LITTLE_ENDIAN);
        c(byteBufferDuplicate, j);
        b bVar = new b(byteBufferDuplicate);
        int size = map.size();
        int[] iArr = new int[size];
        Iterator<Integer> it = map.keySet().iterator();
        int i = 0;
        while (it.hasNext()) {
            iArr[i] = it.next().intValue();
            i++;
        }
        try {
            byte[][] bArrN = n(iArr, new c[]{dVar, dVar2, bVar});
            for (int i2 = 0; i2 < size; i2++) {
                int i3 = iArr[i2];
                if (!MessageDigest.isEqual(map.get(Integer.valueOf(i3)), bArrN[i2])) {
                    throw new SecurityException(p(i3).concat(" digest of contents did not verify"));
                }
            }
        } catch (DigestException e) {
            throw new SecurityException("Failed to compute digest(s) of contents", e);
        }
    }

    private static byte[][] n(int[] iArr, c[] cVarArr) throws DigestException {
        long j;
        int i;
        int length;
        long j2 = 0;
        long jA = 0;
        int i2 = 0;
        while (true) {
            j = PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED;
            if (i2 >= 3) {
                break;
            }
            jA += (cVarArr[i2].a() + 1048575) / PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED;
            i2++;
        }
        if (jA >= 2097151) {
            StringBuilder sb = new StringBuilder(37);
            sb.append("Too many chunks: ");
            sb.append(jA);
            throw new DigestException(sb.toString());
        }
        int i3 = (int) jA;
        byte[][] bArr = new byte[iArr.length][];
        int i4 = 0;
        while (true) {
            length = iArr.length;
            if (i4 >= length) {
                break;
            }
            byte[] bArr2 = new byte[(q(iArr[i4]) * i3) + 5];
            bArr2[0] = 90;
            u(i3, bArr2);
            bArr[i4] = bArr2;
            i4++;
        }
        byte[] bArr3 = new byte[5];
        bArr3[0] = -91;
        MessageDigest[] messageDigestArr = new MessageDigest[length];
        for (int i5 = 0; i5 < iArr.length; i5++) {
            String strP = p(iArr[i5]);
            try {
                messageDigestArr[i5] = MessageDigest.getInstance(strP);
            } catch (NoSuchAlgorithmException e) {
                throw new RuntimeException(strP.concat(" digest not supported"), e);
            }
        }
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        for (i = 3; i6 < i; i = 3) {
            c cVar = cVarArr[i6];
            long j3 = j2;
            int i9 = i6;
            long jA2 = cVar.a();
            while (jA2 > j2) {
                int iMin = (int) Math.min(jA2, j);
                u(iMin, bArr3);
                for (int i10 = 0; i10 < length; i10++) {
                    messageDigestArr[i10].update(bArr3);
                }
                long j4 = j3;
                try {
                    cVar.b(messageDigestArr, j4, iMin);
                    int i11 = 0;
                    while (i11 < iArr.length) {
                        int i12 = iArr[i11];
                        c cVar2 = cVar;
                        byte[] bArr4 = bArr[i11];
                        int iQ = q(i12);
                        byte[] bArr5 = bArr3;
                        MessageDigest messageDigest = messageDigestArr[i11];
                        MessageDigest[] messageDigestArr2 = messageDigestArr;
                        int iDigest = messageDigest.digest(bArr4, (i7 * iQ) + 5, iQ);
                        if (iDigest != iQ) {
                            String algorithm = messageDigest.getAlgorithm();
                            StringBuilder sb2 = new StringBuilder(String.valueOf(algorithm).length() + 46);
                            sb2.append("Unexpected output size of ");
                            sb2.append(algorithm);
                            sb2.append(" digest: ");
                            sb2.append(iDigest);
                            throw new RuntimeException(sb2.toString());
                        }
                        i11++;
                        cVar = cVar2;
                        bArr3 = bArr5;
                        messageDigestArr = messageDigestArr2;
                    }
                    c cVar3 = cVar;
                    long j5 = iMin;
                    long j6 = j4 + j5;
                    jA2 -= j5;
                    i7++;
                    j2 = 0;
                    j = PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED;
                    cVar = cVar3;
                    j3 = j6;
                    bArr3 = bArr3;
                } catch (IOException e2) {
                    StringBuilder sb3 = new StringBuilder(59);
                    sb3.append("Failed to digest chunk #");
                    sb3.append(i7);
                    sb3.append(" of section #");
                    sb3.append(i8);
                    throw new DigestException(sb3.toString(), e2);
                }
            }
            i8++;
            i6 = i9 + 1;
            j2 = 0;
            j = PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED;
        }
        byte[][] bArr6 = new byte[iArr.length][];
        for (int i13 = 0; i13 < iArr.length; i13++) {
            int i14 = iArr[i13];
            byte[] bArr7 = bArr[i13];
            String strP2 = p(i14);
            try {
                bArr6[i13] = MessageDigest.getInstance(strP2).digest(bArr7);
            } catch (NoSuchAlgorithmException e3) {
                throw new RuntimeException(strP2.concat(" digest not supported"), e3);
            }
        }
        return bArr6;
    }

    private static int o(int i) {
        if (i == 513) {
            return 1;
        }
        if (i == 514) {
            return 2;
        }
        if (i == 769) {
            return 1;
        }
        switch (i) {
            case 257:
            case 259:
                return 1;
            case 258:
            case 260:
                return 2;
            default:
                String strValueOf = String.valueOf(Long.toHexString(i));
                throw new IllegalArgumentException(strValueOf.length() != 0 ? "Unknown signature algorithm: 0x".concat(strValueOf) : new String("Unknown signature algorithm: 0x"));
        }
    }

    private static String p(int i) {
        if (i == 1) {
            return "SHA-256";
        }
        if (i == 2) {
            return "SHA-512";
        }
        StringBuilder sb = new StringBuilder(44);
        sb.append("Unknown content digest algorthm: ");
        sb.append(i);
        throw new IllegalArgumentException(sb.toString());
    }

    private static int q(int i) {
        if (i == 1) {
            return 32;
        }
        if (i == 2) {
            return 64;
        }
        StringBuilder sb = new StringBuilder(44);
        sb.append("Unknown content digest algorthm: ");
        sb.append(i);
        throw new IllegalArgumentException(sb.toString());
    }

    private static ByteBuffer r(ByteBuffer byteBuffer, int i) throws BufferUnderflowException {
        if (i < 0) {
            StringBuilder sb = new StringBuilder(17);
            sb.append("size: ");
            sb.append(i);
            throw new IllegalArgumentException(sb.toString());
        }
        int iLimit = byteBuffer.limit();
        int iPosition = byteBuffer.position();
        int i2 = i + iPosition;
        if (i2 < iPosition || i2 > iLimit) {
            throw new BufferUnderflowException();
        }
        byteBuffer.limit(i2);
        try {
            ByteBuffer byteBufferSlice = byteBuffer.slice();
            byteBufferSlice.order(byteBuffer.order());
            byteBuffer.position(i2);
            return byteBufferSlice;
        } finally {
            byteBuffer.limit(iLimit);
        }
    }

    private static ByteBuffer s(ByteBuffer byteBuffer) throws IOException {
        if (byteBuffer.remaining() < 4) {
            int iRemaining = byteBuffer.remaining();
            StringBuilder sb = new StringBuilder(93);
            sb.append("Remaining buffer too short to contain length of length-prefixed field. Remaining: ");
            sb.append(iRemaining);
            throw new IOException(sb.toString());
        }
        int i = byteBuffer.getInt();
        if (i < 0) {
            throw new IllegalArgumentException("Negative length");
        }
        if (i <= byteBuffer.remaining()) {
            return r(byteBuffer, i);
        }
        int iRemaining2 = byteBuffer.remaining();
        StringBuilder sb2 = new StringBuilder(101);
        sb2.append("Length-prefixed field longer than remaining buffer. Field length: ");
        sb2.append(i);
        sb2.append(", remaining: ");
        sb2.append(iRemaining2);
        throw new IOException(sb2.toString());
    }

    private static byte[] t(ByteBuffer byteBuffer) throws IOException {
        int i = byteBuffer.getInt();
        if (i < 0) {
            throw new IOException("Negative length");
        }
        if (i <= byteBuffer.remaining()) {
            byte[] bArr = new byte[i];
            byteBuffer.get(bArr);
            return bArr;
        }
        int iRemaining = byteBuffer.remaining();
        StringBuilder sb = new StringBuilder(90);
        sb.append("Underflow while reading length-prefixed value. Length: ");
        sb.append(i);
        sb.append(", available: ");
        sb.append(iRemaining);
        throw new IOException(sb.toString());
    }

    private static void u(int i, byte[] bArr) {
        bArr[1] = (byte) (i & 255);
        bArr[2] = (byte) ((i >>> 8) & 255);
        bArr[3] = (byte) ((i >>> 16) & 255);
        bArr[4] = (byte) (i >> 24);
    }
}
