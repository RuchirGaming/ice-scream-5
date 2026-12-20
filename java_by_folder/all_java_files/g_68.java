package com.fyber.inneractive.sdk.player.c.f.a;

import android.util.Log;
import com.fyber.inneractive.sdk.player.c.k.t;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.util.MimeTypes;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class g {
    public static final int a = t.e("ID3");
    public final a b;

    public interface a {
        boolean a(int i, int i2, int i3, int i4, int i5);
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

    public g() {
        this(null);
    }

    public g(a aVar) {
        this.b = aVar;
    }

    public static b a(com.fyber.inneractive.sdk.player.c.k.k kVar) {
        if (kVar.b() < 10) {
            Log.w("Id3Decoder", "Data too short to be an ID3 tag");
            return null;
        }
        int iG = kVar.g();
        if (iG != a) {
            Log.w("Id3Decoder", "Unexpected first three bytes of ID3 tag header: " + iG);
            return null;
        }
        int iD = kVar.d();
        kVar.d(1);
        int iD2 = kVar.d();
        int iM = kVar.m();
        if (iD == 2) {
            if ((iD2 & 64) != 0) {
                Log.w("Id3Decoder", "Skipped ID3 tag with majorVersion=2 and undefined compression scheme");
                return null;
            }
        } else if (iD == 3) {
            if ((iD2 & 64) != 0) {
                int iJ = kVar.j();
                kVar.d(iJ);
                iM -= iJ + 4;
            }
        } else {
            if (iD != 4) {
                Log.w("Id3Decoder", "Skipped ID3 tag with unsupported majorVersion=" + iD);
                return null;
            }
            if ((iD2 & 64) != 0) {
                int iM2 = kVar.m();
                kVar.d(iM2 - 4);
                iM -= iM2;
            }
            if ((iD2 & 16) != 0) {
                iM -= 10;
            }
        }
        return new b(iD, iD < 4 && (iD2 & 128) != 0, iM);
    }

    /* JADX WARN: Code duplicated, block: B:161:0x02a5 A[Catch: all -> 0x03da, UnsupportedEncodingException -> 0x03de, TRY_ENTER, TryCatch #5 {all -> 0x03da, blocks: (B:207:0x03ba, B:209:0x03d6, B:161:0x02a5, B:169:0x02e0, B:187:0x033f, B:189:0x035e, B:191:0x036c, B:198:0x037f, B:204:0x0399, B:205:0x03a9), top: B:230:0x0108 }] */
    /* JADX WARN: Code duplicated, block: B:163:0x02c5  */
    /* JADX WARN: Code duplicated, block: B:165:0x02c9  */
    /* JADX WARN: Code duplicated, block: B:169:0x02e0 A[Catch: all -> 0x03da, UnsupportedEncodingException -> 0x03de, TRY_ENTER, TRY_LEAVE, TryCatch #5 {all -> 0x03da, blocks: (B:207:0x03ba, B:209:0x03d6, B:161:0x02a5, B:169:0x02e0, B:187:0x033f, B:189:0x035e, B:191:0x036c, B:198:0x037f, B:204:0x0399, B:205:0x03a9), top: B:230:0x0108 }] */
    /* JADX WARN: Code duplicated, block: B:175:0x031d  */
    /* JADX WARN: Code duplicated, block: B:192:0x0373  */
    /* JADX WARN: Code duplicated, block: B:194:0x0377  */
    /* JADX WARN: Code duplicated, block: B:199:0x038f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:200:0x0391  */
    /* JADX WARN: Code duplicated, block: B:205:0x03a9 A[Catch: all -> 0x03da, UnsupportedEncodingException -> 0x03de, TryCatch #5 {all -> 0x03da, blocks: (B:207:0x03ba, B:209:0x03d6, B:161:0x02a5, B:169:0x02e0, B:187:0x033f, B:189:0x035e, B:191:0x036c, B:198:0x037f, B:204:0x0399, B:205:0x03a9), top: B:230:0x0108 }] */
    /* JADX WARN: Code duplicated, block: B:207:0x03ba A[Catch: all -> 0x03da, UnsupportedEncodingException -> 0x03de, TRY_LEAVE, TryCatch #5 {all -> 0x03da, blocks: (B:207:0x03ba, B:209:0x03d6, B:161:0x02a5, B:169:0x02e0, B:187:0x033f, B:189:0x035e, B:191:0x036c, B:198:0x037f, B:204:0x0399, B:205:0x03a9), top: B:230:0x0108 }] */
    /* JADX WARN: Code duplicated, block: B:99:0x0150  */
    /* JADX WARN: Instruction removed from duplicated block: B:161:0x02a5, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:169:0x02e0, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:207:0x03ba, please report this as an issue */
    public static h a(int i, com.fyber.inneractive.sdk.player.c.k.k kVar, boolean z, int i2, a aVar) throws Throwable {
        int iG;
        int i3;
        h hVar;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        int i4;
        String str;
        int i5;
        h bVar;
        byte[] bArr;
        int iA;
        String strD;
        h iVar;
        com.fyber.inneractive.sdk.player.c.k.k kVar2 = kVar;
        int iD = kVar.d();
        int iD2 = kVar.d();
        int iD3 = kVar.d();
        int iD4 = i >= 3 ? kVar.d() : 0;
        if (i == 4) {
            iG = kVar.n();
            if (!z) {
                iG = (((iG >> 24) & 255) << 21) | (iG & 255) | (((iG >> 8) & 255) << 7) | (((iG >> 16) & 255) << 14);
            }
        } else if (i == 3) {
            iG = kVar.n();
        } else {
            iG = kVar.g();
        }
        int iA2 = iG;
        int iE = i >= 3 ? kVar.e() : 0;
        if (iD == 0 && iD2 == 0 && iD3 == 0 && iD4 == 0 && iA2 == 0 && iE == 0) {
            kVar2.c(kVar2.c);
            return null;
        }
        int i6 = kVar2.b + iA2;
        if (i6 > kVar2.c) {
            Log.w("Id3Decoder", "Frame size exceeds remaining tag data");
            kVar2.c(kVar2.c);
            return null;
        }
        if (aVar != null) {
            i3 = i6;
            hVar = null;
            if (!aVar.a(i, iD, iD2, iD3, iD4)) {
                kVar2.c(i3);
                return null;
            }
        } else {
            i3 = i6;
            hVar = null;
        }
        if (i == 3) {
            int i7 = iE;
            z3 = (i7 & 128) != 0;
            boolean z7 = (i7 & 64) != 0;
            z2 = (i7 & 32) != 0;
            z5 = z7;
            z6 = false;
            z4 = z3;
        } else {
            int i8 = iE;
            if (i == 4) {
                boolean z8 = (i8 & 64) != 0;
                z4 = (i8 & 8) != 0;
                z5 = (i8 & 4) != 0;
                z6 = (i8 & 2) != 0;
                if ((i8 & 1) != 0) {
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
            h hVar2 = hVar;
            Log.w("Id3Decoder", "Skipping unsupported compressed or encrypted frame");
            kVar2.c(i3);
            return hVar2;
        }
        if (z2) {
            iA2--;
            kVar2.d(1);
        }
        if (z3) {
            iA2 -= 4;
            kVar2.d(4);
        }
        if (z6) {
            iA2 = a(kVar2, iA2);
        }
        try {
            try {
                try {
                    if (iD != 84 || iD2 != 88 || iD3 != 88 || (i != 2 && iD4 != 88)) {
                        if (iD == 84) {
                            String strA = a(i, iD, iD2, iD3, iD4);
                            if (iA2 <= 0) {
                                bVar = null;
                            } else {
                                int iD5 = kVar.d();
                                String strA2 = a(iD5);
                                int i9 = iA2 - 1;
                                byte[] bArr2 = new byte[i9];
                                kVar2.a(bArr2, 0, i9);
                                bVar = new j(strA, null, new String(bArr2, 0, a(bArr2, 0, iD5), strA2));
                            }
                        } else if (iD != 87 || iD2 != 88 || iD3 != 88 || (i != 2 && iD4 != 88)) {
                            if (iD == 87) {
                                String strA3 = a(i, iD, iD2, iD3, iD4);
                                byte[] bArr3 = new byte[iA2];
                                kVar2.a(bArr3, 0, iA2);
                                iVar = new k(strA3, null, new String(bArr3, 0, a(bArr3, 0), C.ISO88591_NAME));
                            } else if (iD != 80 || iD2 != 82 || iD3 != 73 || iD4 != 86) {
                                try {
                                    if (iD == 71 && iD2 == 69 && iD3 == 79 && (iD4 == 66 || i == 2)) {
                                        try {
                                            int iD6 = kVar.d();
                                            String strA4 = a(iD6);
                                            int i10 = iA2 - 1;
                                            byte[] bArr4 = new byte[i10];
                                            kVar2.a(bArr4, 0, i10);
                                            int iA3 = a(bArr4, 0);
                                            String str2 = new String(bArr4, 0, iA3, C.ISO88591_NAME);
                                            int i11 = iA3 + 1;
                                            int iA4 = a(bArr4, i11, iD6);
                                            i5 = i3;
                                            String str3 = new String(bArr4, i11, iA4 - i11, strA4);
                                            int iB = iA4 + b(iD6);
                                            int iA5 = a(bArr4, iB, iD6);
                                            bVar = new f(str2, str3, new String(bArr4, iB, iA5 - iB, strA4), Arrays.copyOfRange(bArr4, iA5 + b(iD6), i10));
                                            kVar2 = kVar;
                                        } catch (UnsupportedEncodingException unused) {
                                            kVar2 = kVar;
                                            i4 = i3;
                                            str = r3;
                                            try {
                                                Log.w(str, "Unsupported character encoding");
                                                kVar2.c(i4);
                                                return null;
                                            } catch (Throwable th) {
                                                th = th;
                                                kVar2.c(i4);
                                                throw th;
                                            }
                                        } catch (Throwable th2) {
                                            th = th2;
                                            kVar2 = kVar;
                                            i4 = i3;
                                            kVar2.c(i4);
                                            throw th;
                                        }
                                    } else {
                                        i5 = i3;
                                        if (i == 2) {
                                            if (iD == 80 && iD2 == 73 && iD3 == 67) {
                                                int iD7 = kVar.d();
                                                String strA5 = a(iD7);
                                                int i12 = iA2 - 1;
                                                bArr = new byte[i12];
                                                kVar.a(bArr, 0, i12);
                                                if (i == 2) {
                                                    strD = "image/" + t.d(new String(bArr, 0, 3, C.ISO88591_NAME));
                                                    if (strD.equals("image/jpg")) {
                                                        strD = MimeTypes.IMAGE_JPEG;
                                                    }
                                                    iA = 2;
                                                } else {
                                                    iA = a(bArr, 0);
                                                    strD = t.d(new String(bArr, 0, iA, C.ISO88591_NAME));
                                                    if (strD.indexOf(47) == -1) {
                                                        strD = "image/" + strD;
                                                    }
                                                }
                                                int i13 = bArr[iA + 1] & 255;
                                                int i14 = iA + 2;
                                                int iA6 = a(bArr, i14, iD7);
                                                kVar2 = kVar;
                                                bVar = new com.fyber.inneractive.sdk.player.c.f.a.a(strD, new String(bArr, i14, iA6 - i14, strA5), i13, Arrays.copyOfRange(bArr, iA6 + b(iD7), i12));
                                            } else if (iD == 67 || iD2 != 79 || iD3 != 77 || (iD4 != 77 && i != 2)) {
                                                kVar2 = kVar;
                                                if (iD != 67 && iD2 == 72 && iD3 == 65 && iD4 == 80) {
                                                    bVar = a(kVar, iA2, i, z, i2, aVar);
                                                } else if (iD != 67 && iD2 == 84 && iD3 == 79 && iD4 == 67) {
                                                    bVar = b(kVar, iA2, i, z, i2, aVar);
                                                } else {
                                                    String strA6 = a(i, iD, iD2, iD3, iD4);
                                                    byte[] bArr5 = new byte[iA2];
                                                    kVar2.a(bArr5, 0, iA2);
                                                    bVar = new com.fyber.inneractive.sdk.player.c.f.a.b(strA6, bArr5);
                                                }
                                            } else if (iA2 < 4) {
                                                kVar2 = kVar;
                                                bVar = null;
                                            } else {
                                                int iD8 = kVar.d();
                                                String strA7 = a(iD8);
                                                byte[] bArr6 = new byte[3];
                                                kVar2 = kVar;
                                                kVar2.a(bArr6, 0, 3);
                                                String str4 = new String(bArr6, 0, 3);
                                                int i15 = iA2 - 4;
                                                byte[] bArr7 = new byte[i15];
                                                kVar2.a(bArr7, 0, i15);
                                                int iA7 = a(bArr7, 0, iD8);
                                                String str5 = new String(bArr7, 0, iA7, strA7);
                                                int iB2 = iA7 + b(iD8);
                                                bVar = new e(str4, str5, iB2 < i15 ? new String(bArr7, iB2, a(bArr7, iB2, iD8) - iB2, strA7) : "");
                                            }
                                        } else if (iD == 65 && iD2 == 80 && iD3 == 73 && iD4 == 67) {
                                            int iD9 = kVar.d();
                                            String strA8 = a(iD9);
                                            int i16 = iA2 - 1;
                                            bArr = new byte[i16];
                                            kVar.a(bArr, 0, i16);
                                            if (i == 2) {
                                                strD = "image/" + t.d(new String(bArr, 0, 3, C.ISO88591_NAME));
                                                if (strD.equals("image/jpg")) {
                                                    strD = MimeTypes.IMAGE_JPEG;
                                                }
                                                iA = 2;
                                            } else {
                                                iA = a(bArr, 0);
                                                strD = t.d(new String(bArr, 0, iA, C.ISO88591_NAME));
                                                if (strD.indexOf(47) == -1) {
                                                    strD = "image/" + strD;
                                                }
                                            }
                                            int i17 = bArr[iA + 1] & 255;
                                            int i18 = iA + 2;
                                            int iA8 = a(bArr, i18, iD9);
                                            kVar2 = kVar;
                                            bVar = new com.fyber.inneractive.sdk.player.c.f.a.a(strD, new String(bArr, i18, iA8 - i18, strA8), i17, Arrays.copyOfRange(bArr, iA8 + b(iD9), i16));
                                        } else if (iD == 67) {
                                            kVar2 = kVar;
                                            if (iD != 67) {
                                                if (iD != 67) {
                                                    String strA9 = a(i, iD, iD2, iD3, iD4);
                                                    byte[] bArr8 = new byte[iA2];
                                                    kVar2.a(bArr8, 0, iA2);
                                                    bVar = new com.fyber.inneractive.sdk.player.c.f.a.b(strA9, bArr8);
                                                } else {
                                                    String strA10 = a(i, iD, iD2, iD3, iD4);
                                                    byte[] bArr9 = new byte[iA2];
                                                    kVar2.a(bArr9, 0, iA2);
                                                    bVar = new com.fyber.inneractive.sdk.player.c.f.a.b(strA10, bArr9);
                                                }
                                            } else if (iD != 67) {
                                                String strA11 = a(i, iD, iD2, iD3, iD4);
                                                byte[] bArr10 = new byte[iA2];
                                                kVar2.a(bArr10, 0, iA2);
                                                bVar = new com.fyber.inneractive.sdk.player.c.f.a.b(strA11, bArr10);
                                            } else {
                                                String strA12 = a(i, iD, iD2, iD3, iD4);
                                                byte[] bArr11 = new byte[iA2];
                                                kVar2.a(bArr11, 0, iA2);
                                                bVar = new com.fyber.inneractive.sdk.player.c.f.a.b(strA12, bArr11);
                                            }
                                        } else {
                                            kVar2 = kVar;
                                            if (iD != 67) {
                                                if (iD != 67) {
                                                    String strA13 = a(i, iD, iD2, iD3, iD4);
                                                    byte[] bArr12 = new byte[iA2];
                                                    kVar2.a(bArr12, 0, iA2);
                                                    bVar = new com.fyber.inneractive.sdk.player.c.f.a.b(strA13, bArr12);
                                                } else {
                                                    String strA14 = a(i, iD, iD2, iD3, iD4);
                                                    byte[] bArr13 = new byte[iA2];
                                                    kVar2.a(bArr13, 0, iA2);
                                                    bVar = new com.fyber.inneractive.sdk.player.c.f.a.b(strA14, bArr13);
                                                }
                                            } else if (iD != 67) {
                                                String strA15 = a(i, iD, iD2, iD3, iD4);
                                                byte[] bArr14 = new byte[iA2];
                                                kVar2.a(bArr14, 0, iA2);
                                                bVar = new com.fyber.inneractive.sdk.player.c.f.a.b(strA15, bArr14);
                                            } else {
                                                String strA16 = a(i, iD, iD2, iD3, iD4);
                                                byte[] bArr15 = new byte[iA2];
                                                kVar2.a(bArr15, 0, iA2);
                                                bVar = new com.fyber.inneractive.sdk.player.c.f.a.b(strA16, bArr15);
                                            }
                                        }
                                    }
                                } catch (UnsupportedEncodingException unused2) {
                                    kVar2 = kVar;
                                    str = r3;
                                    i4 = i5;
                                    Log.w(str, "Unsupported character encoding");
                                    kVar2.c(i4);
                                    return null;
                                } catch (Throwable th3) {
                                    th = th3;
                                    kVar2 = kVar;
                                    i4 = i5;
                                    kVar2.c(i4);
                                    throw th;
                                }
                            } else {
                                byte[] bArr16 = new byte[iA2];
                                kVar2.a(bArr16, 0, iA2);
                                int iA9 = a(bArr16, 0);
                                String str6 = new String(bArr16, 0, iA9, C.ISO88591_NAME);
                                int i19 = iA9 + 1;
                                iVar = new i(str6, i19 < iA2 ? Arrays.copyOfRange(bArr16, i19, iA2) : new byte[0]);
                            }
                            bVar = iVar;
                        } else if (iA2 <= 0) {
                            bVar = null;
                        } else {
                            int iD10 = kVar.d();
                            String strA17 = a(iD10);
                            int i20 = iA2 - 1;
                            byte[] bArr17 = new byte[i20];
                            kVar2.a(bArr17, 0, i20);
                            int iA10 = a(bArr17, 0, iD10);
                            String str7 = new String(bArr17, 0, iA10, strA17);
                            int iB3 = iA10 + b(iD10);
                            bVar = new k("WXXX", str7, iB3 < i20 ? new String(bArr17, iB3, a(bArr17, iB3) - iB3, C.ISO88591_NAME) : "");
                        }
                        if (bVar == null) {
                            str = r3;
                            try {
                                Log.w(str, "Failed to decode frame: id=" + a(i, iD, iD2, iD3, iD4) + ", frameSize=" + iA2);
                            } catch (UnsupportedEncodingException unused3) {
                                i4 = i5;
                                Log.w(str, "Unsupported character encoding");
                                kVar2.c(i4);
                                return null;
                            }
                        }
                        kVar2.c(i5);
                        return bVar;
                    }
                    if (iA2 <= 0) {
                        bVar = hVar;
                    } else {
                        int iD11 = kVar.d();
                        String strA18 = a(iD11);
                        int i21 = iA2 - 1;
                        byte[] bArr18 = new byte[i21];
                        kVar2.a(bArr18, 0, i21);
                        int iA11 = a(bArr18, 0, iD11);
                        String str8 = new String(bArr18, 0, iA11, strA18);
                        int iB4 = iA11 + b(iD11);
                        bVar = new j("TXXX", str8, iB4 < i21 ? new String(bArr18, iB4, a(bArr18, iB4, iD11) - iB4, strA18) : "");
                    }
                    i5 = i3;
                    if (bVar == null) {
                        str = r3;
                        Log.w(str, "Failed to decode frame: id=" + a(i, iD, iD2, iD3, iD4) + ", frameSize=" + iA2);
                    }
                    kVar2.c(i5);
                    return bVar;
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

    public static int a(com.fyber.inneractive.sdk.player.c.k.k kVar, int i) {
        byte[] bArr = kVar.a;
        int i2 = kVar.b;
        while (true) {
            int i3 = i2 + 1;
            if (i3 >= i) {
                return i;
            }
            if ((bArr[i2] & 255) == 255 && bArr[i3] == 0) {
                System.arraycopy(bArr, i2 + 2, bArr, i3, (i - i2) - 2);
                i--;
            }
            i2 = i3;
        }
    }

    private static String a(int i, int i2, int i3, int i4, int i5) {
        return i == 2 ? String.format(Locale.US, "%c%c%c", Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4)) : String.format(Locale.US, "%c%c%c%c", Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5));
    }

    private static int a(byte[] bArr, int i, int i2) {
        int iA = a(bArr, i);
        if (i2 == 0 || i2 == 3) {
            return iA;
        }
        while (iA < bArr.length - 1) {
            if (iA % 2 == 0 && bArr[iA + 1] == 0) {
                return iA;
            }
            iA = a(bArr, iA + 1);
        }
        return bArr.length;
    }

    private static int a(byte[] bArr, int i) {
        while (i < bArr.length) {
            if (bArr[i] == 0) {
                return i;
            }
            i++;
        }
        return bArr.length;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final class b {
        public final int a;
        public final boolean b;
        public final int c;

        public b(int i, boolean z, int i2) {
            this.a = i;
            this.b = z;
            this.c = i2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0076 A[PHI: r3
      0x0076: PHI (r3v13 boolean) = (r3v5 boolean), (r3v16 boolean) binds: [B:39:0x0083, B:31:0x0074] A[DONT_GENERATE, DONT_INLINE]] */
    public static boolean a(com.fyber.inneractive.sdk.player.c.k.k kVar, int i, int i2, boolean z) {
        int iG;
        long jG;
        int iE;
        boolean z2;
        boolean z3;
        int i3 = kVar.b;
        while (true) {
            try {
                if (kVar.b() < i2) {
                    kVar.c(i3);
                    return true;
                }
                if (i >= 3) {
                    iG = kVar.j();
                    jG = kVar.h();
                    iE = kVar.e();
                } else {
                    iG = kVar.g();
                    jG = kVar.g();
                    iE = 0;
                }
                if (iG == 0 && jG == 0 && iE == 0) {
                    kVar.c(i3);
                    return true;
                }
                if (i == 4 && !z) {
                    if ((8421504 & jG) != 0) {
                        kVar.c(i3);
                        return false;
                    }
                    jG = (((jG >> 24) & 255) << 21) | (jG & 255) | (((jG >> 8) & 255) << 7) | (((jG >> 16) & 255) << 14);
                }
                if (i == 4) {
                    z2 = (iE & 64) != 0;
                    if ((iE & 1) != 0) {
                    }
                } else {
                    if (i == 3) {
                        z2 = (iE & 32) != 0;
                        z3 = (iE & 128) != 0;
                    } else {
                        z2 = false;
                    }
                }
                int i4 = z2 ? 1 : 0;
                if (z3) {
                    i4 += 4;
                }
                if (jG < i4) {
                    kVar.c(i3);
                    return false;
                }
                if (kVar.b() >= jG) {
                    kVar.d((int) jG);
                } else {
                    kVar.c(i3);
                    return false;
                }
            } catch (Throwable th) {
                kVar.c(i3);
                throw th;
            }
        }
    }

    private static c a(com.fyber.inneractive.sdk.player.c.k.k kVar, int i, int i2, boolean z, int i3, a aVar) throws Throwable {
        int i4 = kVar.b;
        int iA = a(kVar.a, i4);
        String str = new String(kVar.a, i4, iA - i4, C.ISO88591_NAME);
        kVar.c(iA + 1);
        int iJ = kVar.j();
        int iJ2 = kVar.j();
        long jH = kVar.h();
        long j = jH == 4294967295L ? -1L : jH;
        long jH2 = kVar.h();
        long j2 = jH2 == 4294967295L ? -1L : jH2;
        ArrayList arrayList = new ArrayList();
        int i5 = i4 + i;
        while (kVar.b < i5) {
            h hVarA = a(i2, kVar, z, i3, aVar);
            if (hVarA != null) {
                arrayList.add(hVarA);
            }
        }
        h[] hVarArr = new h[arrayList.size()];
        arrayList.toArray(hVarArr);
        return new c(str, iJ, iJ2, j, j2, hVarArr);
    }

    private static d b(com.fyber.inneractive.sdk.player.c.k.k kVar, int i, int i2, boolean z, int i3, a aVar) throws Throwable {
        int i4 = kVar.b;
        int iA = a(kVar.a, i4);
        String str = new String(kVar.a, i4, iA - i4, C.ISO88591_NAME);
        kVar.c(iA + 1);
        int iD = kVar.d();
        boolean z2 = (iD & 2) != 0;
        boolean z3 = (iD & 1) != 0;
        int iD2 = kVar.d();
        String[] strArr = new String[iD2];
        for (int i5 = 0; i5 < iD2; i5++) {
            int i6 = kVar.b;
            int iA2 = a(kVar.a, i6);
            strArr[i5] = new String(kVar.a, i6, iA2 - i6, C.ISO88591_NAME);
            kVar.c(iA2 + 1);
        }
        ArrayList arrayList = new ArrayList();
        int i7 = i4 + i;
        while (kVar.b < i7) {
            h hVarA = a(i2, kVar, z, i3, aVar);
            if (hVarA != null) {
                arrayList.add(hVarA);
            }
        }
        h[] hVarArr = new h[arrayList.size()];
        arrayList.toArray(hVarArr);
        return new d(str, z2, z3, strArr, hVarArr);
    }
}
