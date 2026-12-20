package com.yandex.metrica.impl.ob;

import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Kz implements Iz<String> {
    private final Map<String, ?> a;

    public Kz(Map<String, ?> map) {
        this.a = map;
    }

    @Override // com.yandex.metrica.impl.ob.Iz
    public Gz a(String str) {
        return this.a.containsKey(str) ? Gz.a(this, String.format("Failed to activate AppMetrica with provided apiKey ApiKey %s has already been used by another reporter.", str)) : Gz.a(this);
    }
}
