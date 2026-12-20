package com.yandex.metrica;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.tapjoy.TapjoyConstants;
import com.yandex.metrica.impl.ob.C1461er;
import com.yandex.metrica.impl.ob.Dz;
import com.yandex.metrica.impl.ob.Ez;
import com.yandex.metrica.impl.ob.Iz;
import com.yandex.metrica.impl.ob.Mx;
import com.yandex.metrica.impl.ob.Wx;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
@Deprecated
public final class MetricaEventHandler extends BroadcastReceiver {
    private static final Iz<BroadcastReceiver[]> a = new Ez(new Dz("Broadcast receivers"));
    public static final Set<BroadcastReceiver> b = new HashSet();
    private final C1461er c;

    public MetricaEventHandler() {
        this(new C1461er());
    }

    boolean a(Intent intent) {
        return "com.android.vending.INSTALL_REFERRER".equals(intent.getAction());
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (a(intent)) {
            a(context, intent);
        }
        Wx wxB = Mx.b();
        for (BroadcastReceiver broadcastReceiver : b) {
            String str = String.format("Sending referrer to %s", broadcastReceiver.getClass().getName());
            if (wxB.c()) {
                wxB.b(str);
            }
            broadcastReceiver.onReceive(context, intent);
        }
    }

    MetricaEventHandler(C1461er c1461er) {
        this.c = c1461er;
    }

    void a(Context context, Intent intent) {
        String stringExtra = intent.getStringExtra(TapjoyConstants.TJC_REFERRER);
        if (TextUtils.isEmpty(stringExtra)) {
            return;
        }
        this.c.a(context).a(stringExtra);
    }

    static void a(BroadcastReceiver... broadcastReceiverArr) {
        a.a(broadcastReceiverArr);
        Collections.addAll(b, broadcastReceiverArr);
    }
}
