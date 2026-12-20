package com.yandex.mobile.ads.impl;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class oj {
    private static final Pattern c = Pattern.compile("^ [0-9a-fA-F]{8} ([0-9a-fA-F]{8}) ([0-9a-fA-F]{8})");
    public int a = -1;
    public int b = -1;

    public final boolean a(rx rxVar) {
        for (int i = 0; i < rxVar.a(); i++) {
            rx.a aVarA = rxVar.a(i);
            if (aVarA instanceof sp) {
                sp spVar = (sp) aVarA;
                if ("iTunSMPB".equals(spVar.b) && a(spVar.c)) {
                    return true;
                }
            } else if (aVarA instanceof st) {
                st stVar = (st) aVarA;
                if ("com.apple.iTunes".equals(stVar.a) && "iTunSMPB".equals(stVar.b) && a(stVar.c)) {
                    return true;
                }
            } else {
                continue;
            }
        }
        return false;
    }

    private boolean a(String str) {
        Matcher matcher = c.matcher(str);
        if (!matcher.find()) {
            return false;
        }
        try {
            int i = Integer.parseInt(matcher.group(1), 16);
            int i2 = Integer.parseInt(matcher.group(2), 16);
            if (i <= 0 && i2 <= 0) {
                return false;
            }
            this.a = i;
            this.b = i2;
            return true;
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    public final boolean a() {
        return (this.a == -1 || this.b == -1) ? false : true;
    }
}
