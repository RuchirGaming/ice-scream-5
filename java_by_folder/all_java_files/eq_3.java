package com.inmobi.media;

import com.inmobi.ads.viewsv2.NativeRecyclerViewAdapter;

/* JADX INFO: compiled from: NativeScrollableDataSourceFactory.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class eq {
    public static ep a(byte b, bl blVar, el elVar) {
        if (b == 0) {
            return new ej(blVar, elVar);
        }
        if (b != 1) {
            return null;
        }
        try {
            return new NativeRecyclerViewAdapter(blVar, elVar);
        } catch (NoClassDefFoundError e) {
            ha.a((byte) 1, "InMobi", "Error rendering ad! RecyclerView not found. Please check if the recyclerview support library was included");
            fq.a().a(new gq(e));
            return null;
        }
    }
}
