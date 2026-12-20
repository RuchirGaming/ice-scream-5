package com.my.target;

import com.my.target.common.models.ImageData;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class cd extends ca {
    private ImageData optimalLandscapeImage;
    private ImageData optimalPortraitImage;
    private final List<ImageData> portraitImages = new ArrayList();
    private final List<ImageData> landscapeImages = new ArrayList();

    private cd() {
    }

    public static cd fromCompanion(bz bzVar) {
        cd cdVarNewBanner = newBanner();
        cdVarNewBanner.setId(bzVar.getId());
        String staticResource = bzVar.getStaticResource();
        if (staticResource != null) {
            cdVarNewBanner.addPortraitImage(ImageData.newImageData(staticResource, bzVar.getWidth(), bzVar.getHeight()));
            cdVarNewBanner.getStatHolder().a(bzVar.getStatHolder(), 0.0f);
            cdVarNewBanner.trackingLink = bzVar.trackingLink;
        }
        return cdVarNewBanner;
    }

    public static cd newBanner() {
        return new cd();
    }

    public void addLandscapeImage(ImageData imageData) {
        this.landscapeImages.add(imageData);
    }

    public void addPortraitImage(ImageData imageData) {
        this.portraitImages.add(imageData);
    }

    public List<ImageData> getLandscapeImages() {
        return new ArrayList(this.landscapeImages);
    }

    public ImageData getOptimalLandscapeImage() {
        return this.optimalLandscapeImage;
    }

    public ImageData getOptimalPortraitImage() {
        return this.optimalPortraitImage;
    }

    public List<ImageData> getPortraitImages() {
        return new ArrayList(this.portraitImages);
    }

    public void setOptimalLandscapeImage(ImageData imageData) {
        this.optimalLandscapeImage = imageData;
    }

    public void setOptimalPortraitImage(ImageData imageData) {
        this.optimalPortraitImage = imageData;
    }
}
