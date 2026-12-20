package com.inmobi.media;

import com.inmobi.commons.utils.json.Constructor;
import java.util.List;

/* JADX INFO: compiled from: ListRule.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class hs<E> extends hu<List<E>> {
    private Class<E> a;

    public hs(Constructor<List<E>> constructor, Class<E> cls) {
        super(constructor);
        this.a = cls;
    }

    public final List<E> a() {
        return (List) this.b.construct();
    }

    public final Class<E> b() {
        return this.a;
    }
}
