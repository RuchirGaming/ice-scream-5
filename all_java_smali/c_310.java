package com.bytedance.sdk.openadsdk.preload.geckox.d;

import android.accounts.NetworkErrorException;
import android.content.Context;
import android.util.Pair;
import com.bytedance.sdk.openadsdk.preload.geckox.model.CheckRequestBodyModel;
import com.bytedance.sdk.openadsdk.preload.geckox.model.Common;
import com.bytedance.sdk.openadsdk.preload.geckox.model.ComponentModel;
import com.bytedance.sdk.openadsdk.preload.geckox.model.Response;
import com.bytedance.sdk.openadsdk.preload.geckox.model.UpdatePackage;
import java.io.File;
import java.io.FileFilter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: GetServerChannelVersionInterceptorMulti.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public class c extends com.bytedance.sdk.openadsdk.preload.b.d<Map<String, List<Pair<String, Long>>>, List<UpdatePackage>> {
    private com.bytedance.sdk.openadsdk.preload.geckox.b d;
    private Map<String, Map<String, Object>> e;
    private Map<String, List<CheckRequestBodyModel.TargetChannel>> f;
    private com.bytedance.sdk.openadsdk.preload.geckox.e.a g;
    private String h;
    private com.bytedance.sdk.openadsdk.preload.geckox.statistic.model.b i = new com.bytedance.sdk.openadsdk.preload.geckox.statistic.model.b();

    @Override // com.bytedance.sdk.openadsdk.preload.b.d
    protected void a(Object... objArr) {
        super.a(objArr);
        this.d = (com.bytedance.sdk.openadsdk.preload.geckox.b) objArr[0];
        this.e = (Map) objArr[1];
        this.f = (Map) objArr[2];
        this.g = (com.bytedance.sdk.openadsdk.preload.geckox.e.a) objArr[3];
        this.h = (String) objArr[4];
    }

    @Override // com.bytedance.sdk.openadsdk.preload.b.d
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Object a_(com.bytedance.sdk.openadsdk.preload.b.b<List<UpdatePackage>> bVar, Map<String, List<Pair<String, Long>>> map) throws Exception {
        List<Pair<String, com.bytedance.sdk.openadsdk.preload.geckox.g.a>> listC;
        com.bytedance.sdk.openadsdk.preload.geckox.h.b.a("gecko-debug-tag", "start get server channel version[v3]... local channel version:", map);
        Map<String, List<UpdatePackage>> mapB = b(map);
        com.bytedance.sdk.openadsdk.preload.geckox.statistic.e.a(this.d, this.i);
        a(mapB);
        ArrayList arrayList = new ArrayList();
        Iterator<Map.Entry<String, List<UpdatePackage>>> it = mapB.entrySet().iterator();
        while (it.hasNext()) {
            arrayList.addAll(it.next().getValue());
        }
        Object objA = null;
        try {
            listC = c(arrayList);
            try {
                objA = bVar.a(arrayList);
                b(listC);
                com.bytedance.sdk.openadsdk.preload.geckox.h.b.a("gecko-debug-tag", "all channel update finished");
            } catch (Throwable th) {
                th = th;
                try {
                    com.bytedance.sdk.openadsdk.preload.geckox.h.b.b("gecko-debug-tag", "filterChannel:", th);
                    b(listC);
                    com.bytedance.sdk.openadsdk.preload.geckox.h.b.a("gecko-debug-tag", "all channel update finished");
                } catch (Throwable th2) {
                    b(listC);
                    com.bytedance.sdk.openadsdk.preload.geckox.h.b.a("gecko-debug-tag", "all channel update finished");
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            th = th3;
            listC = null;
        }
        a(arrayList);
        return objA;
    }

    private void a(List<UpdatePackage> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        for (UpdatePackage updatePackage : list) {
            com.bytedance.sdk.openadsdk.preload.geckox.a.c.a(new File(new File(this.d.m(), updatePackage.getAccessKey()), updatePackage.getChannel()).getAbsolutePath());
        }
    }

    private void b(List<Pair<String, com.bytedance.sdk.openadsdk.preload.geckox.g.a>> list) {
        if (list == null) {
            return;
        }
        Iterator<Pair<String, com.bytedance.sdk.openadsdk.preload.geckox.g.a>> it = list.iterator();
        while (it.hasNext()) {
            try {
                ((com.bytedance.sdk.openadsdk.preload.geckox.g.a) it.next().second).a();
            } catch (Exception e) {
                com.bytedance.sdk.openadsdk.preload.geckox.h.b.b("gecko-debug-tag", "releaseLock:", e);
            }
        }
    }

    private List<Pair<String, com.bytedance.sdk.openadsdk.preload.geckox.g.a>> c(List<UpdatePackage> list) {
        if (list == null || list.isEmpty()) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (UpdatePackage updatePackage : list) {
            try {
                File file = new File(new File(this.d.m(), updatePackage.getAccessKey()), updatePackage.getChannel());
                if (file.isFile()) {
                    com.bytedance.sdk.openadsdk.preload.geckox.utils.d.a(file);
                }
                if (!file.mkdirs() && !file.isDirectory()) {
                    com.bytedance.sdk.openadsdk.preload.geckox.h.b.a("gecko-debug-tag", "can not create channel dir：", file.getAbsolutePath());
                    throw new RuntimeException("can not create channel dir:" + file.getAbsolutePath());
                }
                com.bytedance.sdk.openadsdk.preload.geckox.g.a aVarA = com.bytedance.sdk.openadsdk.preload.geckox.g.a.a(file.getAbsolutePath() + File.separator + "update.lock");
                if (aVarA != null) {
                    arrayList.add(new Pair(updatePackage.getChannel(), aVarA));
                    arrayList2.add(updatePackage);
                } else {
                    a(this.g, updatePackage.getChannel());
                }
            } catch (Exception e) {
                com.bytedance.sdk.openadsdk.preload.geckox.h.b.b("gecko-debug-tag", "filterChannel:", e);
                a(updatePackage.getChannel(), this.g, e);
            }
        }
        list.clear();
        list.addAll(arrayList2);
        return arrayList;
    }

    private void a(com.bytedance.sdk.openadsdk.preload.geckox.e.a aVar, String str) {
        if (aVar == null) {
            return;
        }
        try {
            aVar.a(str);
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.preload.geckox.h.b.a("gecko-debug-tag", "onUpdating:", th);
        }
    }

    private void a(String str, com.bytedance.sdk.openadsdk.preload.geckox.e.a aVar, Exception exc) {
        if (aVar == null) {
            return;
        }
        try {
            aVar.a(str, exc);
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.preload.geckox.h.b.a("gecko-debug-tag", "onUpdateFailed:", th);
        }
    }

    private void a(Map<String, List<UpdatePackage>> map) {
        Iterator<Map.Entry<String, List<UpdatePackage>>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            Iterator<UpdatePackage> it2 = it.next().getValue().iterator();
            while (it2.hasNext()) {
                UpdatePackage next = it2.next();
                long localVersion = next.getLocalVersion();
                long version = next.getVersion();
                if (version < localVersion) {
                    a(it2, next, localVersion, version);
                }
            }
        }
    }

    private void a(Iterator<UpdatePackage> it, UpdatePackage updatePackage, long j, long j2) {
        com.bytedance.sdk.openadsdk.preload.geckox.h.b.a("gecko-debug-tag", updatePackage.getChannel(), "rollback：", Long.valueOf(j), "->", Long.valueOf(j2));
        File[] fileArrListFiles = new File(this.d.m(), updatePackage.getAccessKey() + File.separator + updatePackage.getChannel()).listFiles(new FileFilter() { // from class: com.bytedance.sdk.openadsdk.preload.geckox.d.c.1
            @Override // java.io.FileFilter
            public boolean accept(File file) {
                return file.isDirectory();
            }
        });
        if (fileArrListFiles == null || fileArrListFiles.length == 0) {
            return;
        }
        for (File file : fileArrListFiles) {
            try {
                long j3 = Long.parseLong(file.getName());
                if (j3 > j2) {
                    final File file2 = new File(file.getParent(), file.getName() + "--pending-delete");
                    file.renameTo(file2);
                    com.bytedance.sdk.openadsdk.preload.geckox.utils.f.a().execute(new Runnable() { // from class: com.bytedance.sdk.openadsdk.preload.geckox.d.c.2
                        @Override // java.lang.Runnable
                        public void run() {
                            com.bytedance.sdk.openadsdk.preload.geckox.utils.d.a(file2);
                        }
                    });
                } else if (j3 == j2) {
                    it.remove();
                }
            } catch (Exception unused) {
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private Map<String, List<UpdatePackage>> b(Map<String, List<Pair<String, Long>>> map) throws Exception {
        String strC = c(map);
        String str = "https://" + this.d.i() + "/gecko/server/v3/package";
        try {
            this.i.f = com.bytedance.sdk.openadsdk.preload.geckox.utils.i.a(this.d.a());
            com.bytedance.sdk.openadsdk.preload.geckox.i.c cVarA = this.d.h().a(str, strC);
            this.i.g = cVarA.c;
            this.i.d = cVarA.d;
            this.i.e = com.bytedance.sdk.openadsdk.preload.geckox.statistic.model.b.a(cVarA.a);
            if (cVarA.c == 200) {
                String str2 = cVarA.b;
                com.bytedance.sdk.openadsdk.preload.geckox.h.b.a("gecko-debug-tag", "response:", str2);
                try {
                    Response response = (Response) com.bytedance.sdk.openadsdk.preload.geckox.c.b.a().b().a(str2, new com.bytedance.sdk.openadsdk.preload.a.c.a<Response<ComponentModel>>() { // from class: com.bytedance.sdk.openadsdk.preload.geckox.d.c.3
                    }.b());
                    if (response.status == 0) {
                        if (response.data == 0) {
                            this.i.d = "check update error：response.data==null";
                            com.bytedance.sdk.openadsdk.preload.geckox.statistic.e.a(this.d, this.i);
                            throw new a("check update error：response.data==null");
                        }
                        com.bytedance.sdk.openadsdk.preload.geckox.a.a.a(this.d.a(), ((ComponentModel) response.data).getUniversalStrategies(), this.d.m(), this.g);
                        Map<String, List<UpdatePackage>> packages = ((ComponentModel) response.data).getPackages();
                        if (packages == null || packages.isEmpty()) {
                            com.bytedance.sdk.openadsdk.preload.geckox.a.a.a(this.d);
                            return new HashMap();
                        }
                        for (String str3 : this.d.e()) {
                            List<UpdatePackage> list = packages.get(str3);
                            if (list != null && !list.isEmpty()) {
                                for (UpdatePackage updatePackage : list) {
                                    updatePackage.setAccessKey(str3);
                                    updatePackage.setLocalVersion(a(map.get(str3), updatePackage.getChannel()));
                                }
                            }
                        }
                        return packages;
                    }
                    if (response.status == 2000) {
                        com.bytedance.sdk.openadsdk.preload.geckox.a.a.a(this.d);
                        return new HashMap();
                    }
                    String str4 = "check update error，unknow status code，response.status：" + response.status;
                    this.i.d = str4;
                    com.bytedance.sdk.openadsdk.preload.geckox.statistic.e.a(this.d, this.i);
                    throw new a(str4);
                } catch (Exception e) {
                    this.i.d = "json parse failed：" + e.getMessage();
                    com.bytedance.sdk.openadsdk.preload.geckox.statistic.e.a(this.d, this.i);
                    throw new b("json parse failed：" + str2 + " caused by:" + e.getMessage(), e);
                }
            }
            throw new NetworkErrorException("net work get failed, code: " + cVarA.c + ", url:" + str);
        } catch (Exception e2) {
            com.bytedance.sdk.openadsdk.preload.geckox.statistic.e.a(this.d, this.i);
            throw new C0082c("request failed：url:" + str + ", caused by:" + e2.getMessage(), e2);
        }
    }

    private long a(List<Pair<String, Long>> list, String str) {
        for (Pair<String, Long> pair : list) {
            if (((String) pair.first).equals(str)) {
                return ((Long) pair.second).longValue();
            }
        }
        return 0L;
    }

    private String c(Map<String, List<Pair<String, Long>>> map) {
        List<CheckRequestBodyModel.TargetChannel> list;
        CheckRequestBodyModel checkRequestBodyModel = new CheckRequestBodyModel();
        Context contextA = this.d.a();
        checkRequestBodyModel.setCommon(new Common(this.d.j(), this.d.n(), this.d.q(), com.bytedance.sdk.openadsdk.preload.geckox.utils.a.b(contextA), com.bytedance.sdk.openadsdk.preload.geckox.utils.i.a(contextA), this.d.k(), this.d.l()));
        HashMap map2 = new HashMap();
        for (Map.Entry<String, List<Pair<String, Long>>> entry : map.entrySet()) {
            HashMap map3 = new HashMap();
            for (Pair<String, Long> pair : entry.getValue()) {
                CheckRequestBodyModel.LocalChannel localChannel = new CheckRequestBodyModel.LocalChannel();
                localChannel.localVersion = (Long) pair.second;
                map3.put(pair.first, localChannel);
            }
            map2.put(entry.getKey(), map3);
        }
        this.i.a = com.bytedance.sdk.openadsdk.preload.geckox.c.b.a().b().a(map2);
        checkRequestBodyModel.setLocal(map2);
        HashMap map4 = new HashMap();
        for (String str : this.d.e()) {
            CheckRequestBodyModel.Group group = new CheckRequestBodyModel.Group();
            group.groupName = this.h;
            Map<String, List<CheckRequestBodyModel.TargetChannel>> map5 = this.f;
            if (map5 != null && !map5.isEmpty() && (list = this.f.get(str)) != null && !list.isEmpty()) {
                group.targetChannels = new ArrayList();
                group.targetChannels.addAll(list);
            }
            map4.put(str, group);
        }
        this.i.b = com.bytedance.sdk.openadsdk.preload.geckox.c.b.a().b().a(map4);
        checkRequestBodyModel.setDeployments(map4);
        if (this.e != null) {
            this.i.c = com.bytedance.sdk.openadsdk.preload.geckox.c.b.a().b().a(this.e);
            checkRequestBodyModel.setCustom(this.e);
        }
        return com.bytedance.sdk.openadsdk.preload.geckox.c.b.a().b().a(checkRequestBodyModel);
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.preload.geckox.d.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: GetServerChannelVersionInterceptorMulti.java */
    public static class C0082c extends RuntimeException {
        C0082c(String str, Throwable th) {
            super(str, th);
        }
    }

    /* JADX INFO: compiled from: GetServerChannelVersionInterceptorMulti.java */
    public static class b extends RuntimeException {
        b(String str, Throwable th) {
            super(str, th);
        }
    }

    /* JADX INFO: compiled from: GetServerChannelVersionInterceptorMulti.java */
    public static class a extends RuntimeException {
        a(String str) {
            super(str);
        }
    }
}
