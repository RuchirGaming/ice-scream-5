package com.my.target;

import com.my.target.ads.MyTargetView;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public interface as {

    public interface a {
        void aa();

        void ah();

        void ai();

        void aj();

        void onClick();

        void onLoad();

        void onNoAd(String str);
    }

    void a(MyTargetView.AdSize adSize);

    void a(a aVar);

    String ad();

    float ae();

    void destroy();

    void pause();

    void prepare();

    void resume();

    void start();

    void stop();
}
