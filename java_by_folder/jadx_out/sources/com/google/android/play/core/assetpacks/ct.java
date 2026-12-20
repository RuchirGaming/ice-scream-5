package com.google.android.play.core.assetpacks;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class ct implements com.google.android.play.core.internal.co<cs> {
    private final com.google.android.play.core.internal.co<cp> a;
    private final com.google.android.play.core.internal.co<bb> b;
    private final com.google.android.play.core.internal.co<bk> c;

    public ct(com.google.android.play.core.internal.co<cp> coVar, com.google.android.play.core.internal.co<bb> coVar2, com.google.android.play.core.internal.co<bk> coVar3) {
        this.a = coVar;
        this.b = coVar2;
        this.c = coVar3;
    }

    @Override // com.google.android.play.core.internal.co
    public final /* bridge */ /* synthetic */ cs a() {
        return new cs(this.a.a(), this.b.a(), this.c.a());
    }
}
