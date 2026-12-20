package com.google.gson;

import java.lang.reflect.Type;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public interface JsonSerializer<T> {
    JsonElement serialize(T t, Type type, JsonSerializationContext jsonSerializationContext);
}
