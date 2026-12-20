package com.inmobi.media;

import android.app.Activity;
import android.view.View;
import java.util.Map;

/* JADX INFO: compiled from: AdContainer.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public interface h {

    /* JADX INFO: compiled from: AdContainer.java */
    public interface a {
        void a();

        void a(Object obj);

        void b(Object obj);
    }

    void a();

    void a(byte b, Map<String, String> map);

    void a(String str);

    void b();

    boolean c();

    void d();

    void destroy();

    void e();

    void f();

    ez getAdConfig();

    Object getDataModel();

    a getFullScreenEventsListener();

    String getMarkupType();

    byte getPlacementType();

    View getVideoContainerView();

    dd getViewableAd();

    void setFullScreenActivityContext(Activity activity);
}
