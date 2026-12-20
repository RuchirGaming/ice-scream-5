package com.my.target;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import com.my.target.common.models.VideoData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class he {
    private final Context context;
    private final bu mJ;
    private final ho mK;
    private boolean useExoPlayer = id.eG();

    private he(bu buVar, Context context) {
        this.mJ = buVar;
        this.context = context;
        this.mK = ho.V(context);
    }

    public static he a(bu buVar, Context context) {
        return new he(buVar, context);
    }

    public void L(boolean z) {
        this.useExoPlayer = z && id.eG();
    }

    public eh a(cf<VideoData> cfVar, fq fqVar, em.a aVar) {
        return em.a(cfVar, fqVar, aVar, this.useExoPlayer ? iu.ag(fqVar.getContext()) : it.fn());
    }

    public eq a(hv hvVar, List<cb> list, eq.a aVar) {
        eq eqVarA = ep.a(hvVar, list, aVar);
        ArrayList arrayList = new ArrayList();
        Iterator<cb> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(b(it.next(), eqVarA));
        }
        hvVar.setAdapter(new hp(arrayList, this));
        return eqVarA;
    }

    public hf a(hf.a aVar) {
        return new hg(this.mK, this.context, aVar);
    }

    public hj a(ce ceVar, View view, View view2, View view3, hj.a aVar) {
        if (ceVar.getInterstitialAdCards().isEmpty()) {
            return ceVar.getVideoBanner() != null ? new hn(view, view2, aVar, view3, this.mK, this.context) : new hm(view, view2, aVar, view3, this.mK, this.context);
        }
        return new hl(ceVar.getInterstitialAdCards().get(0).isImageOnly(), view, view2, aVar, view3, this.mK, this.context);
    }

    public ek b(cb cbVar, ek.a aVar) {
        return el.a(cbVar, aVar);
    }

    public fq eq() {
        return new fq(this.context);
    }

    public hh er() {
        return new hi(this.context);
    }

    public hv es() {
        return new hv(this.context);
    }

    public hq et() {
        return new hr(this.context, this.mJ, this.mK);
    }

    public Handler eu() {
        return new Handler(Looper.getMainLooper());
    }
}
