package com.bytedance.sdk.openadsdk.b;

import com.bytedance.sdk.openadsdk.utils.q;
import java.io.File;
import java.util.List;

/* JADX INFO: compiled from: TotalCountLruDiskFile.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public class c extends b {
    private int a;
    private int b;

    public c(int i, int i2) {
        this.a = 15;
        this.b = 3;
        if (i <= 0) {
            throw new IllegalArgumentException("Max count must be positive number!");
        }
        this.a = i;
        this.b = i2;
    }

    @Override // com.bytedance.sdk.openadsdk.b.b
    protected boolean a(long j, int i) {
        return i <= this.a;
    }

    @Override // com.bytedance.sdk.openadsdk.b.b
    protected boolean a(File file, long j, int i) {
        return i <= this.b;
    }

    @Override // com.bytedance.sdk.openadsdk.b.b
    protected void a(List<File> list) {
        long jB = b(list);
        int size = list.size();
        if (a(jB, size)) {
            return;
        }
        for (File file : list) {
            long length = file.length();
            if (file.delete()) {
                size--;
                jB -= length;
                q.c("TotalCountLruDiskFile", "Cache file " + file + " is deleted because it exceeds cache limit");
            } else {
                q.c("TotalCountLruDiskFile", "Error deleting file " + file + " for trimming cache");
            }
            if (a(file, jB, size)) {
                return;
            }
        }
    }
}
