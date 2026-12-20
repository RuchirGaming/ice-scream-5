package com.my.target.common;

import android.content.Context;
import com.my.target.fc;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class MyTargetManager {
    public static String getBidderToken(Context context) {
        fc fcVarDQ = fc.dQ();
        fcVarDQ.C(MyTargetPrivacy.currentPrivacy().isConsent());
        return fcVarDQ.getBidderToken(context);
    }
}
