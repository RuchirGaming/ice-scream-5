package com.bytedance.sdk.openadsdk.core.video.b;

import com.bytedance.sdk.openadsdk.utils.k;
import java.io.File;
import java.util.List;

/* JADX INFO: compiled from: TotalCountLruDiskDir.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public class c extends com.bytedance.sdk.openadsdk.b.c {
    public c(int i, int i2) {
        super(i, i2);
    }

    @Override // com.bytedance.sdk.openadsdk.b.c, com.bytedance.sdk.openadsdk.b.b
    protected void a(List<File> list) {
        int size = list.size();
        if (a(0L, size)) {
            return;
        }
        for (File file : list) {
            k.c(file);
            size--;
            if (a(file, 0L, size)) {
                return;
            }
        }
    }
}
