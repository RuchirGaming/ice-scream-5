package com.yodo1.mas.mediation.yodo1.kit;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.yodo1.nohttp.Headers;
import com.yodo1.nohttp.RequestMethod;
import com.yodo1.nohttp.download.DownloadRequest;
import com.yodo1.nohttp.download.SimpleDownloadListener;
import com.yodo1.nohttp.download.SyncDownloadExecutor;
import com.yodo1.sdk.kit.YLog;

/* JADX INFO: loaded from: /content/extracted_dex/classes4.dex */
public class Yodo1VideoAds {
    private static final String TAG = "[Yodo1VideoAds] ";
    private static boolean isDownloading = false;
    private static boolean isVideoLoded = false;
    public static Yodo1VideoCallback yodo1VideoCallback;

    public static void setYodo1VideoCallback(Yodo1VideoCallback yodo1VideoCallback2) {
        yodo1VideoCallback = yodo1VideoCallback2;
    }

    public static void showVideoAds(Activity activity) {
        Intent intent = new Intent(activity, (Class<?>) Yodo1VPActivity.class);
        intent.putExtra("orientation", activity.getResources().getConfiguration().orientation);
        activity.startActivity(intent);
    }

    public static boolean isReady() {
        return isVideoLoded;
    }

    public static void loadYodo1Video(final Context context) {
        if (isVideoLoded) {
            YLog.d("Yodo1VideoAd  video has cached, drop this load request");
        } else {
            if (isDownloading) {
                return;
            }
            isDownloading = true;
            new Thread(new Runnable() { // from class: com.yodo1.mas.mediation.yodo1.kit.Yodo1VideoAds.1
                @Override // java.lang.Runnable
                public void run() {
                    Yodo1VideoAds.syncDownloadExecutor(new DownloadRequest(Yodo1VideoAds.getVideoUrl(context), RequestMethod.GET, context.getCacheDir().getAbsolutePath(), "local_video.mp4", true, true));
                }
            }).start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String getVideoUrl(Context context) {
        return "https://docs.yodo1.com/" + (context.getResources().getConfiguration().orientation == 1 ? "media/ad-test-resource/ad-video-portrait.mp4" : "media/ad-test-resource/ad-video-landscape.mp4");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void syncDownloadExecutor(DownloadRequest downloadRequest) {
        try {
            SyncDownloadExecutor.INSTANCE.execute(0, downloadRequest, new SimpleDownloadListener() { // from class: com.yodo1.mas.mediation.yodo1.kit.Yodo1VideoAds.2
                @Override // com.yodo1.nohttp.download.SimpleDownloadListener, com.yodo1.nohttp.download.DownloadListener
                public void onProgress(int i, int i2, long j, long j2) {
                }

                @Override // com.yodo1.nohttp.download.SimpleDownloadListener, com.yodo1.nohttp.download.DownloadListener
                public void onStart(int i, boolean z, long j, Headers headers, long j2) {
                }

                @Override // com.yodo1.nohttp.download.SimpleDownloadListener, com.yodo1.nohttp.download.DownloadListener
                public void onFinish(int i, String str) {
                    YLog.d("Yodo1VideoAd  downloaded ： " + str + "   download finish time ： " + System.currentTimeMillis());
                    boolean unused = Yodo1VideoAds.isVideoLoded = true;
                    if (Yodo1VideoAds.yodo1VideoCallback != null) {
                        Yodo1VideoAds.yodo1VideoCallback.onVideoLoaded();
                    }
                }

                @Override // com.yodo1.nohttp.download.SimpleDownloadListener, com.yodo1.nohttp.download.DownloadListener
                public void onCancel(int i) {
                    super.onCancel(i);
                    boolean unused = Yodo1VideoAds.isDownloading = false;
                }

                @Override // com.yodo1.nohttp.download.SimpleDownloadListener, com.yodo1.nohttp.download.DownloadListener
                public void onDownloadError(int i, Exception exc) {
                    super.onDownloadError(i, exc);
                    boolean unused = Yodo1VideoAds.isDownloading = false;
                    if (Yodo1VideoAds.yodo1VideoCallback != null) {
                        Yodo1VideoAds.yodo1VideoCallback.onVideoLoadFailed();
                    }
                }
            });
        } catch (Exception e) {
            YLog.d(TAG + e.getMessage());
        }
    }
}
