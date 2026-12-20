package com.facebook.ads.redexgen.X;

import android.util.SparseArray;
import android.util.SparseIntArray;
import com.google.android.exoplayer2.extractor.ts.TsExtractor;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class VT implements InterfaceC0530Dd {
    public static String[] A05 = {"RGyTh4SpGx69CnC3uYB0gmKqWWTNP", "iDg", "j2BD3qxwlCatqD2Ch8dsr4SydA7XKwXL", "m1LAn1cIXYa33UPzElI", "cPJKdoCFMTZnGOgvNAg6pI", "iUx5cAJ8Ufw2U1Fp6uB6P", "qd", "YeOgnvzSUR8"};
    public final int A00;
    public final /* synthetic */ VS A04;
    public final IU A03 = new IU(new byte[5]);
    public final SparseArray<InterfaceC0537Dk> A01 = new SparseArray<>();
    public final SparseIntArray A02 = new SparseIntArray();

    public VT(VS vs, int i) {
        this.A04 = vs;
        this.A00 = i;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x008a  */
    /* JADX WARN: Code duplicated, block: B:30:0x009c  */
    /* JADX WARN: Code duplicated, block: B:32:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:33:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:35:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:36:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:38:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:41:0x00c3 A[LOOP:1: B:39:0x00bd->B:41:0x00c3, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:56:0x002d A[SYNTHETIC] */
    private C0534Dh A00(IV iv, int i) {
        int iA06 = iv.A06();
        int i2 = iA06 + i;
        int descriptorTag = -1;
        String strTrim = null;
        ArrayList arrayList = null;
        while (iv.A06() < i2) {
            int iA0E = iv.A0E();
            int iA07 = iv.A06() + iv.A0E();
            if (iA0E == 5) {
                long jA0M = iv.A0M();
                if (jA0M == VS.A0F) {
                    descriptorTag = TsExtractor.TS_STREAM_TYPE_AC3;
                } else if (jA0M == VS.A0G) {
                    descriptorTag = TsExtractor.TS_STREAM_TYPE_E_AC3;
                } else if (jA0M == VS.A0H) {
                    descriptorTag = 36;
                }
            } else {
                String[] strArr = A05;
                if (strArr[5].length() == strArr[7].length()) {
                    throw new RuntimeException();
                }
                String[] strArr2 = A05;
                strArr2[5] = "0iRHlmeNaIWOYOZ0wuzrf";
                strArr2[7] = "tRWtYFFxRJJ";
                if (iA0E == 106) {
                    descriptorTag = TsExtractor.TS_STREAM_TYPE_AC3;
                } else if (A05[2].charAt(6) != 'x') {
                    A05[2] = "1wLlXhx7j4gWLvUCKIdOcZbAVKCqpjoE";
                    if (iA0E == 122) {
                        descriptorTag = TsExtractor.TS_STREAM_TYPE_E_AC3;
                    } else if (iA0E == 123) {
                        descriptorTag = TsExtractor.TS_STREAM_TYPE_DTS;
                    } else if (iA0E == 10) {
                        strTrim = iv.A0S(3).trim();
                    } else if (iA0E == 89) {
                        descriptorTag = 89;
                        arrayList = new ArrayList();
                        while (iv.A06() < iA07) {
                            String strTrim2 = iv.A0S(3).trim();
                            int iA0E2 = iv.A0E();
                            byte[] bArr = new byte[4];
                            iv.A0c(bArr, 0, 4);
                            arrayList.add(new C0533Dg(strTrim2, iA0E2, bArr));
                        }
                    }
                } else {
                    String[] strArr3 = A05;
                    strArr3[5] = "yxMQjgWbjbckRLnQ6dtKu";
                    strArr3[7] = "lY9rZIuJvHs";
                    if (iA0E == 122) {
                        descriptorTag = TsExtractor.TS_STREAM_TYPE_E_AC3;
                    } else if (iA0E == 123) {
                        descriptorTag = TsExtractor.TS_STREAM_TYPE_DTS;
                    } else if (iA0E == 10) {
                        strTrim = iv.A0S(3).trim();
                    } else if (iA0E == 89) {
                        descriptorTag = 89;
                        arrayList = new ArrayList();
                        while (iv.A06() < iA07) {
                            String strTrim3 = iv.A0S(3).trim();
                            int iA0E3 = iv.A0E();
                            byte[] bArr2 = new byte[4];
                            iv.A0c(bArr2, 0, 4);
                            arrayList.add(new C0533Dg(strTrim3, iA0E3, bArr2));
                        }
                    }
                }
            }
            iv.A0Z(iA07 - iv.A06());
        }
        iv.A0Y(i2);
        return new C0534Dh(descriptorTag, strTrim, arrayList, Arrays.copyOfRange(iv.A00, iA06, i2));
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0530Dd
    public final void A46(IV iv) {
        C0660Ih c0660Ih;
        InterfaceC0537Dk interfaceC0537DkA4N;
        if (iv.A0E() == 2) {
            if (this.A04.A05 == 1 || this.A04.A05 == 2 || this.A04.A01 == 1) {
                c0660Ih = (C0660Ih) this.A04.A0B.get(0);
            } else {
                c0660Ih = new C0660Ih(((C0660Ih) this.A04.A0B.get(0)).A03());
                this.A04.A0B.add(c0660Ih);
            }
            iv.A0Z(2);
            int iA0I = iv.A0I();
            int i = 5;
            iv.A0Z(5);
            iv.A0a(this.A03, 2);
            int i2 = 4;
            this.A03.A08(4);
            int i3 = 12;
            int programNumber = this.A03.A04(12);
            iv.A0Z(programNumber);
            int programNumber2 = this.A04.A05;
            int programInfoLength = 21;
            if (programNumber2 == 2 && this.A04.A03 == null) {
                C0534Dh c0534Dh = new C0534Dh(21, null, null, new byte[0]);
                VS vs = this.A04;
                vs.A03 = vs.A09.A4N(21, c0534Dh);
                this.A04.A03.A8C(c0660Ih, this.A04.A02, new C0536Dj(iA0I, 21, 8192));
            }
            this.A01.clear();
            this.A02.clear();
            int iA04 = iv.A04();
            while (iA04 > 0) {
                iv.A0a(this.A03, i);
                int iA05 = this.A03.A04(8);
                this.A03.A08(3);
                int iA06 = this.A03.A04(13);
                this.A03.A08(i2);
                int iA07 = this.A03.A04(i3);
                C0534Dh c0534DhA00 = A00(iv, iA07);
                if (iA05 == 6) {
                    iA05 = c0534DhA00.A00;
                }
                int esInfoLength = iA07 + 5;
                iA04 -= esInfoLength;
                int esInfoLength2 = this.A04.A05;
                int i4 = esInfoLength2 == 2 ? iA05 : iA06;
                if (!this.A04.A07.get(i4)) {
                    int trackId = this.A04.A05;
                    if (trackId == 2 && iA05 == programInfoLength) {
                        interfaceC0537DkA4N = this.A04.A03;
                    } else {
                        VS vs2 = this.A04;
                        String[] strArr = A05;
                        String str = strArr[0];
                        String str2 = strArr[1];
                        int programInfoLength2 = str.length();
                        if (programInfoLength2 == str2.length()) {
                            throw new RuntimeException();
                        }
                        String[] strArr2 = A05;
                        strArr2[5] = "uMTX0BK3hwRt9LI9TXEhN";
                        strArr2[7] = "Q6yhhKO6s7v";
                        interfaceC0537DkA4N = vs2.A09.A4N(iA05, c0534DhA00);
                    }
                    if (this.A04.A05 != 2 || iA06 < this.A02.get(i4, 8192)) {
                        SparseIntArray sparseIntArray = this.A02;
                        int programInfoLength3 = A05[4].length();
                        if (programInfoLength3 == 17) {
                            throw new RuntimeException();
                        }
                        A05[3] = "hYuW2ZxScZvjOUyRYzD";
                        sparseIntArray.put(i4, iA06);
                        this.A01.put(i4, interfaceC0537DkA4N);
                    }
                }
                i = 5;
                i2 = 4;
                i3 = 12;
                programInfoLength = 21;
            }
            int size = this.A02.size();
            for (int i5 = 0; i5 < size; i5++) {
                int iKeyAt = this.A02.keyAt(i5);
                this.A04.A07.put(iKeyAt, true);
                InterfaceC0537Dk interfaceC0537DkValueAt = this.A01.valueAt(i5);
                if (interfaceC0537DkValueAt != null) {
                    if (interfaceC0537DkValueAt != this.A04.A03) {
                        interfaceC0537DkValueAt.A8C(c0660Ih, this.A04.A02, new C0536Dj(iA0I, iKeyAt, 8192));
                    }
                    SparseArray sparseArray = this.A04.A06;
                    int trackIdCount = this.A02.valueAt(i5);
                    sparseArray.put(trackIdCount, interfaceC0537DkValueAt);
                }
            }
            if (this.A04.A05 == 2) {
                if (!this.A04.A04) {
                    this.A04.A02.A5A();
                    this.A04.A01 = 0;
                    this.A04.A04 = true;
                    return;
                }
                return;
            }
            int i6 = 0;
            SparseArray sparseArray2 = this.A04.A06;
            int programInfoLength4 = this.A00;
            sparseArray2.remove(programInfoLength4);
            VS vs3 = this.A04;
            if (vs3.A05 != 1) {
                i6 = this.A04.A01 - 1;
            }
            vs3.A01 = i6;
            if (this.A04.A01 == 0) {
                this.A04.A02.A5A();
                this.A04.A04 = true;
            }
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0530Dd
    public final void A8C(C0660Ih c0660Ih, CR cr, C0536Dj c0536Dj) {
    }
}
