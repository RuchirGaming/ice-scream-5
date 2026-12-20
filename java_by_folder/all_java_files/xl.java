package com.yandex.mobile.ads.impl;

import java.io.IOException;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class xl {
    public static final xj a = new xj() { // from class: com.yandex.mobile.ads.impl.-$$Lambda$xl$IMaMMesNrCCivdIDCmNqeLtqZEY
        @Override // com.yandex.mobile.ads.impl.xj
        public final String buildCacheKey(wk wkVar) {
            return xl.a(wkVar);
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String a(wk wkVar) {
        return wkVar.h != null ? wkVar.h : wkVar.a.toString();
    }

    static boolean a(IOException iOException) {
        for (Throwable cause = iOException; cause != null; cause = cause.getCause()) {
            if ((cause instanceof wj) && ((wj) cause).a == 0) {
                return true;
            }
        }
        return false;
    }
}
