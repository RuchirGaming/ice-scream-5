package com.fyber.inneractive.sdk.d.a;

import android.text.TextUtils;
import com.fyber.inneractive.sdk.g.a.m;
import com.fyber.inneractive.sdk.g.a.o;
import java.util.Comparator;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class d implements Comparator<m> {
    private int a;
    private int b;
    private int c;

    @Override // java.util.Comparator
    public final /* synthetic */ int compare(m mVar, m mVar2) {
        m mVar3 = mVar;
        m mVar4 = mVar2;
        if (TextUtils.equals("VPAID", mVar4.g)) {
            return -1;
        }
        if (TextUtils.equals("VPAID", mVar3.g)) {
            return 1;
        }
        int iIntValue = mVar3.f == null ? 0 : mVar3.f.intValue();
        int iIntValue2 = mVar4.f == null ? 0 : mVar4.f.intValue();
        int i = this.a;
        if (iIntValue2 > i && iIntValue <= i) {
            return -1;
        }
        int i2 = this.a;
        if (iIntValue > i2 && iIntValue2 <= i2) {
            return 1;
        }
        int iCompareTo = a(mVar4.d).compareTo(a(mVar3.d));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (iIntValue < iIntValue2) {
            return 1;
        }
        if (iIntValue > iIntValue2) {
            return -1;
        }
        int iIntValue3 = (mVar3.b == null ? 0 : mVar3.b.intValue()) * (mVar3.c == null ? 0 : mVar3.c.intValue());
        int iIntValue4 = (mVar4.b == null ? 0 : mVar4.b.intValue()) * (mVar4.c == null ? 0 : mVar4.c.intValue());
        int i3 = this.b * this.c;
        int iAbs = Math.abs(iIntValue3 - i3);
        int iAbs2 = Math.abs(iIntValue4 - i3);
        if (iAbs < iAbs2) {
            return -1;
        }
        return iAbs > iAbs2 ? 1 : 0;
    }

    public d(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }

    private static Integer a(String str) {
        o oVarA = o.a(str);
        if (oVarA == o.MEDIA_TYPE_MP4) {
            return 3;
        }
        if (oVarA == o.MEDIA_TYPE_3GPP) {
            return 2;
        }
        if (oVarA == o.MEDIA_TYPE_WEBM) {
            return 1;
        }
        return -1;
    }
}
