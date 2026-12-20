package com.my.target;

import com.my.target.common.models.AudioData;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class cp extends cn {
    private final HashMap<String, cr<AudioData>> eu;

    private cp() {
        HashMap<String, cr<AudioData>> map = new HashMap<>();
        this.eu = map;
        map.put("preroll", cr.y("preroll"));
        this.eu.put("pauseroll", cr.y("pauseroll"));
        this.eu.put("midroll", cr.y("midroll"));
        this.eu.put("postroll", cr.y("postroll"));
    }

    public static cp bU() {
        return new cp();
    }

    public boolean bT() {
        for (cr<AudioData> crVar : this.eu.values()) {
            if (crVar.getBannersCount() > 0 || crVar.ce()) {
                return true;
            }
        }
        return false;
    }

    public ArrayList<cr<AudioData>> bV() {
        return new ArrayList<>(this.eu.values());
    }

    @Override // com.my.target.cn
    public int getBannersCount() {
        Iterator<cr<AudioData>> it = this.eu.values().iterator();
        int bannersCount = 0;
        while (it.hasNext()) {
            bannersCount += it.next().getBannersCount();
        }
        return bannersCount;
    }

    public cr<AudioData> w(String str) {
        return this.eu.get(str);
    }
}
