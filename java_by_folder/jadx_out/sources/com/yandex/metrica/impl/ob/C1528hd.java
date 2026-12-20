package com.yandex.metrica.impl.ob;

import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.hd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1528hd implements Xb<Du> {
    private final Cu a;
    private final C1428dk b;

    public C1528hd() {
        this(new Cu(), new C1428dk());
    }

    @Override // com.yandex.metrica.impl.ob.Xb
    public /* bridge */ /* synthetic */ Du a(int i, byte[] bArr, Map map) {
        return a(i, bArr, (Map<String, List<String>>) map);
    }

    C1528hd(Cu cu, C1428dk c1428dk) {
        this.a = cu;
        this.b = c1428dk;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.yandex.metrica.impl.ob.Xb
    public Du a(int i, byte[] bArr, Map<String, List<String>> map) {
        if (200 != i) {
            return null;
        }
        List<String> list = map.get("Content-Encoding");
        if (!C1818sd.b(list) && "encrypted".equals(list.get(0))) {
            bArr = this.b.a(bArr, "hBnBQbZrmjPXEWVJ");
        }
        if (bArr == null) {
            return null;
        }
        Du duA = this.a.a(bArr);
        if (Du.a.OK == duA.u()) {
            return duA;
        }
        return null;
    }
}
