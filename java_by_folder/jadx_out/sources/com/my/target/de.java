package com.my.target;

import android.content.Context;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public abstract class de<T> {
    protected String c;
    protected boolean dx;
    protected boolean eW;
    protected T eX;
    protected int responseCode = -1;

    protected abstract T c(String str, Context context);

    public boolean cI() {
        return this.eW;
    }

    public T cJ() {
        return this.eX;
    }

    public String cK() {
        return this.c;
    }

    public final T f(String str, Context context) {
        this.eW = true;
        this.dx = false;
        this.responseCode = -1;
        this.eX = null;
        this.c = null;
        return c(str, context);
    }
}
