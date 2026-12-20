package com.yandex.mobile.ads.impl;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class yp {
    private static final Comparator<a> a = new Comparator() { // from class: com.yandex.mobile.ads.impl.-$$Lambda$yp$9d0sXXR1avSjLnJqVqJdFycDhBA
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return yp.b((yp.a) obj, (yp.a) obj2);
        }
    };
    private static final Comparator<a> b = new Comparator() { // from class: com.yandex.mobile.ads.impl.-$$Lambda$yp$YWYFiIXp42m549pPv7AlTKmmQ1c
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return yp.a((yp.a) obj, (yp.a) obj2);
        }
    };
    private final int c;
    private int g;
    private int h;
    private int i;
    private final a[] e = new a[5];
    private final ArrayList<a> d = new ArrayList<>();
    private int f = -1;

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int b(a aVar, a aVar2) {
        return aVar.a - aVar2.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int a(a aVar, a aVar2) {
        return Float.compare(aVar.c, aVar2.c);
    }

    public yp(int i) {
        this.c = i;
    }

    public final void a() {
        this.d.clear();
        this.f = -1;
        this.g = 0;
        this.h = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    static class a {
        public int a;
        public int b;
        public float c;

        private a() {
        }

        /* synthetic */ a(byte b) {
            this();
        }
    }

    public final void a(int i, float f) {
        a aVar;
        if (this.f != 1) {
            Collections.sort(this.d, a);
            this.f = 1;
        }
        int i2 = this.i;
        byte b2 = 0;
        if (i2 > 0) {
            a[] aVarArr = this.e;
            int i3 = i2 - 1;
            this.i = i3;
            aVar = aVarArr[i3];
        } else {
            aVar = new a(b2);
        }
        int i4 = this.g;
        this.g = i4 + 1;
        aVar.a = i4;
        aVar.b = i;
        aVar.c = f;
        this.d.add(aVar);
        this.h += i;
        while (true) {
            int i5 = this.h;
            int i6 = this.c;
            if (i5 <= i6) {
                return;
            }
            int i7 = i5 - i6;
            a aVar2 = this.d.get(0);
            if (aVar2.b <= i7) {
                this.h -= aVar2.b;
                this.d.remove(0);
                int i8 = this.i;
                if (i8 < 5) {
                    a[] aVarArr2 = this.e;
                    this.i = i8 + 1;
                    aVarArr2[i8] = aVar2;
                }
            } else {
                aVar2.b -= i7;
                this.h -= i7;
            }
        }
    }

    public final float b() {
        if (this.f != 0) {
            Collections.sort(this.d, b);
            this.f = 0;
        }
        float f = this.h * 0.5f;
        int i = 0;
        for (int i2 = 0; i2 < this.d.size(); i2++) {
            a aVar = this.d.get(i2);
            i += aVar.b;
            if (i >= f) {
                return aVar.c;
            }
        }
        if (this.d.isEmpty()) {
            return Float.NaN;
        }
        ArrayList<a> arrayList = this.d;
        return arrayList.get(arrayList.size() - 1).c;
    }
}
