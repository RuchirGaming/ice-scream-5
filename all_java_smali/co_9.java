package com.my.target;

import com.my.target.common.models.VideoData;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class co extends cn {
    private final HashMap<String, cr<VideoData>> et;

    private co() {
        HashMap<String, cr<VideoData>> map = new HashMap<>();
        this.et = map;
        map.put("preroll", cr.x("preroll"));
        this.et.put("pauseroll", cr.x("pauseroll"));
        this.et.put("midroll", cr.x("midroll"));
        this.et.put("postroll", cr.x("postroll"));
    }

    public static co bR() {
        return new co();
    }

    public ArrayList<cr<VideoData>> bS() {
        return new ArrayList<>(this.et.values());
    }

    public boolean bT() {
        for (cr<VideoData> crVar : this.et.values()) {
            if (crVar.getBannersCount() > 0 || crVar.ce()) {
                return true;
            }
        }
        return false;
    }

    @Override // com.my.target.cn
    public int getBannersCount() {
        Iterator<cr<VideoData>> it = this.et.values().iterator();
        int bannersCount = 0;
        while (it.hasNext()) {
            bannersCount += it.next().getBannersCount();
        }
        return bannersCount;
    }

    public cr<VideoData> v(String str) {
        return this.et.get(str);
    }
}
