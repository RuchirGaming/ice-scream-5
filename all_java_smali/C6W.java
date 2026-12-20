package com.facebook.ads.redexgen.X;

import android.annotation.SuppressLint;
import android.content.Context;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.6W, reason: invalid class name */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class C6W {
    public static final String A08 = C6W.class.getSimpleName();
    public final int A00;
    public final Context A01;
    public final AnonymousClass61 A02;
    public final C6I A03;
    public final C1147ac A04;
    public final C1146ab A05;
    public final C1145aa A06;
    public final AnonymousClass73 A07;

    /* JADX WARN: Type inference failed for: r2v0, types: [com.facebook.ads.redexgen.X.6Z] */
    public C6W(final Context context, final AnonymousClass61 anonymousClass61) {
        final C03666a c03666a = new C03666a(new C03686c(context, anonymousClass61));
        ?? r2 = new Object(context, c03666a, anonymousClass61) { // from class: com.facebook.ads.redexgen.X.6Z
            public static byte[] A07;
            public static String[] A08 = {"Nj4TqS4QnuHXli7th2heksSDMg2Z", "RSouwChKZWzGhunCWCHEu7HkA4YX3nJn", "5fVToSkDBkuydhS3BZw", "o644y0JXIVns0cvIXh4fs0HcxxzuSHU9", "L6wIWC4w0dKe6dclyvwc8pXUf7KK", "NV8kH7O4XMciCHnyYHa8lR80N34PEowy", "S6E1x33SpjjOrFFRELF", "CEXaqd5N8FzuUquPi7vxqko1f9a5yOv1"};
            public int A00;
            public final AnonymousClass61 A01;
            public final C1147ac A02;
            public final C1146ab A03;
            public final C1145aa A04;
            public final C03666a A05;
            public final AnonymousClass73 A06;

            public static String A02(int i, int i2, int i3) {
                byte[] bArrCopyOfRange = Arrays.copyOfRange(A07, i, i + i2);
                for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
                    bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 75);
                }
                return new String(bArrCopyOfRange);
            }

            public static void A04() {
                A07 = new byte[]{-31, 4};
            }

            static {
                A04();
            }

            {
                this.A03 = new C1146ab(context, anonymousClass61);
                this.A04 = new C1145aa(context, anonymousClass61);
                this.A02 = new C1147ac(context, anonymousClass61);
                this.A06 = new AnonymousClass73(context, anonymousClass61);
                this.A05 = c03666a;
                this.A01 = anonymousClass61;
                A05();
            }

            @Nullable
            public static C03756j A00(int i, String str, int i2, int i3) {
                if (i != 10300) {
                    if (i == 10920) {
                        return A01(str, i2, i3, EnumC03746i.A03);
                    }
                    if (i != 10940 && i != 10941) {
                        switch (i) {
                            case 10943:
                            case 10944:
                            case 10945:
                                break;
                            default:
                                return null;
                        }
                    }
                }
                return A01(str, i2, i3, EnumC03746i.A04);
            }

            @Nullable
            public static C03756j A01(String str, int i, int i2, EnumC03746i enumC03746i) {
                int i3 = C6Y.A00[enumC03746i.ordinal()];
                if (i3 == 1) {
                    return new C03756j(Integer.valueOf(Integer.parseInt(str)), i, i2);
                }
                if (i3 != 2) {
                    return null;
                }
                return new C03756j(str, i, i2);
            }

            @Nullable
            private List<C03756j> A03(int i) throws JSONException {
                ArrayList arrayList = new ArrayList();
                Map<Integer, String> mapA0i = this.A01.A0i();
                if (mapA0i == null || mapA0i.isEmpty() || !mapA0i.containsKey(Integer.valueOf(i))) {
                    return arrayList;
                }
                JSONObject jSONObject = new JSONObject(mapA0i.get(Integer.valueOf(i)));
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    JSONArray jSONArray = jSONObject.getJSONArray(next);
                    if (jSONArray != null && jSONArray.length() == 2) {
                        int i2 = jSONArray.getInt(0);
                        int minApiLevel = jSONArray.getInt(1);
                        arrayList.add(A00(i, next, i2, minApiLevel));
                    }
                }
                return arrayList;
            }

            @SuppressLint({"BadMethodUse-android.util.Log.e", "CatchGeneralException"})
            private final void A05() {
                String strA02 = A02(1, 1, 69);
                try {
                    JSONObject jSONObject = new JSONObject(this.A01.A0h());
                    Integer numValueOf = jSONObject.has(strA02) ? Integer.valueOf(jSONObject.getInt(strA02)) : null;
                    if (numValueOf == null) {
                        return;
                    }
                    this.A00 = numValueOf.intValue();
                    this.A06.A06(this.A00);
                    A06(jSONObject.getJSONArray(A02(0, 1, 51)));
                } catch (Throwable th) {
                    C6D.A03(th);
                }
            }

            /* JADX WARN: Code duplicated, block: B:34:0x00b5 A[DONT_INVERT] */
            /* JADX WARN: Code duplicated, block: B:57:0x0042 A[SYNTHETIC] */
            @SuppressLint({"BadMethodUse-android.util.Log.e"})
            private void A06(JSONArray jSONArray) throws Exception {
                JSONArray jSONArray2;
                InterfaceC03766k interfaceC03766kA01;
                Map<Integer, InterfaceC03766k> mapA02 = this.A05.A02();
                if (mapA02 == null) {
                    return;
                }
                for (int signalFlagsEncoded = 0; signalFlagsEncoded < jSONArray.length() && (jSONArray2 = jSONArray.getJSONArray(signalFlagsEncoded)) != null && jSONArray2.length() == 2; signalFlagsEncoded++) {
                    if ((jSONArray2.get(0) instanceof Integer) && (jSONArray2.get(1) instanceof Integer)) {
                        int i = jSONArray2.getInt(0);
                        EnumSet<EnumC03806o> enumSetA02 = EnumC03806o.A02(jSONArray2.getInt(1));
                        if (A07(enumSetA02)) {
                            continue;
                        } else if (enumSetA02.contains(EnumC03806o.A08)) {
                            this.A02.A02(new C03736h(i, enumSetA02, mapA02.get(Integer.valueOf(i))));
                        } else {
                            List<C03756j> listA03 = null;
                            boolean z = false;
                            if (enumSetA02.contains(EnumC03806o.A09)) {
                                listA03 = A03(i);
                                String[] strArr = A08;
                                if (strArr[0].length() != strArr[4].length()) {
                                    throw new RuntimeException();
                                }
                                A08[3] = "gbsbynt3Jt5Ibwn4XUi3JyTNvJgAjiLF";
                                z = true;
                            }
                            Integer numValueOf = Integer.valueOf(i);
                            String[] strArr2 = A08;
                            if (strArr2[1].charAt(14) != strArr2[5].charAt(14)) {
                                A08[7] = "VQtaGepZfQkON0ZRaGi6CJHbKlyPl2Xb";
                                if (!mapA02.containsKey(numValueOf)) {
                                    if (z) {
                                    }
                                }
                            } else {
                                String[] strArr3 = A08;
                                strArr3[2] = "gP534oAWxzuxTSvyS3V";
                                strArr3[6] = "569Auvwjd3shsCWoORD";
                                if (!mapA02.containsKey(numValueOf)) {
                                    if (z) {
                                    }
                                }
                            }
                            if (z) {
                                interfaceC03766kA01 = this.A05.A01(i, listA03);
                            } else {
                                interfaceC03766kA01 = mapA02.get(Integer.valueOf(i));
                            }
                            C03736h c03736h = new C03736h(i, enumSetA02, interfaceC03766kA01);
                            if (enumSetA02.contains(EnumC03806o.A07)) {
                                this.A06.A07(c03736h);
                            }
                            if (enumSetA02.contains(EnumC03806o.A0B)) {
                                this.A03.A03(c03736h);
                            } else {
                                this.A04.A02(c03736h);
                            }
                        }
                    }
                }
            }

            private final boolean A07(EnumSet<EnumC03806o> enumSet) {
                return (enumSet.contains(this.A01.A0a()) && enumSet.contains(EnumC03806o.A05) && enumSet.contains(EnumC03806o.A06) && !enumSet.contains(EnumC03806o.A0A)) ? false : true;
            }

            public final int A08() {
                return this.A00;
            }

            public final C1147ac A09() {
                return this.A02;
            }

            public final C1146ab A0A() {
                return this.A03;
            }

            public final C1145aa A0B() {
                return this.A04;
            }

            public final AnonymousClass73 A0C() {
                return this.A06;
            }
        };
        this.A01 = context;
        this.A05 = r2.A0A();
        this.A06 = r2.A0B();
        this.A04 = r2.A09();
        this.A00 = r2.A08();
        this.A02 = anonymousClass61;
        this.A03 = new C6I();
        this.A03.A01(this.A04);
        this.A07 = r2.A0C();
        this.A07.A05();
    }

    @SuppressLint({"BadMethodUse-android.util.Log.e", "CatchGeneralException"})
    public static JSONObject A00() {
        JSONObject jsonSignalObject = new JSONObject();
        Map<Integer, AnonymousClass66<AbstractC03916z>> mapA03 = C03786m.A01().A03();
        if (mapA03 == null || mapA03.isEmpty()) {
            return jsonSignalObject;
        }
        try {
            for (Integer num : mapA03.keySet()) {
                List<AbstractC03916z> listA03 = mapA03.get(num).A03();
                JSONArray jSONArray = new JSONArray();
                Iterator<AbstractC03916z> it = listA03.iterator();
                while (it.hasNext()) {
                    jSONArray.put(it.next().A09(true));
                }
                jsonSignalObject.put(num.toString(), jSONArray);
            }
        } catch (Throwable th) {
            C6D.A03(th);
        }
        return jsonSignalObject;
    }

    @SuppressLint({"BadMethodUse-java.lang.System.currentTimeMillis"})
    private void A01(String str, EnumC03776l enumC03776l, EnumC03816p enumC03816p) {
        C6B c6bA0Y = this.A02.A0Y();
        if (c6bA0Y != null) {
            int sessionEndTime = (int) (System.currentTimeMillis() / 1000);
            c6bA0Y.A9A(AnonymousClass78.A05(), str, this.A00, enumC03776l.A03(), sessionEndTime, A00(), enumC03816p);
        }
        AnonymousClass78.A0B(this.A02, AnonymousClass68.A07.A02(), str);
    }

    public final void A02() {
        this.A03.A00();
    }

    public final void A03(EnumC03776l enumC03776l) {
        this.A04.A03(enumC03776l, this.A01);
    }

    public final void A04(EnumC03796n enumC03796n, EnumC03776l enumC03776l, @Nullable String str) {
        A05(enumC03796n, enumC03776l, str, EnumC03816p.A04);
    }

    public final void A05(EnumC03796n enumC03796n, EnumC03776l enumC03776l, @Nullable String str, EnumC03816p enumC03816p) {
        this.A05.A04(enumC03776l);
        if (enumC03796n == EnumC03796n.A02) {
            this.A06.A03(enumC03776l);
            if (str != null) {
                A01(str, enumC03776l, enumC03816p);
            }
        }
    }

    public final boolean A06() {
        List<C03736h> listA02 = this.A05.A02();
        return (listA02 == null || listA02.isEmpty()) ? false : true;
    }
}
