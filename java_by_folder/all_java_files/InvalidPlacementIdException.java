package com.inmobi.ads.exceptions;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class InvalidPlacementIdException extends IllegalArgumentException {
    public InvalidPlacementIdException() {
        super("AdPlacement id value is not supplied in XML layout. Banner creation failed.");
    }
}
