package com.yandex.mobile.ads.impl;

import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.AlignmentSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.ironsource.sdk.constants.Constants;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.text.Typography;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class vm {
    public static final Pattern a = Pattern.compile("^(\\S+)\\s+-->\\s+(\\S+)(.*)?$");
    private static final Pattern b = Pattern.compile("(\\S+?):(\\S+)");
    private final StringBuilder c = new StringBuilder();

    public final boolean a(yk ykVar, vl.a aVar, List<vk> list) {
        String strY = ykVar.y();
        if (strY == null) {
            return false;
        }
        Matcher matcher = a.matcher(strY);
        if (matcher.matches()) {
            return a(null, matcher, ykVar, aVar, this.c, list);
        }
        String strY2 = ykVar.y();
        if (strY2 == null) {
            return false;
        }
        Matcher matcher2 = a.matcher(strY2);
        if (matcher2.matches()) {
            return a(strY.trim(), matcher2, ykVar, aVar, this.c, list);
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00ae  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    static void a(String str, vl.a aVar) {
        Matcher matcher = b.matcher(str);
        while (matcher.find()) {
            int i = 1;
            String strGroup = matcher.group(1);
            String strGroup2 = matcher.group(2);
            try {
                byte b2 = 0;
                if (!"line".equals(strGroup)) {
                    if ("align".equals(strGroup)) {
                        switch (strGroup2.hashCode()) {
                            case -1364013995:
                                if (!strGroup2.equals(TtmlNode.CENTER)) {
                                    b2 = -1;
                                } else {
                                    b2 = 2;
                                }
                                break;
                            case -1074341483:
                                if (!strGroup2.equals("middle")) {
                                    b2 = -1;
                                } else {
                                    b2 = 3;
                                }
                                break;
                            case 100571:
                                if (!strGroup2.equals(TtmlNode.END)) {
                                    b2 = -1;
                                } else {
                                    b2 = 4;
                                }
                                break;
                            case 3317767:
                                if (!strGroup2.equals("left")) {
                                    b2 = -1;
                                } else {
                                    b2 = 1;
                                }
                                break;
                            case 108511772:
                                if (!strGroup2.equals("right")) {
                                    b2 = -1;
                                } else {
                                    b2 = 5;
                                }
                                break;
                            case 109757538:
                                if (!strGroup2.equals("start")) {
                                    b2 = -1;
                                }
                                break;
                            default:
                                b2 = -1;
                                break;
                        }
                        if (b2 != 0) {
                            if (b2 == 1) {
                                i = 4;
                            } else if (b2 == 2 || b2 == 3) {
                                i = 2;
                            } else if (b2 == 4) {
                                i = 3;
                            } else if (b2 != 5) {
                                ye.c("WebvttCueParser", "Invalid alignment value: ".concat(String.valueOf(strGroup2)));
                                i = 2;
                            } else {
                                i = 5;
                            }
                        }
                        aVar.a(i);
                    } else if (!Constants.ParametersKeys.POSITION.equals(strGroup)) {
                        if ("size".equals(strGroup)) {
                            aVar.c(vo.b(strGroup2));
                        } else {
                            ye.c("WebvttCueParser", "Unknown cue setting " + strGroup + ":" + strGroup2);
                        }
                    } else {
                        int iIndexOf = strGroup2.indexOf(44);
                        if (iIndexOf != -1) {
                            aVar.d(a(strGroup2.substring(iIndexOf + 1)));
                            strGroup2 = strGroup2.substring(0, iIndexOf);
                        }
                        aVar.b(vo.b(strGroup2));
                    }
                } else {
                    int iIndexOf2 = strGroup2.indexOf(44);
                    if (iIndexOf2 != -1) {
                        aVar.c(a(strGroup2.substring(iIndexOf2 + 1)));
                        strGroup2 = strGroup2.substring(0, iIndexOf2);
                    }
                    if (strGroup2.endsWith("%")) {
                        aVar.a(vo.b(strGroup2)).b(0);
                    } else {
                        int i2 = Integer.parseInt(strGroup2);
                        if (i2 < 0) {
                            i2--;
                        }
                        aVar.a(i2).b(1);
                    }
                }
            } catch (NumberFormatException unused) {
                ye.c("WebvttCueParser", "Skipping bad cue setting: " + matcher.group());
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:113:0x0188  */
    /* JADX WARN: Code duplicated, block: B:64:0x00ea  */
    static void a(String str, String str2, vl.a aVar, List<vk> list) {
        byte b2;
        byte b3;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        ArrayDeque arrayDeque = new ArrayDeque();
        ArrayList arrayList = new ArrayList();
        char c = 0;
        int i = 0;
        while (i < str2.length()) {
            char cCharAt = str2.charAt(i);
            boolean z = true;
            if (cCharAt == '&') {
                i++;
                int iIndexOf = str2.indexOf(59, i);
                int iIndexOf2 = str2.indexOf(32, i);
                if (iIndexOf == -1) {
                    iIndexOf = iIndexOf2;
                } else if (iIndexOf2 != -1) {
                    iIndexOf = Math.min(iIndexOf, iIndexOf2);
                }
                if (iIndexOf != -1) {
                    String strSubstring = str2.substring(i, iIndexOf);
                    int iHashCode = strSubstring.hashCode();
                    if (iHashCode != 3309) {
                        if (iHashCode != 3464) {
                            if (iHashCode != 96708) {
                                if (iHashCode == 3374865 && strSubstring.equals("nbsp")) {
                                    b2 = 2;
                                } else {
                                    b2 = -1;
                                }
                            } else if (strSubstring.equals("amp")) {
                                b2 = 3;
                            } else {
                                b2 = -1;
                            }
                        } else if (strSubstring.equals("lt")) {
                            b2 = 0;
                        } else {
                            b2 = -1;
                        }
                    } else if (strSubstring.equals("gt")) {
                        b2 = 1;
                    } else {
                        b2 = -1;
                    }
                    if (b2 == 0) {
                        spannableStringBuilder.append(Typography.less);
                    } else if (b2 == 1) {
                        spannableStringBuilder.append(Typography.greater);
                    } else if (b2 == 2) {
                        spannableStringBuilder.append(' ');
                    } else if (b2 == 3) {
                        spannableStringBuilder.append(Typography.amp);
                    } else {
                        ye.c("WebvttCueParser", "ignoring unsupported entity: '&" + strSubstring + ";'");
                    }
                    if (iIndexOf == iIndexOf2) {
                        spannableStringBuilder.append((CharSequence) " ");
                    }
                    i = iIndexOf + 1;
                } else {
                    spannableStringBuilder.append(cCharAt);
                }
            } else if (cCharAt == '<') {
                int i2 = i + 1;
                if (i2 >= str2.length()) {
                    i = i2;
                } else {
                    boolean z2 = str2.charAt(i2) == '/';
                    int iIndexOf3 = str2.indexOf(62, i2);
                    int length = iIndexOf3 == -1 ? str2.length() : iIndexOf3 + 1;
                    int i3 = length - 2;
                    boolean z3 = str2.charAt(i3) == '/';
                    int i4 = i + (z2 ? 2 : 1);
                    if (!z3) {
                        i3 = length - 1;
                    }
                    String strSubstring2 = str2.substring(i4, i3);
                    if (!strSubstring2.trim().isEmpty()) {
                        String strTrim = strSubstring2.trim();
                        xu.a(!strTrim.isEmpty());
                        String str3 = yw.b(strTrim, "[ \\.]")[c];
                        int iHashCode2 = str3.hashCode();
                        if (iHashCode2 != 98) {
                            if (iHashCode2 != 99) {
                                if (iHashCode2 != 105) {
                                    if (iHashCode2 != 3314158) {
                                        if (iHashCode2 != 117) {
                                            if (iHashCode2 == 118 && str3.equals("v")) {
                                                b3 = 5;
                                            } else {
                                                b3 = -1;
                                            }
                                        } else if (str3.equals("u")) {
                                            b3 = 4;
                                        } else {
                                            b3 = -1;
                                        }
                                    } else if (str3.equals("lang")) {
                                        b3 = 3;
                                    } else {
                                        b3 = -1;
                                    }
                                } else if (str3.equals("i")) {
                                    b3 = 2;
                                } else {
                                    b3 = -1;
                                }
                            } else if (str3.equals("c")) {
                                b3 = 1;
                            } else {
                                b3 = -1;
                            }
                        } else if (str3.equals("b")) {
                            b3 = 0;
                        } else {
                            b3 = -1;
                        }
                        if (b3 != 0 && b3 != 1 && b3 != 2 && b3 != 3 && b3 != 4 && b3 != 5) {
                            z = false;
                        }
                        if (z) {
                            if (z2) {
                                while (!arrayDeque.isEmpty()) {
                                    a aVar2 = (a) arrayDeque.pop();
                                    a(str, aVar2, spannableStringBuilder, list, arrayList);
                                    if (aVar2.a.equals(str3)) {
                                        break;
                                    }
                                }
                            } else if (!z3) {
                                arrayDeque.push(a.a(strSubstring2, spannableStringBuilder.length()));
                            }
                        }
                    }
                    i = length;
                }
            } else {
                spannableStringBuilder.append(cCharAt);
                i++;
            }
            c = 0;
        }
        while (!arrayDeque.isEmpty()) {
            a(str, (a) arrayDeque.pop(), spannableStringBuilder, list, arrayList);
        }
        a(str, a.a(), spannableStringBuilder, list, arrayList);
        aVar.a(spannableStringBuilder);
    }

    private static boolean a(String str, Matcher matcher, yk ykVar, vl.a aVar, StringBuilder sb, List<vk> list) {
        try {
            aVar.a(vo.a(matcher.group(1))).b(vo.a(matcher.group(2)));
            a(matcher.group(3), aVar);
            sb.setLength(0);
            String strY = ykVar.y();
            while (!TextUtils.isEmpty(strY)) {
                if (sb.length() > 0) {
                    sb.append("\n");
                }
                sb.append(strY.trim());
                strY = ykVar.y();
            }
            a(str, sb.toString(), aVar, list);
            return true;
        } catch (NumberFormatException unused) {
            ye.c("WebvttCueParser", "Skipping cue with bad header: " + matcher.group());
            return false;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:17:0x0034  */
    private static int a(String str) {
        byte b2;
        switch (str) {
            case "center":
                b2 = 1;
                break;
            case "middle":
                b2 = 2;
                break;
            case "end":
                b2 = 3;
                break;
            case "start":
                b2 = 0;
                break;
            default:
                b2 = -1;
                break;
        }
        if (b2 == 0) {
            return 0;
        }
        if (b2 == 1 || b2 == 2) {
            return 1;
        }
        if (b2 == 3) {
            return 2;
        }
        ye.c("WebvttCueParser", "Invalid anchor value: ".concat(String.valueOf(str)));
        return Integer.MIN_VALUE;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0073  */
    private static void a(String str, a aVar, SpannableStringBuilder spannableStringBuilder, List<vk> list, List<b> list2) {
        byte b2;
        int i = aVar.b;
        int length = spannableStringBuilder.length();
        String str2 = aVar.a;
        int iHashCode = str2.hashCode();
        if (iHashCode != 0) {
            if (iHashCode != 105) {
                if (iHashCode != 3314158) {
                    if (iHashCode != 98) {
                        if (iHashCode != 99) {
                            if (iHashCode != 117) {
                                if (iHashCode == 118 && str2.equals("v")) {
                                    b2 = 5;
                                } else {
                                    b2 = -1;
                                }
                            } else if (str2.equals("u")) {
                                b2 = 2;
                            } else {
                                b2 = -1;
                            }
                        } else if (str2.equals("c")) {
                            b2 = 3;
                        } else {
                            b2 = -1;
                        }
                    } else if (str2.equals("b")) {
                        b2 = 0;
                    } else {
                        b2 = -1;
                    }
                } else if (str2.equals("lang")) {
                    b2 = 4;
                } else {
                    b2 = -1;
                }
            } else if (str2.equals("i")) {
                b2 = 1;
            } else {
                b2 = -1;
            }
        } else if (str2.equals("")) {
            b2 = 6;
        } else {
            b2 = -1;
        }
        switch (b2) {
            case 0:
                spannableStringBuilder.setSpan(new StyleSpan(1), i, length, 33);
                break;
            case 1:
                spannableStringBuilder.setSpan(new StyleSpan(2), i, length, 33);
                break;
            case 2:
                spannableStringBuilder.setSpan(new UnderlineSpan(), i, length, 33);
                break;
            case 3:
            case 4:
            case 5:
            case 6:
                break;
            default:
                return;
        }
        list2.clear();
        a(list, str, aVar, list2);
        int size = list2.size();
        for (int i2 = 0; i2 < size; i2++) {
            vk vkVar = list2.get(i2).b;
            if (vkVar != null) {
                if (vkVar.a() != -1) {
                    spannableStringBuilder.setSpan(new StyleSpan(vkVar.a()), i, length, 33);
                }
                if (vkVar.b()) {
                    spannableStringBuilder.setSpan(new StrikethroughSpan(), i, length, 33);
                }
                if (vkVar.c()) {
                    spannableStringBuilder.setSpan(new UnderlineSpan(), i, length, 33);
                }
                if (vkVar.i()) {
                    spannableStringBuilder.setSpan(new ForegroundColorSpan(vkVar.h()), i, length, 33);
                }
                if (vkVar.k()) {
                    spannableStringBuilder.setSpan(new BackgroundColorSpan(vkVar.j()), i, length, 33);
                }
                if (vkVar.g() != null) {
                    spannableStringBuilder.setSpan(new TypefaceSpan(vkVar.g()), i, length, 33);
                }
                Layout.Alignment alignmentL = vkVar.l();
                if (alignmentL != null) {
                    spannableStringBuilder.setSpan(new AlignmentSpan.Standard(alignmentL), i, length, 33);
                }
                int iM = vkVar.m();
                if (iM == 1) {
                    spannableStringBuilder.setSpan(new AbsoluteSizeSpan((int) vkVar.n(), true), i, length, 33);
                } else if (iM == 2) {
                    spannableStringBuilder.setSpan(new RelativeSizeSpan(vkVar.n()), i, length, 33);
                } else if (iM == 3) {
                    spannableStringBuilder.setSpan(new RelativeSizeSpan(vkVar.n() / 100.0f), i, length, 33);
                }
            }
        }
    }

    private static void a(List<vk> list, String str, a aVar, List<b> list2) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            vk vkVar = list.get(i);
            int iA = vkVar.a(str, aVar.a, aVar.d, aVar.c);
            if (iA > 0) {
                list2.add(new b(iA, vkVar));
            }
        }
        Collections.sort(list2);
    }

    private static final class b implements Comparable<b> {
        public final int a;
        public final vk b;

        @Override // java.lang.Comparable
        public final /* bridge */ /* synthetic */ int compareTo(b bVar) {
            return this.a - bVar.a;
        }

        public b(int i, vk vkVar) {
            this.a = i;
            this.b = vkVar;
        }
    }

    private static final class a {
        private static final String[] e = new String[0];
        public final String a;
        public final int b;
        public final String c;
        public final String[] d;

        private a(String str, int i, String str2, String[] strArr) {
            this.b = i;
            this.a = str;
            this.c = str2;
            this.d = strArr;
        }

        public static a a(String str, int i) {
            String str2;
            String[] strArr;
            String strTrim = str.trim();
            xu.a(!strTrim.isEmpty());
            int iIndexOf = strTrim.indexOf(" ");
            if (iIndexOf == -1) {
                str2 = "";
            } else {
                String strTrim2 = strTrim.substring(iIndexOf).trim();
                strTrim = strTrim.substring(0, iIndexOf);
                str2 = strTrim2;
            }
            String[] strArrA = yw.a(strTrim, "\\.");
            String str3 = strArrA[0];
            if (strArrA.length > 1) {
                strArr = (String[]) yw.b(strArrA, strArrA.length);
            } else {
                strArr = e;
            }
            return new a(str3, i, str2, strArr);
        }

        public static a a() {
            return new a("", 0, "", new String[0]);
        }
    }
}
