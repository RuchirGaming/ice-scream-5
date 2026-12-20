package com.bytedance.sdk.openadsdk.preload.geckox.d.a.a;

import android.util.Pair;
import com.bytedance.sdk.openadsdk.preload.b.d;
import com.bytedance.sdk.openadsdk.preload.geckox.model.UpdatePackage;
import java.io.File;

/* JADX INFO: compiled from: RenameFullSingleFileChannelInterceptor.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public class c extends d<Pair<File, UpdatePackage>, Pair<String, Long>> {
    @Override // com.bytedance.sdk.openadsdk.preload.b.d
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Object a_(com.bytedance.sdk.openadsdk.preload.b.b<Pair<String, Long>> bVar, Pair<File, UpdatePackage> pair) throws Throwable {
        com.bytedance.sdk.openadsdk.preload.geckox.h.b.a("gecko-debug-tag", "start active full single file, channel:", ((UpdatePackage) pair.second).getChannel());
        File parentFile = ((File) pair.first).getParentFile().getParentFile();
        long version = ((UpdatePackage) pair.second).getVersion();
        File file = new File(parentFile.getParentFile(), version + "");
        com.bytedance.sdk.openadsdk.preload.geckox.utils.d.a(file);
        if (!parentFile.renameTo(file)) {
            throw new RuntimeException("active full single file failed: " + parentFile.getAbsolutePath());
        }
        return bVar.a(new Pair<>(((UpdatePackage) pair.second).getChannel(), Long.valueOf(version)));
    }
}
