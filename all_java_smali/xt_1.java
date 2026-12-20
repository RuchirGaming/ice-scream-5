package com.yandex.mobile.ads.impl;

import com.google.android.exoplayer2.C;
import java.io.File;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class xt extends xk {
    private static final Pattern g = Pattern.compile("^(.+)\\.(\\d+)\\.(\\d+)\\.v1\\.exo$", 32);
    private static final Pattern h = Pattern.compile("^(.+)\\.(\\d+)\\.(\\d+)\\.v2\\.exo$", 32);
    private static final Pattern i = Pattern.compile("^(\\d+)\\.(\\d+)\\.(\\d+)\\.v3\\.exo$", 32);

    public static File a(File file, int i2, long j, long j2) {
        return new File(file, i2 + "." + j + "." + j2 + ".v3.exo");
    }

    public static xt a(String str, long j) {
        return new xt(str, j, -1L, C.TIME_UNSET, null);
    }

    public static xt b(String str, long j) {
        return new xt(str, j, -1L, C.TIME_UNSET, null);
    }

    public static xt a(String str, long j, long j2) {
        return new xt(str, j, j2, C.TIME_UNSET, null);
    }

    public static xt a(File file, long j, xn xnVar) {
        return a(file, j, C.TIME_UNSET, xnVar);
    }

    public static xt a(File file, long j, long j2, xn xnVar) {
        File file2;
        String strA;
        String name = file.getName();
        if (name.endsWith(".v3.exo")) {
            file2 = file;
        } else {
            File fileA = a(file, xnVar);
            if (fileA == null) {
                return null;
            }
            file2 = fileA;
            name = fileA.getName();
        }
        Matcher matcher = i.matcher(name);
        if (!matcher.matches() || (strA = xnVar.a(Integer.parseInt(matcher.group(1)))) == null) {
            return null;
        }
        long length = j == -1 ? file2.length() : j;
        if (length == 0) {
            return null;
        }
        return new xt(strA, Long.parseLong(matcher.group(2)), length, j2 == C.TIME_UNSET ? Long.parseLong(matcher.group(3)) : j2, file2);
    }

    private static File a(File file, xn xnVar) {
        String strGroup;
        String name = file.getName();
        Matcher matcher = h.matcher(name);
        if (matcher.matches()) {
            strGroup = yw.f(matcher.group(1));
            if (strGroup == null) {
                return null;
            }
        } else {
            matcher = g.matcher(name);
            if (!matcher.matches()) {
                return null;
            }
            strGroup = matcher.group(1);
        }
        File fileA = a((File) xu.a(file.getParentFile()), xnVar.c(strGroup), Long.parseLong(matcher.group(2)), Long.parseLong(matcher.group(3)));
        if (file.renameTo(fileA)) {
            return fileA;
        }
        return null;
    }

    private xt(String str, long j, long j2, long j3, File file) {
        super(str, j, j2, j3, file);
    }

    public final xt a(File file, long j) {
        xu.b(this.d);
        return new xt(this.a, this.b, this.c, j, file);
    }
}
