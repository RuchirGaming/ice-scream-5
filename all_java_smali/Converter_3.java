package com.vungle.warren.network.converters;

import java.io.IOException;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public interface Converter<In, Out> {
    Out convert(In in) throws IOException;
}
