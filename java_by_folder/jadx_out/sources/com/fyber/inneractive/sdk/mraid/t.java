package com.fyber.inneractive.sdk.mraid;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public abstract class t {
    abstract String a();

    public String toString() {
        String strA = a();
        return strA != null ? strA.replaceAll("[^a-zA-Z0-9_,:\\s\\{\\}\\'\\\"]", "") : "";
    }
}
