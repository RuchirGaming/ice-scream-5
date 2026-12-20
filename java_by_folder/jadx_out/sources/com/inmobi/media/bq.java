package com.inmobi.media;

import android.media.MediaMetadataRetriever;
import java.io.IOException;

/* JADX INFO: compiled from: NativeTimer.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class bq {
    public a a;
    public a b;

    public bq(a aVar, a aVar2) {
        this.a = aVar;
        this.b = aVar2;
    }

    /* JADX INFO: compiled from: NativeTimer.java */
    public static class a {
        private long a;
        private long b;
        private String c;
        private bl d;

        public a(long j, long j2, String str, bl blVar) {
            this.a = j;
            this.b = j2;
            this.c = str;
            this.d = blVar;
        }

        public final long a() throws IOException {
            String strB;
            long j = this.a;
            bh bhVarB = this.d.b(this.c);
            if ((bhVarB instanceof bu) && (strB = ((bu) bhVarB).b().b()) != null) {
                MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
                mediaMetadataRetriever.setDataSource(strB);
                long jIntValue = Integer.valueOf(mediaMetadataRetriever.extractMetadata(9)).intValue();
                double d = j;
                double d2 = this.b;
                Double.isNaN(d2);
                double d3 = jIntValue / 1000;
                Double.isNaN(d3);
                Double.isNaN(d);
                j = (long) (d + (((d2 * 1.0d) / 100.0d) * d3));
                mediaMetadataRetriever.release();
            }
            if (j >= 0) {
                return j;
            }
            return 0L;
        }
    }
}
