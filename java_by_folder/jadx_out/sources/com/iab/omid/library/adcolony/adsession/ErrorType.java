package com.iab.omid.library.adcolony.adsession;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public enum ErrorType {
    GENERIC("generic"),
    VIDEO("video");

    private final String a;

    ErrorType(String str) {
        this.a = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.a;
    }
}
