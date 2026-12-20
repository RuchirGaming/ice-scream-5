package com.iab.omid.library.adcolony.adsession.media;

import com.tapjoy.TJAdUnitConstants;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public enum InteractionType {
    CLICK(TJAdUnitConstants.String.CLICK),
    INVITATION_ACCEPTED("invitationAccept");

    String a;

    InteractionType(String str) {
        this.a = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.a;
    }
}
