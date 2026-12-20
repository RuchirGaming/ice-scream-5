package com.my.target;

import com.my.target.common.models.ImageData;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public abstract class ca extends by {
    private float allowCloseDelay;
    private ImageData closeIcon;
    private boolean allowClose = true;
    private boolean allowBackButton = true;

    ca() {
        this.clickArea = bq.dJ;
    }

    public float getAllowCloseDelay() {
        return this.allowCloseDelay;
    }

    public ImageData getCloseIcon() {
        return this.closeIcon;
    }

    public boolean isAllowBackButton() {
        return this.allowBackButton;
    }

    public boolean isAllowClose() {
        return this.allowClose;
    }

    public void setAllowBackButton(boolean z) {
        this.allowBackButton = z;
    }

    public void setAllowClose(boolean z) {
        this.allowClose = z;
    }

    public void setAllowCloseDelay(float f) {
        this.allowCloseDelay = f;
    }

    public void setCloseIcon(ImageData imageData) {
        this.closeIcon = imageData;
    }
}
