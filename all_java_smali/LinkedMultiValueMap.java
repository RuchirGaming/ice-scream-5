package com.yodo1.nohttp.tools;

import java.util.LinkedHashMap;

/* JADX INFO: loaded from: /content/extracted_dex/classes4.dex */
public class LinkedMultiValueMap<K, V> extends BasicMultiValueMap<K, V> {
    public LinkedMultiValueMap() {
        super(new LinkedHashMap());
    }
}
