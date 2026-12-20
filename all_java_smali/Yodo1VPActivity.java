package com.yodo1.mas.mediation.yodo1.kit;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Bitmap;
import android.media.MediaMetadataRetriever;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.yodo1.mas.mediation.yodo1.Yodo1MasYodo1Adapter;
import com.yodo1.nohttp.NoHttp;
import com.yodo1.nohttp.RequestMethod;
import com.yodo1.nohttp.rest.CacheMode;
import com.yodo1.nohttp.rest.OnResponseListener;
import com.yodo1.nohttp.rest.Request;
import com.yodo1.nohttp.rest.RequestQueue;
import com.yodo1.nohttp.rest.Response;
import com.yodo1.sdk.kit.RR;
import com.yodo1.sdk.kit.YLog;
import java.io.IOException;

/* JADX INFO: loaded from: /content/extracted_dex/classes4.dex */
public class Yodo1VPActivity extends Activity {
    private Bitmap bm;
    private Yodo1CountDownView cdv;
    private SurfaceHolder holder;
    private ImageView img_bg;
    private ImageView imgclose;
    private MediaPlayer player;
    private RelativeLayout rel_down;
    private RelativeLayout rel_video;
    private SurfaceView surfaceView;
    int position = 0;
    private Yodo1VideoCallback callback = Yodo1VideoAds.yodo1VideoCallback;
    private boolean videoPause = false;
    private String videoPath = "";

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        int intExtra = getIntent().getIntExtra("orientation", 1);
        if (intExtra == 1) {
            setRequestedOrientation(1);
        } else {
            setRequestedOrientation(0);
        }
        getWindow().setFormat(-3);
        requestWindowFeature(1);
        getWindow().setFlags(1024, 1024);
        setContentView(RR.layout(this, "yodo1_vp_activity"));
        initView();
        this.videoPath = getCacheDir().getAbsolutePath() + "/local_video.mp4";
        loadLoaingPage(intExtra);
    }

    public void initView() {
        this.cdv = (Yodo1CountDownView) findViewById(RR.id(this, "yodo1_view_countdowm"));
        this.surfaceView = (SurfaceView) findViewById(RR.id(this, "yodo1_surfaceview_player"));
        this.rel_video = (RelativeLayout) findViewById(RR.id(this, "yodo1_rel_player"));
        this.rel_down = (RelativeLayout) findViewById(RR.id(this, "yodo1_rel_closepage"));
        this.img_bg = (ImageView) findViewById(RR.id(this, "yodo1_iv_bgimage"));
        this.imgclose = (ImageView) findViewById(RR.id(this, "yodo1_iv_close"));
        this.player = new MediaPlayer();
        this.img_bg.setOnClickListener(new View.OnClickListener() { // from class: com.yodo1.mas.mediation.yodo1.kit.Yodo1VPActivity.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                Intent intent = new Intent("android.intent.action.VIEW");
                intent.setData(Uri.parse(Yodo1MasYodo1Adapter.Yodo1_WEB_URL));
                Yodo1VPActivity.this.startActivity(intent);
                Yodo1VPActivity.this.callback.onVideoClicked();
            }
        });
        this.imgclose.setOnClickListener(new View.OnClickListener() { // from class: com.yodo1.mas.mediation.yodo1.kit.Yodo1VPActivity.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                Yodo1VPActivity.this.callback.onVideoClosed();
                Yodo1VPActivity.this.finish();
            }
        });
        this.surfaceView.setOnClickListener(new View.OnClickListener() { // from class: com.yodo1.mas.mediation.yodo1.kit.Yodo1VPActivity.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                Yodo1VPActivity.this.callback.onVideoClicked();
            }
        });
    }

    public void loadVideoView() {
        try {
            this.surfaceView.getHolder().addCallback(new MyCallBack());
            this.player.setOnPreparedListener(new MediaPlayer.OnPreparedListener() { // from class: com.yodo1.mas.mediation.yodo1.kit.Yodo1VPActivity.4
                @Override // android.media.MediaPlayer.OnPreparedListener
                public void onPrepared(MediaPlayer mediaPlayer) {
                    Yodo1VPActivity.this.player.start();
                    YLog.d("Yodo1VP  playing success ： ");
                    Yodo1VPActivity.this.callback.onVideoShow();
                }
            });
            this.player.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: com.yodo1.mas.mediation.yodo1.kit.Yodo1VPActivity.5
                @Override // android.media.MediaPlayer.OnCompletionListener
                public void onCompletion(MediaPlayer mediaPlayer) {
                    YLog.d("Yodo1VP  palying complete ： ");
                    Yodo1VPActivity.this.callback.onVideoReward();
                    Yodo1VPActivity.this.rel_video.setVisibility(8);
                    Yodo1VPActivity.this.rel_down.setVisibility(0);
                    if (Yodo1VPActivity.this.bm != null) {
                        Yodo1VPActivity.this.img_bg.setImageBitmap(Yodo1VPActivity.this.bm);
                    } else if (Yodo1VPActivity.this.getResources().getConfiguration().orientation == 1) {
                        Yodo1VPActivity.this.img_bg.setImageResource(RR.drawable(Yodo1VPActivity.this, "yodo1splash_portrait"));
                    } else {
                        Yodo1VPActivity.this.img_bg.setImageResource(RR.drawable(Yodo1VPActivity.this, "yodo1splash_landscape"));
                    }
                }
            });
            MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
            mediaMetadataRetriever.setDataSource(this.videoPath);
            String strExtractMetadata = mediaMetadataRetriever.extractMetadata(9);
            int iRound = (int) Math.round(Double.valueOf(strExtractMetadata).doubleValue() / 1000.0d);
            setCdvCountDown(iRound);
            YLog.d("Yodo1VP  cur video duration ： " + strExtractMetadata);
            YLog.d("Yodo1VP  cur video time ： " + iRound);
        } catch (Exception unused) {
        }
    }

    private void setCdvCountDown(int i) {
        this.cdv.setCountdownTime(i);
        this.cdv.startCountDown();
    }

    @Override // android.app.Activity
    protected void onResume() {
        super.onResume();
        if (this.videoPause) {
            this.videoPause = false;
            this.rel_video.setVisibility(0);
            this.rel_down.setVisibility(8);
        }
        loadVideoView();
    }

    @Override // android.app.Activity
    protected void onPause() {
        super.onPause();
        if (this.rel_video.getVisibility() == 0) {
            this.videoPause = true;
        }
        MediaPlayer mediaPlayer = this.player;
        if (mediaPlayer == null || !mediaPlayer.isPlaying()) {
            return;
        }
        try {
            this.player.pause();
            this.videoPause = true;
        } catch (Exception unused) {
        }
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        try {
            if (this.player != null) {
                if (this.player.isPlaying()) {
                    this.player.stop();
                }
                this.player.release();
                this.player.reset();
                this.player = null;
            }
        } catch (IllegalStateException unused) {
        }
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (i == 4) {
            return false;
        }
        return super.onKeyDown(i, keyEvent);
    }

    private void loadLoaingPage(int i) {
        String str = i == 1 ? "https://docs.yodo1.com/media/ad-test-resource/ad-video-landing-page-landscape.png" : "https://docs.yodo1.com/media/ad-test-resource/ad-video-landing-page-portrait.png";
        RequestQueue requestQueueNewRequestQueue = NoHttp.newRequestQueue();
        Request<Bitmap> requestCreateImageRequest = NoHttp.createImageRequest(str, RequestMethod.GET);
        OnResponseListener<Bitmap> onResponseListener = new OnResponseListener<Bitmap>() { // from class: com.yodo1.mas.mediation.yodo1.kit.Yodo1VPActivity.6
            @Override // com.yodo1.nohttp.rest.OnResponseListener
            public void onFailed(int i2, Response<Bitmap> response) {
            }

            @Override // com.yodo1.nohttp.rest.OnResponseListener
            public void onFinish(int i2) {
            }

            @Override // com.yodo1.nohttp.rest.OnResponseListener
            public void onStart(int i2) {
            }

            @Override // com.yodo1.nohttp.rest.OnResponseListener
            public void onSucceed(int i2, Response<Bitmap> response) {
                Yodo1VPActivity.this.bm = response.get();
            }
        };
        requestCreateImageRequest.setCacheMode(CacheMode.REQUEST_NETWORK_FAILED_READ_CACHE);
        requestQueueNewRequestQueue.add(1, requestCreateImageRequest, onResponseListener);
    }

    private class MyCallBack implements SurfaceHolder.Callback {
        @Override // android.view.SurfaceHolder.Callback
        public void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
        }

        private MyCallBack() {
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceCreated(SurfaceHolder surfaceHolder) {
            Uri uri = Uri.parse(Yodo1VPActivity.this.videoPath);
            Yodo1VPActivity.this.player.setDisplay(surfaceHolder);
            if (Yodo1VPActivity.this.player.isPlaying()) {
                return;
            }
            try {
                Yodo1VPActivity.this.player.reset();
                Yodo1VPActivity.this.player.setDataSource(Yodo1VPActivity.this, uri);
                Yodo1VPActivity.this.player.prepare();
                Yodo1VPActivity.this.player.seekTo(Yodo1VPActivity.this.position);
                YLog.d("Yodo1VP  start playing ： " + Yodo1VPActivity.this.position);
            } catch (IOException e) {
                e.printStackTrace();
            }
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
            if (Yodo1VPActivity.this.player.isPlaying()) {
                Yodo1VPActivity yodo1VPActivity = Yodo1VPActivity.this;
                yodo1VPActivity.position = yodo1VPActivity.player.getCurrentPosition();
                Yodo1VPActivity.this.player.stop();
                YLog.d("Yodo1VP  cur playing duration ： " + Yodo1VPActivity.this.position);
            }
        }
    }
}
