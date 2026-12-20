package com.applovin.impl.a;

import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.Utils;
import com.applovin.impl.sdk.utils.p;
import com.google.android.exoplayer2.util.MimeTypes;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public class c {
    private static final List<String> c = Arrays.asList(MimeTypes.VIDEO_MP4, MimeTypes.VIDEO_WEBM, MimeTypes.VIDEO_H263, MimeTypes.VIDEO_MATROSKA);
    private final com.applovin.impl.sdk.k b;
    private final JSONObject d;
    private final JSONObject e;
    private final com.applovin.impl.sdk.a.b f;
    protected List<p> a = new ArrayList();
    private final long g = System.currentTimeMillis();

    public c(JSONObject jSONObject, JSONObject jSONObject2, com.applovin.impl.sdk.a.b bVar, com.applovin.impl.sdk.k kVar) {
        this.b = kVar;
        this.d = jSONObject;
        this.e = jSONObject2;
        this.f = bVar;
    }

    public int a() {
        return this.a.size();
    }

    public List<p> b() {
        return this.a;
    }

    public JSONObject c() {
        return this.d;
    }

    public JSONObject d() {
        return this.e;
    }

    public com.applovin.impl.sdk.a.b e() {
        return this.f;
    }

    public long f() {
        return this.g;
    }

    public List<String> g() {
        List<String> listExplode = CollectionUtils.explode(JsonUtils.getString(this.d, "vast_preferred_video_types", null));
        return !listExplode.isEmpty() ? listExplode : c;
    }

    public int h() {
        return Utils.getVideoCompletionPercent(this.d);
    }
}
