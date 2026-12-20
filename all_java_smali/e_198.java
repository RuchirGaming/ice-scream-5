package com.bytedance.sdk.openadsdk.preload.geckox.a.a;

import java.io.File;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: FIFOCachePolicy.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
class e extends b {
    e() {
    }

    @Override // com.bytedance.sdk.openadsdk.preload.geckox.a.a.b
    public void a(a aVar, File file, List<String> list) {
        super.a(aVar, file, list);
    }

    @Override // com.bytedance.sdk.openadsdk.preload.geckox.a.a.b
    public void a() {
        Iterator<String> it = this.f.iterator();
        while (it.hasNext()) {
            List<File> listB = com.bytedance.sdk.openadsdk.preload.geckox.utils.d.b(new File(this.e, it.next()));
            if (listB != null && listB.size() > this.d.b()) {
                for (File file : listB.subList(0, listB.size() - this.d.b())) {
                    boolean zB = com.bytedance.sdk.openadsdk.preload.geckox.a.c.b(file.getAbsolutePath());
                    if (this.d.c() != null) {
                        this.d.c().a(file.getName(), zB);
                    }
                }
            }
        }
    }
}
