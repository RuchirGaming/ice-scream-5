package com.google.android.play.core.install;

import com.google.android.play.core.tasks.j;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public class InstallException extends j {
    private final int a;

    public InstallException(int i) {
        super(String.format("Install Error(%d): %s", Integer.valueOf(i), com.google.android.play.core.install.model.a.a(i)));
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
