package com.inmobi.media;

import android.net.Uri;
import java.io.File;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: AdAssetFetcher.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class al {
    private static final String b = al.class.getSimpleName();
    at a;

    al(at atVar) {
        this.a = atVar;
    }

    static String a(aj ajVar, File file, long j, long j2) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("url", ajVar.d);
            jSONObject.put("saved_url", Uri.fromFile(file));
            jSONObject.put("size_in_bytes", file.length());
            jSONObject.put("download_started_at", j);
            jSONObject.put("download_ended_at", j2);
        } catch (JSONException e) {
            fq.a().a(new gq(e));
        }
        return jSONObject.toString().replace("\"", "\\\"");
    }

    static void a(long j, long j2, long j3) {
        try {
            ic.a().a(0L);
            ic.a().b(j2);
            ic.a().c(j3 - j);
        } catch (Exception e) {
            fq.a().a(new gq(e));
        }
    }
}
