package com.facebook.ads.redexgen.X;

import android.os.AsyncTask;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.Nullable;
import androidx.exifinterface.media.ExifInterface;
import com.facebook.ads.internal.api.BuildConfigApi;
import com.facebook.ads.internal.util.common.Preconditions;
import com.google.android.exoplayer2.extractor.ts.TsExtractor;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import java.io.IOException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.Executor;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Wv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class C1026Wv implements C9T {
    public static byte[] A03;
    public static final String A04;
    public final XS A00;
    public final InterfaceC04399e<JQ> A01;
    public final InterfaceC04399e<JQ> A02;

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A03, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 70);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A03() {
        A03 = new byte[]{102, 100, 43, 34, 100, 48, 61, 52, 33, 126, 100, Ascii.CAN, 61, Ascii.FS, 47, 60, 55, 45, 10, 45, 54, 43, 56, 62, 60, Ascii.VT, 60, 58, 54, 43, 61, Ascii.GS, 56, 45, 56, 59, 56, 42, 60, 105, 72, 65, 72, 89, 72, 73, Ascii.CR, 72, 91, 72, 67, 89, Ascii.ETB, Ascii.CR, Ascii.SI, 66, 101, 109, 104, 97, 96, 36, 112, 107, 36, 103, 104, 97, 101, 118, 36, 97, 114, 97, 106, 112, 119, 36, 119, 112, 107, 118, 101, 99, 97, 97, 70, 78, 75, 66, 67, 7, 83, 72, 7, 67, 66, 84, 66, 85, 78, 70, 75, 78, 93, 66, 7, 70, 73, 7, 66, 81, 66, 73, 83, 7, 65, 85, 72, 74, 7, 67, 70, 83, 70, 69, 70, 84, 66, 7, 107, 76, 68, 65, 72, 73, Ascii.CR, 89, 66, Ascii.CR, SignedBytes.MAX_POWER_OF_TWO, 66, 91, 72, Ascii.CR, 72, 91, 72, 67, 89, 94, Ascii.CR, 75, 95, 66, SignedBytes.MAX_POWER_OF_TWO, Ascii.CR, 68, 67, 0, 75, 65, 68, 74, 69, 89, Ascii.CR, 94, 89, 66, 95, 76, 74, 72, Ascii.CR, 79, 76, 78, 70, Ascii.CR, 89, 66, Ascii.CR, 72, 91, 72, 67, 89, 94, Ascii.CR, 73, 76, 89, 76, 79, 76, 94, 72, 118, 81, 89, 92, 85, 84, Ascii.DLE, 68, 95, Ascii.DLE, SignedBytes.MAX_POWER_OF_TWO, 81, 66, 67, 85, Ascii.DLE, 81, 94, Ascii.DLE, 85, 70, 85, 94, 68, Ascii.DLE, 86, 66, 95, 93, Ascii.DLE, 89, 94, Ascii.GS, 86, 92, 89, 87, 88, 68, Ascii.DLE, 67, 68, 95, 66, 81, 87, 85, 123, 92, 84, 81, 88, 89, Ascii.GS, 73, 82, Ascii.GS, 79, 88, 92, 89, Ascii.GS, 73, 85, 88, Ascii.GS, 83, 72, 80, 95, 88, 79, Ascii.GS, 82, 91, Ascii.GS, 88, 75, 88, 83, 73, 78, Ascii.GS, 91, 79, 82, 80, Ascii.GS, 89, 92, 73, 92, 95, 92, 78, 88, Ascii.FF, 43, 35, 38, 47, 46, 106, 62, 37, 106, 57, 47, 56, 35, 43, 38, 35, 48, 47, 106, 43, 46, 106, 47, 60, 47, 36, 62, 105, 78, 70, 76, 73, 71, 72, 84, Ascii.CR, 97, 68, 101, 86, 69, 78, 84, 115, 84, 79, 82, 65, 71, 69, 114, 69, 67, 79, 82, 68, 100, 65, 84, 65, 66, 65, 83, 69, 56, Ascii.SI, 9, 5, Ascii.CAN, Ascii.SO, 74, Ascii.SO, Ascii.VT, Ascii.RS, Ascii.VT, 8, Ascii.VT, Ascii.EM, Ascii.SI, 74, Ascii.FF, Ascii.VT, 3, 6, Ascii.US, Ascii.CAN, Ascii.SI, 74, 5, 9, 9, Ascii.US, Ascii.CAN, Ascii.CAN, Ascii.SI, Ascii.SO, 74, Ascii.GS, 2, Ascii.SI, 4, 74, Ascii.CAN, Ascii.SI, Ascii.VT, Ascii.SO, 3, 4, Ascii.CR, 74, Ascii.SI, Ascii.FS, Ascii.SI, 4, Ascii.RS, Ascii.EM, 68, 61, 40, 40, 57, 49, 44, 40, Ascii.FS, Ascii.EM, Ascii.FF, Ascii.EM, 47, 34, 95, 72, 78, 66, 95, 73, 114, 73, 76, 89, 76, 79, 76, 94, 72, 65, 87, 65, 65, 91, 93, 92, 109, 91, 86, 46, 56, 46, 46, 52, 50, 51, 2, 41, 52, 48, 56, 100, 121, 125, 117, 49, 42, 46, 32, 43, 88, 85, 92, 73, Ascii.FF, Ascii.ETB, Ascii.DC2, Ascii.ETB, Ascii.SYN, Ascii.SO, Ascii.ETB};
    }

    static {
        A03();
        A04 = C1026Wv.class.getSimpleName();
    }

    public C1026Wv(XS xs) throws IOException {
        this.A00 = xs;
        this.A01 = new C1023Ws(C04369b.A00(A00(11, 28, 31), xs), new C1028Wx(this));
        this.A02 = new C1023Ws(C04369b.A00(A00(322, 37, 102), xs), new C1027Ww(this));
    }

    private List<JSONObject> A01(List<JSONObject> list, byte[] bArr, int[] iArr) {
        int i = 0;
        for (int i2 : iArr) {
            if (i2 == 0) {
                break;
            }
            try {
                list.add(A02(bArr, i, i2));
            } catch (JSONException e) {
                if (BuildConfigApi.isDebug()) {
                    Log.e(A04, A00(85, 45, 97), e);
                }
                A05(C04218m.A2C, e);
            }
            i += i2;
        }
        return list;
    }

    public static JSONObject A02(byte[] bArr, int i, int i2) throws JSONException {
        return new JSONObject(new String(Arrays.copyOfRange(bArr, i, i + i2)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A04(int i, String str) {
        C04228n c04228n = new C04228n(str);
        c04228n.A03(1);
        this.A00.A06().A8r(A00(425, 15, 107), i, c04228n);
    }

    private void A05(int i, Throwable th) {
        this.A00.A06().A8q(A00(425, 15, 107), i, new C04228n(th));
    }

    public static byte[] A07(String str, JQ jq) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(A00(423, 2, 0), str);
            jSONObject.put(A00(466, 5, 3), jq.A08());
            jSONObject.put(A00(471, 4, 106), jq.A06().toString());
            jSONObject.put(A00(462, 4, 86), C0749Ly.A02(jq.A04()));
            jSONObject.put(A00(450, 12, 27), C0749Ly.A02(jq.A03()));
            jSONObject.put(A00(440, 10, 116), jq.A07());
            jSONObject.put(A00(419, 4, 62), new JSONObject(jq.A09()));
            jSONObject.put(A00(412, 7, 26), 0);
        } catch (JSONException e) {
            if (BuildConfigApi.isDebug()) {
                Log.e(A04, A00(294, 28, 12), e);
            }
        }
        return jSONObject.toString().getBytes();
    }

    public static byte[] A09(JSONObject jSONObject) {
        return jSONObject.toString().getBytes();
    }

    public final int A0A() {
        try {
            return this.A01.A7C();
        } catch (C04489n e) {
            if (BuildConfigApi.isDebug()) {
                Log.e(A04, A00(245, 49, 123), e);
                return 0;
            }
            return 0;
        }
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00e0 A[Catch: 9n -> 0x0126, TryCatch #0 {9n -> 0x0126, blocks: (B:33:0x00da, B:35:0x00e0, B:36:0x00ef, B:22:0x0088, B:24:0x008e, B:26:0x0094, B:27:0x00d0, B:39:0x00f8, B:40:0x00fc, B:42:0x0102, B:43:0x0112, B:44:0x0116, B:46:0x011c), top: B:57:0x00da }] */
    /* JADX WARN: Code duplicated, block: B:54:0x0131  */
    public final int A0B(int i, Set<String> set, Set<String> set2) {
        String strA00 = A00(412, 7, 26);
        int i2 = 0;
        int[] iArr = new int[30];
        byte[] bArr = new byte[30000];
        LinkedList linkedList = new LinkedList();
        try {
            linkedList.add(this.A02.A5J(bArr, iArr));
            List<JSONObject> listA01 = A01(new LinkedList(), bArr, iArr);
            while (((InterfaceC04389d) linkedList.getLast()).A9L()) {
                Arrays.fill(iArr, 0);
                linkedList.add(this.A02.A5J(bArr, iArr));
                listA01 = A01(listA01, bArr, iArr);
            }
            Iterator<JSONObject> it = listA01.iterator();
            while (it.hasNext()) {
                JSONObject next = it.next();
                try {
                    String string = next.getString(A00(423, 2, 0));
                    try {
                        if (set.contains(string)) {
                            int i3 = next.getInt(strA00) + 1;
                            if (i3 >= i) {
                                i2++;
                            } else {
                                try {
                                    next.put(strA00, i3);
                                    this.A01.AEt(A09(next));
                                } catch (C04489n e) {
                                    e = e;
                                    if (BuildConfigApi.isDebug()) {
                                        Log.e(A04, A00(TsExtractor.TS_STREAM_TYPE_HDMV_DTS, 68, 107), e);
                                    }
                                    A05(C04218m.A28, e);
                                    return i2;
                                } catch (JSONException e2) {
                                    e = e2;
                                    try {
                                        if (BuildConfigApi.isDebug()) {
                                            String str = A04;
                                            String eventId = A00(198, 47, 118);
                                            Log.e(str, eventId, e);
                                        }
                                        A05(C04218m.A2C, e);
                                    } catch (C04489n e3) {
                                        e = e3;
                                        if (BuildConfigApi.isDebug()) {
                                            Log.e(A04, A00(TsExtractor.TS_STREAM_TYPE_HDMV_DTS, 68, 107), e);
                                        }
                                        A05(C04218m.A28, e);
                                        return i2;
                                    }
                                }
                            }
                            it.remove();
                        } else {
                            try {
                                if (set2.contains(string)) {
                                    if (BuildConfigApi.isDebug()) {
                                        StringBuilder sb = new StringBuilder();
                                        sb.append(A00(39, 16, 107));
                                        sb.append(string);
                                        sb.append(A00(0, 11, 2));
                                        String strA01 = A00(471, 4, 106);
                                        String eventId2 = A00(475, 7, 63);
                                        sb.append(next.optString(strA01, eventId2));
                                        sb.toString();
                                    }
                                    it.remove();
                                }
                            } catch (JSONException e4) {
                                e = e4;
                                if (BuildConfigApi.isDebug()) {
                                    String str2 = A04;
                                    String eventId3 = A00(198, 47, 118);
                                    Log.e(str2, eventId3, e);
                                }
                                A05(C04218m.A2C, e);
                            }
                        }
                    } catch (C04489n e5) {
                        e = e5;
                    } catch (JSONException e6) {
                        e = e6;
                    }
                } catch (JSONException e7) {
                    e = e7;
                }
            }
            Iterator<JSONObject> it2 = listA01.iterator();
            while (it2.hasNext()) {
                this.A02.AEt(A09(it2.next()));
            }
            Iterator it3 = linkedList.iterator();
            while (it3.hasNext()) {
                ((InterfaceC04389d) it3.next()).A4g();
            }
        } catch (C04489n e8) {
            e = e8;
        }
        return i2;
    }

    public final List<JSONObject> A0C(int i) {
        boolean z = false;
        if (i == -1) {
            z = true;
            i = 30;
        }
        int[] iArr = new int[i];
        byte[] bArr = new byte[i * 1000];
        List<JSONObject> linkedList = new LinkedList<>();
        LinkedList linkedList2 = new LinkedList();
        try {
            InterfaceC04389d lastFetch = this.A01.A5J(bArr, iArr);
            linkedList2.add(lastFetch);
            int iA5K = lastFetch.A5K();
            linkedList = A01(linkedList, bArr, iArr);
            while (lastFetch.A9L() && (iA5K < i || z)) {
                if (!z) {
                    iArr = new int[i - iA5K];
                } else {
                    Arrays.fill(iArr, 0);
                }
                lastFetch = this.A01.A5J(bArr, iArr);
                linkedList2.add(lastFetch);
                linkedList = A01(linkedList, bArr, iArr);
            }
            Iterator<JSONObject> it = linkedList.iterator();
            while (it.hasNext()) {
                this.A02.AEt(A09(it.next()));
            }
            Iterator it2 = linkedList2.iterator();
            while (it2.hasNext()) {
                ((InterfaceC04389d) it2.next()).A4g();
            }
        } catch (C04489n e) {
            if (BuildConfigApi.isDebug()) {
                Log.e(A04, A00(359, 53, 44), e);
            }
            A05(C04218m.A29, e);
        }
        return linkedList;
    }

    @Override // com.facebook.ads.redexgen.X.C9T
    public final void A3y() {
        try {
            this.A01.clear();
            this.A02.clear();
        } catch (C04489n e) {
            if (BuildConfigApi.isDebug()) {
                Log.e(A04, A00(55, 30, 66), e);
            }
            A05(C04218m.A26, e);
        }
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.9Q != com.facebook.ads.internal.eventstorage.AdEventStorageCallback<java.lang.String> */
    @Override // com.facebook.ads.redexgen.X.C9T
    public final void AFV(final JQ jq, final C9Q<String> c9q) {
        Executor executor = MA.A07;
        final InterfaceC04399e<JQ> interfaceC04399e = this.A01;
        final XS xs = this.A00;
        M7.A00(executor, new AsyncTask<Void, Void, String>(jq, c9q, interfaceC04399e, xs) { // from class: com.facebook.ads.redexgen.X.9U
            public static byte[] A05;
            public static String[] A06 = {"eZRg0", "9V6E8W", "xj5QhV", "OA95VIvTvwhgOpg1JzD5APn5ld4Fxl09", "KVXKxw3vFVm2nsonOqXLQ2M9", "1wiEXg5TWKy6aTJl", "hr3sX5JQ1zlqribj", "Vt9t5ut5ZgjhHbMTByjzA5y3IT5Rov5"};

            @Nullable
            public C04489n A00;
            public final C8J A01;
            public final C9Q<String> A02;
            public final InterfaceC04399e<JQ> A03;
            public final JQ A04;

            public static String A00(int i, int i2, int i3) {
                byte[] bArrCopyOfRange = Arrays.copyOfRange(A05, i, i + i2);
                for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
                    bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 55);
                }
                return new String(bArrCopyOfRange);
            }

            public static void A02() {
                A05 = new byte[]{Ascii.SUB, 40, Ascii.US, Ascii.US, 2, Ascii.US, 77, 0, 8, Ascii.RS, Ascii.RS, Ascii.FF, 10, 8, 77, Ascii.SO, Ascii.FF, 3, 3, 2, Ascii.EM, 77, Ascii.SI, 8, 77, 3, Ascii.CAN, 1, 1, Ascii.CR, 46, 38, 38, 40, 47, 38, 97, 36, 55, 36, 47, 53, 123, 97, 9, Ascii.RS, Ascii.CAN, Ascii.DC4, 9, Ascii.US, 36, Ascii.US, Ascii.SUB, Ascii.SI, Ascii.SUB, Ascii.EM, Ascii.SUB, 8, Ascii.RS};
            }

            static {
                A02();
            }

            /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.9Q != com.facebook.ads.internal.eventstorage.AdEventStorageCallback<java.lang.String> */
            /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.9e != com.facebook.ads.internal.eventstorage.record.RecordDatabase<com.facebook.ads.internal.logging.AdEvent> */
            {
                this.A04 = jq;
                this.A03 = interfaceC04399e;
                this.A02 = c9q;
                this.A01 = xs;
            }

            @Nullable
            private final String A01(Void... voidArr) throws Throwable {
                if (C0715Kn.A02(this)) {
                    return null;
                }
                String string = null;
                try {
                    try {
                        string = UUID.randomUUID().toString();
                        InterfaceC04208l interfaceC04208lA06 = this.A01.A06();
                        String eventId = this.A04.A06().toString();
                        interfaceC04208lA06.A87(eventId);
                        String eventId2 = this.A04.A08();
                        if (TextUtils.isEmpty(eventId2)) {
                            return null;
                        }
                        if (BuildConfigApi.isDebug()) {
                            StringBuilder sb = new StringBuilder();
                            String eventId3 = A00(29, 15, 118);
                            sb.append(eventId3);
                            String eventId4 = this.A04.A06().toString();
                            sb.append(eventId4);
                            String eventId5 = A00(0, 1, 13);
                            sb.append(eventId5);
                            String eventId6 = this.A04.A09().toString();
                            sb.append(eventId6);
                            sb.toString();
                        }
                        this.A03.AEt(C1026Wv.A07(string, this.A04));
                    } catch (C04489n e) {
                        this.A00 = e;
                        this.A01.A06().A8q(A00(44, 15, 76), C04218m.A2A, new C04228n(e));
                    }
                    return string;
                } catch (Throwable th) {
                    C0715Kn.A00(th, this);
                    return null;
                }
            }

            private final void A03(String str) throws Throwable {
                if (C0715Kn.A02(this)) {
                    return;
                }
                try {
                    if (this.A00 == null) {
                        this.A02.A02(str);
                    } else {
                        this.A02.A01(0, (String) Preconditions.checkNotNull(this.A00.getMessage(), A00(1, 28, 90)));
                    }
                } catch (Throwable th) {
                    C0715Kn.A00(th, this);
                }
            }

            @Override // android.os.AsyncTask
            @Nullable
            public final /* bridge */ /* synthetic */ String doInBackground(Void[] voidArr) throws Throwable {
                if (C0715Kn.A02(this)) {
                    return null;
                }
                try {
                    return A01(voidArr);
                } catch (Throwable th) {
                    C0715Kn.A00(th, this);
                    if (A06[7].length() != 31) {
                        throw new RuntimeException();
                    }
                    A06[1] = ExifInterface.GPS_MEASUREMENT_INTERRUPTED;
                    return null;
                }
            }

            @Override // android.os.AsyncTask
            public final /* bridge */ /* synthetic */ void onPostExecute(String str) throws Throwable {
                if (C0715Kn.A02(this)) {
                    return;
                }
                try {
                    A03(str);
                } catch (Throwable th) {
                    C0715Kn.A00(th, this);
                }
            }
        }, new Void[0]);
    }
}
