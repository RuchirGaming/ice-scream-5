package com.fyber.inneractive.sdk.e;

import android.view.ViewGroup;
import com.fyber.inneractive.sdk.config.enums.Orientation;
import com.fyber.inneractive.sdk.external.InneractiveAdRenderer;
import com.fyber.inneractive.sdk.external.InneractiveAdSpot;
import com.fyber.inneractive.sdk.external.InneractiveUnitController;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public interface c extends InneractiveAdRenderer {

    public interface a {
        void destroy();

        void dismissAd(boolean z);

        ViewGroup getLayout();

        boolean isCloseButtonDisplay();

        void setActivityOrientation(boolean z, Orientation orientation);

        void showAdditionalCloseButton();

        void showCloseButton(boolean z, boolean z2);

        void showCloseCountdown();

        void updateCloseCountdown(int i);

        boolean wasDismissedByUser();
    }

    public interface b {
        void a();
    }

    void a(a aVar) throws InneractiveUnitController.AdDisplayError;

    void a(b bVar);

    void c_();

    @Override // com.fyber.inneractive.sdk.external.InneractiveAdRenderer
    void destroy();

    void h();

    boolean i();

    @Override // com.fyber.inneractive.sdk.external.InneractiveAdRenderer
    void initialize(InneractiveAdSpot inneractiveAdSpot);

    void j();

    boolean l_();

    void q();
}
