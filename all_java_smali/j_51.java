package com.fyber.inneractive.sdk.config;

import android.content.Context;
import com.fyber.inneractive.sdk.h.ac;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class j {
    public i a = new i();
    List<a> b = new CopyOnWriteArrayList();
    boolean c = false;
    final com.fyber.inneractive.sdk.a.b d = new com.fyber.inneractive.sdk.a.b();
    private final Context e;

    public interface a {
        void onGlobalConfigChanged(j jVar, i iVar);
    }

    public j(Context context) {
        this.e = context;
    }

    final void a() {
        IAConfigManager.h().a(new ac(new com.fyber.inneractive.sdk.h.r<i>() { // from class: com.fyber.inneractive.sdk.config.j.1
            @Override // com.fyber.inneractive.sdk.h.r
            public final /* synthetic */ void a(i iVar, Exception exc, boolean z) {
                i iVar2 = iVar;
                if (iVar2 != null) {
                    j jVar = j.this;
                    if (iVar2 == null || iVar2.equals(jVar.a)) {
                        return;
                    }
                    jVar.c = true;
                    jVar.a = iVar2;
                    Iterator<a> it = jVar.b.iterator();
                    while (it.hasNext()) {
                        it.next().onGlobalConfigChanged(jVar, jVar.a);
                    }
                }
            }
        }, this.e, this.d));
    }

    public final void a(a aVar) {
        this.b.add(aVar);
    }

    public final void b(a aVar) {
        this.b.remove(aVar);
    }
}
