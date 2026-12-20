package com.inmobi.media;

import android.app.Activity;
import android.content.Context;

/* JADX INFO: compiled from: InMobiAdRequest.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class d {
    public static String a(Context context) {
        return context instanceof Activity ? "activity" : "others";
    }
}
