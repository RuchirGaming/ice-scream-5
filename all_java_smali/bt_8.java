package com.google.android.play.core.internal;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class bt extends j implements bv {
    bt(IBinder iBinder) {
        super(iBinder, "com.google.android.play.core.splitinstall.protocol.ISplitInstallService");
    }

    @Override // com.google.android.play.core.internal.bv
    public final void c(String str, List<Bundle> list, Bundle bundle, bx bxVar) throws RemoteException {
        Parcel parcelA = a();
        parcelA.writeString(str);
        parcelA.writeTypedList(list);
        l.b(parcelA, bundle);
        l.c(parcelA, bxVar);
        b(2, parcelA);
    }

    @Override // com.google.android.play.core.internal.bv
    public final void d(String str, int i, Bundle bundle, bx bxVar) throws RemoteException {
        Parcel parcelA = a();
        parcelA.writeString(str);
        parcelA.writeInt(i);
        l.b(parcelA, bundle);
        l.c(parcelA, bxVar);
        b(4, parcelA);
    }

    @Override // com.google.android.play.core.internal.bv
    public final void e(String str, int i, bx bxVar) throws RemoteException {
        Parcel parcelA = a();
        parcelA.writeString(str);
        parcelA.writeInt(i);
        l.c(parcelA, bxVar);
        b(5, parcelA);
    }

    @Override // com.google.android.play.core.internal.bv
    public final void f(String str, bx bxVar) throws RemoteException {
        Parcel parcelA = a();
        parcelA.writeString(str);
        l.c(parcelA, bxVar);
        b(6, parcelA);
    }

    @Override // com.google.android.play.core.internal.bv
    public final void g(String str, List<Bundle> list, Bundle bundle, bx bxVar) throws RemoteException {
        Parcel parcelA = a();
        parcelA.writeString(str);
        parcelA.writeTypedList(list);
        l.b(parcelA, bundle);
        l.c(parcelA, bxVar);
        b(7, parcelA);
    }

    @Override // com.google.android.play.core.internal.bv
    public final void h(String str, List<Bundle> list, Bundle bundle, bx bxVar) throws RemoteException {
        Parcel parcelA = a();
        parcelA.writeString(str);
        parcelA.writeTypedList(list);
        l.b(parcelA, bundle);
        l.c(parcelA, bxVar);
        b(8, parcelA);
    }

    @Override // com.google.android.play.core.internal.bv
    public final void i(String str, List<Bundle> list, Bundle bundle, bx bxVar) throws RemoteException {
        Parcel parcelA = a();
        parcelA.writeString(str);
        parcelA.writeTypedList(list);
        l.b(parcelA, bundle);
        l.c(parcelA, bxVar);
        b(13, parcelA);
    }

    @Override // com.google.android.play.core.internal.bv
    public final void j(String str, List<Bundle> list, Bundle bundle, bx bxVar) throws RemoteException {
        Parcel parcelA = a();
        parcelA.writeString(str);
        parcelA.writeTypedList(list);
        l.b(parcelA, bundle);
        l.c(parcelA, bxVar);
        b(14, parcelA);
    }
}
