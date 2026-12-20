package com.fyber.inneractive.sdk.util;

import java.nio.ByteBuffer;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class c {
    private static c a = new c();
    private Queue<ByteBuffer> b = new ConcurrentLinkedQueue();

    public static c a() {
        return a;
    }

    private c() {
        for (int i = 0; i < 2; i++) {
            this.b.offer(ByteBuffer.allocateDirect(16384));
        }
    }

    public final ByteBuffer b() {
        ByteBuffer byteBufferPoll = this.b.poll();
        return byteBufferPoll == null ? ByteBuffer.allocateDirect(16384) : byteBufferPoll;
    }

    public final void a(ByteBuffer byteBuffer) {
        this.b.offer(byteBuffer);
    }

    public static byte[] b(ByteBuffer byteBuffer) {
        return (byteBuffer == null || !byteBuffer.hasArray()) ? new byte[8192] : byteBuffer.array();
    }
}
