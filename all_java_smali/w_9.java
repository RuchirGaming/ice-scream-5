package com.bytedance.sdk.openadsdk.g.a;

import android.text.TextUtils;

/* JADX INFO: compiled from: PermissionGroup.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public enum w {
    PUBLIC,
    PROTECTED,
    PRIVATE;

    static w a(String str) {
        if (TextUtils.isEmpty(str)) {
            return PUBLIC;
        }
        String lowerCase = str.toLowerCase();
        if (TextUtils.equals("protected", lowerCase)) {
            return PROTECTED;
        }
        if (TextUtils.equals("private", lowerCase)) {
            return PRIVATE;
        }
        return PUBLIC;
    }

    @Override // java.lang.Enum
    public String toString() {
        if (this == PRIVATE) {
            return "private";
        }
        return this == PROTECTED ? "protected" : "public";
    }
}
