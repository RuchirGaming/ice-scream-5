package com.yandex.mobile.ads.impl;

import android.text.Layout;
import com.google.android.exoplayer2.C;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class uu extends tz {
    private static final Pattern a = Pattern.compile("(?:(\\d+):)?(\\d+):(\\d+)[:.](\\d+)");
    private final boolean b;
    private final uv c;
    private Map<String, uw> d;
    private float e;
    private float f;

    private static float a(int i) {
        if (i == 0) {
            return 0.05f;
        }
        if (i != 1) {
            return i != 2 ? -3.4028235E38f : 0.95f;
        }
        return 0.5f;
    }

    public uu() {
        this(null);
    }

    public uu(List<byte[]> list) {
        super("SsaDecoder");
        this.e = -3.4028235E38f;
        this.f = -3.4028235E38f;
        if (list != null && !list.isEmpty()) {
            this.b = true;
            String strA = yw.a(list.get(0));
            xu.a(strA.startsWith("Format:"));
            this.c = (uv) xu.b(uv.a(strA));
            a(new yk(list.get(1)));
            return;
        }
        this.b = false;
        this.c = null;
    }

    @Override // com.yandex.mobile.ads.impl.tz
    protected final ub a(byte[] bArr, int i, boolean z) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        yk ykVar = new yk(bArr, i);
        if (!this.b) {
            a(ykVar);
        }
        a(ykVar, arrayList, arrayList2);
        return new ux(arrayList, arrayList2);
    }

    private void a(yk ykVar) {
        while (true) {
            String strY = ykVar.y();
            if (strY == null) {
                return;
            }
            if ("[Script Info]".equalsIgnoreCase(strY)) {
                b(ykVar);
            } else if ("[V4+ Styles]".equalsIgnoreCase(strY)) {
                this.d = c(ykVar);
            } else if ("[V4 Styles]".equalsIgnoreCase(strY)) {
                ye.b("SsaDecoder", "[V4 Styles] are not supported");
            } else if ("[Events]".equalsIgnoreCase(strY)) {
                return;
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:19:0x0046  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private void b(yk ykVar) {
        while (true) {
            String strY = ykVar.y();
            if (strY == null) {
                return;
            }
            if (ykVar.b() != 0 && ykVar.e() == 91) {
                return;
            }
            String[] strArrSplit = strY.split(":");
            if (strArrSplit.length == 2) {
                byte b = 0;
                String strD = yw.d(strArrSplit[0].trim());
                switch (strD.hashCode()) {
                    case 1879649548:
                        if (!strD.equals("playresx")) {
                            b = -1;
                        }
                        break;
                    case 1879649549:
                        if (!strD.equals("playresy")) {
                            b = -1;
                        } else {
                            b = 1;
                        }
                        break;
                    default:
                        b = -1;
                        break;
                }
                if (b == 0) {
                    this.e = Float.parseFloat(strArrSplit[1].trim());
                } else if (b == 1) {
                    try {
                        this.f = Float.parseFloat(strArrSplit[1].trim());
                    } catch (NumberFormatException unused) {
                    }
                }
            }
        }
    }

    private static Map<String, uw> c(yk ykVar) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        uw.a aVarA = null;
        while (true) {
            String strY = ykVar.y();
            if (strY == null || (ykVar.b() != 0 && ykVar.e() == 91)) {
                break;
            }
            if (strY.startsWith("Format:")) {
                aVarA = uw.a.a(strY);
            } else if (strY.startsWith("Style:")) {
                if (aVarA == null) {
                    ye.c("SsaDecoder", "Skipping 'Style:' line before 'Format:' line: ".concat(String.valueOf(strY)));
                } else {
                    uw uwVarA = uw.a(strY, aVarA);
                    if (uwVarA != null) {
                        linkedHashMap.put(uwVarA.a, uwVarA);
                    }
                }
            }
        }
        return linkedHashMap;
    }

    private void a(yk ykVar, List<List<ty>> list, List<Long> list2) {
        int i;
        int i2;
        float fA;
        float fA2;
        Layout.Alignment alignment;
        Layout.Alignment alignment2;
        uv uvVarA = this.b ? this.c : null;
        while (true) {
            String strY = ykVar.y();
            if (strY == null) {
                return;
            }
            if (strY.startsWith("Format:")) {
                uvVarA = uv.a(strY);
            } else if (strY.startsWith("Dialogue:")) {
                if (uvVarA == null) {
                    ye.c("SsaDecoder", "Skipping dialogue line before complete format: ".concat(String.valueOf(strY)));
                } else {
                    xu.a(strY.startsWith("Dialogue:"));
                    String[] strArrSplit = strY.substring(9).split(",", uvVarA.e);
                    if (strArrSplit.length != uvVarA.e) {
                        ye.c("SsaDecoder", "Skipping dialogue line with fewer columns than format: ".concat(String.valueOf(strY)));
                    } else {
                        long jA = a(strArrSplit[uvVarA.a]);
                        if (jA == C.TIME_UNSET) {
                            ye.c("SsaDecoder", "Skipping invalid timing: ".concat(String.valueOf(strY)));
                        } else {
                            long jA2 = a(strArrSplit[uvVarA.b]);
                            if (jA2 == C.TIME_UNSET) {
                                ye.c("SsaDecoder", "Skipping invalid timing: ".concat(String.valueOf(strY)));
                            } else {
                                int i3 = -1;
                                uw uwVar = (this.d == null || uvVarA.c == -1) ? null : this.d.get(strArrSplit[uvVarA.c].trim());
                                String str = strArrSplit[uvVarA.d];
                                uw.b bVarA = uw.b.a(str);
                                String strReplaceAll = uw.b.b(str).replaceAll("\\\\N", "\n").replaceAll("\\\\n", "\n");
                                float f = this.e;
                                float f2 = this.f;
                                if (bVarA.a != -1) {
                                    i3 = bVarA.a;
                                } else if (uwVar != null) {
                                    i3 = uwVar.b;
                                }
                                switch (i3) {
                                    case 0:
                                    default:
                                        ye.c("SsaDecoder", "Unknown alignment: ".concat(String.valueOf(i3)));
                                    case -1:
                                        i = Integer.MIN_VALUE;
                                        break;
                                    case 1:
                                    case 4:
                                    case 7:
                                        i = 0;
                                        break;
                                    case 2:
                                    case 5:
                                    case 8:
                                        i = 1;
                                        break;
                                    case 3:
                                    case 6:
                                    case 9:
                                        i = 2;
                                        break;
                                }
                                switch (i3) {
                                    case 0:
                                    default:
                                        ye.c("SsaDecoder", "Unknown alignment: ".concat(String.valueOf(i3)));
                                    case -1:
                                        i2 = Integer.MIN_VALUE;
                                        break;
                                    case 1:
                                    case 2:
                                    case 3:
                                        i2 = 2;
                                        break;
                                    case 4:
                                    case 5:
                                    case 6:
                                        i2 = 1;
                                        break;
                                    case 7:
                                    case 8:
                                    case 9:
                                        i2 = 0;
                                        break;
                                }
                                if (bVarA.b != null && f2 != -3.4028235E38f && f != -3.4028235E38f) {
                                    fA = bVarA.b.x / f;
                                    fA2 = bVarA.b.y / f2;
                                } else {
                                    fA = a(i);
                                    fA2 = a(i2);
                                }
                                float f3 = fA;
                                float f4 = fA2;
                                switch (i3) {
                                    case 0:
                                    default:
                                        ye.c("SsaDecoder", "Unknown alignment: ".concat(String.valueOf(i3)));
                                    case -1:
                                        alignment = null;
                                        break;
                                    case 1:
                                    case 4:
                                    case 7:
                                        alignment2 = Layout.Alignment.ALIGN_NORMAL;
                                        alignment = alignment2;
                                        break;
                                    case 2:
                                    case 5:
                                    case 8:
                                        alignment2 = Layout.Alignment.ALIGN_CENTER;
                                        alignment = alignment2;
                                        break;
                                    case 3:
                                    case 6:
                                    case 9:
                                        alignment2 = Layout.Alignment.ALIGN_OPPOSITE;
                                        alignment = alignment2;
                                        break;
                                }
                                ty tyVar = new ty(strReplaceAll, alignment, f4, 0, i2, f3, i, -3.4028235E38f);
                                int iA = a(jA2, list2, list);
                                for (int iA2 = a(jA, list2, list); iA2 < iA; iA2++) {
                                    list.get(iA2).add(tyVar);
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    private static long a(String str) {
        Matcher matcher = a.matcher(str.trim());
        return !matcher.matches() ? C.TIME_UNSET : (Long.parseLong((String) yw.a(matcher.group(1))) * 60 * 60 * 1000000) + (Long.parseLong((String) yw.a(matcher.group(2))) * 60 * 1000000) + (Long.parseLong((String) yw.a(matcher.group(3))) * 1000000) + (Long.parseLong((String) yw.a(matcher.group(4))) * 10000);
    }

    private static int a(long j, List<Long> list, List<List<ty>> list2) {
        int i;
        ArrayList arrayList;
        int size = list.size() - 1;
        while (true) {
            if (size < 0) {
                i = 0;
                break;
            }
            if (list.get(size).longValue() == j) {
                return size;
            }
            if (list.get(size).longValue() < j) {
                i = size + 1;
                break;
            }
            size--;
        }
        list.add(i, Long.valueOf(j));
        if (i == 0) {
            arrayList = new ArrayList();
        } else {
            arrayList = new ArrayList(list2.get(i - 1));
        }
        list2.add(i, arrayList);
        return i;
    }
}
