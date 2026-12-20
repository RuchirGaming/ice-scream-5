package com.yandex.mobile.ads.rewarded;

import android.content.Context;
import android.os.Bundle;
import com.yandex.mobile.ads.impl.aa;
import com.yandex.mobile.ads.impl.abv;
import com.yandex.mobile.ads.impl.agh;
import com.yandex.mobile.ads.impl.agi;
import com.yandex.mobile.ads.impl.asu;
import com.yandex.mobile.ads.impl.asv;
import com.yandex.mobile.ads.impl.by;
import com.yandex.mobile.ads.impl.ei;
import com.yandex.mobile.ads.impl.fp;
import com.yandex.mobile.ads.impl.y;
import com.yandex.mobile.ads.impl.zq;
import com.yandex.mobile.ads.impl.zu;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class b extends zu {
    private final a j;
    private final fp k;
    private final asv l;
    private final abv m;
    private asu n;

    public b(Context context, a aVar, ei eiVar) {
        super(context, com.yandex.mobile.ads.b.REWARDED, aVar, eiVar, new zq());
        this.j = aVar;
        this.k = new fp();
        this.l = new asv(aVar);
        abv abvVar = new abv();
        this.m = abvVar;
        aVar.a(abvVar);
    }

    @Override // com.yandex.mobile.ads.impl.zu, com.yandex.mobile.ads.impl.aaw, com.yandex.mobile.ads.impl.ae, com.yandex.mobile.ads.impl.ab.a
    public final void a(int i, Bundle bundle) {
        if (i == 13) {
            K();
        } else {
            super.a(i, bundle);
        }
    }

    @Override // com.yandex.mobile.ads.impl.zu
    protected final agh a(agi agiVar) {
        return agiVar.a(this);
    }

    @Override // com.yandex.mobile.ads.impl.zu, com.yandex.mobile.ads.impl.aaw, com.yandex.mobile.ads.impl.ae, com.yandex.mobile.ads.impl.aro.b
    public final void a(aa<String> aaVar) {
        this.m.a(aaVar);
        by byVarR = aaVar.r();
        boolean z = true;
        if (byVarR == null || (!byVarR.c() ? byVarR.a() == null : byVarR.b() == null)) {
            z = false;
        }
        if (z) {
            super.a(aaVar);
        } else {
            a(y.e);
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.yandex.mobile.ads.impl.zu
    public final void a() {
        this.n = this.l.a(this.b, this.e, this.i);
        super.a();
    }

    public final void K() {
        asu asuVar = this.n;
        if (asuVar != null) {
            asuVar.a();
        }
    }

    final void a(RewardedAdEventListener rewardedAdEventListener) {
        this.j.a(rewardedAdEventListener);
    }

    final void d(String str) {
        this.e.b(str);
    }
}
