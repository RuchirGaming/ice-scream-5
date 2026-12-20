package com.yodo1.nohttp.cookie;

import com.yodo1.nohttp.cookie.BasicStore;
import java.net.CookieStore;

/* JADX INFO: loaded from: /content/extracted_dex/classes4.dex */
public abstract class BasicStore<T extends BasicStore<T>> implements CookieStore {
    private boolean mEnable = true;

    public boolean isEnable() {
        return this.mEnable;
    }

    public T setEnable(boolean z) {
        this.mEnable = z;
        return this;
    }
}
