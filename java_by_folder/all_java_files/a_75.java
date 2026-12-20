package com.bytedance.sdk.openadsdk.dislike;

import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.core.e.i;
import com.bytedance.sdk.openadsdk.core.n;
import com.bytedance.sdk.openadsdk.core.o;
import java.util.List;

/* JADX INFO: compiled from: DislikeDispatcher.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public class a {
    private static volatile a a;
    private final o<com.bytedance.sdk.openadsdk.d.a> b = n.f();

    private a() {
    }

    public static a a() {
        if (a == null) {
            synchronized (a.class) {
                if (a == null) {
                    a = new a();
                }
            }
        }
        return a;
    }

    public void a(i iVar, List<FilterWord> list) {
        this.b.a(iVar, list);
    }
}
