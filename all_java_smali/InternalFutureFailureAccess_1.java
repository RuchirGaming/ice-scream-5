package com.google.common.util.concurrent.internal;

/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public abstract class InternalFutureFailureAccess {
    protected abstract Throwable tryInternalFastPathGetFailure();

    protected InternalFutureFailureAccess() {
    }
}
