package com.yandex.mobile.ads.impl;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class or {
    public static int a(int i) {
        int i2 = 0;
        while (i > 0) {
            i2++;
            i >>>= 1;
        }
        return i2;
    }

    public static final class b {
        public final String a;
        public final String[] b;
        public final int c;

        public b(String str, String[] strArr, int i) {
            this.a = str;
            this.b = strArr;
            this.c = i;
        }
    }

    public static final class d {
        public final long a;
        public final int b;
        public final long c;
        public final int d;
        public final int e;
        public final int f;
        public final int g;
        public final int h;
        public final boolean i;
        public final byte[] j;

        public d(long j, int i, long j2, int i2, int i3, int i4, int i5, int i6, boolean z, byte[] bArr) {
            this.a = j;
            this.b = i;
            this.c = j2;
            this.d = i2;
            this.e = i3;
            this.f = i4;
            this.g = i5;
            this.h = i6;
            this.i = z;
            this.j = bArr;
        }
    }

    public static final class c {
        public final boolean a;
        public final int b;
        public final int c;
        public final int d;

        public c(boolean z, int i, int i2, int i3) {
            this.a = z;
            this.b = i;
            this.c = i2;
            this.d = i3;
        }
    }

    public static b a(yk ykVar, boolean z, boolean z2) throws lk {
        if (z) {
            a(3, ykVar, false);
        }
        String strE = ykVar.e((int) ykVar.n());
        int length = strE.length() + 11;
        long jN = ykVar.n();
        String[] strArr = new String[(int) jN];
        int length2 = length + 4;
        for (int i = 0; i < jN; i++) {
            strArr[i] = ykVar.e((int) ykVar.n());
            length2 = length2 + 4 + strArr[i].length();
        }
        if (z2 && (ykVar.g() & 1) == 0) {
            throw new lk("framing bit expected to be set");
        }
        return new b(strE, strArr, length2 + 1);
    }

    public static boolean a(int i, yk ykVar, boolean z) throws lk {
        if (ykVar.b() < 7) {
            if (z) {
                return false;
            }
            throw new lk("too short header: " + ykVar.b());
        }
        if (ykVar.g() != i) {
            if (z) {
                return false;
            }
            throw new lk("expected header type " + Integer.toHexString(i));
        }
        if (ykVar.g() == 118 && ykVar.g() == 111 && ykVar.g() == 114 && ykVar.g() == 98 && ykVar.g() == 105 && ykVar.g() == 115) {
            return true;
        }
        if (z) {
            return false;
        }
        throw new lk("expected characters 'vorbis'");
    }

    public static c[] a(yk ykVar, int i) throws lk {
        int i2;
        long jFloor;
        a(5, ykVar, false);
        int iG = ykVar.g() + 1;
        oq oqVar = new oq(ykVar.a);
        oqVar.b(ykVar.d() * 8);
        int i3 = 0;
        while (i3 < iG) {
            if (oqVar.a(24) != 5653314) {
                throw new lk("expected code book to start with [0x56, 0x43, 0x42] at " + oqVar.b());
            }
            int iA = oqVar.a(16);
            int iA2 = oqVar.a(24);
            long[] jArr = new long[iA2];
            boolean zA = oqVar.a();
            if (!zA) {
                boolean zA2 = oqVar.a();
                int i4 = 0;
                while (i4 < iA2) {
                    if (zA2 && !oqVar.a()) {
                        jArr[i4] = 0;
                    } else {
                        jArr[i4] = oqVar.a(5) + 1;
                    }
                    i4++;
                    iG = iG;
                }
                i2 = iG;
            } else {
                i2 = iG;
                int iA3 = oqVar.a(5) + 1;
                int i5 = 0;
                while (i5 < iA2) {
                    int iA4 = oqVar.a(a(iA2 - i5));
                    for (int i6 = 0; i6 < iA4 && i5 < iA2; i6++) {
                        jArr[i5] = iA3;
                        i5++;
                    }
                    iA3++;
                }
            }
            int iA5 = oqVar.a(4);
            if (iA5 > 2) {
                throw new lk("lookup type greater than 2 not decodable: ".concat(String.valueOf(iA5)));
            }
            if (iA5 == 1 || iA5 == 2) {
                oqVar.b(32);
                oqVar.b(32);
                int iA6 = oqVar.a(4) + 1;
                oqVar.b(1);
                if (iA5 != 1) {
                    jFloor = ((long) iA2) * ((long) iA);
                } else if (iA != 0) {
                    double d2 = iA;
                    Double.isNaN(d2);
                    jFloor = (long) Math.floor(Math.pow(iA2, 1.0d / d2));
                } else {
                    jFloor = 0;
                }
                oqVar.b((int) (jFloor * ((long) iA6)));
            }
            new a(iA, iA2, jArr, iA5, zA);
            i3++;
            iG = i2;
        }
        int iA7 = oqVar.a(6) + 1;
        for (int i7 = 0; i7 < iA7; i7++) {
            if (oqVar.a(16) != 0) {
                throw new lk("placeholder of time domain transforms not zeroed out");
            }
        }
        c(oqVar);
        b(oqVar);
        a(i, oqVar);
        c[] cVarArrA = a(oqVar);
        if (oqVar.a()) {
            return cVarArrA;
        }
        throw new lk("framing bit after modes not set as expected");
    }

    private static c[] a(oq oqVar) {
        int iA = oqVar.a(6) + 1;
        c[] cVarArr = new c[iA];
        for (int i = 0; i < iA; i++) {
            cVarArr[i] = new c(oqVar.a(), oqVar.a(16), oqVar.a(16), oqVar.a(8));
        }
        return cVarArr;
    }

    private static void a(int i, oq oqVar) throws lk {
        int iA = oqVar.a(6) + 1;
        for (int i2 = 0; i2 < iA; i2++) {
            int iA2 = oqVar.a(16);
            if (iA2 != 0) {
                ye.d("VorbisUtil", "mapping type other than 0 not supported: ".concat(String.valueOf(iA2)));
            } else {
                int iA3 = oqVar.a() ? oqVar.a(4) + 1 : 1;
                if (oqVar.a()) {
                    int iA4 = oqVar.a(8) + 1;
                    for (int i3 = 0; i3 < iA4; i3++) {
                        int i4 = i - 1;
                        oqVar.b(a(i4));
                        oqVar.b(a(i4));
                    }
                }
                if (oqVar.a(2) != 0) {
                    throw new lk("to reserved bits must be zero after mapping coupling steps");
                }
                if (iA3 > 1) {
                    for (int i5 = 0; i5 < i; i5++) {
                        oqVar.b(4);
                    }
                }
                for (int i6 = 0; i6 < iA3; i6++) {
                    oqVar.b(8);
                    oqVar.b(8);
                    oqVar.b(8);
                }
            }
        }
    }

    private static void b(oq oqVar) throws lk {
        int iA = oqVar.a(6) + 1;
        for (int i = 0; i < iA; i++) {
            if (oqVar.a(16) > 2) {
                throw new lk("residueType greater than 2 is not decodable");
            }
            oqVar.b(24);
            oqVar.b(24);
            oqVar.b(24);
            int iA2 = oqVar.a(6) + 1;
            oqVar.b(8);
            int[] iArr = new int[iA2];
            for (int i2 = 0; i2 < iA2; i2++) {
                iArr[i2] = ((oqVar.a() ? oqVar.a(5) : 0) * 8) + oqVar.a(3);
            }
            for (int i3 = 0; i3 < iA2; i3++) {
                for (int i4 = 0; i4 < 8; i4++) {
                    if ((iArr[i3] & (1 << i4)) != 0) {
                        oqVar.b(8);
                    }
                }
            }
        }
    }

    private static void c(oq oqVar) throws lk {
        int iA = oqVar.a(6) + 1;
        for (int i = 0; i < iA; i++) {
            int iA2 = oqVar.a(16);
            if (iA2 == 0) {
                oqVar.b(8);
                oqVar.b(16);
                oqVar.b(16);
                oqVar.b(6);
                oqVar.b(8);
                int iA3 = oqVar.a(4) + 1;
                for (int i2 = 0; i2 < iA3; i2++) {
                    oqVar.b(8);
                }
            } else if (iA2 == 1) {
                int iA4 = oqVar.a(5);
                int i3 = -1;
                int[] iArr = new int[iA4];
                for (int i4 = 0; i4 < iA4; i4++) {
                    iArr[i4] = oqVar.a(4);
                    if (iArr[i4] > i3) {
                        i3 = iArr[i4];
                    }
                }
                int i5 = i3 + 1;
                int[] iArr2 = new int[i5];
                for (int i6 = 0; i6 < i5; i6++) {
                    iArr2[i6] = oqVar.a(3) + 1;
                    int iA5 = oqVar.a(2);
                    if (iA5 > 0) {
                        oqVar.b(8);
                    }
                    for (int i7 = 0; i7 < (1 << iA5); i7++) {
                        oqVar.b(8);
                    }
                }
                oqVar.b(2);
                int iA6 = oqVar.a(4);
                int i8 = 0;
                int i9 = 0;
                for (int i10 = 0; i10 < iA4; i10++) {
                    i8 += iArr2[iArr[i10]];
                    while (i9 < i8) {
                        oqVar.b(iA6);
                        i9++;
                    }
                }
            } else {
                throw new lk("floor type greater than 1 not decodable: ".concat(String.valueOf(iA2)));
            }
        }
    }

    private static final class a {
        public final int a;
        public final int b;
        public final long[] c;
        public final int d;
        public final boolean e;

        public a(int i, int i2, long[] jArr, int i3, boolean z) {
            this.a = i;
            this.b = i2;
            this.c = jArr;
            this.d = i3;
            this.e = z;
        }
    }
}
