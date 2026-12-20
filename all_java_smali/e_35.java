package com.bytedance.sdk.openadsdk.core.b;

import android.content.Context;
import android.view.View;
import com.bytedance.sdk.openadsdk.core.e.i;

/* JADX INFO: compiled from: RewardBarClickListener.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public abstract class e extends a {
    protected abstract void b(View view, int i, int i2, int i3, int i4);

    public e(Context context, i iVar, String str, int i) {
        super(context, iVar, str, i);
    }

    @Override // com.bytedance.sdk.openadsdk.core.b.a, com.bytedance.sdk.openadsdk.core.b.b, com.bytedance.sdk.openadsdk.core.b.c
    public void a(View view, int i, int i2, int i3, int i4) {
        b(view, i, i2, i3, i4);
        super.a(view, i, i2, i3, i4);
    }
}
