package com.yandex.mobile.ads.impl;

import com.google.android.exoplayer2.audio.AacUtil;
import com.google.android.exoplayer2.audio.OpusUtil;
import com.google.android.exoplayer2.extractor.ts.PsExtractor;
import com.google.android.exoplayer2.util.MimeTypes;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class ma {
    private static final int[] a = {1, 2, 3, 6};
    private static final int[] b = {OpusUtil.SAMPLE_RATE, 44100, 32000};
    private static final int[] c = {24000, 22050, AacUtil.AAC_HE_V1_MAX_RATE_BYTES_PER_SECOND};
    private static final int[] d = {2, 1, 2, 3, 3, 4, 4, 5};
    private static final int[] e = {32, 40, 48, 56, 64, 80, 96, 112, 128, 160, PsExtractor.AUDIO_STREAM, 224, 256, 320, 384, 448, 512, 576, 640};
    private static final int[] f = {69, 87, 104, 121, 139, 174, 208, 243, 278, 348, 417, 487, 557, 696, 835, 975, 1114, 1253, 1393};

    public static final class a {
        public final String a;
        public final int b;
        public final int c;
        public final int d;
        public final int e;
        public final int f;

        /* synthetic */ a(String str, int i, int i2, int i3, int i4, int i5, byte b) {
            this(str, i, i2, i3, i4, i5);
        }

        private a(String str, int i, int i2, int i3, int i4, int i5) {
            this.a = str;
            this.b = i;
            this.d = i2;
            this.c = i3;
            this.e = i4;
            this.f = i5;
        }
    }

    public static le a(yk ykVar, String str, String str2, nk nkVar) {
        int i = b[(ykVar.g() & PsExtractor.AUDIO_STREAM) >> 6];
        int iG = ykVar.g();
        int i2 = d[(iG & 56) >> 3];
        if ((iG & 4) != 0) {
            i2++;
        }
        return le.a(str, MimeTypes.AUDIO_AC3, -1, -1, i2, i, null, nkVar, str2);
    }

    public static le b(yk ykVar, String str, String str2, nk nkVar) {
        ykVar.d(2);
        int i = b[(ykVar.g() & PsExtractor.AUDIO_STREAM) >> 6];
        int iG = ykVar.g();
        int i2 = d[(iG & 14) >> 1];
        if ((iG & 1) != 0) {
            i2++;
        }
        if (((ykVar.g() & 30) >> 1) > 0 && (2 & ykVar.g()) != 0) {
            i2 += 2;
        }
        return le.a(str, (ykVar.b() <= 0 || (ykVar.g() & 1) == 0) ? MimeTypes.AUDIO_E_AC3 : MimeTypes.AUDIO_E_AC3_JOC, -1, -1, i2, i, null, nkVar, str2);
    }

    public static a a(yj yjVar) {
        String str;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int iC;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int iB = yjVar.b();
        yjVar.b(40);
        boolean z = yjVar.c(5) > 10;
        yjVar.a(iB);
        int i11 = -1;
        if (z) {
            yjVar.b(16);
            int iC2 = yjVar.c(2);
            if (iC2 == 0) {
                i11 = 0;
            } else if (iC2 == 1) {
                i11 = 1;
            } else if (iC2 == 2) {
                i11 = 2;
            }
            yjVar.b(3);
            int iC3 = (yjVar.c(11) + 1) * 2;
            int iC4 = yjVar.c(2);
            if (iC4 == 3) {
                i7 = c[yjVar.c(2)];
                iC = 3;
                i6 = 6;
            } else {
                iC = yjVar.c(2);
                i6 = a[iC];
                i7 = b[iC4];
            }
            int i12 = i6 * 256;
            int iC5 = yjVar.c(3);
            boolean zE = yjVar.e();
            int i13 = d[iC5] + (zE ? 1 : 0);
            yjVar.b(10);
            if (yjVar.e()) {
                yjVar.b(8);
            }
            if (iC5 == 0) {
                yjVar.b(5);
                if (yjVar.e()) {
                    yjVar.b(8);
                }
            }
            if (i11 == 1 && yjVar.e()) {
                yjVar.b(16);
            }
            if (yjVar.e()) {
                if (iC5 > 2) {
                    yjVar.b(2);
                }
                if ((iC5 & 1) == 0 || iC5 <= 2) {
                    i9 = 6;
                } else {
                    i9 = 6;
                    yjVar.b(6);
                }
                if ((iC5 & 4) != 0) {
                    yjVar.b(i9);
                }
                if (zE && yjVar.e()) {
                    yjVar.b(5);
                }
                if (i11 == 0) {
                    if (yjVar.e()) {
                        i10 = 6;
                        yjVar.b(6);
                    } else {
                        i10 = 6;
                    }
                    if (iC5 == 0 && yjVar.e()) {
                        yjVar.b(i10);
                    }
                    if (yjVar.e()) {
                        yjVar.b(i10);
                    }
                    int iC6 = yjVar.c(2);
                    if (iC6 == 1) {
                        yjVar.b(5);
                    } else if (iC6 == 2) {
                        yjVar.b(12);
                    } else if (iC6 == 3) {
                        int iC7 = yjVar.c(5);
                        if (yjVar.e()) {
                            yjVar.b(5);
                            if (yjVar.e()) {
                                yjVar.b(4);
                            }
                            if (yjVar.e()) {
                                yjVar.b(4);
                            }
                            if (yjVar.e()) {
                                yjVar.b(4);
                            }
                            if (yjVar.e()) {
                                yjVar.b(4);
                            }
                            if (yjVar.e()) {
                                yjVar.b(4);
                            }
                            if (yjVar.e()) {
                                yjVar.b(4);
                            }
                            if (yjVar.e()) {
                                yjVar.b(4);
                            }
                            if (yjVar.e()) {
                                if (yjVar.e()) {
                                    yjVar.b(4);
                                }
                                if (yjVar.e()) {
                                    yjVar.b(4);
                                }
                            }
                        }
                        if (yjVar.e()) {
                            yjVar.b(5);
                            if (yjVar.e()) {
                                yjVar.b(7);
                                if (yjVar.e()) {
                                    yjVar.b(8);
                                }
                            }
                        }
                        yjVar.b((iC7 + 2) * 8);
                        yjVar.f();
                    }
                    if (iC5 < 2) {
                        if (yjVar.e()) {
                            yjVar.b(14);
                        }
                        if (iC5 == 0 && yjVar.e()) {
                            yjVar.b(14);
                        }
                    }
                    if (yjVar.e()) {
                        if (iC == 0) {
                            yjVar.b(5);
                        } else {
                            for (int i14 = 0; i14 < i6; i14++) {
                                if (yjVar.e()) {
                                    yjVar.b(5);
                                }
                            }
                        }
                    }
                }
            }
            if (yjVar.e()) {
                yjVar.b(5);
                if (iC5 == 2) {
                    yjVar.b(4);
                }
                if (iC5 >= 6) {
                    yjVar.b(2);
                }
                if (yjVar.e()) {
                    yjVar.b(8);
                }
                if (iC5 == 0 && yjVar.e()) {
                    yjVar.b(8);
                }
                if (iC4 < 3) {
                    yjVar.d();
                }
            }
            if (i11 == 0 && iC != 3) {
                yjVar.d();
            }
            if (i11 == 2 && (iC == 3 || yjVar.e())) {
                i8 = 6;
                yjVar.b(6);
            } else {
                i8 = 6;
            }
            str = (yjVar.e() && yjVar.c(i8) == 1 && yjVar.c(8) == 1) ? MimeTypes.AUDIO_E_AC3_JOC : MimeTypes.AUDIO_E_AC3;
            i4 = i11;
            i5 = i12;
            i = iC3;
            i2 = i7;
            i3 = i13;
        } else {
            yjVar.b(32);
            int iC8 = yjVar.c(2);
            String str2 = iC8 == 3 ? null : MimeTypes.AUDIO_AC3;
            int iA = a(iC8, yjVar.c(6));
            yjVar.b(8);
            int iC9 = yjVar.c(3);
            if ((iC9 & 1) != 0 && iC9 != 1) {
                yjVar.b(2);
            }
            if ((iC9 & 4) != 0) {
                yjVar.b(2);
            }
            if (iC9 == 2) {
                yjVar.b(2);
            }
            int[] iArr = b;
            str = str2;
            i = iA;
            i2 = iC8 < iArr.length ? iArr[iC8] : -1;
            i3 = d[iC9] + (yjVar.e() ? 1 : 0);
            i4 = -1;
            i5 = 1536;
        }
        return new a(str, i4, i3, i2, i, i5, (byte) 0);
    }

    public static int a(byte[] bArr) {
        if (bArr.length < 6) {
            return -1;
        }
        if (((bArr[5] & 248) >> 3) > 10) {
            return (((bArr[3] & 255) | ((bArr[2] & 7) << 8)) + 1) * 2;
        }
        return a((bArr[4] & 192) >> 6, bArr[4] & 63);
    }

    public static int a(ByteBuffer byteBuffer) {
        if (((byteBuffer.get(byteBuffer.position() + 5) & 248) >> 3) > 10) {
            return a[((byteBuffer.get(byteBuffer.position() + 4) & 192) >> 6) != 3 ? (byteBuffer.get(byteBuffer.position() + 4) & 48) >> 4 : 3] * 256;
        }
        return 1536;
    }

    public static int b(ByteBuffer byteBuffer) {
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit() - 10;
        for (int i = iPosition; i <= iLimit; i++) {
            if ((byteBuffer.getInt(i + 4) & (-16777217)) == -1167101192) {
                return i - iPosition;
            }
        }
        return -1;
    }

    public static int b(byte[] bArr) {
        if (bArr[4] == -8 && bArr[5] == 114 && bArr[6] == 111 && (bArr[7] & 254) == 186) {
            return 40 << ((bArr[(bArr[7] & 255) == 187 ? '\t' : '\b'] >> 4) & 7);
        }
        return 0;
    }

    public static int a(ByteBuffer byteBuffer, int i) {
        return 40 << ((byteBuffer.get((byteBuffer.position() + i) + ((byteBuffer.get((byteBuffer.position() + i) + 7) & 255) == 187 ? 9 : 8)) >> 4) & 7);
    }

    private static int a(int i, int i2) {
        int i3 = i2 / 2;
        if (i < 0) {
            return -1;
        }
        int[] iArr = b;
        if (i >= iArr.length || i2 < 0) {
            return -1;
        }
        int[] iArr2 = f;
        if (i3 >= iArr2.length) {
            return -1;
        }
        int i4 = iArr[i];
        if (i4 == 44100) {
            return (iArr2[i3] + (i2 % 2)) * 2;
        }
        int i5 = e[i3];
        return i4 == 32000 ? i5 * 6 : i5 * 4;
    }
}
