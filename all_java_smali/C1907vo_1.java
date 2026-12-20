package com.yandex.metrica.impl.ob;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.vo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1907vo implements InterfaceC1673mo {
    private Set<String> a;

    public C1907vo(List<C1803ro> list) {
        if (list == null) {
            this.a = new HashSet();
            return;
        }
        this.a = new HashSet(list.size());
        for (C1803ro c1803ro : list) {
            if (c1803ro.b) {
                this.a.add(c1803ro.a);
            }
        }
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1673mo
    public boolean a(String str) {
        return this.a.contains(str);
    }

    public String toString() {
        return "StartupBasedPermissionStrategy{mEnabledPermissions=" + this.a + '}';
    }
}
