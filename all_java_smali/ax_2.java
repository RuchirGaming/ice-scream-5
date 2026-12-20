package com.yandex.mobile.ads.impl;

import java.util.Locale;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class ax implements Comparable<ax> {
    private static final Pattern a = Pattern.compile("^[\\d]*(\\.[\\d]*)*(\\-.*)?");
    private final String b;
    private int[] c;
    private String d;
    private Integer e;
    private boolean f = true;

    public ax(String str) {
        this.b = str.toLowerCase(Locale.US);
        a();
    }

    private int a(int i) {
        int[] iArr = this.c;
        if (i >= iArr.length) {
            return 0;
        }
        return iArr[i];
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final int compareTo(ax axVar) {
        int i = -1;
        if (!this.f || !axVar.f) {
            if (this.f) {
                return 1;
            }
            if (axVar.f) {
                return -1;
            }
            return a(this.b, axVar.b);
        }
        int iMax = Math.max(this.c.length, axVar.c.length);
        int i2 = 0;
        while (true) {
            if (i2 >= iMax) {
                i = 0;
                break;
            }
            int iA = a(i2);
            int iA2 = axVar.a(i2);
            if (iA > iA2) {
                i = 1;
                break;
            }
            if (iA < iA2) {
                break;
            }
            i2++;
        }
        if (i != 0) {
            return i;
        }
        if (this.e.equals(axVar.e)) {
            if (this.e.equals(2)) {
                return 0;
            }
            return a(this.d, axVar.d);
        }
        return this.e.compareTo(axVar.e);
    }

    private static int a(String str, String str2) {
        int iCompareTo = str.compareTo(str2);
        if (iCompareTo < 0) {
            return -1;
        }
        return iCompareTo > 0 ? 1 : 0;
    }

    private void a() {
        String[] strArrSplit = this.b.split("-");
        int i = 0;
        if (!a.matcher(this.b).matches()) {
            this.f = false;
        }
        String[] strArrSplit2 = strArrSplit[0].split("\\.");
        if (this.f) {
            this.c = new int[strArrSplit2.length];
            while (true) {
                int[] iArr = this.c;
                if (i >= iArr.length) {
                    break;
                }
                iArr[i] = Integer.parseInt(strArrSplit2[i]);
                i++;
            }
            int iIndexOf = this.b.indexOf(45);
            if (iIndexOf >= 0 && iIndexOf < this.b.length() - 1) {
                String strSubstring = this.b.substring(iIndexOf);
                this.d = strSubstring;
                this.e = Integer.valueOf(!strSubstring.endsWith("-snapshot") ? 1 : 0);
                return;
            }
            this.e = 2;
        }
    }
}
