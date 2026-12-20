package com.fyber.inneractive.sdk.util;

import android.net.Uri;
import java.util.List;
import java.util.PriorityQueue;
import java.util.Queue;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class i {
    Queue<am> a = new PriorityQueue();

    private static Uri a(String str) {
        try {
            return Uri.parse(str);
        } catch (Exception unused) {
            return null;
        }
    }

    public final void a(am.a aVar, String str, List<String> list) {
        Uri uriA = a(str);
        if (uriA != null) {
            this.a.offer(new am(aVar, uriA, list));
        }
    }
}
