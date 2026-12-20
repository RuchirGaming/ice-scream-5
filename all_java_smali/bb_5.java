package com.google.android.play.core.internal;

import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
final class bb implements av {
    bb() {
    }

    static void c(ClassLoader classLoader, Set<File> set) {
        if (set.isEmpty()) {
            return;
        }
        HashSet hashSet = new HashSet();
        for (File file : set) {
            String strValueOf = String.valueOf(file.getParentFile().getAbsolutePath());
            Log.d("Splitcompat", strValueOf.length() != 0 ? "Adding native library parent directory: ".concat(strValueOf) : new String("Adding native library parent directory: "));
            hashSet.add(file.getParentFile());
        }
        bq bqVarD = br.d(e(classLoader), "nativeLibraryDirectories", File.class);
        hashSet.removeAll(Arrays.asList((File[]) bqVarD.a()));
        synchronized (com.google.android.play.core.splitinstall.k.class) {
            int size = hashSet.size();
            StringBuilder sb = new StringBuilder(30);
            sb.append("Adding directories ");
            sb.append(size);
            Log.d("Splitcompat", sb.toString());
            bqVarD.e(hashSet);
        }
    }

    static boolean d(ClassLoader classLoader, File file, File file2, boolean z, ba baVar, String str, az azVar) {
        ArrayList<IOException> arrayList = new ArrayList<>();
        Object objE = e(classLoader);
        bq bqVarD = br.d(objE, "dexElements", Object.class);
        List listAsList = Arrays.asList((Object[]) bqVarD.a());
        ArrayList arrayList2 = new ArrayList();
        Iterator it = listAsList.iterator();
        while (it.hasNext()) {
            arrayList2.add((File) br.c(it.next(), str, File.class).a());
        }
        if (arrayList2.contains(file2)) {
            return true;
        }
        if (!z && !azVar.a(objE, file2, file)) {
            String strValueOf = String.valueOf(file2.getPath());
            Log.w("SplitCompat", strValueOf.length() != 0 ? "Should be optimized ".concat(strValueOf) : new String("Should be optimized "));
            return false;
        }
        bqVarD.d(Arrays.asList(baVar.a(objE, new ArrayList<>(Collections.singleton(file2)), file, arrayList)));
        if (arrayList.isEmpty()) {
            return true;
        }
        bp bpVar = new bp("DexPathList.makeDexElement failed");
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            IOException iOException = arrayList.get(i);
            Log.e("SplitCompat", "DexPathList.makeDexElement failed", iOException);
            cj.a(bpVar, iOException);
        }
        br.d(objE, "dexElementsSuppressedExceptions", IOException.class).d(arrayList);
        throw bpVar;
    }

    static Object e(ClassLoader classLoader) {
        return br.c(classLoader, "pathList", Object.class).a();
    }

    static ba f() {
        return new ax();
    }

    static az g() {
        return new ay();
    }

    @Override // com.google.android.play.core.internal.av
    public final void a(ClassLoader classLoader, Set<File> set) {
        c(classLoader, set);
    }

    @Override // com.google.android.play.core.internal.av
    public final boolean b(ClassLoader classLoader, File file, File file2, boolean z) {
        return d(classLoader, file, file2, z, f(), "zip", g());
    }
}
