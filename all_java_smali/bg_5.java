package com.google.android.play.core.internal;

import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
final class bg implements av {
    bg() {
    }

    public static void c(ClassLoader classLoader, Set<File> set, bf bfVar) {
        if (set.isEmpty()) {
            return;
        }
        HashSet hashSet = new HashSet();
        Iterator<File> it = set.iterator();
        while (it.hasNext()) {
            hashSet.add(it.next().getParentFile());
        }
        Object objE = bb.e(classLoader);
        bq bqVarC = br.c(objE, "nativeLibraryDirectories", List.class);
        synchronized (com.google.android.play.core.splitinstall.k.class) {
            ArrayList arrayList = new ArrayList((Collection) bqVarC.a());
            hashSet.removeAll(arrayList);
            arrayList.addAll(hashSet);
            bqVarC.b(arrayList);
        }
        ArrayList arrayList2 = new ArrayList();
        Object[] objArrA = bfVar.a(objE, new ArrayList(hashSet), arrayList2);
        if (arrayList2.isEmpty()) {
            synchronized (com.google.android.play.core.splitinstall.k.class) {
                br.d(objE, "nativeLibraryPathElements", Object.class).e(Arrays.asList(objArrA));
            }
            return;
        }
        bp bpVar = new bp("Error in makePathElements");
        int size = arrayList2.size();
        for (int i = 0; i < size; i++) {
            cj.a(bpVar, arrayList2.get(i));
        }
        throw bpVar;
    }

    static ba d() {
        return new bd();
    }

    static bf e() {
        return new be();
    }

    public static boolean f(ClassLoader classLoader, File file, File file2, boolean z) {
        return bb.d(classLoader, file, file2, z, d(), "zip", bb.g());
    }

    @Override // com.google.android.play.core.internal.av
    public final void a(ClassLoader classLoader, Set<File> set) {
        c(classLoader, set, e());
    }

    @Override // com.google.android.play.core.internal.av
    public final boolean b(ClassLoader classLoader, File file, File file2, boolean z) {
        return f(classLoader, file, file2, z);
    }
}
