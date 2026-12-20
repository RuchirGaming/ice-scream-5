package com.my.target;

import android.content.Context;
import com.my.target.common.models.VideoData;
import java.util.Iterator;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class h extends d<co> {
    private h() {
    }

    public static h g() {
        return new h();
    }

    @Override // com.my.target.d
    public co a(co coVar, a aVar, Context context) {
        Iterator<cr<VideoData>> it = coVar.bS().iterator();
        while (it.hasNext()) {
            it.next().cd();
        }
        return coVar;
    }
}
