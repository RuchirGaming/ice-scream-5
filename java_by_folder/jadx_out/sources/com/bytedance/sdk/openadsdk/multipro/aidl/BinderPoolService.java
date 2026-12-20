package com.bytedance.sdk.openadsdk.multipro.aidl;

import android.app.Service;
import android.content.Intent;
import android.os.Binder;
import android.os.IBinder;
import android.os.RemoteException;
import com.bytedance.sdk.openadsdk.IBinderPool;
import com.bytedance.sdk.openadsdk.multipro.aidl.a.b;
import com.bytedance.sdk.openadsdk.multipro.aidl.a.c;
import com.bytedance.sdk.openadsdk.multipro.aidl.a.d;
import com.bytedance.sdk.openadsdk.multipro.aidl.a.e;
import com.bytedance.sdk.openadsdk.utils.q;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public class BinderPoolService extends Service {
    private Binder a = new a();

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        q.b("MultiProcess", "BinderPoolService has been created ! ");
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        q.b("MultiProcess", "BinderPoolService onBind ! ");
        return this.a;
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        q.b("MultiProcess", "BinderPoolService is destroy ! ");
    }

    public static class a extends IBinderPool.Stub {
        @Override // com.bytedance.sdk.openadsdk.IBinderPool
        public IBinder queryBinder(int i) throws RemoteException {
            q.c("MultiProcess", "queryBinder...........binderCode=" + i);
            if (i == 0) {
                return e.a();
            }
            if (i == 1) {
                return d.a();
            }
            if (i == 2) {
                return b.a();
            }
            if (i != 4) {
                return null;
            }
            return c.a();
        }
    }
}
