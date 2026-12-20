package com.yandex.mobile.ads.impl;

import android.util.SparseArray;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.common.primitives.SignedBytes;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class qp implements rl.c {
    private final int a;
    private final List<le> b;

    public qp() {
        this(0);
    }

    public qp(int i) {
        this(i, Collections.singletonList(le.a(MimeTypes.APPLICATION_CEA608)));
    }

    private qp(int i, List<le> list) {
        this.a = i;
        this.b = list;
    }

    @Override // com.yandex.mobile.ads.impl.rl.c
    public final SparseArray<rl> a() {
        return new SparseArray<>();
    }

    @Override // com.yandex.mobile.ads.impl.rl.c
    public final rl a(int i, rl.b bVar) {
        if (i == 2) {
            return new ra(new qt(new rn(b(bVar))));
        }
        if (i == 3 || i == 4) {
            return new ra(new qy(bVar.b));
        }
        if (i == 15) {
            if (a(2)) {
                return null;
            }
            return new ra(new qo(false, bVar.b));
        }
        if (i == 17) {
            if (a(2)) {
                return null;
            }
            return new ra(new qx(bVar.b));
        }
        if (i == 21) {
            return new ra(new qw());
        }
        if (i == 27) {
            if (a(4)) {
                return null;
            }
            return new ra(new qu(a(bVar), a(1), a(8)));
        }
        if (i == 36) {
            return new ra(new qv(a(bVar)));
        }
        if (i != 89) {
            if (i != 138) {
                if (i != 172) {
                    if (i != 129) {
                        if (i != 130) {
                            if (i == 134) {
                                if (a(16)) {
                                    return null;
                                }
                                return new rf(new rh());
                            }
                            if (i != 135) {
                                return null;
                            }
                        } else if (!a(64)) {
                            return null;
                        }
                    }
                    return new ra(new qk(bVar.b));
                }
                return new ra(new qm(bVar.b));
            }
            return new ra(new qq(bVar.b));
        }
        return new ra(new qr(bVar.c));
    }

    private rg a(rl.b bVar) {
        return new rg(b(bVar));
    }

    private List<le> b(rl.b bVar) {
        String str;
        int i;
        List listSingletonList;
        if (a(32)) {
            return this.b;
        }
        yk ykVar = new yk(bVar.d);
        List<le> arrayList = this.b;
        while (ykVar.b() > 0) {
            int iG = ykVar.g();
            int iD = ykVar.d() + ykVar.g();
            if (iG == 134) {
                arrayList = new ArrayList<>();
                int iG2 = ykVar.g() & 31;
                for (int i2 = 0; i2 < iG2; i2++) {
                    String strE = ykVar.e(3);
                    int iG3 = ykVar.g();
                    boolean z = (iG3 & 128) != 0;
                    if (z) {
                        i = iG3 & 63;
                        str = MimeTypes.APPLICATION_CEA708;
                    } else {
                        str = MimeTypes.APPLICATION_CEA608;
                        i = 1;
                    }
                    byte bG = (byte) ykVar.g();
                    ykVar.d(1);
                    if (z) {
                        listSingletonList = Collections.singletonList(new byte[]{(byte) ((bG & SignedBytes.MAX_POWER_OF_TWO) != 0 ? 1 : 0)});
                    } else {
                        listSingletonList = null;
                    }
                    arrayList.add(le.a(null, str, 0, strE, i, null, Long.MAX_VALUE, listSingletonList));
                }
            }
            ykVar.c(iD);
        }
        return arrayList;
    }

    private boolean a(int i) {
        return (i & this.a) != 0;
    }
}
