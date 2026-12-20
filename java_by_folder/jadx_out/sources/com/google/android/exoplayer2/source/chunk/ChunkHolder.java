package com.google.android.exoplayer2.source.chunk;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class ChunkHolder {
    public Chunk chunk;
    public boolean endOfStream;

    public void clear() {
        this.chunk = null;
        this.endOfStream = false;
    }
}
