package com.fyber.inneractive.sdk.player.c.j.a;

import android.os.ConditionVariable;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class k implements a {
    final File a;
    final i b;
    a.C0111a c;
    private final f d;
    private final HashMap<String, g> e;
    private final HashMap<String, ArrayList<a.b>> f;
    private long g;

    public k(File file, f fVar) {
        this(file, fVar, (byte) 0);
    }

    /* JADX WARN: Type inference failed for: r4v3, types: [com.fyber.inneractive.sdk.player.c.j.a.k$1] */
    private k(File file, f fVar, byte b) {
        this.g = 0L;
        this.a = file;
        this.d = fVar;
        this.e = new HashMap<>();
        this.b = new i(file);
        this.f = new HashMap<>();
        final ConditionVariable conditionVariable = new ConditionVariable();
        new Thread("SimpleCache.initialize()") { // from class: com.fyber.inneractive.sdk.player.c.j.a.k.1
            @Override // java.lang.Thread, java.lang.Runnable
            public final void run() {
                synchronized (k.this) {
                    conditionVariable.open();
                    try {
                        k kVar = k.this;
                        if (!kVar.a.exists()) {
                            kVar.a.mkdirs();
                        } else {
                            i iVar = kVar.b;
                            com.fyber.inneractive.sdk.player.c.k.a.b(!iVar.d);
                            if (!iVar.c()) {
                                com.fyber.inneractive.sdk.player.c.k.b bVar = iVar.c;
                                bVar.a.delete();
                                bVar.b.delete();
                                iVar.a.clear();
                                iVar.b.clear();
                            }
                            File[] fileArrListFiles = kVar.a.listFiles();
                            if (fileArrListFiles != null) {
                                for (File file2 : fileArrListFiles) {
                                    if (!file2.getName().equals("cached_content_index.exi")) {
                                        l lVarA = file2.length() > 0 ? l.a(file2, kVar.b) : null;
                                        if (lVarA != null) {
                                            kVar.a(lVarA);
                                        } else {
                                            file2.delete();
                                        }
                                    }
                                }
                                kVar.b.b();
                                kVar.b.a();
                            }
                        }
                    } catch (a.C0111a e) {
                        k.this.c = e;
                    }
                }
            }
        }.start();
        conditionVariable.block();
    }

    @Override // com.fyber.inneractive.sdk.player.c.j.a.a
    public final synchronized long a() {
        return this.g;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.fyber.inneractive.sdk.player.c.j.a.a
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public synchronized l a(String str, long j) throws a.C0111a, InterruptedException {
        l lVarB;
        while (true) {
            lVarB = b(str, j);
            if (lVarB == null) {
                wait();
            }
        }
        return lVarB;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.fyber.inneractive.sdk.player.c.j.a.a
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public synchronized l b(String str, long j) throws a.C0111a {
        l lVarA;
        l lVarB;
        if (this.c != null) {
            throw this.c;
        }
        h hVarB = this.b.b(str);
        if (hVarB == null) {
            lVarB = l.b(str, j);
        } else {
            while (true) {
                l lVarA2 = l.a(hVarB.b, j);
                l lVarFloor = hVarB.c.floor(lVarA2);
                if (lVarFloor == null || lVarFloor.b + lVarFloor.c <= j) {
                    l lVarCeiling = hVarB.c.ceiling(lVarA2);
                    if (lVarCeiling == null) {
                        lVarA = l.b(hVarB.b, j);
                    } else {
                        lVarA = l.a(hVarB.b, j, lVarCeiling.b - j);
                    }
                } else {
                    lVarA = lVarFloor;
                }
                if (!lVarA.d || lVarA.e.exists()) {
                    break;
                }
                b();
            }
            lVarB = lVarA;
        }
        if (lVarB.d) {
            h hVarB2 = this.b.b(str);
            com.fyber.inneractive.sdk.player.c.k.a.b(hVarB2.c.remove(lVarB));
            int i = hVarB2.a;
            com.fyber.inneractive.sdk.player.c.k.a.b(lVarB.d);
            long jCurrentTimeMillis = System.currentTimeMillis();
            l lVar = new l(lVarB.a, lVarB.b, lVarB.c, jCurrentTimeMillis, l.a(lVarB.e.getParentFile(), i, lVarB.b, jCurrentTimeMillis));
            if (!lVarB.e.renameTo(lVar.e)) {
                throw new a.C0111a("Renaming of " + lVarB.e + " to " + lVar.e + " failed.");
            }
            hVarB2.c.add(lVar);
            a(lVarB, lVar);
            return lVar;
        }
        if (this.e.containsKey(str)) {
            return null;
        }
        this.e.put(str, lVarB);
        return lVarB;
    }

    @Override // com.fyber.inneractive.sdk.player.c.j.a.a
    public final synchronized File a(String str, long j, long j2) throws a.C0111a {
        com.fyber.inneractive.sdk.player.c.k.a.b(this.e.containsKey(str));
        if (!this.a.exists()) {
            b();
            this.a.mkdirs();
        }
        this.d.a(this, j2);
        return l.a(this.a, this.b.c(str), j, System.currentTimeMillis());
    }

    @Override // com.fyber.inneractive.sdk.player.c.j.a.a
    public final synchronized void a(File file) throws a.C0111a {
        l lVarA = l.a(file, this.b);
        boolean z = true;
        com.fyber.inneractive.sdk.player.c.k.a.b(lVarA != null);
        com.fyber.inneractive.sdk.player.c.k.a.b(this.e.containsKey(lVarA.a));
        if (file.exists()) {
            if (file.length() == 0) {
                file.delete();
                return;
            }
            Long lValueOf = Long.valueOf(a(lVarA.a));
            if (lValueOf.longValue() != -1) {
                if (lVarA.b + lVarA.c > lValueOf.longValue()) {
                    z = false;
                }
                com.fyber.inneractive.sdk.player.c.k.a.b(z);
            }
            a(lVarA);
            this.b.a();
            notifyAll();
        }
    }

    @Override // com.fyber.inneractive.sdk.player.c.j.a.a
    public final synchronized void a(g gVar) {
        com.fyber.inneractive.sdk.player.c.k.a.b(gVar == this.e.remove(gVar.a));
        notifyAll();
    }

    final void a(l lVar) {
        this.b.a(lVar.a).c.add(lVar);
        this.g += lVar.c;
        ArrayList<a.b> arrayList = this.f.get(lVar.a);
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                arrayList.get(size).a(this, lVar);
            }
        }
        this.d.a(this, lVar);
    }

    private void a(g gVar, boolean z) throws Throwable {
        boolean z2;
        h hVarB = this.b.b(gVar.a);
        if (hVarB != null) {
            if (hVarB.c.remove(gVar)) {
                gVar.e.delete();
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                this.g -= gVar.c;
                if (z && hVarB.c.isEmpty()) {
                    this.b.d(hVarB.b);
                    this.b.a();
                }
                ArrayList<a.b> arrayList = this.f.get(gVar.a);
                if (arrayList != null) {
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        arrayList.get(size).a(gVar);
                    }
                }
                this.d.a(gVar);
            }
        }
    }

    @Override // com.fyber.inneractive.sdk.player.c.j.a.a
    public final synchronized void b(g gVar) throws a.C0111a {
        a(gVar, true);
    }

    private void b() throws Throwable {
        LinkedList linkedList = new LinkedList();
        Iterator<h> it = this.b.a.values().iterator();
        while (it.hasNext()) {
            for (l lVar : it.next().c) {
                if (!lVar.e.exists()) {
                    linkedList.add(lVar);
                }
            }
        }
        Iterator it2 = linkedList.iterator();
        while (it2.hasNext()) {
            a((g) it2.next(), false);
        }
        this.b.b();
        this.b.a();
    }

    private void a(l lVar, g gVar) {
        ArrayList<a.b> arrayList = this.f.get(lVar.a);
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                arrayList.get(size).a(this, lVar, gVar);
            }
        }
        this.d.a(this, lVar, gVar);
    }

    @Override // com.fyber.inneractive.sdk.player.c.j.a.a
    public final synchronized void c(String str, long j) throws a.C0111a {
        i iVar = this.b;
        h hVarB = iVar.b(str);
        if (hVarB == null) {
            iVar.a(str, j);
        } else if (hVarB.d != j) {
            hVarB.d = j;
            iVar.d = true;
        }
        this.b.a();
    }

    @Override // com.fyber.inneractive.sdk.player.c.j.a.a
    public final synchronized long a(String str) {
        h hVarB = this.b.b(str);
        if (hVarB == null) {
            return -1L;
        }
        return hVarB.d;
    }
}
