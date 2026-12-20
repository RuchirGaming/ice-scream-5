package com.yandex.metrica.impl.ob;

import android.content.Context;
import android.os.FileObserver;
import java.io.File;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Di {
    private final Context a;
    private final FileObserver b;
    private final File c;
    private final InterfaceC1602jy<File> d;
    private final Gy e;

    public Di(Context context, File file, InterfaceC1602jy<File> interfaceC1602jy) {
        this(context, file, interfaceC1602jy, Ba.g().p().b());
    }

    public void a() {
        this.e.execute(new RunnableC1506gi(this.a, this.c, this.d));
        this.b.startWatching();
    }

    public void b() {
        this.b.stopWatching();
    }

    private Di(Context context, File file, InterfaceC1602jy<File> interfaceC1602jy, Gy gy) {
        this(context, new FileObserverC1372bi(file, interfaceC1602jy), file, interfaceC1602jy, gy, new C1399ci());
    }

    Di(Context context, FileObserver fileObserver, File file, InterfaceC1602jy<File> interfaceC1602jy, Gy gy, C1399ci c1399ci) {
        this.a = context;
        this.b = fileObserver;
        this.c = file;
        this.d = interfaceC1602jy;
        this.e = gy;
        c1399ci.b(file);
    }
}
