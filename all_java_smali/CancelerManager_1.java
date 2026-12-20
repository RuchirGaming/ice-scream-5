package com.yodo1.nohttp;

import com.yodo1.nohttp.able.Cancelable;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: /content/extracted_dex/classes4.dex */
public class CancelerManager {
    private final Map<BasicRequest<?>, Cancelable> mCancelMap = new ConcurrentHashMap();

    public void addCancel(BasicRequest<?> basicRequest, Cancelable cancelable) {
        this.mCancelMap.put(basicRequest, cancelable);
    }

    public void cancel(Object obj) {
        for (Map.Entry<BasicRequest<?>, Cancelable> entry : this.mCancelMap.entrySet()) {
            Object cancelSign = entry.getKey().getCancelSign();
            if (obj == cancelSign || (obj != null && obj.equals(cancelSign))) {
                entry.getValue().cancel();
            }
        }
    }

    public void cancelAll() {
        Iterator<Map.Entry<BasicRequest<?>, Cancelable>> it = this.mCancelMap.entrySet().iterator();
        while (it.hasNext()) {
            it.next().getValue().cancel();
        }
    }

    public void removeCancel(BasicRequest<?> basicRequest) {
        this.mCancelMap.remove(basicRequest);
    }

    public int size() {
        return this.mCancelMap.size();
    }
}
