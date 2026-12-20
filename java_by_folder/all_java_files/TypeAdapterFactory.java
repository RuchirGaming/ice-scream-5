package com.google.gson;

import com.google.gson.reflect.TypeToken;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public interface TypeAdapterFactory {
    <T> TypeAdapter<T> create(Gson gson, TypeToken<T> typeToken);
}
