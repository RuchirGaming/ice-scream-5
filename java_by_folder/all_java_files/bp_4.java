package com.inmobi.media;

import java.util.Locale;

/* JADX INFO: compiled from: NativeTextAsset.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class bp extends bh {

    /* JADX INFO: compiled from: NativeTextAsset.java */
    public static class a extends bi {
        protected int l;
        protected String m;
        protected int n;
        protected String[] o;
        public byte p;

        public a(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, String str, String str2, String str3, String str4, bq bqVar) {
            this(i, i2, i3, i4, i5, i6, i7, i8, str, str2, str3, str4, 12, (byte) 0, Integer.MAX_VALUE, "#ff000000", new String[]{"none"}, bqVar);
        }

        public a(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, String str, String str2, String str3, String str4, int i9, byte b, int i10, String str5, String[] strArr, bq bqVar) {
            super(i, i2, i3, i4, i5, i6, i7, i8, str, str2, str3, str4, bqVar);
            this.l = i9;
            this.m = str5.length() == 0 ? "#ff000000" : str5;
            this.n = i10;
            int iMin = Math.min(strArr.length, 4);
            String[] strArr2 = new String[iMin];
            this.o = strArr2;
            this.p = b;
            System.arraycopy(strArr, 0, strArr2, 0, iMin);
        }

        public final int h() {
            return this.l;
        }

        public final String i() {
            return this.m.toLowerCase(Locale.US);
        }

        public final String[] j() {
            return this.o;
        }

        @Override // com.inmobi.media.bi
        public final String e() {
            return this.j.toLowerCase(Locale.US);
        }
    }

    public bp(String str, String str2, bi biVar, String str3) {
        super(str, str2, "TEXT", biVar);
        this.e = str3;
    }

    public bp(String str, String str2, String str3, bi biVar, String str4) {
        super(str, str2, str3, biVar);
        this.e = str4;
    }
}
