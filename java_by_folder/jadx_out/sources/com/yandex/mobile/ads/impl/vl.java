package com.yandex.mobile.ads.impl;

import android.text.Layout;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class vl extends ty {
    public final long p;
    public final long q;

    /* synthetic */ vl(long j, long j2, CharSequence charSequence, Layout.Alignment alignment, float f, int i, int i2, float f2, int i3, float f3, byte b) {
        this(j, j2, charSequence, alignment, f, i, i2, f2, i3, f3);
    }

    private vl(long j, long j2, CharSequence charSequence, Layout.Alignment alignment, float f, int i, int i2, float f2, int i3, float f3) {
        super(charSequence, alignment, f, i, i2, f2, i3, f3);
        this.p = j;
        this.q = j2;
    }

    public static class a {
        private long a;
        private long b;
        private CharSequence c;
        private int d;
        private float e;
        private int f;
        private int g;
        private float h;
        private int i;
        private float j;

        public a() {
            a();
        }

        public final void a() {
            this.a = 0L;
            this.b = 0L;
            this.c = null;
            this.d = 2;
            this.e = -3.4028235E38f;
            this.f = 1;
            this.g = 0;
            this.h = -3.4028235E38f;
            this.i = Integer.MIN_VALUE;
            this.j = 1.0f;
        }

        /* JADX WARN: Code duplicated, block: B:14:0x0022  */
        /* JADX WARN: Code duplicated, block: B:32:0x0056  */
        /* JADX WARN: Code duplicated, block: B:33:0x0058  */
        /* JADX WARN: Code duplicated, block: B:54:0x00b3  */
        /* JADX WARN: Code duplicated, block: B:56:0x00b9  */
        public final vl b() {
            Layout.Alignment alignment;
            int i;
            float f = this.e;
            int i2 = this.f;
            float f2 = 0.0f;
            if (f != -3.4028235E38f && i2 == 0 && (f < 0.0f || f > 1.0f)) {
                f = 1.0f;
            } else if (f == -3.4028235E38f) {
                if (i2 == 0) {
                    f = 1.0f;
                } else {
                    f = -3.4028235E38f;
                }
            }
            this.e = f;
            if (this.h == -3.4028235E38f) {
                int i3 = this.d;
                if (i3 != 4) {
                    f2 = i3 != 5 ? 0.5f : 1.0f;
                }
                this.h = f2;
            }
            if (this.i == Integer.MIN_VALUE) {
                int i4 = this.d;
                if (i4 == 1) {
                    i = 0;
                } else if (i4 == 3) {
                    i = 2;
                } else if (i4 == 4) {
                    i = 0;
                } else if (i4 != 5) {
                    i = 1;
                } else {
                    i = 2;
                }
                this.i = i;
            }
            float f3 = this.j;
            int i5 = this.i;
            float f4 = this.h;
            if (i5 == 0) {
                f4 = 1.0f - f4;
            } else if (i5 == 1) {
                f4 = f4 <= 0.5f ? f4 * 2.0f : (1.0f - f4) * 2.0f;
            } else if (i5 != 2) {
                throw new IllegalStateException(String.valueOf(i5));
            }
            this.j = Math.min(f3, f4);
            long j = this.a;
            long j2 = this.b;
            CharSequence charSequence = (CharSequence) xu.b(this.c);
            int i6 = this.d;
            if (i6 == 1) {
                alignment = Layout.Alignment.ALIGN_NORMAL;
            } else if (i6 == 2) {
                alignment = Layout.Alignment.ALIGN_CENTER;
            } else if (i6 == 3) {
                alignment = Layout.Alignment.ALIGN_OPPOSITE;
            } else if (i6 == 4) {
                alignment = Layout.Alignment.ALIGN_NORMAL;
            } else if (i6 == 5) {
                alignment = Layout.Alignment.ALIGN_OPPOSITE;
            } else {
                ye.c("WebvttCueBuilder", "Unknown textAlignment: ".concat(String.valueOf(i6)));
                alignment = null;
            }
            return new vl(j, j2, charSequence, alignment, this.e, this.f, this.g, this.h, this.i, this.j, (byte) 0);
        }

        public final a a(long j) {
            this.a = j;
            return this;
        }

        public final a b(long j) {
            this.b = j;
            return this;
        }

        public final a a(CharSequence charSequence) {
            this.c = charSequence;
            return this;
        }

        public final a a(int i) {
            this.d = i;
            return this;
        }

        public final a a(float f) {
            this.e = f;
            return this;
        }

        public final a b(int i) {
            this.f = i;
            return this;
        }

        public final a c(int i) {
            this.g = i;
            return this;
        }

        public final a b(float f) {
            this.h = f;
            return this;
        }

        public final a d(int i) {
            this.i = i;
            return this;
        }

        public final a c(float f) {
            this.j = f;
            return this;
        }
    }
}
