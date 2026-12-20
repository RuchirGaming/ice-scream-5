package com.google.android.play.core.appupdate;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class u extends AppUpdateOptions.Builder {
    private Integer a;
    private Boolean b;

    u() {
    }

    @Override // com.google.android.play.core.appupdate.AppUpdateOptions.Builder
    public final AppUpdateOptions build() {
        String strConcat = this.a == null ? "".concat(" appUpdateType") : "";
        if (this.b == null) {
            strConcat = String.valueOf(strConcat).concat(" allowAssetPackDeletion");
        }
        if (strConcat.isEmpty()) {
            return new v(this.a.intValue(), this.b.booleanValue());
        }
        String strValueOf = String.valueOf(strConcat);
        throw new IllegalStateException(strValueOf.length() != 0 ? "Missing required properties:".concat(strValueOf) : new String("Missing required properties:"));
    }

    @Override // com.google.android.play.core.appupdate.AppUpdateOptions.Builder
    public final AppUpdateOptions.Builder setAllowAssetPackDeletion(boolean z) {
        this.b = Boolean.valueOf(z);
        return this;
    }

    @Override // com.google.android.play.core.appupdate.AppUpdateOptions.Builder
    public final AppUpdateOptions.Builder setAppUpdateType(int i) {
        this.a = Integer.valueOf(i);
        return this;
    }
}
