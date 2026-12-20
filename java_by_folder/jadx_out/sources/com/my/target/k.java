package com.my.target;

import android.content.Context;
import com.my.target.common.models.AudioData;
import java.util.Iterator;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class k extends d<cp> {
    private k() {
    }

    public static k h() {
        return new k();
    }

    @Override // com.my.target.d
    public cp a(cp cpVar, a aVar, Context context) {
        Iterator<cr<AudioData>> it = cpVar.bV().iterator();
        while (it.hasNext()) {
            it.next().cd();
        }
        return cpVar;
    }
}
