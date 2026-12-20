package com.google.android.play.core.splitinstall;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public class SplitInstallException extends com.google.android.play.core.tasks.j {
    private final int a;

    public SplitInstallException(int i) {
        super(String.format("Split Install Error(%d): %s", Integer.valueOf(i), com.google.android.play.core.splitinstall.model.a.a(i)));
        if (i == 0) {
            throw new IllegalArgumentException("errorCode should not be 0.");
        }
        this.a = i;
    }

    @Override // com.google.android.play.core.tasks.j
    public int getErrorCode() {
        return this.a;
    }
}
