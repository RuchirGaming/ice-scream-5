package com.my.target;

import android.content.Context;
import android.graphics.Point;
import android.os.Build;
import android.view.Display;
import android.view.WindowManager;
import com.my.target.common.models.ImageData;
import com.my.target.common.models.VideoData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class q extends d<cq> {
    private q() {
    }

    private ImageData a(List<ImageData> list, int i, int i2) {
        float width;
        float f;
        ImageData imageData = null;
        if (list.size() == 0) {
            return null;
        }
        if (i2 == 0 || i == 0) {
            ae.a("[InterstitialAdResultProcessor] display size is zero");
            return null;
        }
        float f2 = i;
        float f3 = i2;
        float f4 = f2 / f3;
        float f5 = 0.0f;
        for (ImageData imageData2 : list) {
            if (imageData2.getWidth() > 0 && imageData2.getHeight() > 0) {
                float width2 = imageData2.getWidth() / imageData2.getHeight();
                if (f4 < width2) {
                    width = imageData2.getWidth();
                    if (width > f2) {
                        width = f2;
                    }
                    f = width / width2;
                } else {
                    float height = imageData2.getHeight();
                    if (height > f3) {
                        height = f3;
                    }
                    float f6 = height;
                    width = width2 * height;
                    f = f6;
                }
                float f7 = f * width;
                if (f7 <= f5) {
                    break;
                }
                imageData = imageData2;
                f5 = f7;
            }
        }
        return imageData;
    }

    private void a(cc ccVar, Context context) {
        if (ccVar.getCloseIcon() != null) {
            ia.b(ccVar.getCloseIcon()).aa(context);
        }
    }

    private boolean a(Context context, ca caVar) {
        if (caVar instanceof ce) {
            return a((ce) caVar, context);
        }
        if (caVar instanceof cd) {
            return a((cd) caVar, context);
        }
        if (!(caVar instanceof cc)) {
            return false;
        }
        a((cc) caVar, context);
        return true;
    }

    private boolean a(cd cdVar, Context context) {
        ImageData closeIcon;
        ArrayList arrayList = new ArrayList();
        Point pointF = f(context);
        int i = pointF.x;
        int i2 = pointF.y;
        ImageData imageDataA = a(cdVar.getPortraitImages(), Math.min(i, i2), Math.max(i, i2));
        if (imageDataA != null) {
            arrayList.add(imageDataA);
            cdVar.setOptimalPortraitImage(imageDataA);
        }
        ImageData imageDataA2 = a(cdVar.getLandscapeImages(), Math.max(i, i2), Math.min(i, i2));
        if (imageDataA2 != null) {
            arrayList.add(imageDataA2);
            cdVar.setOptimalLandscapeImage(imageDataA2);
        }
        if ((imageDataA != null || imageDataA2 != null) && (closeIcon = cdVar.getCloseIcon()) != null) {
            arrayList.add(closeIcon);
        }
        if (arrayList.size() <= 0) {
            return false;
        }
        ia.g(arrayList).aa(context);
        if (imageDataA == null || imageDataA.getBitmap() == null) {
            return (imageDataA2 == null || imageDataA2.getBitmap() == null) ? false : true;
        }
        return true;
    }

    private boolean a(ce ceVar, Context context) {
        ArrayList arrayList = new ArrayList();
        cf<VideoData> videoBanner = ceVar.getVideoBanner();
        if (videoBanner != null) {
            if (videoBanner.getPreview() != null) {
                arrayList.add(videoBanner.getPreview());
            }
            VideoData videoData = (VideoData) videoBanner.getMediaData();
            if (videoData != null && videoData.isCacheable()) {
                String strF = dg.cM().f(videoData.getUrl(), context);
                if (strF != null) {
                    videoData.setData(strF);
                } else if (ceVar.isVideoRequired()) {
                    return false;
                }
            }
        }
        if (ceVar.getImage() != null) {
            arrayList.add(ceVar.getImage());
        }
        if (ceVar.getIcon() != null) {
            arrayList.add(ceVar.getIcon());
        }
        if (ceVar.getCloseIcon() != null) {
            arrayList.add(ceVar.getCloseIcon());
        }
        if (ceVar.getAdIcon() != null) {
            arrayList.add(ceVar.getAdIcon());
        }
        if (ceVar.getAdChoices() != null) {
            arrayList.add(ceVar.getAdChoices().getIcon());
        }
        ImageData imageDataBt = ceVar.getPromoStyleSettings().bt();
        if (imageDataBt != null) {
            arrayList.add(imageDataBt);
        }
        List<cb> interstitialAdCards = ceVar.getInterstitialAdCards();
        if (!interstitialAdCards.isEmpty()) {
            Iterator<cb> it = interstitialAdCards.iterator();
            while (it.hasNext()) {
                ImageData image = it.next().getImage();
                if (image != null) {
                    arrayList.add(image);
                }
            }
        }
        ca endCard = ceVar.getEndCard();
        if (endCard != null && !a(context, endCard)) {
            ceVar.setEndCard(null);
        }
        if (arrayList.size() <= 0) {
            return true;
        }
        ia.g(arrayList).aa(context);
        return true;
    }

    private Point f(Context context) {
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        Display defaultDisplay = windowManager != null ? windowManager.getDefaultDisplay() : null;
        Point point = new Point();
        if (defaultDisplay != null) {
            if (Build.VERSION.SDK_INT >= 17) {
                defaultDisplay.getRealSize(point);
            } else {
                defaultDisplay.getSize(point);
            }
        }
        return point;
    }

    public static q i() {
        return new q();
    }

    @Override // com.my.target.d
    public cq a(cq cqVar, a aVar, Context context) {
        ca caVarBX = cqVar.bX();
        if (caVarBX != null) {
            if (a(context, caVarBX)) {
                return cqVar;
            }
            return null;
        }
        cl clVarBQ = cqVar.bQ();
        if (clVarBQ == null || !clVarBQ.bL()) {
            return null;
        }
        return cqVar;
    }
}
