package com.yandex.metrica.impl.ob;

import android.view.Display;
import android.view.WindowManager;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.nc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class C1688nc implements InterfaceC1683my<WindowManager, Display> {
    C1688nc() {
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1683my
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Display apply(WindowManager windowManager) throws Throwable {
        return windowManager.getDefaultDisplay();
    }
}
