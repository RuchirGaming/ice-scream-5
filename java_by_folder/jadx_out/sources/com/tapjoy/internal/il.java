package com.tapjoy.internal;

import android.content.Context;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.tapjoy.TJAdUnitConstants;
import com.tapjoy.TapjoyConstants;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class il extends ik<a> {
    public final String c;
    public boolean d = false;
    private final hb e;
    private final fb f;
    private final ev g;
    private final fi h;
    private Context i;

    @Override // com.tapjoy.internal.bv
    public final String c() {
        return "placement";
    }

    public il(hb hbVar, fb fbVar, ev evVar, fi fiVar, String str, Context context) {
        this.e = hbVar;
        this.f = fbVar;
        this.g = evVar;
        this.h = fiVar;
        this.c = str;
        this.i = context;
    }

    @Override // com.tapjoy.internal.ik, com.tapjoy.internal.bv
    public final Map<String, Object> e() {
        Map<String, Object> mapE = super.e();
        mapE.put(TJAdUnitConstants.String.VIDEO_INFO, new bh(hr.a(this.f)));
        mapE.put(TapjoyConstants.TJC_APP_PLACEMENT, new bh(hr.a(this.g)));
        mapE.put("user", new bh(hr.a(this.h)));
        mapE.put("placement", this.c);
        return mapE;
    }

    public static class a {
        public hi a;
        public final List<String> b;

        public a(hi hiVar, List<String> list) {
            this.a = hiVar;
            this.b = list;
        }
    }

    @Override // com.tapjoy.internal.ik, com.tapjoy.internal.bu
    public final /* synthetic */ Object a(bi biVar) {
        biVar.h();
        hw hwVar = null;
        ht htVar = null;
        List listC = null;
        while (biVar.j()) {
            String strL = biVar.l();
            if (IronSourceConstants.AD_UNIT_IS_MEDIATION_STATE.equals(strL)) {
                hwVar = (hw) biVar.a(hw.n);
            } else if ("contextual_button".equals(strL)) {
                htVar = (ht) biVar.a(ht.d);
            } else if ("enabled_placements".equals(strL)) {
                listC = biVar.c();
            } else {
                biVar.s();
            }
        }
        biVar.i();
        if (hwVar != null && (hwVar.a() || hwVar.b())) {
            return new a(new hg(this.e, this.c, hwVar, this.i), listC);
        }
        if (htVar != null) {
            return new a(new gx(this.e, this.c, htVar, this.i), listC);
        }
        return new a(new hh(), listC);
    }

    @Override // com.tapjoy.internal.ik, com.tapjoy.internal.bv
    public final /* synthetic */ Object f() {
        a aVar = (a) super.f();
        if (!(aVar.a instanceof hh)) {
            aVar.a.b();
            if (!aVar.a.c()) {
                aVar.a = new hh();
            }
        }
        return aVar;
    }
}
