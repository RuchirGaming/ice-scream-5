package com.bytedance.sdk.openadsdk.core.nativeexpress;

import android.content.Context;
import android.view.View;
import com.bytedance.sdk.openadsdk.utils.ah;

/* JADX INFO: compiled from: ExpressClickCreativeListener.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public class d extends com.bytedance.sdk.openadsdk.core.b.a {
    private com.bytedance.sdk.openadsdk.core.e.g a;

    public d(Context context, com.bytedance.sdk.openadsdk.core.e.i iVar, String str, int i) {
        super(context, iVar, str, i);
    }

    @Override // com.bytedance.sdk.openadsdk.core.b.b
    protected com.bytedance.sdk.openadsdk.core.e.d a(int i, int i2, int i3, int i4, long j, long j2, View view, View view2, String str) {
        int iB;
        int iB2;
        int iB3;
        int iB4;
        int i5;
        int i6;
        long j3;
        long j4;
        this.w = 1;
        this.x = 0;
        this.y = 0;
        int[] iArrA = ah.a(view);
        if (iArrA == null || iArrA.length != 2) {
            iB = i;
            iB2 = i2;
            iB3 = i3;
            iB4 = i4;
            i5 = 0;
            i6 = 0;
        } else {
            i5 = iArrA[0];
            i6 = iArrA[1];
            iB = ((int) ah.b(this.b, i)) + i5;
            iB2 = ((int) ah.b(this.b, i2)) + i6;
            iB3 = ((int) ah.b(this.b, i3)) + i5;
            iB4 = ((int) ah.b(this.b, i4)) + i6;
        }
        int[] iArr = new int[2];
        int[] iArr2 = new int[2];
        com.bytedance.sdk.openadsdk.core.e.g gVar = this.a;
        if (gVar != null) {
            j3 = gVar.e;
            j4 = this.a.f;
            iArr[0] = ((int) ah.b(this.b, this.a.g)) + i5;
            iArr[1] = ((int) ah.b(this.b, this.a.h)) + i6;
            int iB5 = (int) ah.b(this.b, this.a.i);
            int iB6 = (int) ah.b(this.b, this.a.j);
            iArr2[0] = iB5;
            iArr2[1] = iB6;
        } else {
            j3 = j;
            j4 = j2;
        }
        return new com.bytedance.sdk.openadsdk.core.e.d.a().d(iB).c(iB2).b(iB3).a(iB4).b(j3).a(j4).b(iArrA).a(iArr).c(ah.c(view)).d(iArr2).e(this.w).f(this.x).g(this.y).a(str).a();
    }

    public void a(com.bytedance.sdk.openadsdk.core.e.g gVar) {
        this.a = gVar;
    }
}
