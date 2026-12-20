package com.facebook.ads.redexgen.X;

import androidx.annotation.Nullable;
import com.yodo1.android.ops.constants.Yodo1ErrorCode;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.6a, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class C03666a {
    public Map<Integer, InterfaceC03766k> A00;
    public final C1133aO A01;
    public final C1112a3 A02;
    public final C1105Zw A03;
    public final C03686c A04;
    public final C1091Zi A05;
    public final C1086Zd A06;
    public final ZC A07;
    public final Z3 A08;
    public final C1080Yx A09;
    public final C1075Ys A0A;
    public final C1070Yn A0B;
    public final C1067Yk A0C;
    public final YQ A0D;
    public final YM A0E;
    public final YJ A0F;
    public final YD A0G;
    public final C1053Xw A0H;
    public final C1049Xs A0I;
    public final C1044Xn A0J;
    public final C1042Xl A0K;

    public C03666a(C03686c c03686c) {
        this.A00 = new HashMap();
        this.A04 = c03686c;
        this.A05 = this.A04.A03();
        this.A03 = this.A04.A02();
        this.A08 = this.A04.A07();
        this.A0D = this.A04.A0D();
        this.A07 = this.A04.A05();
        this.A01 = this.A04.A00();
        this.A0J = this.A04.A0L();
        this.A02 = this.A04.A01();
        this.A0K = this.A04.A0M();
        this.A06 = this.A04.A04();
        this.A0A = this.A04.A0A();
        this.A0E = this.A04.A0E();
        this.A0G = this.A04.A0H();
        this.A0I = this.A04.A0K();
        this.A0B = this.A04.A0B();
        this.A09 = this.A04.A09();
        this.A0H = this.A04.A0J();
        this.A0C = this.A04.A0C();
        this.A0F = this.A04.A0F();
        this.A00 = new HashMap();
    }

    private void A00() {
        this.A00.put(10001, this.A0C.A0G());
        this.A00.put(10050, this.A05.A0O());
        this.A00.put(10051, this.A05.A0G());
        this.A00.put(10052, this.A05.A0M());
        this.A00.put(10053, this.A05.A0Q());
        this.A00.put(10054, this.A05.A0K());
        this.A00.put(10055, this.A05.A0S());
        this.A00.put(10056, this.A05.A0I());
        this.A00.put(10057, this.A05.A0H());
        this.A00.put(10058, this.A05.A0N());
        this.A00.put(10059, this.A05.A0J());
        this.A00.put(10060, this.A05.A0P());
        this.A00.put(10061, this.A05.A0R());
        this.A00.put(10062, this.A05.A0L());
        this.A00.put(10930, this.A03.A0H());
        this.A00.put(10931, this.A03.A0I());
        this.A00.put(10932, this.A03.A0J());
        this.A00.put(10934, this.A03.A0G());
        this.A00.put(10100, this.A08.A0J());
        this.A00.put(Integer.valueOf(Yodo1ErrorCode.ERRORCODE_DATAFORMAT_ERROR), this.A08.A0H());
        this.A00.put(Integer.valueOf(Yodo1ErrorCode.ERRORCODE_CANCEL), this.A08.A0I());
        this.A00.put(Integer.valueOf(Yodo1ErrorCode.ERRORCODE_CONNECT_FAILED), this.A08.A0K());
        this.A00.put(10105, this.A08.A0G());
        this.A00.put(10200, this.A0D.A0K());
        this.A00.put(10201, this.A0D.A0M());
        this.A00.put(10202, this.A0D.A0O());
        this.A00.put(10203, this.A0D.A0P());
        this.A00.put(10204, this.A0D.A0N());
        this.A00.put(10205, this.A0D.A0J());
        this.A00.put(10206, this.A0D.A0H());
        this.A00.put(10207, this.A0D.A0G());
        this.A00.put(10208, this.A0D.A0I());
        this.A00.put(10209, this.A0D.A0X());
        this.A00.put(10210, this.A0D.A0W());
        this.A00.put(10211, this.A0D.A0Y());
        this.A00.put(10212, this.A0D.A0U());
        this.A00.put(10213, this.A0D.A0T());
        this.A00.put(10214, this.A0D.A0V());
        this.A00.put(10500, this.A0D.A0L());
        this.A00.put(10501, this.A0D.A0S());
        this.A00.put(10502, this.A0D.A0R());
        this.A00.put(10503, this.A0D.A0Q());
        this.A00.put(10250, this.A07.A0e());
        this.A00.put(10600, this.A07.A0G());
        this.A00.put(10601, this.A07.A0H());
        this.A00.put(10602, this.A07.A0I());
        this.A00.put(10603, this.A07.A0J());
        this.A00.put(10604, this.A07.A0K());
        this.A00.put(10605, this.A07.A0L());
        this.A00.put(10606, this.A07.A0M());
        this.A00.put(10607, this.A07.A0N());
        this.A00.put(10608, this.A07.A0O());
        this.A00.put(10609, this.A07.A0P());
        this.A00.put(10610, this.A07.A0Q());
        this.A00.put(10611, this.A07.A0R());
        this.A00.put(10612, this.A07.A0S());
        this.A00.put(10613, this.A07.A0T());
        this.A00.put(10614, this.A07.A0U());
        this.A00.put(10615, this.A07.A0V());
        this.A00.put(10616, this.A07.A0W());
        this.A00.put(10617, this.A07.A0X());
        this.A00.put(10618, this.A07.A0Y());
        this.A00.put(10654, this.A07.A0Z());
        this.A00.put(10650, this.A07.A0a());
        this.A00.put(10651, this.A07.A0b());
        this.A00.put(10652, this.A07.A0c());
        this.A00.put(10653, this.A07.A0d());
        this.A00.put(10700, this.A0J.A0G());
        this.A00.put(10701, this.A0J.A0H());
        this.A00.put(10702, this.A0J.A0I());
        this.A00.put(10703, this.A0J.A0J());
        this.A00.put(10880, this.A01.A0N());
        this.A00.put(10881, this.A01.A0L());
        this.A00.put(10882, this.A01.A0I());
        this.A00.put(10883, this.A01.A0J());
        this.A00.put(10884, this.A01.A0K());
        this.A00.put(10885, this.A01.A0M());
        this.A00.put(10886, this.A01.A0G());
        this.A00.put(10887, this.A01.A0H());
        this.A00.put(10888, this.A01.A0O());
        this.A00.put(10889, this.A01.A0P());
        this.A00.put(10890, this.A01.A0Q());
        this.A00.put(10900, this.A02.A0M());
        this.A00.put(10901, this.A02.A0N());
        this.A00.put(10902, this.A02.A0S());
        this.A00.put(10903, this.A02.A0R());
        this.A00.put(10904, this.A02.A0K());
        this.A00.put(10905, this.A02.A0O());
        this.A00.put(10906, this.A02.A0Q());
        this.A00.put(10907, this.A02.A0L());
        this.A00.put(10908, this.A02.A0P());
        this.A00.put(10909, this.A02.A0T());
        this.A00.put(10910, this.A02.A0U());
        this.A00.put(10911, this.A02.A0J());
        this.A00.put(Integer.valueOf(Yodo1ErrorCode.YODO1_ERRORCODE_IMAGE_TOO_LARGE), this.A02.A0V());
        this.A00.put(Integer.valueOf(Yodo1ErrorCode.YODO1_ERRORCODE_SNS_UNAUTHORIZED), this.A02.A0W());
        this.A00.put(10005, this.A02.A0X());
        this.A00.put(10006, this.A02.A0H());
        this.A00.put(10007, this.A02.A0Y());
        this.A00.put(10010, this.A02.A0I());
        this.A00.put(10950, this.A0K.A0G());
        this.A00.put(10970, this.A06.A0G());
        this.A00.put(10971, this.A06.A0H());
        this.A00.put(10972, this.A06.A0I());
        this.A00.put(10980, this.A0A.A0G());
        this.A00.put(10981, this.A0A.A0H());
        this.A00.put(10982, this.A0A.A0I());
        this.A00.put(10983, this.A0A.A0J());
        this.A00.put(10990, this.A0E.A0H());
        this.A00.put(10991, this.A0E.A0G());
        this.A00.put(10992, this.A0E.A0I());
        this.A00.put(11010, this.A0G.A0G());
        this.A00.put(11011, this.A0G.A0H());
        this.A00.put(11020, this.A0I.A0H());
        this.A00.put(11021, this.A0I.A0I());
        this.A00.put(11022, this.A0I.A0G());
        this.A00.put(11030, this.A0B.A0H());
        this.A00.put(11031, this.A0B.A0G());
        this.A00.put(11032, this.A0B.A0I());
        this.A00.put(11033, this.A0B.A0J());
        this.A00.put(11040, this.A09.A0G());
        this.A00.put(11041, this.A09.A0H());
        this.A00.put(11050, this.A0H.A0H());
        this.A00.put(11051, this.A0H.A0S());
        this.A00.put(11052, this.A0H.A0L());
        this.A00.put(11053, this.A0H.A0K());
        this.A00.put(11054, this.A0H.A0I());
        this.A00.put(11055, this.A0H.A0J());
        this.A00.put(11056, this.A0H.A0O());
        this.A00.put(11057, this.A0H.A0P());
        this.A00.put(11058, this.A0H.A0M());
        this.A00.put(11059, this.A0H.A0N());
        this.A00.put(11060, this.A0H.A0Q());
        this.A00.put(11062, this.A0H.A0G());
        this.A00.put(11061, this.A0H.A0R());
        this.A00.put(11000, this.A0F.A0G());
        this.A00.put(37263, this.A02.A0G());
    }

    @Nullable
    public final InterfaceC03766k A01(int i, List<C03756j> list) {
        if (i == 10300) {
            return this.A04.A06().A0G(list);
        }
        if (i == 10920) {
            return this.A03.A0K(list);
        }
        if (i == 10940) {
            return this.A04.A0I().A0G(list);
        }
        if (i != 10941) {
            switch (i) {
                case 10943:
                    return this.A04.A0G().A0G(list, EnumC03726g.A03);
                case 10944:
                    return this.A04.A0G().A0G(list, EnumC03726g.A04);
                case 10945:
                    return this.A04.A0G().A0G(list, EnumC03726g.A05);
                default:
                    return null;
            }
        }
        return this.A04.A08().A0G(list);
    }

    public final Map<Integer, InterfaceC03766k> A02() {
        A00();
        return Collections.unmodifiableMap(this.A00);
    }
}
