package com.fyber.inneractive.sdk.h;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public class aj extends Exception {
    public int a;

    aj(int i) {
        this.a = i;
    }

    @Override // java.lang.Throwable
    public String toString() {
        return String.valueOf(this.a);
    }
}
