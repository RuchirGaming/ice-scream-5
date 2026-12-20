package com.google.android.play.core.internal;

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public abstract class bw extends k implements bx {
    public bw() {
        super("com.google.android.play.core.splitinstall.protocol.ISplitInstallServiceCallback");
    }

    @Override // com.google.android.play.core.internal.k
    protected final boolean a(int i, Parcel parcel) throws RemoteException {
        switch (i) {
            case 2:
                i(parcel.readInt(), (Bundle) l.a(parcel, Bundle.CREATOR));
                return true;
            case 3:
                int i2 = parcel.readInt();
                k(i2);
                return true;
            case 4:
                b(parcel.readInt(), (Bundle) l.a(parcel, Bundle.CREATOR));
                return true;
            case 5:
                g(parcel.readInt(), (Bundle) l.a(parcel, Bundle.CREATOR));
                return true;
            case 6:
                j((Bundle) l.a(parcel, Bundle.CREATOR));
                return true;
            case 7:
                h(parcel.createTypedArrayList(Bundle.CREATOR));
                return true;
            case 8:
                f((Bundle) l.a(parcel, Bundle.CREATOR));
                return true;
            case 9:
                c((Bundle) l.a(parcel, Bundle.CREATOR));
                return true;
            case 10:
                m();
                return true;
            case 11:
                l();
                return true;
            case 12:
                d((Bundle) l.a(parcel, Bundle.CREATOR));
                return true;
            case 13:
                e((Bundle) l.a(parcel, Bundle.CREATOR));
                return true;
            default:
                return false;
        }
    }
}
