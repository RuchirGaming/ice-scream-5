package com.yandex.mobile.ads.video;

import android.content.Context;
import com.yandex.mobile.ads.impl.asz;
import com.yandex.mobile.ads.impl.ata;
import com.yandex.mobile.ads.impl.ate;
import com.yandex.mobile.ads.video.models.vmap.Vmap;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class VmapLoader {
    private final asz a;
    private final ate b = new ate();

    public static abstract class OnVmapLoadedListener {
        public abstract void onVmapFailedToLoad(VmapError vmapError);

        public abstract void onVmapLoaded(Vmap vmap);
    }

    public VmapLoader(Context context) {
        this.a = new asz(context);
    }

    public final void cancelLoading() {
        this.a.a();
        this.b.a();
    }

    public final void loadVmap(Context context, VmapRequestConfiguration vmapRequestConfiguration) {
        this.a.a(context, new ata.a("v1", vmapRequestConfiguration.getCategoryId(), vmapRequestConfiguration.getPageId()).a(), this.b);
    }

    public final void setOnVmapLoadedListener(OnVmapLoadedListener onVmapLoadedListener) {
        this.b.a(onVmapLoadedListener);
    }
}
