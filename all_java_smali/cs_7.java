package com.my.target;

import android.util.LruCache;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class cs extends cn {
    private static final LruCache<String, String> eB = new LruCache<>(10);
    private final ArrayList<cg> banners = new ArrayList<>();

    private cs() {
    }

    public static LruCache<String, String> cf() {
        return eB;
    }

    public static cs cg() {
        return new cs();
    }

    public void a(cg cgVar) {
        this.banners.add(cgVar);
        eB.put(cgVar.getId(), cgVar.getId());
    }

    public List<cg> ca() {
        return new ArrayList(this.banners);
    }

    public cg ch() {
        if (this.banners.size() > 0) {
            return this.banners.get(0);
        }
        return null;
    }

    @Override // com.my.target.cn
    public int getBannersCount() {
        return this.banners.size();
    }
}
