package com.bytedance.sdk.openadsdk.preload.geckox.c;

import com.bytedance.sdk.openadsdk.preload.a.d.c;
import com.bytedance.sdk.openadsdk.preload.a.p;
import com.bytedance.sdk.openadsdk.preload.a.v;
import java.io.IOException;

/* JADX INFO: compiled from: BooleanTypeAdapter.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public class a extends v<Boolean> {
    @Override // com.bytedance.sdk.openadsdk.preload.a.v
    public void a(c cVar, Boolean bool) throws IOException {
        if (bool == null) {
            cVar.f();
        } else {
            cVar.a(bool);
        }
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.preload.geckox.c.a$1, reason: invalid class name */
    /* JADX INFO: compiled from: BooleanTypeAdapter.java */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[com.bytedance.sdk.openadsdk.preload.a.d.b.values().length];
            a = iArr;
            try {
                iArr[com.bytedance.sdk.openadsdk.preload.a.d.b.BOOLEAN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[com.bytedance.sdk.openadsdk.preload.a.d.b.NULL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[com.bytedance.sdk.openadsdk.preload.a.d.b.NUMBER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.preload.a.v
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Boolean b(com.bytedance.sdk.openadsdk.preload.a.d.a aVar) throws IOException {
        com.bytedance.sdk.openadsdk.preload.a.d.b bVarF = aVar.f();
        int i = AnonymousClass1.a[bVarF.ordinal()];
        if (i == 1) {
            return Boolean.valueOf(aVar.i());
        }
        if (i == 2) {
            aVar.j();
            return null;
        }
        if (i == 3) {
            return Boolean.valueOf(aVar.m() != 0);
        }
        throw new p("Expected BOOLEAN or NUMBER but was " + bVarF);
    }
}
