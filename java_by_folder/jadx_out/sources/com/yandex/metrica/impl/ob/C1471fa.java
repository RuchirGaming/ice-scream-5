package com.yandex.metrica.impl.ob;

import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.fa, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1471fa implements Xb<C1525ha.a> {
    private final C1525ha a;

    public C1471fa() {
        this(new C1525ha());
    }

    @Override // com.yandex.metrica.impl.ob.Xb
    public /* bridge */ /* synthetic */ C1525ha.a a(int i, byte[] bArr, Map map) {
        return a(i, bArr, (Map<String, List<String>>) map);
    }

    C1471fa(C1525ha c1525ha) {
        this.a = c1525ha;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.yandex.metrica.impl.ob.Xb
    public C1525ha.a a(int i, byte[] bArr, Map<String, List<String>> map) {
        if (200 == i) {
            return this.a.a(bArr);
        }
        return null;
    }
}
