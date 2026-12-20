package com.inmobi.ads.exceptions;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class SdkNotInitializedException extends IllegalStateException {
    public SdkNotInitializedException(String str) {
        super("Please initialize the SDK before creating " + str + " ad");
    }
}
