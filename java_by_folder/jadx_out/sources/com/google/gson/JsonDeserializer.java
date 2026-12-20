package com.google.gson;

import java.lang.reflect.Type;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public interface JsonDeserializer<T> {
    T deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) throws JsonParseException;
}
