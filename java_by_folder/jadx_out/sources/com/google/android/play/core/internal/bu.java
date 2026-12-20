package com.google.android.play.core.internal;

import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public abstract class bu extends k implements bv {
    public static bv b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.play.core.splitinstall.protocol.ISplitInstallService");
        return iInterfaceQueryLocalInterface instanceof bv ? (bv) iInterfaceQueryLocalInterface : new bt(iBinder);
    }
}
