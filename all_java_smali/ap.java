package com.my.target;

import android.content.Context;
import com.my.target.ads.Reward;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public interface ap {

    public interface a {
        void onClick();

        void onDismiss();

        void onDisplay();

        void onLoad();

        void onNoAd(String str);

        void onVideoCompleted();
    }

    public interface b {
        void onReward(Reward reward);
    }

    void a(b bVar);

    String ad();

    float ae();

    void destroy();

    void dismiss();

    void o(Context context);
}
