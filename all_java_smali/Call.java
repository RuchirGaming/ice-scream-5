package com.vungle.warren.network;

import java.io.IOException;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public interface Call<T> {
    void enqueue(Callback<T> callback);

    Response<T> execute() throws IOException;
}
