package com.vungle.warren.network;

import com.google.gson.JsonObject;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public interface VungleApi {
    Call<JsonObject> ads(String str, String str2, JsonObject jsonObject);

    Call<JsonObject> config(String str, JsonObject jsonObject);

    Call<Void> pingTPAT(String str, String str2);

    Call<JsonObject> reportAd(String str, String str2, JsonObject jsonObject);

    Call<JsonObject> reportNew(String str, String str2, Map<String, String> map);

    Call<JsonObject> ri(String str, String str2, JsonObject jsonObject);

    Call<JsonObject> sendLog(String str, String str2, JsonObject jsonObject);

    Call<JsonObject> willPlayAd(String str, String str2, JsonObject jsonObject);
}
