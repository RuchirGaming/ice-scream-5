package com.inmobi.media;

import android.content.Context;
import android.content.Intent;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;

/* JADX INFO: compiled from: DebugBroadcastManager.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class gc {
    private static final String a = gc.class.getName();

    /* JADX INFO: compiled from: DebugBroadcastManager.java */
    public enum a {
        NETWORK_REQUEST_RESPONSE,
        PRE_INIT_INSERTED,
        APP_FOCUS_CHANGE
    }

    public static void a(Intent intent) {
        intent.getAction();
        Context contextC = gu.c();
        if (contextC != null) {
            LocalBroadcastManager.getInstance(contextC).sendBroadcast(intent);
        }
    }
}
