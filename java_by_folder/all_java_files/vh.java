package com.yandex.mobile.ads.impl;

import android.text.TextUtils;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class vh {
    private static final Pattern a = Pattern.compile("\\[voice=\"([^\"]*)\"\\]");
    private final yk b = new yk();
    private final StringBuilder c = new StringBuilder();

    /* JADX WARN: Code duplicated, block: B:115:0x01c2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:118:0x01c2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:0x0163  */
    /* JADX WARN: Code duplicated, block: B:72:0x016b  */
    /* JADX WARN: Code duplicated, block: B:74:0x0173  */
    /* JADX WARN: Code duplicated, block: B:75:0x017b  */
    /* JADX WARN: Code duplicated, block: B:77:0x0183  */
    /* JADX WARN: Code duplicated, block: B:79:0x018b  */
    /* JADX WARN: Code duplicated, block: B:80:0x018f  */
    /* JADX WARN: Code duplicated, block: B:82:0x0197  */
    /* JADX WARN: Code duplicated, block: B:83:0x019b  */
    /* JADX WARN: Code duplicated, block: B:85:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:87:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:88:0x01af  */
    /* JADX WARN: Code duplicated, block: B:8:0x003c  */
    public final List<vk> a(yk ykVar) {
        String strB;
        this.c.setLength(0);
        int iD = ykVar.d();
        while (!TextUtils.isEmpty(ykVar.y())) {
        }
        this.b.a(ykVar.a, ykVar.d());
        this.b.c(iD);
        ArrayList arrayList = new ArrayList();
        while (true) {
            yk ykVar2 = this.b;
            StringBuilder sb = this.c;
            c(ykVar2);
            String strA = null;
            if (ykVar2.b() >= 5 && "::cue".equals(ykVar2.e(5))) {
                int iD2 = ykVar2.d();
                String strA2 = a(ykVar2, sb);
                if (strA2 == null) {
                    strB = null;
                } else if ("{".equals(strA2)) {
                    ykVar2.c(iD2);
                    strB = "";
                } else {
                    strB = "(".equals(strA2) ? b(ykVar2) : null;
                    if (!")".equals(a(ykVar2, sb))) {
                        strB = null;
                    }
                }
            } else {
                strB = null;
            }
            if (strB == null || !"{".equals(a(this.b, this.c))) {
                return arrayList;
            }
            vk vkVar = new vk();
            if (!"".equals(strB)) {
                int iIndexOf = strB.indexOf(91);
                if (iIndexOf != -1) {
                    Matcher matcher = a.matcher(strB.substring(iIndexOf));
                    if (matcher.matches()) {
                        vkVar.c(matcher.group(1));
                    }
                    strB = strB.substring(0, iIndexOf);
                }
                String[] strArrA = yw.a(strB, "\\.");
                String str = strArrA[0];
                int iIndexOf2 = str.indexOf(35);
                if (iIndexOf2 != -1) {
                    vkVar.b(str.substring(0, iIndexOf2));
                    vkVar.a(str.substring(iIndexOf2 + 1));
                } else {
                    vkVar.b(str);
                }
                if (strArrA.length > 1) {
                    vkVar.a((String[]) yw.b(strArrA, strArrA.length));
                }
            }
            boolean z = false;
            while (!z) {
                int iD3 = this.b.d();
                strA = a(this.b, this.c);
                boolean z2 = strA == null || "}".equals(strA);
                if (!z2) {
                    this.b.c(iD3);
                    yk ykVar3 = this.b;
                    StringBuilder sb2 = this.c;
                    c(ykVar3);
                    String strC = c(ykVar3, sb2);
                    if (!"".equals(strC) && ":".equals(a(ykVar3, sb2))) {
                        c(ykVar3);
                        String strB2 = b(ykVar3, sb2);
                        if (strB2 != null && !"".equals(strB2)) {
                            int iD4 = ykVar3.d();
                            String strA3 = a(ykVar3, sb2);
                            if (!";".equals(strA3)) {
                                if ("}".equals(strA3)) {
                                    ykVar3.c(iD4);
                                    if ("color".equals(strC)) {
                                        vkVar.a(xy.b(strB2));
                                    } else if ("background-color".equals(strC)) {
                                        vkVar.b(xy.b(strB2));
                                    } else if ("text-decoration".equals(strC)) {
                                        if (TtmlNode.UNDERLINE.equals(strB2)) {
                                            vkVar.d();
                                        }
                                    } else if ("font-family".equals(strC)) {
                                        vkVar.d(strB2);
                                    } else if ("font-weight".equals(strC)) {
                                        if (TtmlNode.BOLD.equals(strB2)) {
                                            vkVar.e();
                                        }
                                    } else if (!"font-style".equals(strC)) {
                                    }
                                }
                            } else if ("color".equals(strC)) {
                                vkVar.a(xy.b(strB2));
                            } else if ("background-color".equals(strC)) {
                                vkVar.b(xy.b(strB2));
                            } else if ("text-decoration".equals(strC)) {
                                if (TtmlNode.UNDERLINE.equals(strB2)) {
                                    vkVar.d();
                                }
                            } else if ("font-family".equals(strC)) {
                                vkVar.d(strB2);
                            } else if ("font-weight".equals(strC)) {
                                if (TtmlNode.BOLD.equals(strB2)) {
                                    vkVar.e();
                                }
                            } else if (!"font-style".equals(strC) && TtmlNode.ITALIC.equals(strB2)) {
                                vkVar.f();
                            }
                        }
                    }
                }
                z = z2;
            }
            if ("}".equals(strA)) {
                arrayList.add(vkVar);
            }
        }
    }

    private static String b(yk ykVar) {
        int iD = ykVar.d();
        int iC = ykVar.c();
        boolean z = false;
        while (iD < iC && !z) {
            int i = iD + 1;
            z = ((char) ykVar.a[iD]) == ')';
            iD = i;
        }
        return ykVar.e((iD - 1) - ykVar.d()).trim();
    }

    /* JADX WARN: Code duplicated, block: B:35:0x006d  */
    private static void c(yk ykVar) {
        boolean z;
        boolean z2;
        while (true) {
            for (boolean z3 = true; ykVar.b() > 0 && z3; z3 = false) {
                char c = (char) ykVar.a[ykVar.d()];
                if (c == '\t' || c == '\n' || c == '\f' || c == '\r' || c == ' ') {
                    ykVar.d(1);
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    int iD = ykVar.d();
                    int iC = ykVar.c();
                    byte[] bArr = ykVar.a;
                    if (iD + 2 <= iC) {
                        int i = iD + 1;
                        if (bArr[iD] == 47) {
                            int i2 = i + 1;
                            if (bArr[i] == 42) {
                                while (true) {
                                    int i3 = i2 + 1;
                                    if (i3 >= iC) {
                                        break;
                                    }
                                    if (((char) bArr[i2]) == '*' && ((char) bArr[i3]) == '/') {
                                        i2 = i3 + 1;
                                        iC = i2;
                                    } else {
                                        i2 = i3;
                                    }
                                }
                                ykVar.d(iC - ykVar.d());
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                        } else {
                            z2 = false;
                        }
                    } else {
                        z2 = false;
                    }
                    if (!z2) {
                    }
                }
            }
            return;
        }
    }

    private static String a(yk ykVar, StringBuilder sb) {
        c(ykVar);
        if (ykVar.b() == 0) {
            return null;
        }
        String strC = c(ykVar, sb);
        if (!"".equals(strC)) {
            return strC;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append((char) ykVar.g());
        return sb2.toString();
    }

    private static String b(yk ykVar, StringBuilder sb) {
        StringBuilder sb2 = new StringBuilder();
        boolean z = false;
        while (!z) {
            int iD = ykVar.d();
            String strA = a(ykVar, sb);
            if (strA == null) {
                return null;
            }
            if ("}".equals(strA) || ";".equals(strA)) {
                ykVar.c(iD);
                z = true;
            } else {
                sb2.append(strA);
            }
        }
        return sb2.toString();
    }

    private static String c(yk ykVar, StringBuilder sb) {
        boolean z = false;
        sb.setLength(0);
        int iD = ykVar.d();
        int iC = ykVar.c();
        while (iD < iC && !z) {
            char c = (char) ykVar.a[iD];
            if ((c < 'A' || c > 'Z') && ((c < 'a' || c > 'z') && !((c >= '0' && c <= '9') || c == '#' || c == '-' || c == '.' || c == '_'))) {
                z = true;
            } else {
                iD++;
                sb.append(c);
            }
        }
        ykVar.d(iD - ykVar.d());
        return sb.toString();
    }
}
