package com.facebook.ads.redexgen.X;

import android.annotation.SuppressLint;
import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Handler;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.6Q, reason: invalid class name */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class C6Q implements SensorEventListener {
    public static byte[] A09;
    public static String[] A0A = {"LMEfueB4gayQvpRN8xXm9AklEevQLqxV", "qKD5N87REqvFR6TOuYJE2bL", "", "yxtXe6d26bGgo70LmfUKAtnwRWe4i0hP", "QGB0NXt3pt8pLttf5OCs6Mo1nTnYeT90", "cpHchmbIsy8OjJq5SMyv1Bjwv0Y4tWtv", "hkg18epqSSQRsZzRGzTmSQr5c5v3YJAV", "CsdF03UMAkfQBN54GO6xo56"};
    public C6O A00;
    public final Context A01;
    public final SensorManager A02;
    public final C6L A04;
    public final C6N A05;
    public final EnumC03806o A06;
    public final List<Sensor> A07;
    public final Map<Integer, C6U> A08 = new HashMap();
    public final Handler A03 = new Handler(AnonymousClass75.A00().A03().getLooper());

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A09, i, i + i2);
        int i4 = 0;
        while (true) {
            int length = bArrCopyOfRange.length;
            if (A0A[3].charAt(12) != 'o') {
                throw new RuntimeException();
            }
            String[] strArr = A0A;
            strArr[7] = "dphTU4VZCJVUxlSWVafH1ZM";
            strArr[1] = "vTUzDZVZybplSM6lZClu7qj";
            if (i4 >= length) {
                return new String(bArrCopyOfRange);
            }
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 84);
            i4++;
        }
    }

    public static void A01() {
        A09 = new byte[]{-3, -17, -8, -3, -7, -4};
    }

    static {
        A01();
    }

    public C6Q(Context context, C6L c6l, EnumC03806o enumC03806o) {
        this.A01 = context;
        this.A02 = (SensorManager) context.getSystemService(A00(0, 6, 54));
        this.A07 = this.A02.getSensorList(-1);
        this.A04 = c6l;
        this.A05 = new C6N(this.A04, enumC03806o);
        this.A06 = enumC03806o;
    }

    /* JADX WARN: Type inference failed for: r0v13, types: [com.facebook.ads.redexgen.X.6O] */
    @SuppressLint({"CatchGeneralException"})
    public final synchronized void A02(List<C6U> list) {
        int iA02;
        try {
            for (C6U c6u : list) {
                if (c6u != null && (iA02 = c6u.A02()) != -1 && this.A08.get(Integer.valueOf(c6u.ordinal())) == null) {
                    if (iA02 == 0) {
                        if (C6P.A00[c6u.ordinal()] == 1) {
                            this.A05.A02(this.A01);
                        }
                    } else {
                        for (Sensor sensor : this.A07) {
                            if (iA02 == sensor.getType()) {
                                this.A00 = new SensorEventListener(this) { // from class: com.facebook.ads.redexgen.X.6O
                                    public final SensorEventListener A00;

                                    {
                                        this.A00 = this;
                                    }

                                    @Override // android.hardware.SensorEventListener
                                    @SuppressLint({"CatchGeneralException"})
                                    public final void onAccuracyChanged(Sensor sensor2, int i) {
                                        try {
                                            this.A00.onAccuracyChanged(sensor2, i);
                                        } catch (Throwable th) {
                                            C6D.A03(th);
                                        }
                                    }

                                    @Override // android.hardware.SensorEventListener
                                    @SuppressLint({"CatchGeneralException"})
                                    public final void onSensorChanged(SensorEvent sensorEvent) {
                                        try {
                                            this.A00.onSensorChanged(sensorEvent);
                                        } catch (Throwable th) {
                                            C6D.A03(th);
                                        }
                                    }
                                };
                                this.A02.registerListener(this.A00, sensor, 3, this.A03);
                                this.A08.put(Integer.valueOf(c6u.ordinal()), c6u);
                            }
                        }
                    }
                }
            }
        } catch (Throwable th) {
            C6D.A03(th);
        }
    }

    @SuppressLint({"CatchGeneralException"})
    public final synchronized void A03(List<C6U> list) throws Throwable {
        try {
            if (this.A08 == null) {
                return;
            }
            if (list == null) {
                this.A02.unregisterListener(this.A00);
                this.A05.A01();
                this.A08.clear();
                return;
            }
            for (C6U c6u : list) {
                int iA02 = c6u.A02();
                if (A0A[5].charAt(31) != 'v') {
                    Throwable t = new RuntimeException();
                    throw t;
                }
                A0A[2] = "A8Tij6HFi5g0fGh7y9Y4xTKtDJl0XAe";
                if (iA02 != -1) {
                    if (c6u.A02() == 0) {
                        this.A08.remove(Integer.valueOf(c6u.ordinal()));
                        if (C6P.A00[c6u.ordinal()] == 1) {
                            this.A05.A01();
                        }
                    }
                    for (Sensor sensor : this.A07) {
                        if (c6u.A02() == sensor.getType()) {
                            try {
                                this.A02.unregisterListener(this.A00, sensor);
                                this.A08.remove(Integer.valueOf(c6u.ordinal()));
                                break;
                            } catch (Throwable t2) {
                                C6D.A03(t2);
                            }
                        }
                    }
                }
            }
        } catch (Throwable t3) {
            C6D.A03(t3);
        }
    }

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i) {
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x007f, code lost:
    
        if (r9 != 18) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0083, code lost:
    
        if (r9 == 20) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0087, code lost:
    
        if (r9 == 12) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x008b, code lost:
    
        if (r9 == 13) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0096, code lost:
    
        if (r9 != 18) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0099, code lost:
    
        r13.A04.A02(new com.facebook.ads.redexgen.X.C1038Xh(r3, r1, r14.values[0]), com.facebook.ads.redexgen.X.C6K.A04);
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00ab, code lost:
    
        r13.A04.A02(new com.facebook.ads.redexgen.X.C1038Xh(r3, r1, r14.values[0]), com.facebook.ads.redexgen.X.C6K.A0C);
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00bd, code lost:
    
        r13.A04.A02(new com.facebook.ads.redexgen.X.C1032Xb(r3, r1, new com.facebook.ads.redexgen.X.C6T(new float[]{r14.values[0], r14.values[1], r14.values[2], r14.values[3]})), com.facebook.ads.redexgen.X.C6K.A06);
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00ea, code lost:
    
        r13.A04.A02(new com.facebook.ads.redexgen.X.C1038Xh(r3, r1, r14.values[0]), com.facebook.ads.redexgen.X.C6K.A0D);
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:?, code lost:
    
        return;
     */
    @Override // android.hardware.SensorEventListener
    @android.annotation.SuppressLint({"CatchGeneralException"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onSensorChanged(android.hardware.SensorEvent r14) {
        /*
            Method dump skipped, instruction units count: 424
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.X.C6Q.onSensorChanged(android.hardware.SensorEvent):void");
    }
}
