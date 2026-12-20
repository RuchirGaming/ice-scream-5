package com.my.target;

import android.view.View;
import com.my.target.nativeads.INativeAd;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: renamed from: com.my.target.if, reason: invalid class name */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Cif {
    private static final WeakHashMap<View, WeakReference<INativeAd>> py = new WeakHashMap<>();

    public static void a(View view, INativeAd iNativeAd) {
        INativeAd iNativeAd2;
        a(iNativeAd);
        WeakReference<INativeAd> weakReference = py.get(view);
        if (weakReference != null && (iNativeAd2 = weakReference.get()) != null) {
            iNativeAd2.unregisterView();
        }
        py.put(view, new WeakReference<>(iNativeAd));
    }

    public static void a(INativeAd iNativeAd) {
        INativeAd iNativeAd2;
        for (Map.Entry<View, WeakReference<INativeAd>> entry : py.entrySet()) {
            View key = entry.getKey();
            WeakReference<INativeAd> value = entry.getValue();
            if (value != null && ((iNativeAd2 = value.get()) == null || iNativeAd2 == iNativeAd)) {
                py.remove(key);
                return;
            }
        }
    }
}
