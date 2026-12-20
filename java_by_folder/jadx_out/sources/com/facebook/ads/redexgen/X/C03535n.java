package com.facebook.ads.redexgen.X;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import java.lang.reflect.Method;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.5n, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class C03535n {
    public static byte[] A00;
    public static String[] A01 = {"o8zuart55Bmx3Pw0EGryupigSLJoPiZx", "bq35BXrVyo2MmN2pvK0AAoIbsBJXmHFn", "Ag4UQwTEuL9TJhKNxG6", "PmxOul6ExA7xevKGmIJ7", "bJjslG0QPgIDYXjJzGe0RXJuWF5PAt6I", "GLZoSVJacutm5kJ9CSmVpuybEaBnhneX", "dIwLXajRtHFv7I4e8IdUhcaSFtkhp8vw", "TtnuuoV6cihzxwpt43jVepBLS"};
    public static final String A02;

    public static String A04(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 58);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A05() {
        byte[] bArr = {112, 82, 93, 93, 92, 71, 19, 84, 86, 71, 19, 82, 87, 69, 86, 65, 71, 90, SignedBytes.MAX_POWER_OF_TWO, 90, 93, 84, 19, 90, 93, 85, 92, 19, 92, 93, 19, 94, 82, 90, 93, 19, 71, 91, 65, 86, 82, 87, Ascii.GS, 91, 87, 85, Ascii.SYN, 95, 87, 87, 95, 84, 93, Ascii.SYN, 89, 86, 92, 74, 87, 81, 92, Ascii.SYN, 95, 85, 75, 82, 94, 92, Ascii.US, 86, 94, 94, 86, 93, 84, Ascii.US, 80, 95, 85, 67, 94, 88, 85, Ascii.US, 86, 92, 66, Ascii.US, 80, 85, 66, Ascii.US, 88, 85, 84, 95, 69, 88, 87, 88, 84, 67, Ascii.US, 112, 85, 71, 84, 67, 69, 88, 66, 88, 95, 86, 120, 85, 114, 93, 88, 84, 95, 69, 109, 97, 99, 32, 105, 97, 97, 105, 98, 107, 32, 111, 96, 106, 124, 97, 103, 106, 32, 105, 99, 125, 32, 111, 106, 125, 32, 103, 106, 107, 96, 122, 103, 104, 103, 107, 124, 32, 125, 107, 124, 120, 103, 109, 107, 32, 93, 90, 79, 92, 90, Ascii.DC2, Ascii.RS, Ascii.FS, 95, Ascii.SYN, Ascii.RS, Ascii.RS, Ascii.SYN, Ascii.GS, Ascii.DC4, 95, Ascii.DLE, Ascii.US, Ascii.NAK, 3, Ascii.RS, Ascii.CAN, Ascii.NAK, 95, Ascii.SYN, Ascii.FS, 2, 95, Ascii.DC2, Ascii.RS, Ascii.FS, Ascii.FS, Ascii.RS, Ascii.US, 95, 54, Ascii.RS, Ascii.RS, Ascii.SYN, Ascii.GS, Ascii.DC4, 33, Ascii.GS, Ascii.DLE, 8, 34, Ascii.DC4, 3, 7, Ascii.CAN, Ascii.DC2, Ascii.DC4, 2, 36, 5, Ascii.CAN, Ascii.GS, 67, 65, 74, 65, 86, 77, 71, 106, 104, 121, 76, 105, 123, 104, 127, 121, 100, 126, 100, 99, 106, 68, 105, 68, 99, 107, 98, 123, 121, 104, 85, 120, 33, 59, Ascii.SI, 39, 39, 47, 36, 45, Ascii.CAN, 36, 41, 49, Ascii.ESC, 45, 58, 62, 33, 43, 45, 59, 9, 62, 41, 33, 36, 41, 42, 36, 45, 43, 49, Ascii.SO, 43, 47, 43, 54, 3, 38, Ascii.SYN, 48, 35, 33, 41, 43, 44, 37, 7, 44, 35, 32, 46, 39, 38};
        if (A01[0].charAt(25) != 'L') {
            throw new RuntimeException();
        }
        String[] strArr = A01;
        strArr[7] = "5c2qL4dH8BvO0Uzn9h0t1hzuT";
        strArr[3] = "iopOujFX2mYmGwDZvEry";
        A00 = bArr;
    }

    static {
        A05();
        A02 = C03465f.class.getSimpleName();
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0036  */
    @Nullable
    public static C03465f A00(C8J c8j) {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            C03465f c03465fA01 = A01(c8j);
            if (c03465fA01 != null) {
                boolean zIsEmpty = TextUtils.isEmpty(c03465fA01.A03());
                if (A01[0].charAt(25) != 'L') {
                    throw new RuntimeException();
                }
                A01[4] = "uy9l7RLQ2P1HyKRuXc5qKTdvpqbxTZwF";
                if (zIsEmpty) {
                    c03465fA01 = A02(c8j);
                }
            } else {
                c03465fA01 = A02(c8j);
            }
            if (c03465fA01 == null || TextUtils.isEmpty(c03465fA01.A03())) {
                return A03(c8j);
            }
            return c03465fA01;
        }
        throw new IllegalStateException(A04(0, 43, 9));
    }

    @Nullable
    @VisibleForTesting
    public static C03465f A01(C8J c8j) {
        C8N c8nA7E = c8j.A03().A7E();
        if (c8nA7E != null) {
            return new C03465f(c8nA7E.getId(), c8nA7E.A8Q(), EnumC03455e.A03);
        }
        return null;
    }

    @Nullable
    @VisibleForTesting
    public static C03465f A02(C8J c8j) {
        Object objA00;
        Method methodA02;
        Object objA01;
        boolean z = true;
        Method methodA03 = C03545o.A02(A04(173, 52, 75), A04(257, 29, 114), Context.class);
        if (methodA03 == null || (objA00 = C03545o.A00(null, methodA03, c8j)) == null || ((Integer) objA00).intValue() != 0 || (methodA02 = C03545o.A02(A04(65, 57, 11), A04(232, 20, 55), Context.class)) == null || (objA01 = C03545o.A00(null, methodA02, c8j)) == null) {
            return null;
        }
        Method methodA01 = C03545o.A01(objA01.getClass(), A04(252, 5, 38), new Class[0]);
        Method methodA04 = C03545o.A01(objA01.getClass(), A04(286, 24, 120), new Class[0]);
        if (methodA01 == null || methodA04 == null) {
            return null;
        }
        String id = (String) C03545o.A00(objA01, methodA01, new Object[0]);
        Boolean bool = (Boolean) C03545o.A00(objA01, methodA04, new Object[0]);
        if (id == null) {
            return null;
        }
        if (bool == null || !bool.booleanValue()) {
            z = false;
        }
        return new C03465f(id, z, EnumC03455e.A07);
    }

    /* JADX WARN: Type inference failed for: r0v9, types: [com.facebook.ads.internal.attribution.GmsAttributionProvider$GoogleAdInfo] */
    @Nullable
    @SuppressLint({"CatchGeneralException"})
    @VisibleForTesting
    public static C03465f A03(C8J c8j) {
        ServiceConnectionC03525m serviceConnectionC03525m = new ServiceConnectionC03525m();
        Intent intent = new Intent(A04(122, 51, 52));
        intent.setPackage(A04(43, 22, 2));
        if (c8j.bindService(intent, serviceConnectionC03525m, 1)) {
            try {
                final IBinder iBinderA02 = serviceConnectionC03525m.A02();
                ?? r0 = new IInterface(iBinderA02) { // from class: com.facebook.ads.internal.attribution.GmsAttributionProvider$GoogleAdInfo
                    public static byte[] A01;
                    public static String[] A02 = {"", "dlCQJjSx2v0yIAE7uR5", "YVJONne7N3U8xm", "", "eKTK4BSI8P33PVYq98zfXeBzSnXDY", "", "Oc9p6kWmaRe51UGQv0AehnzsYEIJ", "vamZVSY5oxMc9Fm9XA4FwhL"};
                    public IBinder A00;

                    public static String A00(int i, int i2, int i3) {
                        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i, i + i2);
                        int i4 = 0;
                        while (true) {
                            int length = bArrCopyOfRange.length;
                            String[] strArr = A02;
                            if (strArr[5].length() != strArr[0].length()) {
                                throw new RuntimeException();
                            }
                            A02[3] = "";
                            if (i4 >= length) {
                                return new String(bArrCopyOfRange);
                            }
                            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 80);
                            i4++;
                        }
                    }

                    public static void A01() {
                        A01 = new byte[]{42, 54, 52, -11, 46, 54, 54, 46, 51, 44, -11, 40, 53, 43, 57, 54, 48, 43, -11, 46, 52, 58, -11, 40, 43, 58, -11, 48, 43, 44, 53, 59, 48, 45, 48, 44, 57, -11, 48, 53, 59, 44, 57, 53, 40, 51, -11, Ascii.DLE, 8, 43, 61, 44, 57, 59, 48, 58, 48, 53, 46, Ascii.DLE, 43, Ascii.SUB, 44, 57, 61, 48, 42, 44};
                    }

                    static {
                        A01();
                    }

                    {
                        this.A00 = iBinderA02;
                    }

                    public final String A02() throws RemoteException {
                        Parcel reply = Parcel.obtain();
                        Parcel parcelObtain = Parcel.obtain();
                        try {
                            reply.writeInterfaceToken(A00(0, 68, 119));
                            this.A00.transact(1, reply, parcelObtain, 0);
                            parcelObtain.readException();
                            String string = parcelObtain.readString();
                            parcelObtain.recycle();
                            reply.recycle();
                            return string != null ? string : A00(0, 0, 88);
                        } catch (Throwable th) {
                            parcelObtain.recycle();
                            reply.recycle();
                            throw th;
                        }
                    }

                    public final boolean A03() throws RemoteException {
                        Parcel reply = Parcel.obtain();
                        Parcel parcelObtain = Parcel.obtain();
                        try {
                            reply.writeInterfaceToken(A00(0, 68, 119));
                            boolean z = true;
                            reply.writeInt(1);
                            this.A00.transact(2, reply, parcelObtain, 0);
                            parcelObtain.readException();
                            if (parcelObtain.readInt() == 0) {
                                z = false;
                            }
                            return z;
                        } finally {
                            parcelObtain.recycle();
                            reply.recycle();
                        }
                    }

                    @Override // android.os.IInterface
                    public final IBinder asBinder() {
                        return this.A00;
                    }
                };
                C03465f c03465f = new C03465f(r0.A02(), r0.A03(), EnumC03455e.A08);
                c8j.unbindService(serviceConnectionC03525m);
                return c03465f;
            } catch (Throwable th) {
                try {
                    c8j.A06().A8q(A04(225, 7, 30), C04218m.A1F, new C04228n(th));
                } finally {
                    c8j.unbindService(serviceConnectionC03525m);
                }
            }
        }
        return null;
    }
}
