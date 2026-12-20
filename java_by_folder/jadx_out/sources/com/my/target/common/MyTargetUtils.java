package com.my.target.common;

import android.content.Context;
import com.my.target.fc;
import com.my.target.im;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class MyTargetUtils {
    public static Map<String, String> collectInfo(Context context) {
        fc.dQ().collectData(context);
        return fc.dQ().getData();
    }

    public static void sendStat(String str, Context context) {
        im.o(str, context);
    }
}
