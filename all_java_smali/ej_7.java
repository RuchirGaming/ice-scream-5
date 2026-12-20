package com.yandex.mobile.ads.impl;

import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class ej {
    private static final Map<eh, String> a = new HashMap<eh, String>() { // from class: com.yandex.mobile.ads.impl.ej.1
        {
            put(eh.AD_LOADING, "ad_loading_duration");
            put(eh.IDENTIFIERS_LOADING, "identifiers_loading_duration");
            put(eh.ADVERTISING_INFO_LOADING, "advertising_info_loading_duration");
            put(eh.AUTOGRAB_LOADING, "autograb_loading_duration");
            put(eh.NETWORK_REQUEST, "network_request_durations");
            put(eh.IMAGE_LOADING, "image_loading_duration");
            put(eh.ADAPTER_LOADING, "adapter_loading_duration");
        }
    };
    private final ei b;

    public ej(ei eiVar) {
        this.b = eiVar;
    }

    public final Map<String, Object> b() {
        fl flVar = new fl(new HashMap());
        for (eg egVar : this.b.b()) {
            if (AnonymousClass2.a[egVar.a().ordinal()] == 1) {
                flVar.a("ad_rendering_duration", egVar.b());
            }
        }
        return flVar.a();
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ej$2, reason: invalid class name */
    static /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[eh.values().length];
            a = iArr;
            try {
                iArr[eh.AD_RENDER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    public final Map<String, Object> a() {
        HashMap map = new HashMap();
        for (eg egVar : this.b.b()) {
            String str = a.get(egVar.a());
            if (str != null) {
                List list = (List) map.get(str);
                if (list != null) {
                    list.add(egVar.b());
                } else {
                    LinkedList linkedList = new LinkedList();
                    linkedList.add(egVar.b());
                    map.put(str, linkedList);
                }
            }
        }
        HashMap map2 = new HashMap();
        map2.put("durations", map);
        return map2;
    }
}
