package com.bytedance.sdk.openadsdk.core.widget.webview.a;

import com.bytedance.sdk.adnet.b.i;
import com.bytedance.sdk.adnet.core.m;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.core.e.l;
import com.bytedance.sdk.openadsdk.core.n;
import com.bytedance.sdk.openadsdk.l.g;
import com.bytedance.sdk.openadsdk.utils.q;
import com.vungle.warren.model.Advertisement;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: TemplateManager.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public class b {
    private static File a;
    private static volatile b b;
    private AtomicBoolean c = new AtomicBoolean(true);
    private AtomicBoolean d = new AtomicBoolean(false);
    private boolean e = false;
    private CopyOnWriteArrayList<com.bytedance.sdk.adnet.b.c> f = new CopyOnWriteArrayList<>();
    private CopyOnWriteArrayList<i> g = new CopyOnWriteArrayList<>();
    private AtomicBoolean h = new AtomicBoolean(false);
    private AtomicInteger i = new AtomicInteger(0);
    private AtomicLong j = new AtomicLong();

    public static b a() {
        if (b == null) {
            synchronized (b.class) {
                if (b == null) {
                    b = new b();
                }
            }
        }
        return b;
    }

    private b() {
        h();
    }

    public void b() {
        h();
    }

    private void h() {
        q.b("TemplateManager", "init......1");
        com.bytedance.sdk.openadsdk.l.e.a(new g("TemplateManager_init") { // from class: com.bytedance.sdk.openadsdk.core.widget.webview.a.b.1
            @Override // java.lang.Runnable
            public void run() throws Throwable {
                f.a();
                b.this.c.set(false);
                q.b("TemplateManager", "init......2");
                b.this.i();
                b.this.e();
                q.b("TemplateManager", "init......3");
            }
        }, 10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i() throws Throwable {
        q.b("TemplateManager", "check template usable1");
        l lVarB = f.b();
        if (lVarB == null || !lVarB.e()) {
            q.b("TemplateManager", "check template usable2");
            return;
        }
        boolean z = true;
        for (l.a aVar : lVarB.d()) {
            String strA = aVar.a();
            File file = new File(f(), com.bytedance.sdk.openadsdk.utils.i.a(strA));
            String strA2 = com.bytedance.sdk.openadsdk.utils.i.a(file);
            if (!file.exists() || !file.isFile() || aVar.b() == null || !aVar.b().equals(strA2)) {
                z = false;
                q.b("TemplateManager", "check template usable3: " + strA + "," + file.getAbsolutePath());
                break;
            }
        }
        if (!z) {
            f.d();
        }
        q.b("TemplateManager", "check template usable4: " + z);
        this.e = z;
    }

    public boolean c() {
        return this.e;
    }

    public l d() {
        return f.b();
    }

    public void e() {
        a(false);
    }

    public void a(boolean z) {
        m mVar;
        if (this.c.get()) {
            q.b("TemplateManager", "loadTemplate error1");
            return;
        }
        try {
            if (this.d.get()) {
                if (z) {
                    this.i.getAndIncrement();
                }
                q.b("TemplateManager", "loadTemplate error2: " + z);
                return;
            }
            q.b("TemplateManager", "init......5");
            this.d.set(true);
            l lVarA = n.f().a();
            l lVarB = f.b();
            if (lVarA != null && lVarA.e()) {
                q.b("TemplateManager", "init......7");
                if (!f.b(lVarA.b())) {
                    this.d.set(false);
                    this.j.set(System.currentTimeMillis());
                    q.b("TemplateManager", "loadTemplate error4");
                    return;
                }
                q.b("TemplateManager", "init......8");
                ArrayList<l.a> arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                if (lVarB == null || lVarB.d().isEmpty()) {
                    arrayList2.addAll(lVarA.d());
                    q.b("TemplateManager", "loadTemplate update1");
                } else if (lVarA.d().isEmpty()) {
                    arrayList.addAll(lVarB.d());
                    q.b("TemplateManager", "loadTemplate update2");
                } else {
                    for (l.a aVar : lVarA.d()) {
                        if (!lVarB.d().contains(aVar)) {
                            arrayList2.add(aVar);
                        } else {
                            l.a aVarA = f.a(aVar.a());
                            if (aVarA != null && aVar.b() != null && !aVar.b().equals(aVarA.b())) {
                                arrayList2.add(aVar);
                            }
                        }
                    }
                    for (l.a aVar2 : lVarB.d()) {
                        if (!lVarA.d().contains(aVar2)) {
                            arrayList.add(aVar2);
                        }
                    }
                    q.b("TemplateManager", "loadTemplate update3");
                }
                q.b("TemplateManager", "init......9");
                for (l.a aVar3 : arrayList2) {
                    if (this.h.get()) {
                        q.e("TemplateManager", "isCancel, The end of the mission is....0");
                        return;
                    }
                    String strA = aVar3.a();
                    File file = new File(f(), com.bytedance.sdk.openadsdk.utils.i.a(strA));
                    File file2 = new File(file + ".tmp");
                    if (file.exists()) {
                        try {
                            file.delete();
                        } catch (Throwable unused) {
                        }
                    }
                    if (file2.exists()) {
                        try {
                            file2.delete();
                        } catch (Throwable unused2) {
                        }
                    }
                    i iVarA = i.a();
                    com.bytedance.sdk.adnet.b.c cVar = new com.bytedance.sdk.adnet.b.c(file.getAbsolutePath(), strA, iVarA);
                    cVar.build(com.bytedance.sdk.openadsdk.j.e.c().d());
                    this.f.add(cVar);
                    this.g.add(iVarA);
                    try {
                        mVar = iVarA.get();
                    } catch (Throwable unused3) {
                        mVar = null;
                    }
                    if (mVar == null || !mVar.a()) {
                        this.d.set(false);
                        a(arrayList2);
                        q.b("TemplateManager", "loadTemplate error5");
                        j();
                        return;
                    }
                }
                j();
                for (l.a aVar4 : arrayList) {
                    if (this.h.get()) {
                        q.e("TemplateManager", "isCancel, The end of the mission is....1");
                        return;
                    }
                    File file3 = new File(f(), com.bytedance.sdk.openadsdk.utils.i.a(aVar4.a()));
                    File file4 = new File(file3 + ".tmp");
                    if (file3.exists()) {
                        try {
                            file3.delete();
                        } catch (Throwable unused4) {
                        }
                    }
                    if (file4.exists()) {
                        file4.delete();
                    }
                }
                if (this.h.get()) {
                    q.e("TemplateManager", "isCancel, The end of the mission is....2");
                    return;
                }
                f.a(lVarA);
                f.c();
                q.b("TemplateManager", "loadTemplate update success: " + lVarA.b());
                i();
                this.d.set(false);
                this.j.set(System.currentTimeMillis());
                k();
                return;
            }
            this.d.set(false);
            a(109);
            q.b("TemplateManager", "loadTemplate error3");
        } catch (Throwable th) {
            q.a("TemplateManager", "loadTemplate error: ", th);
        }
    }

    private void j() {
        q.e("TemplateManager", "task execute done , clearCurrentExecuteTaskList");
        CopyOnWriteArrayList<com.bytedance.sdk.adnet.b.c> copyOnWriteArrayList = this.f;
        if (copyOnWriteArrayList != null) {
            copyOnWriteArrayList.clear();
        }
        CopyOnWriteArrayList<i> copyOnWriteArrayList2 = this.g;
        if (copyOnWriteArrayList2 != null) {
            copyOnWriteArrayList2.clear();
        }
    }

    private void a(int i) {
        com.bytedance.sdk.openadsdk.i.a.a().b(com.bytedance.sdk.openadsdk.i.a.b.b().b(i).f(com.bytedance.sdk.openadsdk.core.f.a(i)));
    }

    private void k() {
        if (this.i.getAndSet(0) <= 0 || System.currentTimeMillis() - this.j.get() <= TTAdConstant.AD_MAX_EVENT_TIME) {
            return;
        }
        e();
    }

    private void a(List<l.a> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        Iterator<l.a> it = list.iterator();
        while (it.hasNext()) {
            File file = new File(f(), com.bytedance.sdk.openadsdk.utils.i.a(it.next().a()));
            File file2 = new File(file + ".tmp");
            if (file.exists()) {
                try {
                    file.delete();
                } catch (Throwable unused) {
                }
            }
            if (file2.exists()) {
                try {
                    file2.delete();
                } catch (Throwable unused2) {
                }
            }
        }
    }

    public static File f() {
        if (a == null) {
            try {
                File file = new File(new File(n.a().getCacheDir(), "tt_tmpl_pkg"), Advertisement.KEY_TEMPLATE);
                file.mkdirs();
                a = file;
            } catch (Throwable th) {
                q.c("TemplateManager", "getTemplateDir error", th);
            }
        }
        return a;
    }

    public void b(boolean z) {
        this.h.set(z);
    }

    public void g() {
        this.h.set(true);
        CopyOnWriteArrayList<i> copyOnWriteArrayList = this.g;
        if (copyOnWriteArrayList != null && copyOnWriteArrayList.size() > 0) {
            for (i iVar : this.g) {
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
        CopyOnWriteArrayList<com.bytedance.sdk.adnet.b.c> copyOnWriteArrayList2 = this.f;
        if (copyOnWriteArrayList2 != null && copyOnWriteArrayList2.size() > 0) {
            for (com.bytedance.sdk.adnet.b.c cVar : this.f) {
                if (cVar != null) {
                    cVar.cancel();
                }
            }
        }
        j();
        this.e = false;
        this.d.set(false);
    }
}
