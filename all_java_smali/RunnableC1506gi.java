package com.yandex.metrica.impl.ob;

import android.content.Context;
import java.io.File;
import java.io.IOException;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.gi, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class RunnableC1506gi implements Runnable {
    private final Context a;
    private final File b;
    private final InterfaceC1602jy<File> c;

    public RunnableC1506gi(Context context, File file, InterfaceC1602jy<File> interfaceC1602jy) {
        this.a = context;
        this.b = file;
        this.c = interfaceC1602jy;
    }

    @Override // java.lang.Runnable
    public void run() {
        File[] fileArrListFiles;
        if (this.b.exists() && this.b.isDirectory() && (fileArrListFiles = this.b.listFiles()) != null) {
            for (File file : fileArrListFiles) {
                Xi xi = new Xi(this.a, file.getName());
                try {
                    xi.a();
                    this.c.a(file);
                } catch (IOException unused) {
                } finally {
                    xi.c();
                }
            }
        }
    }
}
