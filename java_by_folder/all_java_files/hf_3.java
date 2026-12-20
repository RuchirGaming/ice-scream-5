package com.inmobi.media;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.PowerManager;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: SystemBroadcastObserver.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class hf {
    private static final String a = hf.class.getSimpleName();
    private static HashMap<String, CopyOnWriteArrayList<c>> b = new HashMap<>();
    private static HashMap<String, b> c = new HashMap<>();
    private static HashMap<String, ConnectivityManager.NetworkCallback> d = new HashMap<>();

    /* JADX INFO: compiled from: SystemBroadcastObserver.java */
    static class a {
        static final hf a = new hf();
    }

    /* JADX INFO: compiled from: SystemBroadcastObserver.java */
    public interface c {
        void a(boolean z);
    }

    public static hf a() {
        return a.a;
    }

    public final void a(String str, c cVar) {
        CopyOnWriteArrayList<c> copyOnWriteArrayList = b.get(str);
        if (copyOnWriteArrayList != null) {
            copyOnWriteArrayList.add(cVar);
        } else {
            copyOnWriteArrayList = new CopyOnWriteArrayList<>();
            copyOnWriteArrayList.add(cVar);
        }
        b.put(str, copyOnWriteArrayList);
        if (copyOnWriteArrayList.size() == 1) {
            a(str);
        }
    }

    public final void a(c cVar) {
        if (Build.VERSION.SDK_INT < 28) {
            a("android.net.conn.CONNECTIVITY_CHANGE", cVar);
        } else {
            a("SYSTEM_CONNECTIVITY_CHANGE", cVar);
        }
    }

    private void a(String str) {
        Context contextC = gu.c();
        if (contextC != null) {
            if ("SYSTEM_CONNECTIVITY_CHANGE".equals(str)) {
                ConnectivityManager connectivityManager = (ConnectivityManager) contextC.getSystemService("connectivity");
                if (connectivityManager != null) {
                    ConnectivityManager.NetworkCallback networkCallback = new ConnectivityManager.NetworkCallback() { // from class: com.inmobi.media.hf.1
                        @Override // android.net.ConnectivityManager.NetworkCallback
                        public final void onAvailable(Network network) {
                            super.onAvailable(network);
                            hf.b(true, "SYSTEM_CONNECTIVITY_CHANGE");
                        }

                        @Override // android.net.ConnectivityManager.NetworkCallback
                        public final void onLost(Network network) {
                            super.onLost(network);
                            hf.b(false, "SYSTEM_CONNECTIVITY_CHANGE");
                        }
                    };
                    d.put(str, networkCallback);
                    connectivityManager.registerDefaultNetworkCallback(networkCallback);
                    return;
                }
                return;
            }
            b bVar = new b();
            c.put(str, bVar);
            contextC.registerReceiver(bVar, new IntentFilter(str));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(boolean z, String str) {
        CopyOnWriteArrayList<c> copyOnWriteArrayList = b.get(str);
        if (copyOnWriteArrayList != null) {
            Iterator<c> it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                try {
                    it.next().a(z);
                } catch (Exception unused) {
                }
            }
        }
    }

    public static void a(c cVar, String str) {
        Context contextC;
        CopyOnWriteArrayList<c> copyOnWriteArrayList = b.get(str);
        if (copyOnWriteArrayList != null) {
            copyOnWriteArrayList.remove(cVar);
            if (copyOnWriteArrayList.size() != 0 || (contextC = gu.c()) == null) {
                return;
            }
            if ("SYSTEM_CONNECTIVITY_CHANGE".equals(str) && d.get(str) != null) {
                ConnectivityManager connectivityManager = (ConnectivityManager) contextC.getSystemService("connectivity");
                if (connectivityManager != null) {
                    connectivityManager.unregisterNetworkCallback(d.get(str));
                    d.remove(str);
                    return;
                }
                return;
            }
            if (c.get(str) != null) {
                contextC.unregisterReceiver(c.get(str));
                c.remove(str);
            }
        }
    }

    public static void b(c cVar) {
        if (Build.VERSION.SDK_INT < 28) {
            a(cVar, "android.net.conn.CONNECTIVITY_CHANGE");
        } else {
            a(cVar, "SYSTEM_CONNECTIVITY_CHANGE");
        }
    }

    /* JADX INFO: compiled from: SystemBroadcastObserver.java */
    static final class b extends BroadcastReceiver {
        private static final String a = b.class.getSimpleName();

        b() {
        }

        /* JADX WARN: Code duplicated, block: B:24:0x005c  */
        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            NetworkInfo activeNetworkInfo;
            if (intent != null) {
                try {
                    if (intent.getAction() != null) {
                        boolean zIsDeviceIdleMode = true;
                        if ("android.net.conn.CONNECTIVITY_CHANGE".equals(intent.getAction())) {
                            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
                            if (connectivityManager == null || (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) == null || !activeNetworkInfo.isConnected()) {
                                zIsDeviceIdleMode = false;
                            }
                        } else if (!"android.os.action.DEVICE_IDLE_MODE_CHANGED".equalsIgnoreCase(intent.getAction())) {
                            if (!"android.intent.action.USER_PRESENT".equals(intent.getAction())) {
                                zIsDeviceIdleMode = false;
                            }
                        } else {
                            PowerManager powerManager = (PowerManager) context.getSystemService("power");
                            if (powerManager == null || Build.VERSION.SDK_INT < 23) {
                                zIsDeviceIdleMode = false;
                            } else {
                                zIsDeviceIdleMode = powerManager.isDeviceIdleMode();
                            }
                        }
                        hf.b(zIsDeviceIdleMode, intent.getAction());
                        intent.getAction();
                    }
                } catch (Exception unused) {
                }
            }
        }
    }
}
