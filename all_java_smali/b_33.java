package com.yandex.metrica.impl.ac;

import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.yandex.metrica.impl.ob.C1563im;
import com.yandex.metrica.impl.ob.C1590jm;
import com.yandex.metrica.impl.ob.C1657lz;
import com.yandex.metrica.impl.ob.InterfaceC1617km;
import com.yandex.metrica.impl.ob.Na;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class b implements InterfaceC1617km {
    private final C1657lz a;

    private interface a extends IInterface {

        /* JADX INFO: renamed from: com.yandex.metrica.impl.ac.b$a$a, reason: collision with other inner class name */
        public static abstract class AbstractBinderC0181a extends Binder implements a {

            /* JADX INFO: renamed from: com.yandex.metrica.impl.ac.b$a$a$a, reason: collision with other inner class name */
            private static class C0182a implements a {
                private IBinder a;

                C0182a(IBinder iBinder) {
                    this.a = iBinder;
                }

                @Override // com.yandex.metrica.impl.ac.b.a
                public boolean a(boolean z) throws RemoteException {
                    Parcel parcelObtain = Parcel.obtain();
                    Parcel parcelObtain2 = Parcel.obtain();
                    try {
                        parcelObtain.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                        parcelObtain.writeInt(z ? 1 : 0);
                        this.a.transact(2, parcelObtain, parcelObtain2, 0);
                        parcelObtain2.readException();
                        return parcelObtain2.readInt() != 0;
                    } finally {
                        parcelObtain2.recycle();
                        parcelObtain.recycle();
                    }
                }

                @Override // android.os.IInterface
                public IBinder asBinder() {
                    return this.a;
                }

                @Override // com.yandex.metrica.impl.ac.b.a
                public String getId() throws RemoteException {
                    Parcel parcelObtain = Parcel.obtain();
                    Parcel parcelObtain2 = Parcel.obtain();
                    try {
                        parcelObtain.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                        this.a.transact(1, parcelObtain, parcelObtain2, 0);
                        parcelObtain2.readException();
                        return parcelObtain2.readString();
                    } finally {
                        parcelObtain2.recycle();
                        parcelObtain.recycle();
                    }
                }
            }

            public static a a(IBinder iBinder) {
                if (iBinder == null) {
                    return null;
                }
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof a)) ? new C0182a(iBinder) : (a) iInterfaceQueryLocalInterface;
            }
        }

        boolean a(boolean z) throws RemoteException;

        String getId() throws RemoteException;
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ac.b$b, reason: collision with other inner class name */
    private class ServiceConnectionC0183b implements ServiceConnection {
        private boolean a;
        private final BlockingQueue<IBinder> b;

        private ServiceConnectionC0183b() {
            this.a = false;
            this.b = new LinkedBlockingQueue();
        }

        public IBinder a() throws InterruptedException {
            if (this.a) {
                throw new IllegalStateException();
            }
            this.a = true;
            return this.b.take();
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            try {
                this.b.put(iBinder);
            } catch (InterruptedException unused) {
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
        }
    }

    public b() {
        this(new C1657lz());
    }

    private C1590jm b(Context context) {
        try {
            Object objInvoke = Class.forName("com.google.android.gms.ads.identifier.AdvertisingIdClient").getMethod("getAdvertisingIdInfo", Context.class).invoke(null, context);
            Class<?> cls = Class.forName("com.google.android.gms.ads.identifier.AdvertisingIdClient$Info");
            return a((String) cls.getMethod("getId", new Class[0]).invoke(objInvoke, new Object[0]), (Boolean) cls.getMethod("isLimitAdTrackingEnabled", new Class[0]).invoke(objInvoke, new Object[0]));
        } catch (Throwable th) {
            return new C1590jm(null, Na.IDENTIFIER_PROVIDER_UNAVAILABLE, "exception while fetching gaid: " + th.getMessage());
        }
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x004c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private com.yandex.metrica.impl.ob.C1590jm c(android.content.Context r7) {
        /*
            r6 = this;
            com.yandex.metrica.impl.ac.b$b r0 = new com.yandex.metrica.impl.ac.b$b
            r1 = 0
            r0.<init>()
            android.content.Intent r2 = new android.content.Intent
            java.lang.String r3 = "com.google.android.gms.ads.identifier.service.START"
            r2.<init>(r3)
            java.lang.String r3 = "com.google.android.gms"
            r2.setPackage(r3)
            com.yandex.metrica.impl.ob.lz r3 = r6.a
            r4 = 0
            android.content.pm.ResolveInfo r3 = r3.d(r7, r2, r4)
            if (r3 == 0) goto L55
            r3 = 1
            boolean r2 = r7.bindService(r2, r0, r3)
            if (r2 == 0) goto L55
            android.os.IBinder r2 = r0.a()     // Catch: java.lang.Throwable -> L4e
            com.yandex.metrica.impl.ac.b$a r2 = com.yandex.metrica.impl.ac.b.a.AbstractBinderC0181a.a(r2)     // Catch: java.lang.Throwable -> L4e
            java.lang.String r4 = r2.getId()     // Catch: java.lang.Throwable -> L4e
            if (r4 == 0) goto L4e
            boolean r2 = r2.a(r3)     // Catch: java.lang.Throwable -> L4e
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)     // Catch: java.lang.Throwable -> L4e
            monitor-enter(r6)     // Catch: java.lang.Throwable -> L4e
            com.yandex.metrica.impl.ob.jm r2 = r6.a(r4, r2)     // Catch: java.lang.Throwable -> L45
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L3f
            goto L4f
        L3f:
            r3 = move-exception
            r4 = r6
            r5 = r3
            r3 = r2
            r2 = r5
            goto L48
        L45:
            r2 = move-exception
            r4 = r6
            r3 = r1
        L48:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L4c
            throw r2     // Catch: java.lang.Throwable -> L4a
        L4a:
            r2 = r3
            goto L4f
        L4c:
            r2 = move-exception
            goto L48
        L4e:
            r2 = r1
        L4f:
            r7.unbindService(r0)     // Catch: java.lang.Throwable -> L53
            goto L56
        L53:
            goto L56
        L55:
            r2 = r1
        L56:
            if (r2 != 0) goto L61
            com.yandex.metrica.impl.ob.jm r2 = new com.yandex.metrica.impl.ob.jm
            com.yandex.metrica.impl.ob.Na r7 = com.yandex.metrica.impl.ob.Na.IDENTIFIER_PROVIDER_UNAVAILABLE
            java.lang.String r0 = "could not get google adv_id using fallback mechanism"
            r2.<init>(r1, r7, r0)
        L61:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.yandex.metrica.impl.ac.b.c(android.content.Context):com.yandex.metrica.impl.ob.jm");
    }

    private boolean d(Context context) {
        try {
            return Class.forName("com.google.android.gms.common.GooglePlayServicesUtil").getMethod("isGooglePlayServicesAvailable", Context.class).invoke(null, context).equals(0);
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1617km
    public C1590jm a(Context context) {
        C1590jm c1590jm = new C1590jm(null, Na.UNKNOWN, "all calls to system api failed");
        Context applicationContext = context.getApplicationContext();
        if (d(applicationContext)) {
            c1590jm = b(applicationContext);
        }
        return !a(c1590jm) ? c(applicationContext) : c1590jm;
    }

    b(C1657lz c1657lz) {
        this.a = c1657lz;
    }

    private C1590jm a(String str, Boolean bool) {
        return new C1590jm(new C1563im(C1563im.a.GOOGLE, str, bool), Na.OK, null);
    }

    private synchronized boolean a(C1590jm c1590jm) {
        return c1590jm.b == Na.OK;
    }
}
