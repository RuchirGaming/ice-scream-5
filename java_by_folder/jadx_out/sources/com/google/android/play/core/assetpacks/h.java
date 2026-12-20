package com.google.android.play.core.assetpacks;

import com.google.android.play.core.tasks.OnFailureListener;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final /* synthetic */ class h implements OnFailureListener {
    static final OnFailureListener a = new h();

    private h() {
    }

    @Override // com.google.android.play.core.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        j.a.e(String.format("Could not sync active asset packs. %s", exc), new Object[0]);
    }
}
