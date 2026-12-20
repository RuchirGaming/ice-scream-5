package com.tapjoy.internal;

import java.util.HashMap;
import java.util.TreeMap;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class PluginSupport {
    private PluginSupport() {
    }

    public static void trackUsage(String str, String str2, String str3) {
        TreeMap treeMap;
        try {
            HashMap map = null;
            if (ag.a(str2)) {
                treeMap = null;
            } else {
                treeMap = new TreeMap();
                bi biVarB = bi.b(str2);
                try {
                    biVarB.a(treeMap);
                    biVarB.close();
                } catch (Throwable th) {
                    biVarB.close();
                    throw th;
                }
            }
            if (!ag.a(str3)) {
                map = new HashMap();
                bi biVarB2 = bi.b(str3);
                try {
                    biVarB2.h();
                    while (biVarB2.j()) {
                        map.put(biVarB2.l(), Long.valueOf(biVarB2.q()));
                    }
                    biVarB2.i();
                    biVarB2.close();
                } catch (Throwable th2) {
                    biVarB2.close();
                    throw th2;
                }
            }
            gh.a(str, (TreeMap<String, Object>) treeMap, map);
        } catch (Exception unused) {
        }
    }
}
