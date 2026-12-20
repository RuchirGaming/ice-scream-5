package com.yandex.metrica.impl.ob;

import com.google.android.exoplayer2.upstream.cache.CacheDataSink;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Al implements InterfaceC1481fk<Map<String, String>, Gl<Xp.i, Sy>> {
    private final C1630kz a;

    public Al() {
        this(new C1630kz(CacheDataSink.DEFAULT_BUFFER_SIZE, 100, 1000));
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1481fk
    public /* bridge */ /* synthetic */ Map<String, String> b(Gl<Xp.i, Sy> gl) {
        a(gl);
        throw null;
    }

    public Al(C1630kz c1630kz) {
        this.a = c1630kz;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1481fk
    public Gl<Xp.i, Sy> a(Map<String, String> map) {
        C1442dz<Map<String, String>, Uy> c1442dzA = this.a.a(map);
        Xp.i iVar = new Xp.i();
        iVar.c = ((Uy) c1442dzA.b).b;
        Map<String, String> map2 = c1442dzA.a;
        if (map2 != null) {
            iVar.b = new Xp.i.a[map2.size()];
            int i = 0;
            for (Map.Entry<String, String> entry : map2.entrySet()) {
                iVar.b[i] = new Xp.i.a();
                iVar.b[i].c = C1662md.c(entry.getKey());
                iVar.b[i].d = C1662md.c(entry.getValue());
                i++;
            }
        }
        return new Gl<>(iVar, c1442dzA.b);
    }

    public Map<String, String> a(Gl<Xp.i, Sy> gl) {
        throw new UnsupportedOperationException();
    }
}
