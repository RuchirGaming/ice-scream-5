package com.fyber.inneractive.sdk.b;

import android.content.Context;
import android.text.TextUtils;
import android.view.ViewGroup;
import com.fyber.inneractive.sdk.activities.InneractiveFullscreenAdActivity;
import com.fyber.inneractive.sdk.config.enums.Orientation;
import com.fyber.inneractive.sdk.external.InneractiveAdSpot;
import com.fyber.inneractive.sdk.external.InneractiveAdSpotManager;
import com.fyber.inneractive.sdk.external.InneractiveUnitController;
import com.fyber.inneractive.sdk.util.IAlog;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class b extends a implements com.fyber.inneractive.sdk.e.c.a {
    private InneractiveAdSpot a;
    private com.fyber.inneractive.sdk.e.c b;
    private Context c;

    @Override // com.fyber.inneractive.sdk.e.c.a
    public final void dismissAd(boolean z) {
    }

    @Override // com.fyber.inneractive.sdk.e.c.a
    public final ViewGroup getLayout() {
        return null;
    }

    @Override // com.fyber.inneractive.sdk.e.c.a
    public final boolean isCloseButtonDisplay() {
        return false;
    }

    @Override // com.fyber.inneractive.sdk.e.c.a
    public final void setActivityOrientation(boolean z, Orientation orientation) {
    }

    @Override // com.fyber.inneractive.sdk.e.c.a
    public final void showAdditionalCloseButton() {
    }

    @Override // com.fyber.inneractive.sdk.e.c.a
    public final void showCloseButton(boolean z, boolean z2) {
    }

    @Override // com.fyber.inneractive.sdk.e.c.a
    public final void showCloseCountdown() {
    }

    @Override // com.fyber.inneractive.sdk.e.c.a
    public final void updateCloseCountdown(int i) {
    }

    @Override // com.fyber.inneractive.sdk.e.c.a
    public final boolean wasDismissedByUser() {
        return false;
    }

    @Override // com.fyber.inneractive.sdk.b.a
    public final void a(Context context, InneractiveAdSpot inneractiveAdSpot, String str) {
        InneractiveAdSpot spot;
        this.c = context;
        if (TextUtils.isEmpty(str) || (spot = InneractiveAdSpotManager.get().getSpot(str)) == null || spot.getAdContent() == null) {
            spot = null;
        }
        this.a = spot;
        if (spot != null) {
            InneractiveUnitController selectedUnitController = spot.getSelectedUnitController();
            if (selectedUnitController instanceof InneractiveFullscreenAdActivity.FullScreenRendererProvider) {
                com.fyber.inneractive.sdk.e.c fullscreenRenderer = ((InneractiveFullscreenAdActivity.FullScreenRendererProvider) selectedUnitController).getFullscreenRenderer();
                this.b = fullscreenRenderer;
                if (fullscreenRenderer != null) {
                    fullscreenRenderer.initialize(this.a);
                    try {
                        this.b.a(this);
                    } catch (InneractiveUnitController.AdDisplayError e) {
                        IAlog.d("Interstitial Activity: %s", e.getMessage());
                    }
                }
            }
        }
    }

    @Override // com.fyber.inneractive.sdk.e.c.a
    public final void destroy() {
        this.c = null;
        InneractiveAdSpot inneractiveAdSpot = this.a;
        if (inneractiveAdSpot != null) {
            inneractiveAdSpot.destroy();
            this.a = null;
        }
        com.fyber.inneractive.sdk.e.c cVar = this.b;
        if (cVar != null) {
            cVar.destroy();
            this.b = null;
        }
    }
}
