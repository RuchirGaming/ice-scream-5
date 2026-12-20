package com.yandex.mobile.ads.impl;

import android.os.Parcelable;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.util.MimeTypes;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class sr implements ry {
    public static final a a = new a() { // from class: com.yandex.mobile.ads.impl.-$$Lambda$sr$THqQJuPLUimCdlV77-y87R2Xe9w
        @Override // com.yandex.mobile.ads.impl.sr.a
        public final boolean evaluate(int i, int i2, int i3, int i4, int i5) {
            return sr.b(i, i2, i3, i4, i5);
        }
    };
    private final a b;

    public interface a {
        boolean evaluate(int i, int i2, int i3, int i4, int i5);
    }

    private static String a(int i) {
        if (i == 1) {
            return C.UTF16_NAME;
        }
        if (i != 2) {
            return i != 3 ? C.ISO88591_NAME : C.UTF8_NAME;
        }
        return "UTF-16BE";
    }

    private static int b(int i) {
        return (i == 0 || i == 3) ? 1 : 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean b(int i, int i2, int i3, int i4, int i5) {
        return false;
    }

    public sr() {
        this(null);
    }

    public sr(a aVar) {
        this.b = aVar;
    }

    @Override // com.yandex.mobile.ads.impl.ry
    public final rx a(sa saVar) {
        ByteBuffer byteBuffer = (ByteBuffer) xu.b(saVar.b);
        return a(byteBuffer.array(), byteBuffer.limit());
    }

    public final rx a(byte[] bArr, int i) throws Throwable {
        ArrayList arrayList = new ArrayList();
        yk ykVar = new yk(bArr, i);
        b bVarA = a(ykVar);
        if (bVarA == null) {
            return null;
        }
        int iD = ykVar.d();
        int i2 = bVarA.a == 2 ? 6 : 10;
        int iB = bVarA.c;
        if (bVarA.b) {
            iB = b(ykVar, bVarA.c);
        }
        ykVar.b(iD + iB);
        boolean z = false;
        if (!a(ykVar, bVarA.a, i2, false)) {
            if (bVarA.a != 4 || !a(ykVar, 4, i2, true)) {
                ye.c("Id3Decoder", "Failed to validate ID3 tag with majorVersion=" + bVarA.a);
                return null;
            }
            z = true;
        }
        while (ykVar.b() >= i2) {
            ss ssVarA = a(bVarA.a, ykVar, z, i2, this.b);
            if (ssVarA != null) {
                arrayList.add(ssVarA);
            }
        }
        return new rx(arrayList);
    }

    private static b a(yk ykVar) {
        if (ykVar.b() < 10) {
            ye.c("Id3Decoder", "Data too short to be an ID3 tag");
            return null;
        }
        int iK = ykVar.k();
        boolean z = false;
        if (iK != 4801587) {
            ye.c("Id3Decoder", "Unexpected first three bytes of ID3 tag header: 0x" + String.format("%06X", Integer.valueOf(iK)));
            return null;
        }
        int iG = ykVar.g();
        ykVar.d(1);
        int iG2 = ykVar.g();
        int iT = ykVar.t();
        if (iG == 2) {
            if ((iG2 & 64) != 0) {
                ye.c("Id3Decoder", "Skipped ID3 tag with majorVersion=2 and undefined compression scheme");
                return null;
            }
        } else if (iG == 3) {
            if ((iG2 & 64) != 0) {
                int iO = ykVar.o();
                ykVar.d(iO);
                iT -= iO + 4;
            }
        } else {
            if (iG != 4) {
                ye.c("Id3Decoder", "Skipped ID3 tag with unsupported majorVersion=".concat(String.valueOf(iG)));
                return null;
            }
            if ((iG2 & 64) != 0) {
                int iT2 = ykVar.t();
                ykVar.d(iT2 - 4);
                iT -= iT2;
            }
            if ((iG2 & 16) != 0) {
                iT -= 10;
            }
        }
        if (iG < 4 && (iG2 & 128) != 0) {
            z = true;
        }
        return new b(iG, z, iT);
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0078 A[PHI: r3
      0x0078: PHI (r3v13 boolean) = (r3v5 boolean), (r3v16 boolean) binds: [B:39:0x0085, B:31:0x0076] A[DONT_GENERATE, DONT_INLINE]] */
    private static boolean a(yk ykVar, int i, int i2, boolean z) {
        int iK;
        long jK;
        int iH;
        boolean z2;
        boolean z3;
        int iD = ykVar.d();
        while (true) {
            try {
                if (ykVar.b() < i2) {
                    ykVar.c(iD);
                    return true;
                }
                if (i >= 3) {
                    iK = ykVar.o();
                    jK = ykVar.m();
                    iH = ykVar.h();
                } else {
                    iK = ykVar.k();
                    jK = ykVar.k();
                    iH = 0;
                }
                if (iK == 0 && jK == 0 && iH == 0) {
                    ykVar.c(iD);
                    return true;
                }
                if (i == 4 && !z) {
                    if ((8421504 & jK) != 0) {
                        ykVar.c(iD);
                        return false;
                    }
                    jK = (((jK >> 24) & 255) << 21) | (jK & 255) | (((jK >> 8) & 255) << 7) | (((jK >> 16) & 255) << 14);
                }
                if (i == 4) {
                    z2 = (iH & 64) != 0;
                    if ((iH & 1) != 0) {
                    }
                } else {
                    if (i == 3) {
                        z2 = (iH & 32) != 0;
                        z3 = (iH & 128) != 0;
                    } else {
                        z2 = false;
                    }
                }
                int i3 = z2 ? 1 : 0;
                if (z3) {
                    i3 += 4;
                }
                if (jK < i3) {
                    ykVar.c(iD);
                    return false;
                }
                if (ykVar.b() >= jK) {
                    ykVar.d((int) jK);
                } else {
                    ykVar.c(iD);
                    return false;
                }
            } catch (Throwable th) {
                ykVar.c(iD);
                throw th;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:91:0x011a  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [com.yandex.mobile.ads.impl.ss] */
    /* JADX WARN: Type inference failed for: r5v16 */
    /* JADX WARN: Type inference failed for: r5v17 */
    /* JADX WARN: Type inference failed for: r5v29, types: [com.yandex.mobile.ads.impl.ss] */
    /* JADX WARN: Type inference failed for: r5v40 */
    /* JADX WARN: Type inference failed for: r5v41 */
    /* JADX WARN: Type inference failed for: r5v42 */
    /* JADX WARN: Type inference failed for: r5v43 */
    /* JADX WARN: Type inference failed for: r5v44 */
    /* JADX WARN: Type inference failed for: r5v45 */
    private static ss a(int i, yk ykVar, boolean z, int i2, a aVar) throws Throwable {
        int iK;
        int i3;
        String str;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        int i4;
        String str2;
        int i5;
        ?? spVar;
        int iB;
        String strD;
        Parcelable svVar;
        Object sqVar;
        yk ykVar2 = ykVar;
        int iG = ykVar.g();
        int iG2 = ykVar.g();
        int iG3 = ykVar.g();
        int iG4 = i >= 3 ? ykVar.g() : 0;
        if (i == 4) {
            iK = ykVar.u();
            if (!z) {
                iK = (((iK >> 24) & 255) << 21) | (iK & 255) | (((iK >> 8) & 255) << 7) | (((iK >> 16) & 255) << 14);
            }
        } else if (i == 3) {
            iK = ykVar.u();
        } else {
            iK = ykVar.k();
        }
        int iB2 = iK;
        int iH = i >= 3 ? ykVar.h() : 0;
        if (iG == 0 && iG2 == 0 && iG3 == 0 && iG4 == 0 && iB2 == 0 && iH == 0) {
            ykVar2.c(ykVar.c());
            return null;
        }
        int iD = ykVar.d() + iB2;
        if (iD > ykVar.c()) {
            ye.c("Id3Decoder", "Frame size exceeds remaining tag data");
            ykVar2.c(ykVar.c());
            return null;
        }
        if (aVar != null) {
            i3 = iD;
            str = null;
            if (!aVar.evaluate(i, iG, iG2, iG3, iG4)) {
                ykVar2.c(i3);
                return null;
            }
        } else {
            i3 = iD;
            str = null;
        }
        if (i == 3) {
            int i6 = iH;
            z3 = (i6 & 128) != 0;
            boolean z7 = (i6 & 64) != 0;
            z2 = (i6 & 32) != 0;
            z5 = z7;
            z6 = false;
            z4 = z3;
        } else {
            int i7 = iH;
            if (i == 4) {
                boolean z8 = (i7 & 64) != 0;
                z4 = (i7 & 8) != 0;
                z5 = (i7 & 4) != 0;
                z6 = (i7 & 2) != 0;
                if ((i7 & 1) != 0) {
                    z2 = z8;
                    z3 = true;
                } else {
                    z2 = z8;
                    z3 = false;
                }
            } else {
                z2 = false;
                z3 = false;
                z4 = false;
                z5 = false;
                z6 = false;
            }
        }
        if (z4 || z5) {
            ?? r0 = str;
            ye.c("Id3Decoder", "Skipping unsupported compressed or encrypted frame");
            ykVar2.c(i3);
            return r0;
        }
        if (z2) {
            iB2--;
            ykVar2.d(1);
        }
        if (z3) {
            iB2 -= 4;
            ykVar2.d(4);
        }
        if (z6) {
            iB2 = b(ykVar2, iB2);
        }
        try {
            try {
                try {
                    if (iG == 84 && iG2 == 88 && iG3 == 88 && (i == 2 || iG4 == 88)) {
                        if (iB2 <= 0) {
                            sqVar = str;
                        } else {
                            int iG5 = ykVar.g();
                            String strA = a(iG5);
                            int i8 = iB2 - 1;
                            byte[] bArr = new byte[i8];
                            ykVar2.a(bArr, 0, i8);
                            int iA = a(bArr, 0, iG5);
                            String str3 = new String(bArr, 0, iA, strA);
                            int iB3 = iA + b(iG5);
                            sqVar = new sw("TXXX", str3, a(bArr, iB3, a(bArr, iB3, iG5), strA));
                        }
                        i5 = i3;
                        spVar = sqVar;
                    } else if (iG == 84) {
                        String strA2 = a(i, iG, iG2, iG3, iG4);
                        if (iB2 <= 0) {
                            sqVar = str;
                        } else {
                            int iG6 = ykVar.g();
                            String strA3 = a(iG6);
                            int i9 = iB2 - 1;
                            byte[] bArr2 = new byte[i9];
                            ykVar2.a(bArr2, 0, i9);
                            sqVar = new sw(strA2, str, new String(bArr2, 0, a(bArr2, 0, iG6), strA3));
                        }
                        i5 = i3;
                        spVar = sqVar;
                    } else {
                        if (iG != 87 || iG2 != 88 || iG3 != 88 || (i != 2 && iG4 != 88)) {
                            if (iG == 87) {
                                String strA4 = a(i, iG, iG2, iG3, iG4);
                                byte[] bArr3 = new byte[iB2];
                                ykVar2.a(bArr3, 0, iB2);
                                svVar = new sx(strA4, str, new String(bArr3, 0, b(bArr3, 0), C.ISO88591_NAME));
                            } else if (iG == 80 && iG2 == 82 && iG3 == 73 && iG4 == 86) {
                                byte[] bArr4 = new byte[iB2];
                                ykVar2.a(bArr4, 0, iB2);
                                int iB4 = b(bArr4, 0);
                                svVar = new sv(new String(bArr4, 0, iB4, C.ISO88591_NAME), b(bArr4, iB4 + 1, iB2));
                            } else if (iG != 71 || iG2 != 69 || iG3 != 79 || (iG4 != 66 && i != 2)) {
                                try {
                                    if (i != 2 ? !(iG == 65 && iG2 == 80 && iG3 == 73 && iG4 == 67) : !(iG == 80 && iG2 == 73 && iG3 == 67)) {
                                        i5 = i3;
                                        if (iG != 67 || iG2 != 79 || iG3 != 77 || (iG4 != 77 && i != 2)) {
                                            ykVar2 = ykVar;
                                            if (iG == 67 && iG2 == 72 && iG3 == 65 && iG4 == 80) {
                                                spVar = a(ykVar, iB2, i, z, i2, aVar);
                                            } else if (iG == 67 && iG2 == 84 && iG3 == 79 && iG4 == 67) {
                                                spVar = b(ykVar, iB2, i, z, i2, aVar);
                                            } else if (iG == 77 && iG2 == 76 && iG3 == 76 && iG4 == 84) {
                                                spVar = a(ykVar2, iB2);
                                            } else {
                                                String strA5 = a(i, iG, iG2, iG3, iG4);
                                                byte[] bArr5 = new byte[iB2];
                                                ykVar2.a(bArr5, 0, iB2);
                                                spVar = new sm(strA5, bArr5);
                                            }
                                        } else if (iB2 < 4) {
                                            ykVar2 = ykVar;
                                            spVar = 0;
                                        } else {
                                            int iG7 = ykVar.g();
                                            String strA6 = a(iG7);
                                            byte[] bArr6 = new byte[3];
                                            ykVar2 = ykVar;
                                            ykVar2.a(bArr6, 0, 3);
                                            String str4 = new String(bArr6, 0, 3);
                                            int i10 = iB2 - 4;
                                            byte[] bArr7 = new byte[i10];
                                            ykVar2.a(bArr7, 0, i10);
                                            int iA2 = a(bArr7, 0, iG7);
                                            String str5 = new String(bArr7, 0, iA2, strA6);
                                            int iB5 = iA2 + b(iG7);
                                            spVar = new sp(str4, str5, a(bArr7, iB5, a(bArr7, iB5, iG7), strA6));
                                        }
                                    } else {
                                        try {
                                            int iG8 = ykVar.g();
                                            String strA7 = a(iG8);
                                            int i11 = iB2 - 1;
                                            byte[] bArr8 = new byte[i11];
                                            ykVar2.a(bArr8, 0, i11);
                                            if (i == 2) {
                                                StringBuilder sb = new StringBuilder("image/");
                                                i5 = i3;
                                                sb.append(yw.d(new String(bArr8, 0, 3, C.ISO88591_NAME)));
                                                strD = sb.toString();
                                                if ("image/jpg".equals(strD)) {
                                                    strD = MimeTypes.IMAGE_JPEG;
                                                }
                                                iB = 2;
                                            } else {
                                                i5 = i3;
                                                iB = b(bArr8, 0);
                                                strD = yw.d(new String(bArr8, 0, iB, C.ISO88591_NAME));
                                                if (strD.indexOf(47) == -1) {
                                                    strD = "image/".concat(String.valueOf(strD));
                                                }
                                            }
                                            int i12 = bArr8[iB + 1] & 255;
                                            int i13 = iB + 2;
                                            int iA3 = a(bArr8, i13, iG8);
                                            ykVar2 = ykVar;
                                            spVar = new sl(strD, new String(bArr8, i13, iA3 - i13, strA7), i12, b(bArr8, iA3 + b(iG8), i11));
                                        } catch (UnsupportedEncodingException unused) {
                                            ykVar2 = ykVar;
                                            i4 = i3;
                                            str2 = r3;
                                            try {
                                                ye.c(str2, "Unsupported character encoding");
                                                ykVar2.c(i4);
                                                return null;
                                            } catch (Throwable th) {
                                                th = th;
                                                ykVar2.c(i4);
                                                throw th;
                                            }
                                        } catch (Throwable th2) {
                                            th = th2;
                                            ykVar2 = ykVar;
                                            i4 = i3;
                                            ykVar2.c(i4);
                                            throw th;
                                        }
                                    }
                                } catch (UnsupportedEncodingException unused2) {
                                    ykVar2 = ykVar;
                                    str2 = r3;
                                    i4 = i5;
                                    ye.c(str2, "Unsupported character encoding");
                                    ykVar2.c(i4);
                                    return null;
                                } catch (Throwable th3) {
                                    th = th3;
                                    ykVar2 = ykVar;
                                    i4 = i5;
                                    ykVar2.c(i4);
                                    throw th;
                                }
                            } else {
                                int iG9 = ykVar.g();
                                String strA8 = a(iG9);
                                int i14 = iB2 - 1;
                                byte[] bArr9 = new byte[i14];
                                ykVar2.a(bArr9, 0, i14);
                                int iB6 = b(bArr9, 0);
                                String str6 = new String(bArr9, 0, iB6, C.ISO88591_NAME);
                                int i15 = iB6 + 1;
                                int iA4 = a(bArr9, i15, iG9);
                                String strA9 = a(bArr9, i15, iA4, strA8);
                                int iB7 = iA4 + b(iG9);
                                int iA5 = a(bArr9, iB7, iG9);
                                sqVar = new sq(str6, strA9, a(bArr9, iB7, iA5, strA8), b(bArr9, iA5 + b(iG9), i14));
                            }
                            sqVar = svVar;
                        } else if (iB2 <= 0) {
                            sqVar = str;
                        } else {
                            int iG10 = ykVar.g();
                            String strA10 = a(iG10);
                            int i16 = iB2 - 1;
                            byte[] bArr10 = new byte[i16];
                            ykVar2.a(bArr10, 0, i16);
                            int iA6 = a(bArr10, 0, iG10);
                            String str7 = new String(bArr10, 0, iA6, strA10);
                            int iB8 = iA6 + b(iG10);
                            sqVar = new sx("WXXX", str7, a(bArr10, iB8, b(bArr10, iB8), C.ISO88591_NAME));
                        }
                        i5 = i3;
                        spVar = sqVar;
                    }
                    if (spVar == 0) {
                        str2 = r3;
                        try {
                            ye.c(str2, "Failed to decode frame: id=" + a(i, iG, iG2, iG3, iG4) + ", frameSize=" + iB2);
                        } catch (UnsupportedEncodingException unused3) {
                            i4 = i5;
                            ye.c(str2, "Unsupported character encoding");
                            ykVar2.c(i4);
                            return null;
                        }
                    }
                    ykVar2.c(i5);
                    return spVar;
                } catch (Throwable th4) {
                    th = th4;
                }
            } catch (UnsupportedEncodingException unused4) {
            }
        } catch (UnsupportedEncodingException unused5) {
        } catch (Throwable th5) {
            th = th5;
        }
    }

    private static sn a(yk ykVar, int i, int i2, boolean z, int i3, a aVar) throws Throwable {
        int iD = ykVar.d();
        int iB = b(ykVar.a, iD);
        String str = new String(ykVar.a, iD, iB - iD, C.ISO88591_NAME);
        ykVar.c(iB + 1);
        int iO = ykVar.o();
        int iO2 = ykVar.o();
        long jM = ykVar.m();
        long j = jM == 4294967295L ? -1L : jM;
        long jM2 = ykVar.m();
        long j2 = jM2 == 4294967295L ? -1L : jM2;
        ArrayList arrayList = new ArrayList();
        int i4 = iD + i;
        while (ykVar.d() < i4) {
            ss ssVarA = a(i2, ykVar, z, i3, aVar);
            if (ssVarA != null) {
                arrayList.add(ssVarA);
            }
        }
        ss[] ssVarArr = new ss[arrayList.size()];
        arrayList.toArray(ssVarArr);
        return new sn(str, iO, iO2, j, j2, ssVarArr);
    }

    private static so b(yk ykVar, int i, int i2, boolean z, int i3, a aVar) throws Throwable {
        int iD = ykVar.d();
        int iB = b(ykVar.a, iD);
        String str = new String(ykVar.a, iD, iB - iD, C.ISO88591_NAME);
        ykVar.c(iB + 1);
        int iG = ykVar.g();
        boolean z2 = (iG & 2) != 0;
        boolean z3 = (iG & 1) != 0;
        int iG2 = ykVar.g();
        String[] strArr = new String[iG2];
        for (int i4 = 0; i4 < iG2; i4++) {
            int iD2 = ykVar.d();
            int iB2 = b(ykVar.a, iD2);
            strArr[i4] = new String(ykVar.a, iD2, iB2 - iD2, C.ISO88591_NAME);
            ykVar.c(iB2 + 1);
        }
        ArrayList arrayList = new ArrayList();
        int i5 = iD + i;
        while (ykVar.d() < i5) {
            ss ssVarA = a(i2, ykVar, z, i3, aVar);
            if (ssVarA != null) {
                arrayList.add(ssVarA);
            }
        }
        ss[] ssVarArr = new ss[arrayList.size()];
        arrayList.toArray(ssVarArr);
        return new so(str, z2, z3, strArr, ssVarArr);
    }

    private static su a(yk ykVar, int i) {
        int iH = ykVar.h();
        int iK = ykVar.k();
        int iK2 = ykVar.k();
        int iG = ykVar.g();
        int iG2 = ykVar.g();
        yj yjVar = new yj();
        yjVar.a(ykVar.a, ykVar.c());
        yjVar.a(ykVar.d() * 8);
        int i2 = ((i - 10) * 8) / (iG + iG2);
        int[] iArr = new int[i2];
        int[] iArr2 = new int[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            int iC = yjVar.c(iG);
            int iC2 = yjVar.c(iG2);
            iArr[i3] = iC;
            iArr2[i3] = iC2;
        }
        return new su(iH, iK, iK2, iArr, iArr2);
    }

    private static int b(yk ykVar, int i) {
        byte[] bArr = ykVar.a;
        int iD = ykVar.d();
        int i2 = iD;
        while (true) {
            int i3 = i2 + 1;
            if (i3 >= iD + i) {
                return i;
            }
            if ((bArr[i2] & 255) == 255 && bArr[i3] == 0) {
                System.arraycopy(bArr, i2 + 2, bArr, i3, (i - (i2 - iD)) - 2);
                i--;
            }
            i2 = i3;
        }
    }

    private static String a(int i, int i2, int i3, int i4, int i5) {
        return i == 2 ? String.format(Locale.US, "%c%c%c", Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4)) : String.format(Locale.US, "%c%c%c%c", Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5));
    }

    private static int a(byte[] bArr, int i, int i2) {
        int iB = b(bArr, i);
        if (i2 == 0 || i2 == 3) {
            return iB;
        }
        while (iB < bArr.length - 1) {
            if (iB % 2 == 0 && bArr[iB + 1] == 0) {
                return iB;
            }
            iB = b(bArr, iB + 1);
        }
        return bArr.length;
    }

    private static int b(byte[] bArr, int i) {
        while (i < bArr.length) {
            if (bArr[i] == 0) {
                return i;
            }
            i++;
        }
        return bArr.length;
    }

    private static byte[] b(byte[] bArr, int i, int i2) {
        if (i2 <= i) {
            return yw.f;
        }
        return Arrays.copyOfRange(bArr, i, i2);
    }

    private static String a(byte[] bArr, int i, int i2, String str) throws UnsupportedEncodingException {
        return (i2 <= i || i2 > bArr.length) ? "" : new String(bArr, i, i2 - i, str);
    }

    private static final class b {
        private final int a;
        private final boolean b;
        private final int c;

        public b(int i, boolean z, int i2) {
            this.a = i;
            this.b = z;
            this.c = i2;
        }
    }
}
