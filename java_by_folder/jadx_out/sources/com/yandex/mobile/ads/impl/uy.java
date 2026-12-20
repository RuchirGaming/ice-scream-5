package com.yandex.mobile.ads.impl;

import android.text.Html;
import android.text.Layout;
import android.text.Spanned;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class uy extends tz {
    private static final Pattern a = Pattern.compile("\\s*((?:(\\d+):)?(\\d+):(\\d+)(?:,(\\d+))?)\\s*-->\\s*((?:(\\d+):)?(\\d+):(\\d+)(?:,(\\d+))?)\\s*");
    private static final Pattern b = Pattern.compile("\\{\\\\.*?\\}");
    private final StringBuilder c;
    private final ArrayList<String> d;

    public uy() {
        super("SubripDecoder");
        this.c = new StringBuilder();
        this.d = new ArrayList<>();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:100:0x0180  */
    /* JADX WARN: Code duplicated, block: B:101:0x0182  */
    /* JADX WARN: Code duplicated, block: B:103:0x0188  */
    /* JADX WARN: Code duplicated, block: B:104:0x018a  */
    /* JADX WARN: Code duplicated, block: B:117:0x019f  */
    /* JADX WARN: Code duplicated, block: B:28:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:29:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:32:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:34:0x00de  */
    /* JADX WARN: Code duplicated, block: B:35:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:37:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:38:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:40:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:41:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:43:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:44:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:46:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:47:0x0101  */
    /* JADX WARN: Code duplicated, block: B:49:0x0107  */
    /* JADX WARN: Code duplicated, block: B:50:0x0109  */
    /* JADX WARN: Code duplicated, block: B:52:0x010f  */
    /* JADX WARN: Code duplicated, block: B:53:0x0111  */
    /* JADX WARN: Code duplicated, block: B:55:0x0117  */
    /* JADX WARN: Code duplicated, block: B:56:0x0119  */
    /* JADX WARN: Code duplicated, block: B:58:0x011f  */
    /* JADX WARN: Code duplicated, block: B:59:0x0121  */
    /* JADX WARN: Code duplicated, block: B:73:0x0138  */
    /* JADX WARN: Code duplicated, block: B:77:0x0141  */
    /* JADX WARN: Code duplicated, block: B:79:0x0147  */
    /* JADX WARN: Code duplicated, block: B:80:0x0149  */
    /* JADX WARN: Code duplicated, block: B:82:0x014f  */
    /* JADX WARN: Code duplicated, block: B:83:0x0151  */
    /* JADX WARN: Code duplicated, block: B:85:0x0157  */
    /* JADX WARN: Code duplicated, block: B:86:0x0159  */
    /* JADX WARN: Code duplicated, block: B:88:0x015f  */
    /* JADX WARN: Code duplicated, block: B:89:0x0162  */
    /* JADX WARN: Code duplicated, block: B:91:0x0168  */
    /* JADX WARN: Code duplicated, block: B:92:0x016a  */
    /* JADX WARN: Code duplicated, block: B:94:0x0170  */
    /* JADX WARN: Code duplicated, block: B:95:0x0172  */
    /* JADX WARN: Code duplicated, block: B:97:0x0178  */
    /* JADX WARN: Code duplicated, block: B:98:0x017a  */
    @Override // com.yandex.mobile.ads.impl.tz
    protected final ub a(byte[] bArr, int i, boolean z) {
        byte b2;
        int i2;
        byte b3;
        int i3;
        ty tyVar;
        this = this;
        ArrayList arrayList = new ArrayList();
        yf yfVar = new yf();
        yk ykVar = new yk(bArr, i);
        while (true) {
            String strY = ykVar.y();
            if (strY != null) {
                if (strY.length() != 0) {
                    try {
                        Integer.parseInt(strY);
                        String strY2 = ykVar.y();
                        if (strY2 == null) {
                            ye.c("SubripDecoder", "Unexpected end");
                        } else {
                            Matcher matcher = a.matcher(strY2);
                            if (matcher.matches()) {
                                yfVar.a(a(matcher, 1));
                                yfVar.a(a(matcher, 6));
                                this.c.setLength(0);
                                this.d.clear();
                                for (String strY3 = ykVar.y(); !TextUtils.isEmpty(strY3); strY3 = ykVar.y()) {
                                    if (this.c.length() > 0) {
                                        this.c.append("<br>");
                                    }
                                    this.c.append(a(strY3, this.d));
                                }
                                Spanned spannedFromHtml = Html.fromHtml(this.c.toString());
                                String str = null;
                                for (int i4 = 0; i4 < this.d.size(); i4++) {
                                    String str2 = this.d.get(i4);
                                    if (str2.matches("\\{\\\\an[1-9]\\}")) {
                                        str = str2;
                                        if (str == null) {
                                            tyVar = new ty(spannedFromHtml);
                                        } else {
                                            switch (str) {
                                                case "{\an1}":
                                                    b2 = 0;
                                                    break;
                                                case "{\an2}":
                                                    b2 = 6;
                                                    break;
                                                case "{\an3}":
                                                    b2 = 3;
                                                    break;
                                                case "{\an4}":
                                                    b2 = 1;
                                                    break;
                                                case "{\an5}":
                                                    b2 = 7;
                                                    break;
                                                case "{\an6}":
                                                    b2 = 4;
                                                    break;
                                                case "{\an7}":
                                                    b2 = 2;
                                                    break;
                                                case "{\an8}":
                                                    b2 = 8;
                                                    break;
                                                case "{\an9}":
                                                    b2 = 5;
                                                    break;
                                                default:
                                                    b2 = -1;
                                                    break;
                                            }
                                            if (b2 != 0 || b2 == 1 || b2 == 2) {
                                                i2 = 0;
                                            } else {
                                                i2 = (b2 == 3 || b2 == 4 || b2 == 5) ? 2 : 1;
                                            }
                                            switch (str) {
                                                case "{\an1}":
                                                    b3 = 0;
                                                    break;
                                                case "{\an2}":
                                                    b3 = 1;
                                                    break;
                                                case "{\an3}":
                                                    b3 = 2;
                                                    break;
                                                case "{\an4}":
                                                    b3 = 6;
                                                    break;
                                                case "{\an5}":
                                                    b3 = 7;
                                                    break;
                                                case "{\an6}":
                                                    b3 = 8;
                                                    break;
                                                case "{\an7}":
                                                    b3 = 3;
                                                    break;
                                                case "{\an8}":
                                                    b3 = 4;
                                                    break;
                                                case "{\an9}":
                                                    b3 = 5;
                                                    break;
                                                default:
                                                    b3 = -1;
                                                    break;
                                            }
                                            if (b3 != 0 || b3 == 1 || b3 == 2) {
                                                i3 = 2;
                                            } else {
                                                i3 = (b3 == 3 || b3 == 4 || b3 == 5) ? 0 : 1;
                                            }
                                            tyVar = new ty(spannedFromHtml, (Layout.Alignment) null, a(i3), 0, i3, a(i2), i2, -3.4028235E38f);
                                        }
                                        arrayList.add(tyVar);
                                        arrayList.add(ty.a);
                                        ykVar = ykVar;
                                    }
                                }
                                if (str == null) {
                                    tyVar = new ty(spannedFromHtml);
                                } else {
                                    switch (str) {
                                        case -685620710:
                                            if (!str.equals("{\\an1}")) {
                                                b2 = 0;
                                            } else {
                                                b2 = -1;
                                            }
                                            break;
                                        case -685620679:
                                            if (!str.equals("{\\an2}")) {
                                                b2 = 6;
                                            } else {
                                                b2 = -1;
                                            }
                                            break;
                                        case -685620648:
                                            if (!str.equals("{\\an3}")) {
                                                b2 = 3;
                                            } else {
                                                b2 = -1;
                                            }
                                            break;
                                        case -685620617:
                                            if (!str.equals("{\\an4}")) {
                                                b2 = 1;
                                            } else {
                                                b2 = -1;
                                            }
                                            break;
                                        case -685620586:
                                            if (!str.equals("{\\an5}")) {
                                                b2 = 7;
                                            } else {
                                                b2 = -1;
                                            }
                                            break;
                                        case -685620555:
                                            if (!str.equals("{\\an6}")) {
                                                b2 = 4;
                                            } else {
                                                b2 = -1;
                                            }
                                            break;
                                        case -685620524:
                                            if (!str.equals("{\\an7}")) {
                                                b2 = 2;
                                            } else {
                                                b2 = -1;
                                            }
                                            break;
                                        case -685620493:
                                            if (!str.equals("{\\an8}")) {
                                                b2 = 8;
                                            } else {
                                                b2 = -1;
                                            }
                                            break;
                                        case -685620462:
                                            if (!str.equals("{\\an9}")) {
                                                b2 = 5;
                                            } else {
                                                b2 = -1;
                                            }
                                            break;
                                        default:
                                            b2 = -1;
                                            break;
                                    }
                                    if (b2 != 0) {
                                        i2 = 0;
                                    } else {
                                        i2 = 0;
                                    }
                                    switch (str) {
                                        case -685620710:
                                            if (!str.equals("{\\an1}")) {
                                                b3 = 0;
                                            } else {
                                                b3 = -1;
                                            }
                                            break;
                                        case -685620679:
                                            if (!str.equals("{\\an2}")) {
                                                b3 = 1;
                                            } else {
                                                b3 = -1;
                                            }
                                            break;
                                        case -685620648:
                                            if (!str.equals("{\\an3}")) {
                                                b3 = 2;
                                            } else {
                                                b3 = -1;
                                            }
                                            break;
                                        case -685620617:
                                            if (!str.equals("{\\an4}")) {
                                                b3 = 6;
                                            } else {
                                                b3 = -1;
                                            }
                                            break;
                                        case -685620586:
                                            if (!str.equals("{\\an5}")) {
                                                b3 = 7;
                                            } else {
                                                b3 = -1;
                                            }
                                            break;
                                        case -685620555:
                                            if (!str.equals("{\\an6}")) {
                                                b3 = 8;
                                            } else {
                                                b3 = -1;
                                            }
                                            break;
                                        case -685620524:
                                            if (!str.equals("{\\an7}")) {
                                                b3 = 3;
                                            } else {
                                                b3 = -1;
                                            }
                                            break;
                                        case -685620493:
                                            if (!str.equals("{\\an8}")) {
                                                b3 = 4;
                                            } else {
                                                b3 = -1;
                                            }
                                            break;
                                        case -685620462:
                                            if (!str.equals("{\\an9}")) {
                                                b3 = 5;
                                            } else {
                                                b3 = -1;
                                            }
                                            break;
                                        default:
                                            b3 = -1;
                                            break;
                                    }
                                    if (b3 != 0) {
                                        i3 = 2;
                                    } else {
                                        i3 = 2;
                                    }
                                    tyVar = new ty(spannedFromHtml, (Layout.Alignment) null, a(i3), 0, i3, a(i2), i2, -3.4028235E38f);
                                }
                                arrayList.add(tyVar);
                                arrayList.add(ty.a);
                                ykVar = ykVar;
                            } else {
                                yfVar = yfVar;
                                ye.c("SubripDecoder", "Skipping invalid timing: ".concat(String.valueOf(strY2)));
                            }
                            yfVar = yfVar;
                        }
                    } catch (NumberFormatException unused) {
                        yfVar = yfVar;
                        ykVar = ykVar;
                        ye.c("SubripDecoder", "Skipping invalid index: ".concat(String.valueOf(strY)));
                    }
                } else {
                    this = this;
                }
            }
        }
        ty[] tyVarArr = new ty[arrayList.size()];
        arrayList.toArray(tyVarArr);
        return new uz(tyVarArr, yfVar.b());
    }

    private static String a(String str, ArrayList<String> arrayList) {
        String strTrim = str.trim();
        StringBuilder sb = new StringBuilder(strTrim);
        Matcher matcher = b.matcher(strTrim);
        int i = 0;
        while (matcher.find()) {
            String strGroup = matcher.group();
            arrayList.add(strGroup);
            int iStart = matcher.start() - i;
            int length = strGroup.length();
            sb.replace(iStart, iStart + length, "");
            i += length;
        }
        return sb.toString();
    }

    private static long a(Matcher matcher, int i) {
        String strGroup = matcher.group(i + 1);
        long j = (strGroup != null ? Long.parseLong(strGroup) * 60 * 60 * 1000 : 0L) + (Long.parseLong(matcher.group(i + 2)) * 60 * 1000) + (Long.parseLong(matcher.group(i + 3)) * 1000);
        String strGroup2 = matcher.group(i + 4);
        if (strGroup2 != null) {
            j += Long.parseLong(strGroup2);
        }
        return j * 1000;
    }

    private static float a(int i) {
        if (i == 0) {
            return 0.08f;
        }
        if (i == 1) {
            return 0.5f;
        }
        if (i == 2) {
            return 0.92f;
        }
        throw new IllegalArgumentException();
    }
}
