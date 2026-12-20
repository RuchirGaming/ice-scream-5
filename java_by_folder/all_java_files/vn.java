package com.yandex.mobile.ads.impl;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class vn extends tz {
    private final vm a;
    private final yk b;
    private final vl.a c;
    private final vh d;
    private final List<vk> e;

    public vn() {
        super("WebvttDecoder");
        this.a = new vm();
        this.b = new yk();
        this.c = new vl.a();
        this.d = new vh();
        this.e = new ArrayList();
    }

    @Override // com.yandex.mobile.ads.impl.tz
    protected final ub a(byte[] bArr, int i, boolean z) throws ud {
        this.b.a(bArr, i);
        this.c.a();
        this.e.clear();
        try {
            vo.a(this.b);
            while (!TextUtils.isEmpty(this.b.y())) {
            }
            ArrayList arrayList = new ArrayList();
            while (true) {
                int iA = a(this.b);
                if (iA == 0) {
                    return new vp(arrayList);
                }
                if (iA == 1) {
                    b(this.b);
                } else if (iA == 2) {
                    if (!arrayList.isEmpty()) {
                        throw new ud("A style block was found after the first cue.");
                    }
                    this.b.y();
                    this.e.addAll(this.d.a(this.b));
                } else if (iA == 3 && this.a.a(this.b, this.c, this.e)) {
                    arrayList.add(this.c.b());
                    this.c.a();
                }
            }
        } catch (lk e) {
            throw new ud(e);
        }
    }

    private static int a(yk ykVar) {
        int i = -1;
        int iD = 0;
        while (i == -1) {
            iD = ykVar.d();
            String strY = ykVar.y();
            if (strY == null) {
                i = 0;
            } else if ("STYLE".equals(strY)) {
                i = 2;
            } else {
                i = strY.startsWith("NOTE") ? 1 : 3;
            }
        }
        ykVar.c(iD);
        return i;
    }

    private static void b(yk ykVar) {
        while (!TextUtils.isEmpty(ykVar.y())) {
        }
    }
}
