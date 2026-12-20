package com.bytedance.sdk.openadsdk.g.a;

import android.net.Uri;
import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: compiled from: PermissionChecker.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
class t {
    private final Set<String> a;
    private final Set<String> b;
    private final v c = q.a;
    private final u d;
    private k.b e;

    t(u uVar, Set<String> set, Set<String> set2) {
        this.d = uVar;
        this.a = new LinkedHashSet(set);
        this.b = new LinkedHashSet(set2);
    }

    final synchronized w a(boolean z, String str, b bVar) throws u.a {
        w wVarB;
        Uri uri = Uri.parse(str);
        String host = uri.getHost();
        if (host == null) {
            return null;
        }
        w wVar = this.b.contains(bVar.a()) ? w.PUBLIC : null;
        for (String str2 : this.a) {
            if (!uri.getHost().equals(str2)) {
                if (host.endsWith("." + str2)) {
                }
            }
            wVar = w.PRIVATE;
        }
        if (wVar == null && this.e != null && this.e.a(str)) {
            if (this.e.a(str, bVar.a())) {
                return null;
            }
            wVar = w.PRIVATE;
        }
        if (z) {
            wVarB = a(str, bVar);
        } else {
            wVarB = b(str, bVar);
        }
        return wVarB != null ? wVarB : wVar;
    }

    final synchronized w a(String str, b bVar) throws u.a {
        return a(str, bVar, true);
    }

    final synchronized w b(String str, b bVar) {
        return a(str, bVar, false);
    }

    void a(k.b bVar) {
        this.e = bVar;
    }

    void a(v.a aVar) {
        v vVar = this.c;
        if (vVar != null) {
            vVar.a(aVar);
        }
    }

    private w a(String str, b bVar, boolean z) {
        u uVar;
        if (!z || (uVar = this.d) == null) {
            return null;
        }
        u.c cVarA = uVar.a(str, this.a);
        if (cVarA.c.contains(bVar.a())) {
            return null;
        }
        if (cVarA.b.contains(bVar.a())) {
            return w.PRIVATE;
        }
        if (cVarA.a.compareTo(bVar.b()) < 0) {
            return null;
        }
        return cVarA.a;
    }
}
