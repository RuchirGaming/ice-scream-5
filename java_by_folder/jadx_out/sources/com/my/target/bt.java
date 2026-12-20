package com.my.target;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public abstract class bt<T> {
    protected int height;
    private T t;
    protected final String url;
    protected int width;

    protected bt(String str) {
        this.url = str;
    }

    public T getData() {
        return this.t;
    }

    public int getHeight() {
        return this.height;
    }

    public String getUrl() {
        return this.url;
    }

    public int getWidth() {
        return this.width;
    }

    public void setData(T t) {
        this.t = t;
    }

    public void setHeight(int i) {
        this.height = i;
    }

    public void setWidth(int i) {
        this.width = i;
    }
}
