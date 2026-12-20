package com.my.target;

import android.content.Context;
import android.view.View;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public interface ej {

    public interface a {
        void a(by byVar, View view);

        void b(by byVar, String str, Context context);

        void p();
    }

    View cZ();

    void destroy();

    void pause();

    void resume();

    void stop();
}
