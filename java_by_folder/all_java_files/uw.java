package com.yandex.mobile.ads.impl;

import android.graphics.PointF;
import android.text.TextUtils;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class uw {
    public final String a;
    public final int b;

    private uw(String str, int i) {
        this.a = str;
        this.b = i;
    }

    public static uw a(String str, a aVar) {
        xu.a(str.startsWith("Style:"));
        String[] strArrSplit = TextUtils.split(str.substring(6), ",");
        if (strArrSplit.length != aVar.c) {
            ye.c("SsaStyle", yw.a("Skipping malformed 'Style:' line (expected %s values, found %s): '%s'", Integer.valueOf(aVar.c), Integer.valueOf(strArrSplit.length), str));
            return null;
        }
        try {
            return new uw(strArrSplit[aVar.a].trim(), b(strArrSplit[aVar.b]));
        } catch (RuntimeException e) {
            ye.a("SsaStyle", "Skipping malformed 'Style:' line: '" + str + "'", e);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int b(String str) {
        boolean z;
        try {
            int i = Integer.parseInt(str.trim());
            switch (i) {
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                case 8:
                case 9:
                    z = true;
                    break;
                default:
                    z = false;
                    break;
            }
            if (z) {
                return i;
            }
        } catch (NumberFormatException unused) {
        }
        ye.c("SsaStyle", "Ignoring unknown alignment: ".concat(String.valueOf(str)));
        return -1;
    }

    static final class a {
        public final int a;
        public final int b;
        public final int c;

        private a(int i, int i2, int i3) {
            this.a = i;
            this.b = i2;
            this.c = i3;
        }

        /* JADX WARN: Code duplicated, block: B:16:0x0041  */
        public static a a(String str) {
            byte b;
            String[] strArrSplit = TextUtils.split(str.substring(7), ",");
            int i = -1;
            int i2 = -1;
            for (int i3 = 0; i3 < strArrSplit.length; i3++) {
                String strD = yw.d(strArrSplit[i3].trim());
                int iHashCode = strD.hashCode();
                if (iHashCode != 3373707) {
                    if (iHashCode == 1767875043 && strD.equals("alignment")) {
                        b = 1;
                    } else {
                        b = -1;
                    }
                } else if (strD.equals("name")) {
                    b = 0;
                } else {
                    b = -1;
                }
                if (b == 0) {
                    i = i3;
                } else if (b == 1) {
                    i2 = i3;
                }
            }
            if (i != -1) {
                return new a(i, i2, strArrSplit.length);
            }
            return null;
        }
    }

    static final class b {
        private static final Pattern c = Pattern.compile("\\{([^}]*)\\}");
        private static final Pattern d = Pattern.compile(yw.a("\\\\pos\\((%1$s),(%1$s)\\)", "\\s*\\d+(?:\\.\\d+)?\\s*"));
        private static final Pattern e = Pattern.compile(yw.a("\\\\move\\(%1$s,%1$s,(%1$s),(%1$s)(?:,%1$s,%1$s)?\\)", "\\s*\\d+(?:\\.\\d+)?\\s*"));
        private static final Pattern f = Pattern.compile("\\\\an(\\d+)");
        public final int a;
        public final PointF b;

        private b(int i, PointF pointF) {
            this.a = i;
            this.b = pointF;
        }

        /* JADX WARN: Code duplicated, block: B:17:0x0081  */
        /* JADX WARN: Code duplicated, block: B:20:0x008e A[Catch: RuntimeException -> 0x009d, TRY_LEAVE, TryCatch #1 {RuntimeException -> 0x009d, blocks: (B:18:0x0082, B:20:0x008e), top: B:31:0x0082 }] */
        /* JADX WARN: Code duplicated, block: B:34:0x009a A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:35:0x0097 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:38:0x000a A[SYNTHETIC] */
        public static b a(String str) {
            Matcher matcher;
            int iB;
            PointF pointF;
            String strGroup;
            String strGroup2;
            Matcher matcher2 = c.matcher(str);
            PointF pointF2 = null;
            int i = -1;
            while (matcher2.find()) {
                String strGroup3 = matcher2.group(1);
                try {
                    Matcher matcher3 = d.matcher(strGroup3);
                    Matcher matcher4 = e.matcher(strGroup3);
                    boolean zFind = matcher3.find();
                    boolean zFind2 = matcher4.find();
                    try {
                        if (zFind) {
                            if (zFind2) {
                                ye.b("SsaStyle.Overrides", "Override has both \\pos(x,y) and \\move(x1,y1,x2,y2); using \\pos values. override='" + strGroup3 + "'");
                            }
                            strGroup = matcher3.group(1);
                            strGroup2 = matcher3.group(2);
                        } else {
                            if (zFind2) {
                                String strGroup4 = matcher4.group(1);
                                String strGroup5 = matcher4.group(2);
                                strGroup = strGroup4;
                                strGroup2 = strGroup5;
                            } else {
                                pointF = null;
                            }
                            if (pointF != null) {
                                pointF2 = pointF;
                            }
                            matcher = f.matcher(strGroup3);
                            if (matcher.find()) {
                                iB = uw.b(matcher.group(1));
                            } else {
                                iB = -1;
                            }
                            if (iB != -1) {
                                i = iB;
                            }
                        }
                        matcher = f.matcher(strGroup3);
                        if (matcher.find()) {
                            iB = uw.b(matcher.group(1));
                        } else {
                            iB = -1;
                        }
                        if (iB != -1) {
                            i = iB;
                        }
                    } catch (RuntimeException unused) {
                    }
                    pointF = new PointF(Float.parseFloat(((String) xu.b(strGroup)).trim()), Float.parseFloat(((String) xu.b(strGroup2)).trim()));
                    if (pointF != null) {
                        pointF2 = pointF;
                    }
                } catch (RuntimeException unused2) {
                }
            }
            return new b(i, pointF2);
        }

        public static String b(String str) {
            return c.matcher(str).replaceAll("");
        }
    }
}
