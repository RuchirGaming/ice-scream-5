package com.fyber.inneractive.sdk.player.c.d.f;

import android.util.SparseArray;
import com.google.android.exoplayer2.util.MimeTypes;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class e implements v.c {
    private final int a;
    private final List<com.fyber.inneractive.sdk.player.c.h> b;

    public e() {
        this(0);
    }

    public e(int i) {
        this(i, Collections.emptyList());
    }

    private e(int i, List<com.fyber.inneractive.sdk.player.c.h> list) {
        this.a = i;
        if (!a(32) && list.isEmpty()) {
            list = Collections.singletonList(com.fyber.inneractive.sdk.player.c.h.a((String) null, MimeTypes.APPLICATION_CEA608, 0, (String) null, (com.fyber.inneractive.sdk.player.c.c.a) null));
        }
        this.b = list;
    }

    @Override // com.fyber.inneractive.sdk.player.c.d.f.v.c
    public final SparseArray<v> a() {
        return new SparseArray<>();
    }

    @Override // com.fyber.inneractive.sdk.player.c.d.f.v.c
    public final v a(int i, v.b bVar) {
        if (i == 2) {
            return new o(new i());
        }
        if (i == 3 || i == 4) {
            return new o(new m(bVar.b));
        }
        if (i == 15) {
            if (a(2)) {
                return null;
            }
            return new o(new d(false, bVar.b));
        }
        if (i == 21) {
            return new o(new l());
        }
        if (i == 27) {
            if (a(4)) {
                return null;
            }
            return new o(new j(a(bVar), a(1), a(8)));
        }
        if (i == 36) {
            return new o(new k(a(bVar)));
        }
        if (i != 89) {
            if (i != 138) {
                if (i != 129) {
                    if (i != 130) {
                        if (i == 134) {
                            if (a(16)) {
                                return null;
                            }
                            return new r(new t());
                        }
                        if (i != 135) {
                            return null;
                        }
                    }
                }
                return new o(new b(bVar.b));
            }
            return new o(new f(bVar.b));
        }
        return new o(new g(bVar.c));
    }

    private s a(v.b bVar) {
        String str;
        if (a(32)) {
            return new s(this.b);
        }
        com.fyber.inneractive.sdk.player.c.k.k kVar = new com.fyber.inneractive.sdk.player.c.k.k(bVar.d);
        List<com.fyber.inneractive.sdk.player.c.h> arrayList = this.b;
        while (kVar.b() > 0) {
            int iD = kVar.d();
            int iD2 = kVar.b + kVar.d();
            if (iD == 134) {
                arrayList = new ArrayList<>();
                int iD3 = kVar.d() & 31;
                for (int i = 0; i < iD3; i++) {
                    String strE = kVar.e(3);
                    int iD4 = kVar.d();
                    int i2 = 1;
                    if ((iD4 & 128) != 0) {
                        i2 = iD4 & 63;
                        str = MimeTypes.APPLICATION_CEA708;
                    } else {
                        str = MimeTypes.APPLICATION_CEA608;
                    }
                    arrayList.add(com.fyber.inneractive.sdk.player.c.h.a((String) null, str, 0, strE, i2));
                    kVar.d(2);
                }
            }
            kVar.c(iD2);
        }
        return new s(arrayList);
    }

    private boolean a(int i) {
        return (i & this.a) != 0;
    }
}
