package com.bytedance.sdk.openadsdk.core.video.e;

import android.graphics.Bitmap;
import android.media.MediaMetadataRetriever;
import android.os.AsyncTask;
import com.bytedance.sdk.openadsdk.utils.q;
import java.util.HashMap;

/* JADX INFO: compiled from: MediaUtils.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public class b {

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.video.e.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MediaUtils.java */
    public interface InterfaceC0063b {
        void a(Bitmap bitmap);
    }

    public static void a(long j, String str, InterfaceC0063b interfaceC0063b) {
        new a(interfaceC0063b, j).execute(str);
    }

    /* JADX INFO: compiled from: MediaUtils.java */
    public static class a extends AsyncTask<String, Integer, Bitmap> {
        private InterfaceC0063b a;
        private long b;

        public a(InterfaceC0063b interfaceC0063b, long j) {
            this.b = 0L;
            this.a = interfaceC0063b;
            this.b = j;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Bitmap doInBackground(String... strArr) {
            Bitmap frameAtTime = null;
            try {
                MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
                String str = strArr[0];
                if (str.startsWith("http")) {
                    mediaMetadataRetriever.setDataSource(str, new HashMap());
                } else {
                    mediaMetadataRetriever.setDataSource(str);
                }
                frameAtTime = mediaMetadataRetriever.getFrameAtTime(this.b * 1000, 3);
                mediaMetadataRetriever.release();
                return frameAtTime;
            } catch (Throwable th) {
                q.c("MediaUtils", "MediaUtils doInBackground : ", th);
                return frameAtTime;
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onPostExecute(Bitmap bitmap) {
            super.onPostExecute(bitmap);
            InterfaceC0063b interfaceC0063b = this.a;
            if (interfaceC0063b != null) {
                interfaceC0063b.a(bitmap);
            }
        }
    }
}
