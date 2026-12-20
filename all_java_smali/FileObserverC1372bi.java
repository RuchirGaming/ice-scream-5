package com.yandex.metrica.impl.ob;

import android.os.FileObserver;
import android.text.TextUtils;
import java.io.File;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.bi, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class FileObserverC1372bi extends FileObserver {
    private final InterfaceC1602jy<File> a;
    private final File b;

    public FileObserverC1372bi(File file, InterfaceC1602jy<File> interfaceC1602jy) {
        super(file.getAbsolutePath(), 8);
        this.a = interfaceC1602jy;
        this.b = file;
    }

    @Override // android.os.FileObserver
    public void onEvent(int i, String str) {
        if (i != 8 || TextUtils.isEmpty(str)) {
            return;
        }
        this.a.a(new File(this.b, str));
    }
}
