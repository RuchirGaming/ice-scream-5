package com.bytedance.sdk.openadsdk.preload.geckox.a;

import android.accounts.NetworkErrorException;
import android.content.Context;
import android.os.SystemClock;
import com.bytedance.sdk.openadsdk.preload.geckox.model.Common;
import com.bytedance.sdk.openadsdk.preload.geckox.model.ComponentModel;
import com.bytedance.sdk.openadsdk.preload.geckox.statistic.model.StatisticModel;
import com.bytedance.sdk.openadsdk.preload.geckox.utils.d;
import com.bytedance.sdk.openadsdk.preload.geckox.utils.f;
import com.bytedance.sdk.openadsdk.preload.geckox.utils.i;
import com.bytedance.sdk.openadsdk.preload.geckox.utils.k;
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: compiled from: AbandonChannelClenUtils.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public class a {
    public static void a(final Context context, Map<String, ComponentModel.b> map, File file, final com.bytedance.sdk.openadsdk.preload.geckox.e.a aVar) {
        if (map == null || map.isEmpty()) {
            return;
        }
        final List<C0080a> listA = null;
        try {
            listA = a(map, file);
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (listA == null) {
            return;
        }
        f.a().execute(new Runnable() { // from class: com.bytedance.sdk.openadsdk.preload.geckox.a.a.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    a.b(context, listA, aVar);
                } catch (Exception e2) {
                    com.bytedance.sdk.openadsdk.preload.geckox.h.b.a("clean-channel", "", e2);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(Context context, List<C0080a> list, com.bytedance.sdk.openadsdk.preload.geckox.e.a aVar) {
        if (list == null || list.isEmpty()) {
            return;
        }
        for (C0080a c0080a : list) {
            File file = c0080a.e;
            long jUptimeMillis = SystemClock.uptimeMillis();
            boolean zA = d.a(file);
            long jUptimeMillis2 = SystemClock.uptimeMillis();
            if (zA) {
                if (aVar != null) {
                    aVar.b(c0080a.b);
                }
                b.a(context).a(c0080a.a, c0080a.b, c0080a.c, 200, c0080a.d, 0, null, jUptimeMillis2 - jUptimeMillis, 1);
            } else {
                b.a(context).a(c0080a.a, c0080a.b, c0080a.c, 201, c0080a.d, 601, "delete failed", jUptimeMillis2 - jUptimeMillis, 1);
            }
        }
    }

    private static List<C0080a> a(Map<String, ComponentModel.b> map, File file) {
        ComponentModel.b value;
        Iterator<Map.Entry<String, ComponentModel.b>> it;
        Iterator<ComponentModel.a> it2;
        File file2;
        List<Long> listB;
        File file3;
        List<Long> listB2;
        ArrayList arrayList = new ArrayList();
        Iterator<Map.Entry<String, ComponentModel.b>> it3 = map.entrySet().iterator();
        while (it3.hasNext()) {
            Map.Entry<String, ComponentModel.b> next = it3.next();
            String key = next.getKey();
            File file4 = new File(file, key);
            if (file4.isDirectory() && (value = next.getValue()) != null && value.a != null && !value.a.isEmpty()) {
                List<ComponentModel.a> list = value.a;
                HashSet hashSet = new HashSet();
                Iterator<ComponentModel.a> it4 = list.iterator();
                while (it4.hasNext()) {
                    ComponentModel.a next2 = it4.next();
                    String str = next2.a;
                    if (!hashSet.contains(str)) {
                        hashSet.add(str);
                        int i = next2.b;
                        List<Long> list2 = next2.c;
                        File file5 = new File(file4, str);
                        String str2 = "";
                        String str3 = "--pending-delete";
                        if (i != 1) {
                            if (i != 2) {
                                if (i == 3) {
                                    File file6 = new File(file4, str);
                                    File file7 = new File(file4, str + "--pending-delete");
                                    file6.renameTo(file7);
                                    arrayList.add(new C0080a(key, str, i, 0L, file7));
                                }
                            } else if (list2 != null && (listB2 = k.b(file5)) != null && !listB2.isEmpty()) {
                                for (Long l : listB2) {
                                    if (list2.get(0).longValue() > l.longValue()) {
                                        File file8 = new File(file5, l + str3);
                                        new File(file5, l + str2).renameTo(file8);
                                        arrayList.add(new C0080a(key, str, i, l.longValue(), file8));
                                    }
                                    it3 = it3;
                                    str3 = str3;
                                    str2 = str2;
                                    list2 = list2;
                                    it4 = it4;
                                    file5 = file5;
                                    file4 = file4;
                                }
                            }
                            it = it3;
                            it2 = it4;
                            file2 = file4;
                        } else {
                            it = it3;
                            it2 = it4;
                            File file9 = file5;
                            file2 = file4;
                            if (list2 != null && (listB = k.b(file9)) != null && !listB.isEmpty()) {
                                for (Iterator<Long> it5 = listB.iterator(); it5.hasNext(); it5 = it5) {
                                    Long next3 = it5.next();
                                    if (list2.contains(next3)) {
                                        File file10 = file9;
                                        File file11 = new File(file10, next3 + "--pending-delete");
                                        new File(file10, next3 + "").renameTo(file11);
                                        file3 = file10;
                                        arrayList.add(new C0080a(key, str, i, next3.longValue(), file11));
                                    } else {
                                        file3 = file9;
                                    }
                                    file9 = file3;
                                }
                            }
                        }
                        it3 = it;
                        it4 = it2;
                        file4 = file2;
                    }
                }
            }
        }
        return arrayList;
    }

    public static List<StatisticModel.PackageStatisticModel> a(Context context) {
        return b.a(context).a();
    }

    public static void a(com.bytedance.sdk.openadsdk.preload.geckox.b bVar) {
        if (bVar.c()) {
            Common common = new Common(bVar.j(), bVar.n(), bVar.q(), com.bytedance.sdk.openadsdk.preload.geckox.utils.a.b(bVar.a()), i.a(bVar.a()), bVar.k(), bVar.l());
            StatisticModel statisticModel = new StatisticModel();
            statisticModel.common = common;
            statisticModel.packages.addAll(a(bVar.a()));
            if (statisticModel.packages.isEmpty()) {
                return;
            }
            String str = "https://" + bVar.i() + "/gecko/server/packages/stats";
            String strA = com.bytedance.sdk.openadsdk.preload.geckox.c.b.a().b().a(statisticModel);
            for (int i = 0; i < 3; i++) {
                try {
                    a(bVar, str, strA);
                    return;
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            com.bytedance.sdk.openadsdk.preload.geckox.h.b.a("clean-channel", "upload failed", strA);
        }
    }

    private static void a(com.bytedance.sdk.openadsdk.preload.geckox.b bVar, String str, String str2) throws Exception {
        com.bytedance.sdk.openadsdk.preload.geckox.i.c cVarA = bVar.h().a(str, str2);
        if (cVarA.c != 200) {
            throw new NetworkErrorException("net work get failed, code: " + cVarA.c + ", url:" + str);
        }
        if (new JSONObject(cVarA.b).getInt("status") != 0) {
            throw new RuntimeException("upload failed");
        }
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.preload.geckox.a.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AbandonChannelClenUtils.java */
    private static class C0080a {
        String a;
        String b;
        int c;
        long d;
        File e;

        C0080a(String str, String str2, int i, long j, File file) {
            this.a = str;
            this.b = str2;
            this.c = i;
            this.d = j;
            this.e = file;
        }
    }
}
