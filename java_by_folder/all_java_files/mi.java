package com.yandex.mobile.ads.impl;

import android.media.AudioTimestamp;
import android.media.AudioTrack;
import com.google.android.exoplayer2.C;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class mi {
    private final a a;
    private int b;
    private long c;
    private long d;
    private long e;
    private long f;

    public mi(AudioTrack audioTrack) {
        if (yw.a >= 19) {
            this.a = new a(audioTrack);
            d();
        } else {
            this.a = null;
            a(3);
        }
    }

    public final boolean a(long j) {
        a aVar = this.a;
        if (aVar == null || j - this.e < this.d) {
            return false;
        }
        this.e = j;
        boolean zA = aVar.a();
        int i = this.b;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            throw new IllegalStateException();
                        }
                    } else if (zA) {
                        d();
                    }
                } else if (!zA) {
                    d();
                }
            } else if (!zA) {
                d();
            } else if (this.a.c() > this.f) {
                a(2);
            }
        } else if (zA) {
            if (this.a.b() < this.c) {
                return false;
            }
            this.f = this.a.c();
            a(1);
        } else if (j - this.c > 500000) {
            a(3);
        }
        return zA;
    }

    public final void a() {
        a(4);
    }

    public final void b() {
        if (this.b == 4) {
            d();
        }
    }

    public final boolean c() {
        return this.b == 2;
    }

    public final void d() {
        if (this.a != null) {
            a(0);
        }
    }

    public final long e() {
        a aVar = this.a;
        return aVar != null ? aVar.b() : C.TIME_UNSET;
    }

    public final long f() {
        a aVar = this.a;
        if (aVar != null) {
            return aVar.c();
        }
        return -1L;
    }

    private void a(int i) {
        this.b = i;
        if (i == 0) {
            this.e = 0L;
            this.f = -1L;
            this.c = System.nanoTime() / 1000;
            this.d = 10000L;
            return;
        }
        if (i == 1) {
            this.d = 10000L;
            return;
        }
        if (i == 2 || i == 3) {
            this.d = 10000000L;
        } else {
            if (i == 4) {
                this.d = 500000L;
                return;
            }
            throw new IllegalStateException();
        }
    }

    private static final class a {
        private final AudioTrack a;
        private final AudioTimestamp b = new AudioTimestamp();
        private long c;
        private long d;
        private long e;

        public a(AudioTrack audioTrack) {
            this.a = audioTrack;
        }

        public final boolean a() {
            boolean timestamp = this.a.getTimestamp(this.b);
            if (timestamp) {
                long j = this.b.framePosition;
                if (this.d > j) {
                    this.c++;
                }
                this.d = j;
                this.e = j + (this.c << 32);
            }
            return timestamp;
        }

        public final long b() {
            return this.b.nanoTime / 1000;
        }

        public final long c() {
            return this.e;
        }
    }
}
