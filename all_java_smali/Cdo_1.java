package com.my.target;

import android.content.Context;
import android.text.TextUtils;
import com.my.target.common.models.ImageData;
import com.my.target.common.models.VideoData;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.my.target.do, reason: invalid class name */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Cdo {
    private final a adConfig;
    private final Context context;
    private String fc;
    private final bp fk;
    private final dn fl;
    private boolean fm = true;

    private Cdo(bp bpVar, a aVar, Context context) {
        this.fk = bpVar;
        this.adConfig = aVar;
        this.context = context;
        this.fl = dn.b(bpVar, aVar, context);
    }

    private void b(JSONObject jSONObject, cf<VideoData> cfVar) {
        c(jSONObject, cfVar);
        Boolean boolBg = this.fk.bg();
        if (boolBg != null) {
            cfVar.setAllowClose(boolBg.booleanValue());
        }
        Boolean boolBh = this.fk.bh();
        if (boolBh != null) {
            cfVar.setAllowPause(boolBh.booleanValue());
        }
        Boolean boolBo = this.fk.bo();
        if (boolBo != null) {
            cfVar.setAllowReplay(boolBo.booleanValue());
        }
        float allowCloseDelay = this.fk.getAllowCloseDelay();
        if (allowCloseDelay >= 0.0f) {
            cfVar.setAllowCloseDelay(allowCloseDelay);
        }
    }

    public static Cdo c(bp bpVar, a aVar, Context context) {
        return new Cdo(bpVar, aVar, context);
    }

    private void c(JSONObject jSONObject, cf<VideoData> cfVar) {
        double point = this.fk.getPoint();
        if (point < 0.0d) {
            point = jSONObject.optDouble("point");
        }
        double d = -1.0d;
        if (Double.isNaN(point)) {
            point = -1.0d;
        } else if (point < 0.0d) {
            f("Bad value", "Wrong value " + point + " for point");
        }
        double pointP = this.fk.getPointP();
        if (pointP < 0.0d) {
            pointP = jSONObject.optDouble("pointP");
        }
        if (Double.isNaN(pointP)) {
            pointP = -1.0d;
        } else if (pointP < 0.0d) {
            f("Bad value", "Wrong value " + pointP + " for pointP");
        }
        if (point >= 0.0d || pointP >= 0.0d) {
            d = point;
        } else {
            pointP = 50.0d;
        }
        cfVar.setPoint((float) d);
        cfVar.setPointP((float) pointP);
    }

    private void f(String str, String str2) {
        if (this.fm) {
            dh.M(str).N(str2).v(this.adConfig.getSlotId()).P(this.fc).O(this.fk.getUrl()).v(this.context);
        }
    }

    private VideoData g(JSONObject jSONObject) {
        String strOptString = jSONObject.optString("src");
        int iOptInt = jSONObject.optInt("width");
        int iOptInt2 = jSONObject.optInt("height");
        if (!TextUtils.isEmpty(strOptString) && iOptInt > 0 && iOptInt2 > 0) {
            VideoData videoDataNewVideoData = VideoData.newVideoData(strOptString, iOptInt, iOptInt2);
            videoDataNewVideoData.setBitrate(jSONObject.optInt("bitrate"));
            if (!videoDataNewVideoData.getUrl().endsWith(VideoData.M3U8) || id.eH()) {
                return videoDataNewVideoData;
            }
            ae.a("HLS Video does not supported, add com.google.android.exoplayer:exoplayer-hls dependency to play HLS video ");
            return null;
        }
        f("Bad value", "bad mediafile object, src = " + strOptString + ", width = " + iOptInt + ", height = " + iOptInt2);
        return null;
    }

    public boolean a(JSONObject jSONObject, cf<VideoData> cfVar) {
        VideoData videoDataChooseBest;
        VideoData videoDataG;
        this.fl.a(jSONObject, cfVar);
        this.fm = cfVar.isLogErrors();
        if ("statistics".equals(cfVar.getType())) {
            c(jSONObject, cfVar);
            return true;
        }
        this.fc = cfVar.getId();
        float duration = cfVar.getDuration();
        if (duration <= 0.0f) {
            f("Bad value", "wrong videoBanner duration " + duration);
            return false;
        }
        cfVar.setCloseActionText(jSONObject.optString("closeActionText", "Close"));
        cfVar.setReplayActionText(jSONObject.optString("replayActionText", cfVar.getReplayActionText()));
        cfVar.setCloseDelayActionText(jSONObject.optString("closeDelayActionText", cfVar.getCloseDelayActionText()));
        cfVar.setAllowReplay(jSONObject.optBoolean("allowReplay", cfVar.isAllowReplay()));
        cfVar.setAutoMute(jSONObject.optBoolean("automute", cfVar.isAutoMute()));
        cfVar.setAllowClose(jSONObject.optBoolean("allowClose", cfVar.isAllowClose()));
        cfVar.setAllowCloseDelay((float) jSONObject.optDouble("allowCloseDelay", 0.0d));
        cfVar.setShowPlayerControls(jSONObject.optBoolean("showPlayerControls", cfVar.isShowPlayerControls()));
        cfVar.setAutoPlay(jSONObject.optBoolean("autoplay", cfVar.isAutoPlay()));
        cfVar.setHasCtaButton(jSONObject.optBoolean("hasCtaButton", cfVar.isHasCtaButton()));
        cfVar.setAllowPause(jSONObject.optBoolean("hasPause", cfVar.isAllowPause()));
        String strOptString = jSONObject.optString("previewLink");
        if (!TextUtils.isEmpty(strOptString)) {
            cfVar.setPreview(ImageData.newImageData(strOptString, jSONObject.optInt("previewWidth"), jSONObject.optInt("previewHeight")));
        }
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("mediafiles");
        if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() == 0) {
            ae.a("mediafiles array is empty");
            f("Required field", "unable to find mediaFiles in MediaBanner");
            return false;
        }
        b(jSONObject, cfVar);
        ArrayList arrayList = new ArrayList();
        int length = jSONArrayOptJSONArray.length();
        for (int i = 0; i < length; i++) {
            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
            if (jSONObjectOptJSONObject != null && (videoDataG = g(jSONObjectOptJSONObject)) != null) {
                arrayList.add(videoDataG);
            }
        }
        if (arrayList.size() <= 0 || (videoDataChooseBest = VideoData.chooseBest(arrayList, this.adConfig.getVideoQuality())) == null) {
            return false;
        }
        cfVar.setMediaData(videoDataChooseBest);
        return true;
    }
}
