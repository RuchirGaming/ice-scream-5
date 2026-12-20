package com.fyber.inneractive.sdk.player.c.j.a;

import com.fyber.inneractive.sdk.player.c.k.t;
import com.google.android.exoplayer2.C;
import java.io.File;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class l extends g {
    private static final Pattern g = Pattern.compile("^(.+)\\.(\\d+)\\.(\\d+)\\.v1\\.exo$", 32);
    private static final Pattern h = Pattern.compile("^(.+)\\.(\\d+)\\.(\\d+)\\.v2\\.exo$", 32);
    private static final Pattern i = Pattern.compile("^(\\d+)\\.(\\d+)\\.(\\d+)\\.v3\\.exo$", 32);

    public static File a(File file, int i2, long j, long j2) {
        return new File(file, i2 + "." + j + "." + j2 + ".v3.exo");
    }

    public static l a(String str, long j) {
        return new l(str, j, -1L, C.TIME_UNSET, null);
    }

    public static l b(String str, long j) {
        return new l(str, j, -1L, C.TIME_UNSET, null);
    }

    public static l a(String str, long j, long j2) {
        return new l(str, j, j2, C.TIME_UNSET, null);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0066 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:18:0x0067  */
    public static l a(File file, i iVar) {
        File file2;
        String strGroup;
        File fileA;
        String name = file.getName();
        if (name.endsWith(".v3.exo")) {
            file2 = file;
        } else {
            String name2 = file.getName();
            Matcher matcher = h.matcher(name2);
            if (matcher.matches()) {
                strGroup = t.h(matcher.group(1));
                if (strGroup != null) {
                    fileA = a(file.getParentFile(), iVar.c(strGroup), Long.parseLong(matcher.group(2)), Long.parseLong(matcher.group(3)));
                    if (!file.renameTo(fileA)) {
                    }
                }
                if (fileA == null) {
                    return null;
                }
                file2 = fileA;
                name = fileA.getName();
            } else {
                matcher = g.matcher(name2);
                if (matcher.matches()) {
                    strGroup = matcher.group(1);
                    fileA = a(file.getParentFile(), iVar.c(strGroup), Long.parseLong(matcher.group(2)), Long.parseLong(matcher.group(3)));
                    if (!file.renameTo(fileA)) {
                    }
                }
                if (fileA == null) {
                    return null;
                }
                file2 = fileA;
                name = fileA.getName();
            }
            fileA = null;
            if (fileA == null) {
                return null;
            }
            file2 = fileA;
            name = fileA.getName();
        }
        Matcher matcher2 = i.matcher(name);
        if (!matcher2.matches()) {
            return null;
        }
        long length = file2.length();
        String str = iVar.b.get(Integer.parseInt(matcher2.group(1)));
        if (str == null) {
            return null;
        }
        return new l(str, Long.parseLong(matcher2.group(2)), length, Long.parseLong(matcher2.group(3)), file2);
    }

    l(String str, long j, long j2, long j3, File file) {
        super(str, j, j2, j3, file);
    }
}
