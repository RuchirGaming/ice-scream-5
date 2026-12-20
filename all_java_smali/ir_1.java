package com.tapjoy.internal;

import android.content.Context;
import android.view.ViewGroup;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class ir extends ad {
    private final hw a;
    private final is b;
    private z c;

    public ir(Context context, hw hwVar, is isVar) {
        super(context);
        this.a = hwVar;
        this.b = isVar;
        addView(isVar, new ViewGroup.LayoutParams(-1, -1));
        this.c = null;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0079  */
    @Override // com.tapjoy.internal.ad, com.tapjoy.internal.ae, android.view.View
    public final void onMeasure(int i, int i2) {
        z zVar;
        z zVar2;
        z zVarA = z.a(getContext());
        if (this.a.a()) {
            if (this.a.b()) {
                if (zVarA.a()) {
                    zVar2 = z.PORTRAIT;
                } else if (!zVarA.b() && z.b(getContext()).a()) {
                    zVar2 = z.PORTRAIT;
                } else {
                    zVar2 = z.LANDSCAPE;
                }
                setRotationCount(0);
            } else {
                zVar = z.PORTRAIT;
                if (zVarA.b()) {
                    if (zVarA.c() == 3) {
                        setRotationCount(1);
                    } else {
                        setRotationCount(3);
                    }
                } else {
                    setRotationCount(0);
                }
            }
            if (this.c != zVar2) {
                this.c = zVar2;
                this.b.setLandscape(zVar2.b());
            }
            super.onMeasure(i, i2);
        }
        zVar = z.LANDSCAPE;
        if (zVarA.a()) {
            if (zVarA.c() == 3) {
                setRotationCount(1);
            } else {
                setRotationCount(1);
            }
        } else {
            setRotationCount(0);
        }
        zVar2 = zVar;
        if (this.c != zVar2) {
            this.c = zVar2;
            this.b.setLandscape(zVar2.b());
        }
        super.onMeasure(i, i2);
    }
}
