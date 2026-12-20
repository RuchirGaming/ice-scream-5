package com.bytedance.sdk.openadsdk.l;

import android.text.TextUtils;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ThreadPoolExecutor;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: compiled from: PoolTaskStatistics.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public class d {
    private static final ConcurrentLinkedQueue<com.bytedance.sdk.openadsdk.l.a.a> a = new ConcurrentLinkedQueue<>();

    public static void a(a aVar, long j, long j2) {
        if (aVar == null) {
            return;
        }
        a.offer(new com.bytedance.sdk.openadsdk.l.a.a(aVar.a(), aVar.getCorePoolSize(), aVar.getMaximumPoolSize(), j, j2));
        a(false);
    }

    public static void a(boolean z) {
        int iValueOf;
        c cVarG = e.g();
        if ((z || a.size() >= 60) && cVarG != null) {
            synchronized (a) {
                if (a.isEmpty()) {
                    return;
                }
                com.bytedance.sdk.openadsdk.l.a.a[] aVarArr = (com.bytedance.sdk.openadsdk.l.a.a[]) a.toArray(new com.bytedance.sdk.openadsdk.l.a.a[a.size()]);
                a.clear();
                int i = 0;
                if (aVarArr.length != 0) {
                    HashMap map = new HashMap();
                    for (com.bytedance.sdk.openadsdk.l.a.a aVar : aVarArr) {
                        String strA = a(aVar.a(), aVar.b(), aVar.c());
                        com.bytedance.sdk.openadsdk.l.a.c cVar = (com.bytedance.sdk.openadsdk.l.a.c) map.get(strA);
                        if (cVar == null) {
                            map.put(strA, new com.bytedance.sdk.openadsdk.l.a.c(aVar.a(), aVar.b(), aVar.c(), aVar.d(), aVar.d(), aVar.e(), aVar.e(), 1));
                        } else {
                            if (aVar.d() > cVar.b()) {
                                cVar.a(aVar.d());
                            }
                            cVar.b(aVar.d());
                            if (aVar.e() > cVar.c()) {
                                cVar.c(aVar.e());
                            }
                            cVar.d(aVar.e());
                            cVar.a(1);
                        }
                    }
                    for (com.bytedance.sdk.openadsdk.l.a.c cVar2 : map.values()) {
                        if (cVar2.d() > 0 && !TextUtils.isEmpty(cVar2.a())) {
                            String strA2 = cVar2.a();
                            byte b = -1;
                            int iHashCode = strA2.hashCode();
                            if (iHashCode != 3366) {
                                if (iHashCode == 2993840 && strA2.equals("aidl")) {
                                    b = 1;
                                }
                            } else if (strA2.equals("io")) {
                                b = 0;
                            }
                            if (b == 0) {
                                cVar2.b(((ThreadPoolExecutor) e.a()).getLargestPoolSize());
                            } else if (b == 1) {
                                cVar2.b(((ThreadPoolExecutor) e.c()).getLargestPoolSize());
                            }
                            cVarG.a(cVar2);
                        }
                    }
                }
                Set<Thread> setKeySet = Thread.getAllStackTraces().keySet();
                HashMap map2 = new HashMap();
                Iterator<Thread> it = setKeySet.iterator();
                int i2 = 0;
                while (it.hasNext()) {
                    String name = it.next().getName();
                    if (!TextUtils.isEmpty(name) && name.startsWith("tt_pangle_thread_")) {
                        i2++;
                        Integer num = (Integer) map2.get(name);
                        if (num == null) {
                            iValueOf = 1;
                        } else {
                            iValueOf = Integer.valueOf(num.intValue() + 1);
                        }
                        map2.put(name, iValueOf);
                    }
                }
                JSONArray jSONArray = new JSONArray();
                for (String str : map2.keySet()) {
                    try {
                        jSONArray.put(i, ((Integer) map2.get(str)) + "_" + str);
                        i++;
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                }
                cVarG.a(new com.bytedance.sdk.openadsdk.l.a.b(i2, jSONArray.toString()));
            }
        }
    }

    private static String a(String str, int i, int i2) {
        return str + "_core_" + i + "_max_" + i2;
    }
}
