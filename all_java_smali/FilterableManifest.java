package com.google.android.exoplayer2.offline;

import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public interface FilterableManifest<T> {
    T copy(List<StreamKey> list);
}
