package com.bytedance.sdk.openadsdk.preload.geckox.utils;

import java.io.File;
import java.io.FileFilter;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: ResVersionUtils.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public class k {
    public static Long a(File file) {
        Long lValueOf = null;
        if (file == null) {
            return null;
        }
        File[] fileArrListFiles = file.listFiles(new FileFilter() { // from class: com.bytedance.sdk.openadsdk.preload.geckox.utils.k.1
            @Override // java.io.FileFilter
            public boolean accept(File file2) {
                return file2.isDirectory();
            }
        });
        if (fileArrListFiles != null && fileArrListFiles.length != 0) {
            for (File file2 : fileArrListFiles) {
                try {
                    long jLongValue = Long.valueOf(file2.getName()).longValue();
                    if (lValueOf == null) {
                        lValueOf = Long.valueOf(jLongValue);
                    } else if (jLongValue > lValueOf.longValue()) {
                        lValueOf = Long.valueOf(jLongValue);
                    }
                } catch (Exception unused) {
                }
            }
        }
        return lValueOf;
    }

    public static List<Long> b(File file) {
        ArrayList arrayList = null;
        if (file == null) {
            return null;
        }
        File[] fileArrListFiles = file.listFiles(new FileFilter() { // from class: com.bytedance.sdk.openadsdk.preload.geckox.utils.k.2
            @Override // java.io.FileFilter
            public boolean accept(File file2) {
                return file2.isDirectory();
            }
        });
        if (fileArrListFiles != null && fileArrListFiles.length != 0) {
            arrayList = new ArrayList();
            for (File file2 : fileArrListFiles) {
                try {
                    arrayList.add(Long.valueOf(Long.valueOf(file2.getName()).longValue()));
                } catch (Exception unused) {
                }
            }
        }
        return arrayList;
    }
}
