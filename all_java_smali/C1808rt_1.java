package com.yandex.metrica.impl.ob;

import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.util.HashMap;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.rt, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class C1808rt extends HashMap<String, InterfaceC1624kt> {
    final /* synthetic */ RunnableC1990yt a;

    C1808rt(RunnableC1990yt runnableC1990yt) {
        this.a = runnableC1990yt;
        put(TtmlNode.TAG_P, new C1783qt(this));
    }
}
