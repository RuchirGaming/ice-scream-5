package com.bytedance.sdk.openadsdk.multipro.aidl.a;

import android.os.RemoteCallbackList;
import android.os.RemoteException;
import com.bytedance.sdk.openadsdk.ICommonDialogListener;
import java.util.HashMap;

/* JADX INFO: compiled from: CommonDialogListenerManagerImpl.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public class b extends a {
    public static HashMap<String, RemoteCallbackList<ICommonDialogListener>> a = new HashMap<>();
    private static volatile b b;

    public static b a() {
        if (b == null) {
            synchronized (b.class) {
                if (b == null) {
                    b = new b();
                }
            }
        }
        return b;
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.aidl.a.a, com.bytedance.sdk.openadsdk.IListenerManager
    public void registerDialogListener(String str, ICommonDialogListener iCommonDialogListener) throws RemoteException {
        if (iCommonDialogListener == null) {
            return;
        }
        RemoteCallbackList<ICommonDialogListener> remoteCallbackList = new RemoteCallbackList<>();
        remoteCallbackList.register(iCommonDialogListener);
        a.put(str, remoteCallbackList);
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.aidl.a.a, com.bytedance.sdk.openadsdk.IListenerManager
    public void broadcastDialogListener(String str, int i) throws RemoteException {
        RemoteCallbackList<ICommonDialogListener> remoteCallbackListRemove = a.remove(str);
        if (remoteCallbackListRemove == null) {
            return;
        }
        int iBeginBroadcast = remoteCallbackListRemove.beginBroadcast();
        for (int i2 = 0; i2 < iBeginBroadcast; i2++) {
            ICommonDialogListener iCommonDialogListener = (ICommonDialogListener) remoteCallbackListRemove.getBroadcastItem(i2);
            if (iCommonDialogListener != null) {
                if (i == 1) {
                    iCommonDialogListener.onDialogBtnYes();
                } else if (i == 2) {
                    iCommonDialogListener.onDialogBtnNo();
                } else if (i == 3) {
                    iCommonDialogListener.onDialogCancel();
                } else {
                    iCommonDialogListener.onDialogCancel();
                }
            }
        }
        remoteCallbackListRemove.finishBroadcast();
        remoteCallbackListRemove.kill();
    }
}
