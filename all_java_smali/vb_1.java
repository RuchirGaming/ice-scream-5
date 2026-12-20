package com.yandex.mobile.ads.impl;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.SpannableStringBuilder;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.AlignmentSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import android.util.Base64;
import android.util.Pair;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.TreeSet;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class vb {
    public final String a;
    public final String b;
    public final boolean c;
    public final long d;
    public final long e;
    public final vd f;
    public final String g;
    public final String h;
    private final String[] i;
    private final HashMap<String, Integer> j;
    private final HashMap<String, Integer> k;
    private List<vb> l;

    public static vb a(String str) {
        return new vb(null, str.replaceAll("\r\n", "\n").replaceAll(" *\n *", "\n").replaceAll("\n", " ").replaceAll("[ \t\\x0B\f\r]+", " "), C.TIME_UNSET, C.TIME_UNSET, null, null, "", null);
    }

    public static vb a(String str, long j, long j2, vd vdVar, String[] strArr, String str2, String str3) {
        return new vb(str, null, j, j2, vdVar, strArr, str2, str3);
    }

    private vb(String str, String str2, long j, long j2, vd vdVar, String[] strArr, String str3, String str4) {
        this.a = str;
        this.b = str2;
        this.h = str4;
        this.f = vdVar;
        this.i = strArr;
        this.c = str2 != null;
        this.d = j;
        this.e = j2;
        this.g = (String) xu.b(str3);
        this.j = new HashMap<>();
        this.k = new HashMap<>();
    }

    private boolean a(long j) {
        if (this.d == C.TIME_UNSET && this.e == C.TIME_UNSET) {
            return true;
        }
        if (this.d <= j && this.e == C.TIME_UNSET) {
            return true;
        }
        if (this.d != C.TIME_UNSET || j >= this.e) {
            return this.d <= j && j < this.e;
        }
        return true;
    }

    public final void a(vb vbVar) {
        if (this.l == null) {
            this.l = new ArrayList();
        }
        this.l.add(vbVar);
    }

    private vb a(int i) {
        List<vb> list = this.l;
        if (list == null) {
            throw new IndexOutOfBoundsException();
        }
        return list.get(i);
    }

    private int b() {
        List<vb> list = this.l;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public final long[] a() {
        TreeSet<Long> treeSet = new TreeSet<>();
        int i = 0;
        a(treeSet, false);
        long[] jArr = new long[treeSet.size()];
        Iterator<Long> it = treeSet.iterator();
        while (it.hasNext()) {
            jArr[i] = it.next().longValue();
            i++;
        }
        return jArr;
    }

    private void a(TreeSet<Long> treeSet, boolean z) {
        boolean zEquals = TtmlNode.TAG_P.equals(this.a);
        boolean zEquals2 = TtmlNode.TAG_DIV.equals(this.a);
        if (z || zEquals || (zEquals2 && this.h != null)) {
            long j = this.d;
            if (j != C.TIME_UNSET) {
                treeSet.add(Long.valueOf(j));
            }
            long j2 = this.e;
            if (j2 != C.TIME_UNSET) {
                treeSet.add(Long.valueOf(j2));
            }
        }
        if (this.l == null) {
            return;
        }
        for (int i = 0; i < this.l.size(); i++) {
            this.l.get(i).a(treeSet, z || zEquals);
        }
    }

    public final List<ty> a(long j, Map<String, vd> map, Map<String, vc> map2, Map<String, String> map3) {
        List<Pair<String, String>> arrayList = new ArrayList<>();
        a(j, this.g, arrayList);
        TreeMap treeMap = new TreeMap();
        a(j, false, this.g, (Map<String, SpannableStringBuilder>) treeMap);
        a(j, map, treeMap);
        ArrayList arrayList2 = new ArrayList();
        for (Pair<String, String> pair : arrayList) {
            String str = map3.get(pair.second);
            if (str != null) {
                byte[] bArrDecode = Base64.decode(str, 0);
                Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length);
                vc vcVar = map2.get(pair.first);
                arrayList2.add(new ty(bitmapDecodeByteArray, vcVar.b, vcVar.c, vcVar.e, vcVar.f, vcVar.g));
            }
        }
        for (Map.Entry entry : treeMap.entrySet()) {
            vc vcVar2 = map2.get(entry.getKey());
            arrayList2.add(new ty(a((SpannableStringBuilder) entry.getValue()), vcVar2.c, vcVar2.d, vcVar2.e, vcVar2.b, vcVar2.f, vcVar2.h, vcVar2.i));
        }
        return arrayList2;
    }

    private void a(long j, String str, List<Pair<String, String>> list) {
        if (!"".equals(this.g)) {
            str = this.g;
        }
        if (a(j) && TtmlNode.TAG_DIV.equals(this.a) && this.h != null) {
            list.add(new Pair<>(str, this.h));
            return;
        }
        for (int i = 0; i < b(); i++) {
            a(i).a(j, str, list);
        }
    }

    private void a(long j, boolean z, String str, Map<String, SpannableStringBuilder> map) {
        this.j.clear();
        this.k.clear();
        if ("metadata".equals(this.a)) {
            return;
        }
        if (!"".equals(this.g)) {
            str = this.g;
        }
        if (this.c && z) {
            a(str, map).append((CharSequence) this.b);
            return;
        }
        if (TtmlNode.TAG_BR.equals(this.a) && z) {
            a(str, map).append('\n');
            return;
        }
        if (a(j)) {
            for (Map.Entry<String, SpannableStringBuilder> entry : map.entrySet()) {
                this.j.put(entry.getKey(), Integer.valueOf(entry.getValue().length()));
            }
            boolean zEquals = TtmlNode.TAG_P.equals(this.a);
            for (int i = 0; i < b(); i++) {
                a(i).a(j, z || zEquals, str, map);
            }
            if (zEquals) {
                SpannableStringBuilder spannableStringBuilderA = a(str, map);
                int length = spannableStringBuilderA.length() - 1;
                while (length >= 0 && spannableStringBuilderA.charAt(length) == ' ') {
                    length--;
                }
                if (length >= 0 && spannableStringBuilderA.charAt(length) != '\n') {
                    spannableStringBuilderA.append('\n');
                }
            }
            for (Map.Entry<String, SpannableStringBuilder> entry2 : map.entrySet()) {
                this.k.put(entry2.getKey(), Integer.valueOf(entry2.getValue().length()));
            }
        }
    }

    private static SpannableStringBuilder a(String str, Map<String, SpannableStringBuilder> map) {
        if (!map.containsKey(str)) {
            map.put(str, new SpannableStringBuilder());
        }
        return map.get(str);
    }

    private void a(long j, Map<String, vd> map, Map<String, SpannableStringBuilder> map2) {
        int i;
        if (a(j)) {
            Iterator<Map.Entry<String, Integer>> it = this.k.entrySet().iterator();
            while (true) {
                i = 0;
                if (!it.hasNext()) {
                    break;
                }
                Map.Entry<String, Integer> next = it.next();
                String key = next.getKey();
                int iIntValue = this.j.containsKey(key) ? this.j.get(key).intValue() : 0;
                int iIntValue2 = next.getValue().intValue();
                if (iIntValue != iIntValue2) {
                    SpannableStringBuilder spannableStringBuilder = map2.get(key);
                    vd vdVarA = this.f;
                    String[] strArr = this.i;
                    if (vdVarA == null && strArr == null) {
                        vdVarA = null;
                    } else if (vdVarA == null && strArr.length == 1) {
                        vdVarA = map.get(strArr[0]);
                    } else if (vdVarA == null && strArr.length > 1) {
                        vdVarA = new vd();
                        int length = strArr.length;
                        while (i < length) {
                            vdVarA.a(map.get(strArr[i]));
                            i++;
                        }
                    } else if (vdVarA != null && strArr != null && strArr.length == 1) {
                        vdVarA = vdVarA.a(map.get(strArr[0]));
                    } else if (vdVarA != null && strArr != null && strArr.length > 1) {
                        int length2 = strArr.length;
                        while (i < length2) {
                            vdVarA.a(map.get(strArr[i]));
                            i++;
                        }
                    }
                    if (vdVarA != null) {
                        if (vdVarA.a() != -1) {
                            spannableStringBuilder.setSpan(new StyleSpan(vdVarA.a()), iIntValue, iIntValue2, 33);
                        }
                        if (vdVarA.b()) {
                            spannableStringBuilder.setSpan(new StrikethroughSpan(), iIntValue, iIntValue2, 33);
                        }
                        if (vdVarA.c()) {
                            spannableStringBuilder.setSpan(new UnderlineSpan(), iIntValue, iIntValue2, 33);
                        }
                        if (vdVarA.f()) {
                            spannableStringBuilder.setSpan(new ForegroundColorSpan(vdVarA.e()), iIntValue, iIntValue2, 33);
                        }
                        if (vdVarA.h()) {
                            spannableStringBuilder.setSpan(new BackgroundColorSpan(vdVarA.g()), iIntValue, iIntValue2, 33);
                        }
                        if (vdVarA.d() != null) {
                            spannableStringBuilder.setSpan(new TypefaceSpan(vdVarA.d()), iIntValue, iIntValue2, 33);
                        }
                        if (vdVarA.j() != null) {
                            spannableStringBuilder.setSpan(new AlignmentSpan.Standard(vdVarA.j()), iIntValue, iIntValue2, 33);
                        }
                        int iK = vdVarA.k();
                        if (iK == 1) {
                            spannableStringBuilder.setSpan(new AbsoluteSizeSpan((int) vdVarA.l(), true), iIntValue, iIntValue2, 33);
                        } else if (iK == 2) {
                            spannableStringBuilder.setSpan(new RelativeSizeSpan(vdVarA.l()), iIntValue, iIntValue2, 33);
                        } else if (iK == 3) {
                            spannableStringBuilder.setSpan(new RelativeSizeSpan(vdVarA.l() / 100.0f), iIntValue, iIntValue2, 33);
                        }
                    }
                }
            }
            while (i < b()) {
                a(i).a(j, map, map2);
                i++;
            }
        }
    }

    private static SpannableStringBuilder a(SpannableStringBuilder spannableStringBuilder) {
        int i;
        int i2;
        int length = spannableStringBuilder.length();
        int i3 = 0;
        for (int i4 = 0; i4 < length; i4++) {
            if (spannableStringBuilder.charAt(i4) == ' ') {
                int i5 = i4 + 1;
                int i6 = i5;
                while (i6 < spannableStringBuilder.length() && spannableStringBuilder.charAt(i6) == ' ') {
                    i6++;
                }
                int i7 = i6 - i5;
                if (i7 > 0) {
                    spannableStringBuilder.delete(i4, i4 + i7);
                    length -= i7;
                }
            }
        }
        if (length > 0 && spannableStringBuilder.charAt(0) == ' ') {
            spannableStringBuilder.delete(0, 1);
            length--;
        }
        int i8 = 0;
        while (true) {
            i = length - 1;
            if (i8 >= i) {
                break;
            }
            if (spannableStringBuilder.charAt(i8) == '\n') {
                int i9 = i8 + 1;
                if (spannableStringBuilder.charAt(i9) == ' ') {
                    spannableStringBuilder.delete(i9, i8 + 2);
                    length--;
                }
            }
            i8++;
        }
        if (length > 0 && spannableStringBuilder.charAt(i) == ' ') {
            spannableStringBuilder.delete(i, length);
            length--;
        }
        while (true) {
            i2 = length - 1;
            if (i3 >= i2) {
                break;
            }
            if (spannableStringBuilder.charAt(i3) == ' ') {
                int i10 = i3 + 1;
                if (spannableStringBuilder.charAt(i10) == '\n') {
                    spannableStringBuilder.delete(i3, i10);
                    length--;
                }
            }
            i3++;
        }
        if (length > 0 && spannableStringBuilder.charAt(i2) == '\n') {
            spannableStringBuilder.delete(i2, length);
        }
        return spannableStringBuilder;
    }
}
