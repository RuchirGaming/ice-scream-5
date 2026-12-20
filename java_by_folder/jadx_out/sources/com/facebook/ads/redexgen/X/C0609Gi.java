package com.facebook.ads.redexgen.X;

import android.text.Layout;
import android.text.SpannableStringBuilder;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Gi, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class C0609Gi {
    public static byte[] A0B;
    public static String[] A0C = {"tlVw39Ohl0PVI8fV0YPCcQegL80HNmMX", "3PVmbccCk3TYNa4naZfa0", "qupmPShVTMJhVfYkOYpITScBpcljJSOb", "vJlbAlf6aMAaV2lo2oeuySGVP617mKUN", "wib00gU5k9UeC7KFMR3e95wgyYt7DknS", "DUfNRVSmHsUyVjEYzj4oHSrvl1jpEWvG", "VaOanHTtNfMSjEnVOScoKyOAyIQNDQyO", "uu1yNZ48dLzKD2dAjoiHYwXYoxLcRzCz"};
    public List<C0609Gi> A00;
    public final long A01;
    public final long A02;
    public final C0615Go A03;
    public final String A04;

    @Nullable
    public final String A05;
    public final String A06;
    public final boolean A07;
    public final HashMap<String, Integer> A08;
    public final HashMap<String, Integer> A09;
    public final String[] A0A;

    public static String A06(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0B, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 56);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A07() {
        byte[] bArr = {54, 38, 101, 109, 124, 105, 108, 105, 124, 105, 46};
        if (A0C[4].charAt(11) == 'K') {
            throw new RuntimeException();
        }
        A0C[1] = "AmdkI9Q8sE";
        A0B = bArr;
    }

    static {
        A07();
    }

    public C0609Gi(@Nullable String str, String str2, long j, long j2, C0615Go c0615Go, String[] strArr, String str3) {
        this.A05 = str;
        this.A06 = str2;
        this.A03 = c0615Go;
        this.A0A = strArr;
        this.A07 = str2 != null;
        this.A02 = j;
        this.A01 = j2;
        this.A04 = (String) I6.A01(str3);
        this.A09 = new HashMap<>();
        this.A08 = new HashMap<>();
    }

    private final int A00() {
        List<C0609Gi> list = this.A00;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    private SpannableStringBuilder A01(SpannableStringBuilder spannableStringBuilder) {
        int spacesToDelete = spannableStringBuilder.length();
        for (int j = 0; j < spacesToDelete; j++) {
            if (spannableStringBuilder.charAt(j) == ' ') {
                int i = j + 1;
                while (i < spannableStringBuilder.length() && spannableStringBuilder.charAt(i) == ' ') {
                    i++;
                }
                int i2 = i - (j + 1);
                if (i2 > 0) {
                    spannableStringBuilder.delete(j, j + i2);
                    spacesToDelete -= i2;
                }
            }
        }
        if (spacesToDelete > 0 && spannableStringBuilder.charAt(0) == ' ') {
            spannableStringBuilder.delete(0, 1);
            spacesToDelete--;
        }
        for (int i3 = 0; i3 < spacesToDelete - 1; i3++) {
            if (spannableStringBuilder.charAt(i3) == '\n' && spannableStringBuilder.charAt(i3 + 1) == ' ') {
                spannableStringBuilder.delete(i3 + 1, i3 + 2);
                spacesToDelete--;
            }
        }
        if (spacesToDelete > 0 && spannableStringBuilder.charAt(spacesToDelete - 1) == ' ') {
            spannableStringBuilder.delete(spacesToDelete - 1, spacesToDelete);
            if (A0C[4].charAt(11) == 'K') {
                throw new RuntimeException();
            }
            A0C[7] = "6UN1wY1Jt9AyUvakQ5bJnJbUcnBDq6Nx";
            spacesToDelete--;
        }
        for (int i4 = 0; i4 < spacesToDelete - 1; i4++) {
            if (spannableStringBuilder.charAt(i4) == ' ' && spannableStringBuilder.charAt(i4 + 1) == '\n') {
                spannableStringBuilder.delete(i4, i4 + 1);
                spacesToDelete--;
            }
        }
        if (spacesToDelete > 0 && spannableStringBuilder.charAt(spacesToDelete - 1) == '\n') {
            spannableStringBuilder.delete(spacesToDelete - 1, spacesToDelete);
        }
        return spannableStringBuilder;
    }

    public static SpannableStringBuilder A02(String str, Map<String, SpannableStringBuilder> map) {
        if (!map.containsKey(str)) {
            map.put(str, new SpannableStringBuilder());
        }
        SpannableStringBuilder spannableStringBuilder = map.get(str);
        String[] strArr = A0C;
        if (strArr[3].charAt(21) != strArr[2].charAt(21)) {
            throw new RuntimeException();
        }
        A0C[7] = "hg6ickUmYbVaq8iUWn6QMVEg4prIKgzg";
        return spannableStringBuilder;
    }

    private final C0609Gi A03(int i) {
        List<C0609Gi> list = this.A00;
        if (list != null) {
            return list.get(i);
        }
        throw new IndexOutOfBoundsException();
    }

    public static C0609Gi A04(String str) {
        return new C0609Gi(null, C0611Gk.A02(str), C.TIME_UNSET, C.TIME_UNSET, null, null, A06(0, 0, 104));
    }

    public static C0609Gi A05(String str, long j, long j2, C0615Go c0615Go, String[] strArr, String str2) {
        return new C0609Gi(str, null, j, j2, c0615Go, strArr, str2);
    }

    private void A08(long j, Map<String, C0615Go> map, Map<String, SpannableStringBuilder> map2) {
        if (!A0C(j)) {
            return;
        }
        for (Map.Entry<String, Integer> entry : this.A08.entrySet()) {
            String key = entry.getKey();
            int iIntValue = this.A09.containsKey(key) ? this.A09.get(key).intValue() : 0;
            int iIntValue2 = entry.getValue().intValue();
            if (iIntValue != iIntValue2) {
                SpannableStringBuilder regionOutput = map2.get(key);
                A0A(map, regionOutput, iIntValue, iIntValue2);
            }
        }
        for (int i = 0; i < A00(); i++) {
            A03(i).A08(j, map, map2);
        }
    }

    private void A09(long j, boolean z, String str, Map<String, SpannableStringBuilder> map) {
        Iterator<Map.Entry<String, SpannableStringBuilder>> it;
        String str2 = str;
        this.A09.clear();
        this.A08.clear();
        if (A06(2, 8, 48).equals(this.A05)) {
            return;
        }
        if (!A06(0, 0, 104).equals(this.A04)) {
            str2 = this.A04;
        }
        if (this.A07 && z) {
            A02(str2, map).append((CharSequence) this.A06);
            return;
        }
        if (A06(0, 2, 108).equals(this.A05) && z) {
            SpannableStringBuilder spannableStringBuilderA02 = A02(str2, map);
            if (A0C[1].length() == 9) {
                throw new RuntimeException();
            }
            A0C[7] = "inqcH2t7hqDFIF9gj0D4l0zfPZYOosXl";
            spannableStringBuilderA02.append('\n');
            return;
        }
        if (!A0C(j)) {
            return;
        }
        for (Map.Entry<String, SpannableStringBuilder> entry : map.entrySet()) {
            this.A09.put(entry.getKey(), Integer.valueOf(entry.getValue().length()));
        }
        boolean zEquals = A06(10, 1, 102).equals(this.A05);
        for (int i = 0; i < A00(); i++) {
            A03(i).A09(j, z || zEquals, str2, map);
        }
        if (zEquals) {
            C0611Gk.A04(A02(str2, map));
        }
        Set<Map.Entry<String, SpannableStringBuilder>> setEntrySet = map.entrySet();
        if (A0C[1].length() != 9) {
            String[] strArr = A0C;
            strArr[6] = "QrQQAjHGp3kEYII6CI1ou0mbB1drVem5";
            strArr[5] = "7rYOvQpYviXrBnOHlwWo10NGfxdLsgiT";
            it = setEntrySet.iterator();
        } else {
            it = setEntrySet.iterator();
        }
        while (isPNode) {
            Map.Entry<String, SpannableStringBuilder> next = it.next();
            this.A08.put(next.getKey(), Integer.valueOf(next.getValue().length()));
        }
    }

    private void A0A(Map<String, C0615Go> map, SpannableStringBuilder spannableStringBuilder, int i, int i2) {
        C0615Go c0615GoA00 = C0611Gk.A00(this.A03, this.A0A, map);
        if (c0615GoA00 != null) {
            C0611Gk.A05(spannableStringBuilder, i, i2, c0615GoA00);
        }
    }

    private void A0B(TreeSet<Long> treeSet, boolean z) {
        boolean zEquals = A06(10, 1, 102).equals(this.A05);
        if (z || zEquals) {
            long j = this.A02;
            if (A0C[1].length() == 9) {
                throw new RuntimeException();
            }
            A0C[1] = "LOAziX4ZrknWSY3Fjl";
            if (j != C.TIME_UNSET) {
                treeSet.add(Long.valueOf(j));
            }
            long j2 = this.A01;
            if (j2 != C.TIME_UNSET) {
                Long lValueOf = Long.valueOf(j2);
                if (A0C[0].charAt(29) != 'm') {
                    throw new RuntimeException();
                }
                A0C[1] = "dzTKJn1Q9f1wWrnlDp9SVW8wMEk";
                treeSet.add(lValueOf);
            }
        }
        if (this.A00 == null) {
            return;
        }
        for (int i = 0; i < this.A00.size(); i++) {
            this.A00.get(i).A0B(treeSet, z || zEquals);
        }
    }

    private final boolean A0C(long j) {
        return (this.A02 == C.TIME_UNSET && this.A01 == C.TIME_UNSET) || (this.A02 <= j && this.A01 == C.TIME_UNSET) || ((this.A02 == C.TIME_UNSET && j < this.A01) || (this.A02 <= j && j < this.A01));
    }

    public final List<GK> A0D(long j, Map<String, C0615Go> map, Map<String, C0610Gj> map2) {
        TreeMap<String, SpannableStringBuilder> regionOutputs = new TreeMap<>();
        A09(j, false, this.A04, regionOutputs);
        A08(j, map, regionOutputs);
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, SpannableStringBuilder> entry : regionOutputs.entrySet()) {
            C0610Gj c0610Gj = map2.get(entry.getKey());
            arrayList.add(new GK(A01(entry.getValue()), (Layout.Alignment) null, c0610Gj.A00, c0610Gj.A05, c0610Gj.A04, c0610Gj.A01, Integer.MIN_VALUE, c0610Gj.A03, c0610Gj.A06, c0610Gj.A02));
        }
        return arrayList;
    }

    public final void A0E(C0609Gi c0609Gi) {
        if (this.A00 == null) {
            this.A00 = new ArrayList();
        }
        this.A00.add(c0609Gi);
    }

    public final long[] A0F() {
        TreeSet<Long> treeSet = new TreeSet<>();
        A0B(treeSet, false);
        long[] jArr = new long[treeSet.size()];
        int i = 0;
        Iterator<Long> it = treeSet.iterator();
        while (it.hasNext()) {
            int i2 = i + 1;
            jArr[i] = it.next().longValue();
            i = i2;
        }
        return jArr;
    }
}
