package com.bytedance.sdk.openadsdk.core.widget.webview.a;

import android.text.TextUtils;
import com.bytedance.sdk.adnet.b.i;
import com.bytedance.sdk.adnet.b.j;
import com.bytedance.sdk.openadsdk.core.e.m;
import com.bytedance.sdk.openadsdk.core.g;
import com.bytedance.sdk.openadsdk.core.n;
import com.bytedance.sdk.openadsdk.utils.af;
import com.bytedance.sdk.openadsdk.utils.ag;
import com.bytedance.sdk.openadsdk.utils.q;
import com.unity3d.ads.metadata.MediationMetaData;
import com.vungle.warren.model.AdvertisementDBAdapter;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: compiled from: TmplDiffManager.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public class d {
    private static volatile d a;
    private AtomicBoolean b;
    private AtomicBoolean c = new AtomicBoolean(false);
    private CopyOnWriteArrayList<j> d = new CopyOnWriteArrayList<>();
    private CopyOnWriteArrayList<i> e = new CopyOnWriteArrayList<>();

    public static d a() {
        if (a == null) {
            synchronized (d.class) {
                if (a == null) {
                    a = new d();
                }
            }
        }
        return a;
    }

    private d() {
        d();
    }

    private void d() {
        this.b = new AtomicBoolean(false);
    }

    public m a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return c.a().a(str);
    }

    public Set<String> b(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return c.a().b(str);
    }

    public void b() {
        d();
    }

    private void e() {
        if (n.h() == null) {
            return;
        }
        int iB = n.h().b();
        if (iB <= 0) {
            iB = 100;
        }
        List<m> listB = c.a().b();
        q.e("TmplDiffManager", "The number of templates currently stored is " + listB.size());
        if (listB.isEmpty() || iB >= listB.size()) {
            q.b("TmplDiffManager", "end doCheckAndDeleteTask maxTplCnt,local size" + iB + "," + listB.size());
            return;
        }
        TreeMap treeMap = new TreeMap();
        for (m mVar : listB) {
            treeMap.put(mVar.g(), mVar);
        }
        HashSet hashSet = new HashSet();
        int size = (int) (listB.size() - (iB * 0.75f));
        int i = 0;
        for (Map.Entry entry : treeMap.entrySet()) {
            if (entry != null && i < size) {
                i++;
                ((Long) entry.getKey()).longValue();
                m mVar2 = (m) entry.getValue();
                if (mVar2 != null) {
                    hashSet.add(mVar2.b());
                }
            }
        }
        a(hashSet);
        this.b.set(false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private JSONObject a(String str, boolean z) {
        if (this.c.get()) {
            return null;
        }
        i iVarA = i.a();
        j jVar = new j(0, af.b(str), iVarA);
        jVar.setResponseOnMain(false).setShouldCache(false).build(com.bytedance.sdk.openadsdk.j.e.c().e());
        if (z) {
            this.d.add(jVar);
            this.e.add(iVarA);
        }
        try {
            com.bytedance.sdk.adnet.core.m mVar = iVarA.get();
            if (mVar != null && mVar.a() && mVar.a != 0) {
                return new JSONObject((String) mVar.a);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    public void a(com.bytedance.sdk.openadsdk.core.e.i iVar) {
        if (iVar == null || iVar.z() == null) {
            return;
        }
        String strB = iVar.z().b();
        String strD = iVar.z().d();
        String strC = iVar.z().c();
        String strE = iVar.z().e();
        String strA = iVar.z().a();
        int iD = ag.d(iVar.S());
        a(com.bytedance.sdk.openadsdk.core.h.f.a().a(strB).b(strC).c(strD).d(strE).e(strA), iD + "");
    }

    public void a(com.bytedance.sdk.openadsdk.core.h.f fVar, String str) {
        if (fVar == null) {
            q.e("TmplDiffManager", "saveTemplate error: tplInfo == null");
            return;
        }
        final String str2 = fVar.a;
        final String str3 = fVar.c;
        final String str4 = fVar.b;
        final String str5 = fVar.d;
        final String str6 = fVar.e;
        if (TextUtils.isEmpty(str)) {
            str = g.b().d();
        }
        final String str7 = str;
        if (TextUtils.isEmpty(str2)) {
            q.e("TmplDiffManager", "saveTemplate error:tmpId is empty");
        } else {
            com.bytedance.sdk.openadsdk.l.e.a(new com.bytedance.sdk.openadsdk.l.g("_saveTemplate") { // from class: com.bytedance.sdk.openadsdk.core.widget.webview.a.d.1
                @Override // java.lang.Runnable
                public void run() {
                    d.this.a(str2, str3, str4, str5, str6, str7);
                }
            }, 10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void a(String str, String str2, String str3, String str4, String str5, String str6) {
        if (a(str) != null) {
            if (!TextUtils.isEmpty(str4) && !TextUtils.isEmpty(str3)) {
                b(str6, str, str3, str2, str4, str5);
            }
            return;
        } else if (TextUtils.isEmpty(str4) || TextUtils.isEmpty(str3)) {
            a(str2, str6, str);
        } else {
            b(str6, str, str3, str2, str4, str5);
        }
        boolean zB = f.b(str5);
        if (!a.e() || zB) {
            b.a().a(true);
        }
    }

    private void b(String str, String str2, String str3, String str4, String str5, String str6) {
        c.a().a(new m().a(str).b(str2).c(str3).d(str4).e(str5).f(str6).a(Long.valueOf(System.currentTimeMillis())));
        e();
    }

    private void a(String str, String str2, String str3) {
        JSONObject jSONObjectA;
        if (TextUtils.isEmpty(str) || (jSONObjectA = a(str, true)) == null) {
            return;
        }
        String strOptString = jSONObjectA.optString(AdvertisementDBAdapter.AdvertisementColumns.COLUMN_MD5);
        String strOptString2 = jSONObjectA.optString(MediationMetaData.KEY_VERSION);
        String strOptString3 = jSONObjectA.optString("data");
        if (TextUtils.isEmpty(strOptString) || TextUtils.isEmpty(strOptString2) || TextUtils.isEmpty(strOptString3)) {
            return;
        }
        m mVarA = new m().a(str2).b(str3).c(strOptString).d(str).e(strOptString3).f(strOptString2).a(Long.valueOf(System.currentTimeMillis()));
        c.a().a(mVarA);
        e();
        if (f.b(strOptString2)) {
            mVarA.f(strOptString2);
            b.a().a(true);
        }
    }

    public void a(Set<String> set) {
        try {
            c.a().a(set);
        } catch (Throwable th) {
            q.b("TmplDiffManager", th.getMessage());
        }
    }

    private void f() {
        CopyOnWriteArrayList<j> copyOnWriteArrayList = this.d;
        if (copyOnWriteArrayList != null) {
            copyOnWriteArrayList.clear();
        }
        CopyOnWriteArrayList<i> copyOnWriteArrayList2 = this.e;
        if (copyOnWriteArrayList2 != null) {
            copyOnWriteArrayList2.clear();
        }
    }

    public void a(boolean z) {
        this.c.set(z);
    }

    public void c() {
        this.c.set(true);
        CopyOnWriteArrayList<i> copyOnWriteArrayList = this.e;
        if (copyOnWriteArrayList != null && copyOnWriteArrayList.size() > 0) {
            for (i iVar : this.e) {
                if (iVar != null) {
                    try {
                        if (!iVar.isDone() || !iVar.isCancelled()) {
                            iVar.cancel(true);
                        }
                    } catch (Throwable unused) {
                    }
                }
            }
        }
        CopyOnWriteArrayList<j> copyOnWriteArrayList2 = this.d;
        if (copyOnWriteArrayList2 != null && copyOnWriteArrayList2.size() > 0) {
            for (j jVar : this.d) {
                if (jVar != null) {
                    jVar.cancel();
                }
            }
        }
        f();
    }
}
