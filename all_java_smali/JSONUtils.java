package com.sensorsdata.analytics.android.minisdk.util;

import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class JSONUtils {
    private static void addIndentBlank(StringBuilder sb, int i) {
        for (int i2 = 0; i2 < i; i2++) {
            try {
                sb.append('\t');
            } catch (Exception e) {
                e.printStackTrace();
                return;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x003c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:24:0x003e A[Catch: Exception -> 0x0070, TryCatch #0 {Exception -> 0x0070, blocks: (B:4:0x0004, B:7:0x000c, B:8:0x0015, B:10:0x001b, B:35:0x0064, B:36:0x0067, B:24:0x003e, B:25:0x0047, B:27:0x004c, B:32:0x005c, B:28:0x0052, B:31:0x0059, B:34:0x0062, B:37:0x006b), top: B:42:0x0004 }] */
    public static String formatJson(String str) {
        if (str != null) {
            try {
                if (!"".equals(str)) {
                    StringBuilder sb = new StringBuilder();
                    int i = 0;
                    char c = 0;
                    boolean z = false;
                    int i2 = 0;
                    while (i < str.length()) {
                        char cCharAt = str.charAt(i);
                        if (cCharAt != '\"') {
                            if (cCharAt != ',') {
                                if (cCharAt != '[') {
                                    if (cCharAt == ']') {
                                        if (!z) {
                                            sb.append('\n');
                                            i2--;
                                            addIndentBlank(sb, i2);
                                        }
                                    } else if (cCharAt != '{') {
                                        if (cCharAt == '}') {
                                            if (!z) {
                                                sb.append('\n');
                                                i2--;
                                                addIndentBlank(sb, i2);
                                            }
                                        }
                                    }
                                }
                                sb.append(cCharAt);
                                if (!z) {
                                    sb.append('\n');
                                    i2++;
                                    addIndentBlank(sb, i2);
                                }
                            } else {
                                sb.append(cCharAt);
                                if (c != '\\' && !z) {
                                    sb.append('\n');
                                    addIndentBlank(sb, i2);
                                }
                            }
                            i++;
                            c = cCharAt;
                        } else if (c != '\\') {
                            z = !z;
                        }
                        sb.append(cCharAt);
                        i++;
                        c = cCharAt;
                    }
                    return sb.toString();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return "";
    }

    public static String optionalStringKey(JSONObject jSONObject, String str) {
        if (!jSONObject.has(str) || jSONObject.isNull(str)) {
            return null;
        }
        return jSONObject.getString(str);
    }
}
