package com.facebook.ads.redexgen.X;

import android.content.DialogInterface;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Jo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class DialogInterfaceOnClickListenerC0691Jo implements DialogInterface.OnClickListener {
    public final /* synthetic */ ViewOnClickListenerC0941Tl A00;

    public DialogInterfaceOnClickListenerC0691Jo(ViewOnClickListenerC0941Tl viewOnClickListenerC0941Tl) {
        this.A00 = viewOnClickListenerC0941Tl;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        if (this.A00.A01.A0a == null) {
            return;
        }
        this.A00.A01.A0a.A0d(this.A00.A01());
    }
}
