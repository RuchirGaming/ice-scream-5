package com.yandex.mobile.ads.nativeads;

import com.yandex.mobile.ads.impl.ahm;
import com.yandex.mobile.ads.impl.akx;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class n implements ba {
    final au a;
    private final List<akx> b;
    private String c;
    private am d;

    n(List<akx> list, au auVar) {
        this.b = list;
        this.a = auVar;
    }

    @Override // com.yandex.mobile.ads.nativeads.ba
    public void a(am amVar) {
        this.d = amVar;
    }

    public boolean b() {
        return !a(new ba.b() { // from class: com.yandex.mobile.ads.nativeads.n.1
            @Override // com.yandex.mobile.ads.nativeads.ba.b
            public final boolean a(List<akx> list) {
                ahm ahmVarA;
                for (akx akxVar : list) {
                    if (akxVar.f() && (ahmVarA = n.this.d.a(akxVar)) != null && ahmVarA.d()) {
                        return true;
                    }
                }
                return false;
            }
        });
    }

    public boolean c() {
        return !a(new ba.b() { // from class: com.yandex.mobile.ads.nativeads.n.2
            @Override // com.yandex.mobile.ads.nativeads.ba.b
            public final boolean a(List<akx> list) {
                ahm ahmVarA;
                for (akx akxVar : list) {
                    if (akxVar.f() && ((ahmVarA = n.this.d.a(akxVar)) == null || !ahmVarA.c())) {
                        n.this.c = akxVar.a();
                        return false;
                    }
                }
                return true;
            }
        });
    }

    public boolean d() {
        return !a(new ba.b() { // from class: com.yandex.mobile.ads.nativeads.n.3
            @Override // com.yandex.mobile.ads.nativeads.ba.b
            public final boolean a(List<akx> list) {
                for (akx akxVar : list) {
                    if (akxVar.f()) {
                        ahm ahmVarA = n.this.d.a(akxVar);
                        Object objC = akxVar.c();
                        if (ahmVarA == null || !ahmVarA.b(objC)) {
                            n.this.c = akxVar.a();
                            return false;
                        }
                    }
                }
                return true;
            }
        });
    }

    private boolean a(ba.b bVar) {
        return this.d != null && a(bVar, this.b);
    }

    protected boolean a(ba.b bVar, List<akx> list) {
        if (this.a.b()) {
            return list != null && bVar.a(list);
        }
        return true;
    }

    @Override // com.yandex.mobile.ads.nativeads.ba
    public bq e() {
        return new bq(a(new ba.b() { // from class: com.yandex.mobile.ads.nativeads.n.4
            @Override // com.yandex.mobile.ads.nativeads.ba.b
            public final boolean a(List<akx> list) {
                ahm ahmVarA;
                for (akx akxVar : list) {
                    if (akxVar.f() && ((ahmVarA = n.this.d.a(akxVar)) == null || !ahmVarA.b())) {
                        n.this.c = akxVar.a();
                        return false;
                    }
                }
                return true;
            }
        }), this.c);
    }

    @Override // com.yandex.mobile.ads.nativeads.ba
    public ba.a a() {
        int i;
        com.yandex.mobile.ads.impl.as.a aVar;
        List<akx> list = this.b;
        boolean z = false;
        if (list != null) {
            Iterator<akx> it = list.iterator();
            i = 0;
            while (it.hasNext()) {
                if (it.next().f()) {
                    i++;
                }
            }
        } else {
            i = 0;
        }
        if ((i >= 2) && b()) {
            z = true;
        }
        if (z) {
            aVar = com.yandex.mobile.ads.impl.as.a.NO_VISIBLE_REQUIRED_ASSETS;
        } else if (c()) {
            aVar = com.yandex.mobile.ads.impl.as.a.REQUIRED_ASSET_CAN_NOT_BE_VISIBLE;
        } else if (d()) {
            aVar = com.yandex.mobile.ads.impl.as.a.INCONSISTENT_ASSET_VALUE;
        } else {
            aVar = com.yandex.mobile.ads.impl.as.a.SUCCESS;
        }
        return new az(aVar, this.c);
    }
}
