package com.facebook.ads.redexgen.X;

import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.45, reason: invalid class name */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class AnonymousClass45 {
    public static String[] A01 = {"1CU3iw4Trc3qggngkxP7P26jEGLrLZaR", "qcH7HKgKdAybLTWn0rmK7JyCE0S9C8rn", "oNJ0dA1Zpt4CixMfeWT18n5RxX88Y0E3", "FZ8N3xW3PfzdZjJWrErZ2QIuE13XuJtD", "DvPOKoiXqOiYMgjx6IqCziqOSBLzEcJY", "MpMZeZ7xc490HXAXJonG5r1KTyiIoUHH", "NGMd8PbmdSzgSLgNcWdVjgLa", "jY1Ixh6DMe9BpV8yAbg842YJP45AQ2Eb"};
    public final AnonymousClass44 A00;

    public AnonymousClass45(AnonymousClass44 anonymousClass44) {
        this.A00 = anonymousClass44;
    }

    private int A00(List<C02963h> list) {
        boolean z = false;
        for (int size = list.size() - 1; size >= 0; size--) {
            if (list.get(size).A00 == 8) {
                if (z) {
                    return size;
                }
            } else {
                z = true;
            }
        }
        return -1;
    }

    private void A01(List<C02963h> list, int i, int i2) {
        C02963h c02963h = list.get(i);
        C02963h nextOp = list.get(i2);
        int i3 = nextOp.A00;
        if (i3 != 1) {
            if (i3 == 2) {
                A03(list, i, c02963h, i2, nextOp);
                return;
            } else {
                if (i3 == 4) {
                    A04(list, i, c02963h, i2, nextOp);
                    return;
                }
                return;
            }
        }
        String[] strArr = A01;
        if (strArr[1].charAt(7) == strArr[5].charAt(7)) {
            throw new RuntimeException();
        }
        String[] strArr2 = A01;
        strArr2[0] = "aUQhN9RPINWHdtDS2haQB24BMlUHbr4B";
        strArr2[7] = "XOFwSchhjWWz78nEYYkf12AsjhBhdKRi";
        A02(list, i, c02963h, i2, nextOp);
    }

    private void A02(List<C02963h> list, int i, C02963h c02963h, int i2, C02963h c02963h2) {
        int i3 = 0;
        if (c02963h.A01 < c02963h2.A02) {
            i3 = 0 - 1;
        }
        if (c02963h.A02 < c02963h2.A02) {
            i3++;
        }
        if (c02963h2.A02 <= c02963h.A02) {
            c02963h.A02 += c02963h2.A01;
        }
        if (c02963h2.A02 <= c02963h.A01) {
            c02963h.A01 += c02963h2.A01;
        }
        c02963h2.A02 += i3;
        list.set(i, c02963h2);
        list.set(i2, c02963h);
    }

    private final void A03(List<C02963h> list, int i, C02963h c02963h, int i2, C02963h c02963h2) {
        boolean z;
        C02963h c02963hA9c = null;
        boolean z2 = false;
        if (c02963h.A02 < c02963h.A01) {
            z = false;
            if (c02963h2.A02 == c02963h.A02 && c02963h2.A01 == c02963h.A01 - c02963h.A02) {
                z2 = true;
            }
        } else {
            z = true;
            if (c02963h2.A02 == c02963h.A01 + 1 && c02963h2.A01 == c02963h.A02 - c02963h.A01) {
                z2 = true;
            }
        }
        if (c02963h.A01 < c02963h2.A02) {
            c02963h2.A02--;
        } else if (c02963h.A01 < c02963h2.A02 + c02963h2.A01) {
            c02963h2.A01--;
            c02963h.A00 = 2;
            c02963h.A01 = 1;
            int i3 = c02963h2.A01;
            if (A01[6].length() == 11) {
                throw new RuntimeException();
            }
            String[] strArr = A01;
            strArr[2] = "8AUTweiK2qHuqKAjuAP9RAHRjtqC9cI5";
            strArr[3] = "fxjAamJyQJjVOLb9u9QxKoC9co41mLuZ";
            if (i3 == 0) {
                list.remove(i2);
                this.A00.ADN(c02963h2);
                return;
            }
            return;
        }
        if (c02963h.A02 <= c02963h2.A02) {
            c02963h2.A02++;
        } else if (c02963h.A02 < c02963h2.A02 + c02963h2.A01) {
            c02963hA9c = this.A00.A9c(2, c02963h.A02 + 1, (c02963h2.A02 + c02963h2.A01) - c02963h.A02, null);
            c02963h2.A01 = c02963h.A02 - c02963h2.A02;
        }
        if (z2) {
            list.set(i, c02963h2);
            list.remove(i2);
            this.A00.ADN(c02963h);
            return;
        }
        if (z) {
            if (c02963hA9c != null) {
                if (c02963h.A02 > c02963hA9c.A02) {
                    c02963h.A02 -= c02963hA9c.A01;
                }
                if (c02963h.A01 > c02963hA9c.A02) {
                    c02963h.A01 -= c02963hA9c.A01;
                }
            }
            if (c02963h.A02 > c02963h2.A02) {
                c02963h.A02 -= c02963h2.A01;
            }
            if (c02963h.A01 > c02963h2.A02) {
                c02963h.A01 -= c02963h2.A01;
            }
        } else {
            if (c02963hA9c != null) {
                if (c02963h.A02 >= c02963hA9c.A02) {
                    c02963h.A02 -= c02963hA9c.A01;
                }
                if (c02963h.A01 >= c02963hA9c.A02) {
                    c02963h.A01 -= c02963hA9c.A01;
                }
            }
            if (c02963h.A02 >= c02963h2.A02) {
                c02963h.A02 -= c02963h2.A01;
            }
            if (c02963h.A01 >= c02963h2.A02) {
                c02963h.A01 -= c02963h2.A01;
            }
        }
        list.set(i, c02963h2);
        String[] strArr2 = A01;
        if (strArr2[1].charAt(7) == strArr2[5].charAt(7)) {
            throw new RuntimeException();
        }
        String[] strArr3 = A01;
        strArr3[1] = "R1vl9Esi4EQuoIO0IEs3BYKA9Bp2yfIo";
        strArr3[5] = "ll7MLLjNdpT1F8Cd0W3dCYnGe1w6KT9M";
        if (c02963h.A02 != c02963h.A01) {
            list.set(i2, c02963h);
        } else {
            list.remove(i2);
        }
        if (c02963hA9c != null) {
            list.add(i, c02963hA9c);
        }
    }

    private final void A04(List<C02963h> list, int i, C02963h c02963h, int i2, C02963h c02963h2) {
        C02963h c02963hA9c = null;
        C02963h c02963hA9c2 = null;
        if (c02963h.A01 < c02963h2.A02) {
            c02963h2.A02--;
        } else if (c02963h.A01 < c02963h2.A02 + c02963h2.A01) {
            c02963h2.A01--;
            c02963hA9c = this.A00.A9c(4, c02963h.A02, 1, c02963h2.A03);
        }
        if (c02963h.A02 <= c02963h2.A02) {
            c02963h2.A02++;
        } else if (c02963h.A02 < c02963h2.A02 + c02963h2.A01) {
            int i3 = (c02963h2.A02 + c02963h2.A01) - c02963h.A02;
            c02963hA9c2 = this.A00.A9c(4, c02963h.A02 + 1, i3, c02963h2.A03);
            c02963h2.A01 -= i3;
        }
        list.set(i2, c02963h);
        if (c02963h2.A01 > 0) {
            list.set(i, c02963h2);
        } else {
            list.remove(i);
            this.A00.ADN(c02963h2);
        }
        if (c02963hA9c != null) {
            list.add(i, c02963hA9c);
        }
        if (c02963hA9c2 != null) {
            list.add(i, c02963hA9c2);
        }
    }

    public final void A05(List<C02963h> list) {
        while (true) {
            int iA00 = A00(list);
            if (iA00 != -1) {
                A01(list, iA00, iA00 + 1);
            } else {
                return;
            }
        }
    }
}
