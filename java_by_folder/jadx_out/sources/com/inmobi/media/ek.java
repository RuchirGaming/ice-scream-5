package com.inmobi.media;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: compiled from: NativeInflater.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class ek extends dd.a implements el.b {
    private static final String c = ek.class.getSimpleName();
    public final el b;
    private final k d;

    public ek(Context context, ez ezVar, k kVar, bl blVar) {
        this.d = kVar;
        this.b = new el(context, ezVar, this.d, blVar, new el.c() { // from class: com.inmobi.media.ek.1
            @Override // com.inmobi.media.el.c
            public final void a(int i, bh bhVar) {
                if (ek.this.a) {
                    return;
                }
                ek.this.d.a(i, bhVar);
            }
        }, new el.a() { // from class: com.inmobi.media.ek.2
            @Override // com.inmobi.media.el.a
            public final void a(View view, bh bhVar) {
                if (ek.this.a) {
                    return;
                }
                ek.this.d.a(view, bhVar);
                ek.this.d.a(bhVar, false);
            }
        }, this);
        eu.a(kVar.q);
    }

    @Override // com.inmobi.media.dd.a
    public final View a(View view, ViewGroup viewGroup, boolean z, n nVar) {
        en enVarA;
        if (view != null) {
            View viewFindViewWithTag = view.findViewWithTag("InMobiAdView");
            if (viewFindViewWithTag != null) {
                en enVar = (en) viewFindViewWithTag;
                if (z) {
                    enVarA = this.b.b(enVar, viewGroup, nVar);
                } else {
                    enVarA = this.b.a(enVar, viewGroup, nVar);
                }
            } else if (z) {
                enVarA = this.b.b(null, viewGroup, nVar);
            } else {
                enVarA = this.b.a(null, viewGroup, nVar);
            }
        } else if (z) {
            enVarA = this.b.b(null, viewGroup, nVar);
        } else {
            enVarA = this.b.a(null, viewGroup, nVar);
        }
        enVarA.setNativeStrandAd(this.d);
        enVarA.setTag("InMobiAdView");
        return enVarA;
    }

    @Override // com.inmobi.media.dd.a
    public final void a() {
        this.b.a();
        super.a();
    }

    @Override // com.inmobi.media.el.b
    public final void a(br brVar) {
        if (brVar.k == 1) {
            this.d.b();
        }
    }
}
