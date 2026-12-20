package com.yandex.metrica.impl.ob;

import android.app.Activity;
import android.content.pm.ActivityInfo;
import android.os.Bundle;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class Mv implements Bw {
    private final C1657lz a;

    Mv() {
        this(new C1657lz());
    }

    @Override // com.yandex.metrica.impl.ob.Bw
    public Bundle a(Activity activity) {
        ActivityInfo activityInfoA = this.a.a(activity, activity.getComponentName(), 128);
        if (activityInfoA != null) {
            return activityInfoA.metaData;
        }
        return null;
    }

    Mv(C1657lz c1657lz) {
        this.a = c1657lz;
    }
}
