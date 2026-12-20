package com.yandex.mobile.ads.impl;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.util.Pair;
import com.google.android.exoplayer2.C;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class lc implements Handler.Callback, kx.a, lo.a, tj.a, tk.b, vy.a {
    private int A;
    private boolean B;
    private boolean C;
    private int D;
    private d E;
    private long F;
    private int G;
    private boolean H;
    private final lp[] a;
    private final lq[] b;
    private final vy c;
    private final vz d;
    private final lg e;
    private final wd f;
    private final yd g;
    private final HandlerThread h;
    private final Handler i;
    private final lv.b j;
    private final lv.a k;
    private final long l;
    private final boolean m;
    private final kx n;
    private final ArrayList<b> p;
    private final xw q;
    private ll t;
    private tk u;
    private lp[] v;
    private boolean w;
    private boolean x;
    private boolean y;
    private boolean z;
    private final lj r = new lj();
    private lt s = lt.e;
    private final c o = new c(0);

    @Override // com.yandex.mobile.ads.impl.ts.a
    public final /* synthetic */ void a(ts tsVar) {
        this.g.a(10, (tj) tsVar).sendToTarget();
    }

    public lc(lp[] lpVarArr, vy vyVar, vz vzVar, lg lgVar, wd wdVar, boolean z, int i, boolean z2, Handler handler, xw xwVar) {
        this.a = lpVarArr;
        this.c = vyVar;
        this.d = vzVar;
        this.e = lgVar;
        this.f = wdVar;
        this.x = z;
        this.A = i;
        this.B = z2;
        this.i = handler;
        this.q = xwVar;
        this.l = lgVar.e();
        this.m = lgVar.f();
        this.t = ll.a(C.TIME_UNSET, vzVar);
        this.b = new lq[lpVarArr.length];
        for (int i2 = 0; i2 < lpVarArr.length; i2++) {
            lpVarArr[i2].a(i2);
            this.b[i2] = lpVarArr[i2].b();
        }
        this.n = new kx(this, xwVar);
        this.p = new ArrayList<>();
        this.v = new lp[0];
        this.j = new lv.b();
        this.k = new lv.a();
        vyVar.a(this, wdVar);
        HandlerThread handlerThread = new HandlerThread("ExoPlayerImplInternal:Handler", -16);
        this.h = handlerThread;
        handlerThread.start();
        this.g = xwVar.a(this.h.getLooper(), this);
        this.H = true;
    }

    public final void a(tk tkVar) {
        this.g.a(0, 1, 1, tkVar).sendToTarget();
    }

    public final void a(boolean z) {
        this.g.a(z ? 1 : 0).sendToTarget();
    }

    @Override // com.yandex.mobile.ads.impl.lo.a
    public final synchronized void a(lo loVar) {
        if (!this.w && this.h.isAlive()) {
            this.g.a(15, loVar).sendToTarget();
            return;
        }
        ye.c("ExoPlayerImplInternal", "Ignoring messages sent after release.");
        loVar.a(false);
    }

    public final synchronized void a() {
        if (!this.w && this.h.isAlive()) {
            this.g.b(7);
            boolean z = false;
            while (!this.w) {
                try {
                    wait();
                } catch (InterruptedException unused) {
                    z = true;
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public final Looper b() {
        return this.h.getLooper();
    }

    @Override // com.yandex.mobile.ads.impl.tk.b
    public final void a(tk tkVar, lv lvVar) {
        this.g.a(8, new a(tkVar, lvVar)).sendToTarget();
    }

    @Override // com.yandex.mobile.ads.impl.tj.a
    public final void a(tj tjVar) {
        this.g.a(9, tjVar).sendToTarget();
    }

    @Override // com.yandex.mobile.ads.impl.kx.a
    public final void a(lm lmVar) {
        a(lmVar, false);
    }

    /* JADX WARN: Code duplicated, block: B:188:0x0400  */
    /* JADX WARN: Code duplicated, block: B:211:0x045c A[Catch: OutOfMemoryError -> 0x09b7, RuntimeException -> 0x09b9, IOException -> 0x09bb, kz -> 0x09c1, TryCatch #19 {IOException -> 0x09bb, blocks: (B:530:0x09b3, B:145:0x02c8, B:149:0x02f5, B:151:0x0301, B:153:0x030f, B:154:0x0322, B:155:0x0325, B:157:0x0338, B:159:0x0341, B:161:0x0345, B:163:0x0351, B:164:0x0356, B:186:0x03f6, B:190:0x0404, B:208:0x0451, B:210:0x0457, B:223:0x0499, B:193:0x0415, B:196:0x041e, B:198:0x0423, B:200:0x042d, B:202:0x043b, B:205:0x0449, B:206:0x044d, B:211:0x045c, B:213:0x0464, B:215:0x046a, B:217:0x0478, B:218:0x0483, B:222:0x048d, B:168:0x0372, B:170:0x0378, B:172:0x0396, B:173:0x039f, B:175:0x03a8, B:177:0x03b2, B:178:0x03b7, B:179:0x03d4, B:181:0x03ea, B:183:0x03f0, B:158:0x033d, B:236:0x04ba, B:238:0x04c1, B:246:0x04d3, B:247:0x04db, B:248:0x04f2, B:250:0x0504, B:297:0x05d6, B:299:0x05de, B:286:0x05bb, B:283:0x05b0, B:285:0x05b8, B:301:0x05e3, B:303:0x05f1, B:304:0x05f7, B:252:0x051b, B:255:0x0536, B:305:0x05f8, B:307:0x0604, B:309:0x0608, B:311:0x0615, B:313:0x0621, B:315:0x0650, B:316:0x0657, B:317:0x065b, B:319:0x065f, B:321:0x066c, B:323:0x0674, B:325:0x067a, B:328:0x0681, B:330:0x0686, B:332:0x0690, B:334:0x0696, B:336:0x069c, B:337:0x069f, B:338:0x06a2, B:340:0x06a8, B:342:0x06b0, B:344:0x06cd, B:346:0x06d2, B:348:0x06d7, B:350:0x06e1, B:352:0x06e7, B:356:0x06ff, B:358:0x0709, B:361:0x0711, B:362:0x0721, B:363:0x0724, B:365:0x0728, B:367:0x072c, B:369:0x0734, B:371:0x073a, B:373:0x0742, B:375:0x0748, B:381:0x0759, B:382:0x075c, B:384:0x076a, B:385:0x076d, B:389:0x0793, B:320:0x0669, B:390:0x079d, B:392:0x07a4, B:395:0x07ad, B:397:0x07b7, B:398:0x07bc, B:400:0x07ca, B:401:0x07e1, B:403:0x07e6, B:405:0x07f0, B:407:0x07f7, B:411:0x0800, B:416:0x080f, B:418:0x0815, B:424:0x0822, B:426:0x0828, B:436:0x083b, B:438:0x0840, B:440:0x084c, B:442:0x0852, B:446:0x085f, B:448:0x0867, B:450:0x086d, B:484:0x08ee, B:486:0x08f5, B:488:0x08fb, B:489:0x0903, B:491:0x0907, B:495:0x0915, B:502:0x0930, B:493:0x090e, B:496:0x0919, B:498:0x091e, B:500:0x0925, B:501:0x092b, B:451:0x0876, B:453:0x087d, B:455:0x0882, B:472:0x08c2, B:474:0x08ca, B:457:0x0889, B:460:0x0891, B:462:0x089d, B:467:0x08a8, B:475:0x08ce, B:477:0x08d5, B:479:0x08da, B:483:0x08e3, B:439:0x0845, B:503:0x0935, B:504:0x093c, B:510:0x0948, B:512:0x094c, B:513:0x0953, B:515:0x095a, B:516:0x0964, B:518:0x096b, B:521:0x0977, B:525:0x0985, B:529:0x098c), top: B:582:0x0012 }] */
    /* JADX WARN: Code duplicated, block: B:213:0x0464 A[Catch: OutOfMemoryError -> 0x09b7, RuntimeException -> 0x09b9, IOException -> 0x09bb, kz -> 0x09c1, LOOP:8: B:213:0x0464->B:620:0x0464, LOOP_START, PHI: r1
      0x0464: PHI (r1v186 com.yandex.mobile.ads.impl.lh) = (r1v182 com.yandex.mobile.ads.impl.lh), (r1v187 com.yandex.mobile.ads.impl.lh) binds: [B:212:0x0462, B:620:0x0464] A[DONT_GENERATE, DONT_INLINE], TryCatch #19 {IOException -> 0x09bb, blocks: (B:530:0x09b3, B:145:0x02c8, B:149:0x02f5, B:151:0x0301, B:153:0x030f, B:154:0x0322, B:155:0x0325, B:157:0x0338, B:159:0x0341, B:161:0x0345, B:163:0x0351, B:164:0x0356, B:186:0x03f6, B:190:0x0404, B:208:0x0451, B:210:0x0457, B:223:0x0499, B:193:0x0415, B:196:0x041e, B:198:0x0423, B:200:0x042d, B:202:0x043b, B:205:0x0449, B:206:0x044d, B:211:0x045c, B:213:0x0464, B:215:0x046a, B:217:0x0478, B:218:0x0483, B:222:0x048d, B:168:0x0372, B:170:0x0378, B:172:0x0396, B:173:0x039f, B:175:0x03a8, B:177:0x03b2, B:178:0x03b7, B:179:0x03d4, B:181:0x03ea, B:183:0x03f0, B:158:0x033d, B:236:0x04ba, B:238:0x04c1, B:246:0x04d3, B:247:0x04db, B:248:0x04f2, B:250:0x0504, B:297:0x05d6, B:299:0x05de, B:286:0x05bb, B:283:0x05b0, B:285:0x05b8, B:301:0x05e3, B:303:0x05f1, B:304:0x05f7, B:252:0x051b, B:255:0x0536, B:305:0x05f8, B:307:0x0604, B:309:0x0608, B:311:0x0615, B:313:0x0621, B:315:0x0650, B:316:0x0657, B:317:0x065b, B:319:0x065f, B:321:0x066c, B:323:0x0674, B:325:0x067a, B:328:0x0681, B:330:0x0686, B:332:0x0690, B:334:0x0696, B:336:0x069c, B:337:0x069f, B:338:0x06a2, B:340:0x06a8, B:342:0x06b0, B:344:0x06cd, B:346:0x06d2, B:348:0x06d7, B:350:0x06e1, B:352:0x06e7, B:356:0x06ff, B:358:0x0709, B:361:0x0711, B:362:0x0721, B:363:0x0724, B:365:0x0728, B:367:0x072c, B:369:0x0734, B:371:0x073a, B:373:0x0742, B:375:0x0748, B:381:0x0759, B:382:0x075c, B:384:0x076a, B:385:0x076d, B:389:0x0793, B:320:0x0669, B:390:0x079d, B:392:0x07a4, B:395:0x07ad, B:397:0x07b7, B:398:0x07bc, B:400:0x07ca, B:401:0x07e1, B:403:0x07e6, B:405:0x07f0, B:407:0x07f7, B:411:0x0800, B:416:0x080f, B:418:0x0815, B:424:0x0822, B:426:0x0828, B:436:0x083b, B:438:0x0840, B:440:0x084c, B:442:0x0852, B:446:0x085f, B:448:0x0867, B:450:0x086d, B:484:0x08ee, B:486:0x08f5, B:488:0x08fb, B:489:0x0903, B:491:0x0907, B:495:0x0915, B:502:0x0930, B:493:0x090e, B:496:0x0919, B:498:0x091e, B:500:0x0925, B:501:0x092b, B:451:0x0876, B:453:0x087d, B:455:0x0882, B:472:0x08c2, B:474:0x08ca, B:457:0x0889, B:460:0x0891, B:462:0x089d, B:467:0x08a8, B:475:0x08ce, B:477:0x08d5, B:479:0x08da, B:483:0x08e3, B:439:0x0845, B:503:0x0935, B:504:0x093c, B:510:0x0948, B:512:0x094c, B:513:0x0953, B:515:0x095a, B:516:0x0964, B:518:0x096b, B:521:0x0977, B:525:0x0985, B:529:0x098c), top: B:582:0x0012 }] */
    /* JADX WARN: Code duplicated, block: B:215:0x046a A[Catch: OutOfMemoryError -> 0x09b7, RuntimeException -> 0x09b9, IOException -> 0x09bb, kz -> 0x09c1, TryCatch #19 {IOException -> 0x09bb, blocks: (B:530:0x09b3, B:145:0x02c8, B:149:0x02f5, B:151:0x0301, B:153:0x030f, B:154:0x0322, B:155:0x0325, B:157:0x0338, B:159:0x0341, B:161:0x0345, B:163:0x0351, B:164:0x0356, B:186:0x03f6, B:190:0x0404, B:208:0x0451, B:210:0x0457, B:223:0x0499, B:193:0x0415, B:196:0x041e, B:198:0x0423, B:200:0x042d, B:202:0x043b, B:205:0x0449, B:206:0x044d, B:211:0x045c, B:213:0x0464, B:215:0x046a, B:217:0x0478, B:218:0x0483, B:222:0x048d, B:168:0x0372, B:170:0x0378, B:172:0x0396, B:173:0x039f, B:175:0x03a8, B:177:0x03b2, B:178:0x03b7, B:179:0x03d4, B:181:0x03ea, B:183:0x03f0, B:158:0x033d, B:236:0x04ba, B:238:0x04c1, B:246:0x04d3, B:247:0x04db, B:248:0x04f2, B:250:0x0504, B:297:0x05d6, B:299:0x05de, B:286:0x05bb, B:283:0x05b0, B:285:0x05b8, B:301:0x05e3, B:303:0x05f1, B:304:0x05f7, B:252:0x051b, B:255:0x0536, B:305:0x05f8, B:307:0x0604, B:309:0x0608, B:311:0x0615, B:313:0x0621, B:315:0x0650, B:316:0x0657, B:317:0x065b, B:319:0x065f, B:321:0x066c, B:323:0x0674, B:325:0x067a, B:328:0x0681, B:330:0x0686, B:332:0x0690, B:334:0x0696, B:336:0x069c, B:337:0x069f, B:338:0x06a2, B:340:0x06a8, B:342:0x06b0, B:344:0x06cd, B:346:0x06d2, B:348:0x06d7, B:350:0x06e1, B:352:0x06e7, B:356:0x06ff, B:358:0x0709, B:361:0x0711, B:362:0x0721, B:363:0x0724, B:365:0x0728, B:367:0x072c, B:369:0x0734, B:371:0x073a, B:373:0x0742, B:375:0x0748, B:381:0x0759, B:382:0x075c, B:384:0x076a, B:385:0x076d, B:389:0x0793, B:320:0x0669, B:390:0x079d, B:392:0x07a4, B:395:0x07ad, B:397:0x07b7, B:398:0x07bc, B:400:0x07ca, B:401:0x07e1, B:403:0x07e6, B:405:0x07f0, B:407:0x07f7, B:411:0x0800, B:416:0x080f, B:418:0x0815, B:424:0x0822, B:426:0x0828, B:436:0x083b, B:438:0x0840, B:440:0x084c, B:442:0x0852, B:446:0x085f, B:448:0x0867, B:450:0x086d, B:484:0x08ee, B:486:0x08f5, B:488:0x08fb, B:489:0x0903, B:491:0x0907, B:495:0x0915, B:502:0x0930, B:493:0x090e, B:496:0x0919, B:498:0x091e, B:500:0x0925, B:501:0x092b, B:451:0x0876, B:453:0x087d, B:455:0x0882, B:472:0x08c2, B:474:0x08ca, B:457:0x0889, B:460:0x0891, B:462:0x089d, B:467:0x08a8, B:475:0x08ce, B:477:0x08d5, B:479:0x08da, B:483:0x08e3, B:439:0x0845, B:503:0x0935, B:504:0x093c, B:510:0x0948, B:512:0x094c, B:513:0x0953, B:515:0x095a, B:516:0x0964, B:518:0x096b, B:521:0x0977, B:525:0x0985, B:529:0x098c), top: B:582:0x0012 }] */
    /* JADX WARN: Code duplicated, block: B:220:0x0489  */
    /* JADX WARN: Code duplicated, block: B:221:0x048c  */
    /* JADX WARN: Code duplicated, block: B:294:0x05cf A[Catch: all -> 0x05e2, TRY_LEAVE, TryCatch #1 {all -> 0x05e2, blocks: (B:261:0x0550, B:263:0x0554, B:268:0x0563, B:269:0x0572, B:271:0x057c, B:273:0x0584, B:277:0x058e, B:279:0x0598, B:281:0x05a8, B:289:0x05c1, B:293:0x05cc, B:294:0x05cf), top: B:580:0x0550 }] */
    /* JADX WARN: Code duplicated, block: B:299:0x05de A[Catch: OutOfMemoryError -> 0x09b7, RuntimeException -> 0x09b9, IOException -> 0x09bb, kz -> 0x09c1, TryCatch #19 {IOException -> 0x09bb, blocks: (B:530:0x09b3, B:145:0x02c8, B:149:0x02f5, B:151:0x0301, B:153:0x030f, B:154:0x0322, B:155:0x0325, B:157:0x0338, B:159:0x0341, B:161:0x0345, B:163:0x0351, B:164:0x0356, B:186:0x03f6, B:190:0x0404, B:208:0x0451, B:210:0x0457, B:223:0x0499, B:193:0x0415, B:196:0x041e, B:198:0x0423, B:200:0x042d, B:202:0x043b, B:205:0x0449, B:206:0x044d, B:211:0x045c, B:213:0x0464, B:215:0x046a, B:217:0x0478, B:218:0x0483, B:222:0x048d, B:168:0x0372, B:170:0x0378, B:172:0x0396, B:173:0x039f, B:175:0x03a8, B:177:0x03b2, B:178:0x03b7, B:179:0x03d4, B:181:0x03ea, B:183:0x03f0, B:158:0x033d, B:236:0x04ba, B:238:0x04c1, B:246:0x04d3, B:247:0x04db, B:248:0x04f2, B:250:0x0504, B:297:0x05d6, B:299:0x05de, B:286:0x05bb, B:283:0x05b0, B:285:0x05b8, B:301:0x05e3, B:303:0x05f1, B:304:0x05f7, B:252:0x051b, B:255:0x0536, B:305:0x05f8, B:307:0x0604, B:309:0x0608, B:311:0x0615, B:313:0x0621, B:315:0x0650, B:316:0x0657, B:317:0x065b, B:319:0x065f, B:321:0x066c, B:323:0x0674, B:325:0x067a, B:328:0x0681, B:330:0x0686, B:332:0x0690, B:334:0x0696, B:336:0x069c, B:337:0x069f, B:338:0x06a2, B:340:0x06a8, B:342:0x06b0, B:344:0x06cd, B:346:0x06d2, B:348:0x06d7, B:350:0x06e1, B:352:0x06e7, B:356:0x06ff, B:358:0x0709, B:361:0x0711, B:362:0x0721, B:363:0x0724, B:365:0x0728, B:367:0x072c, B:369:0x0734, B:371:0x073a, B:373:0x0742, B:375:0x0748, B:381:0x0759, B:382:0x075c, B:384:0x076a, B:385:0x076d, B:389:0x0793, B:320:0x0669, B:390:0x079d, B:392:0x07a4, B:395:0x07ad, B:397:0x07b7, B:398:0x07bc, B:400:0x07ca, B:401:0x07e1, B:403:0x07e6, B:405:0x07f0, B:407:0x07f7, B:411:0x0800, B:416:0x080f, B:418:0x0815, B:424:0x0822, B:426:0x0828, B:436:0x083b, B:438:0x0840, B:440:0x084c, B:442:0x0852, B:446:0x085f, B:448:0x0867, B:450:0x086d, B:484:0x08ee, B:486:0x08f5, B:488:0x08fb, B:489:0x0903, B:491:0x0907, B:495:0x0915, B:502:0x0930, B:493:0x090e, B:496:0x0919, B:498:0x091e, B:500:0x0925, B:501:0x092b, B:451:0x0876, B:453:0x087d, B:455:0x0882, B:472:0x08c2, B:474:0x08ca, B:457:0x0889, B:460:0x0891, B:462:0x089d, B:467:0x08a8, B:475:0x08ce, B:477:0x08d5, B:479:0x08da, B:483:0x08e3, B:439:0x0845, B:503:0x0935, B:504:0x093c, B:510:0x0948, B:512:0x094c, B:513:0x0953, B:515:0x095a, B:516:0x0964, B:518:0x096b, B:521:0x0977, B:525:0x0985, B:529:0x098c), top: B:582:0x0012 }] */
    /* JADX WARN: Code duplicated, block: B:470:0x08bf  */
    /* JADX WARN: Code duplicated, block: B:475:0x08ce A[Catch: OutOfMemoryError -> 0x09b7, RuntimeException -> 0x09b9, IOException -> 0x09bb, kz -> 0x09c1, TryCatch #19 {IOException -> 0x09bb, blocks: (B:530:0x09b3, B:145:0x02c8, B:149:0x02f5, B:151:0x0301, B:153:0x030f, B:154:0x0322, B:155:0x0325, B:157:0x0338, B:159:0x0341, B:161:0x0345, B:163:0x0351, B:164:0x0356, B:186:0x03f6, B:190:0x0404, B:208:0x0451, B:210:0x0457, B:223:0x0499, B:193:0x0415, B:196:0x041e, B:198:0x0423, B:200:0x042d, B:202:0x043b, B:205:0x0449, B:206:0x044d, B:211:0x045c, B:213:0x0464, B:215:0x046a, B:217:0x0478, B:218:0x0483, B:222:0x048d, B:168:0x0372, B:170:0x0378, B:172:0x0396, B:173:0x039f, B:175:0x03a8, B:177:0x03b2, B:178:0x03b7, B:179:0x03d4, B:181:0x03ea, B:183:0x03f0, B:158:0x033d, B:236:0x04ba, B:238:0x04c1, B:246:0x04d3, B:247:0x04db, B:248:0x04f2, B:250:0x0504, B:297:0x05d6, B:299:0x05de, B:286:0x05bb, B:283:0x05b0, B:285:0x05b8, B:301:0x05e3, B:303:0x05f1, B:304:0x05f7, B:252:0x051b, B:255:0x0536, B:305:0x05f8, B:307:0x0604, B:309:0x0608, B:311:0x0615, B:313:0x0621, B:315:0x0650, B:316:0x0657, B:317:0x065b, B:319:0x065f, B:321:0x066c, B:323:0x0674, B:325:0x067a, B:328:0x0681, B:330:0x0686, B:332:0x0690, B:334:0x0696, B:336:0x069c, B:337:0x069f, B:338:0x06a2, B:340:0x06a8, B:342:0x06b0, B:344:0x06cd, B:346:0x06d2, B:348:0x06d7, B:350:0x06e1, B:352:0x06e7, B:356:0x06ff, B:358:0x0709, B:361:0x0711, B:362:0x0721, B:363:0x0724, B:365:0x0728, B:367:0x072c, B:369:0x0734, B:371:0x073a, B:373:0x0742, B:375:0x0748, B:381:0x0759, B:382:0x075c, B:384:0x076a, B:385:0x076d, B:389:0x0793, B:320:0x0669, B:390:0x079d, B:392:0x07a4, B:395:0x07ad, B:397:0x07b7, B:398:0x07bc, B:400:0x07ca, B:401:0x07e1, B:403:0x07e6, B:405:0x07f0, B:407:0x07f7, B:411:0x0800, B:416:0x080f, B:418:0x0815, B:424:0x0822, B:426:0x0828, B:436:0x083b, B:438:0x0840, B:440:0x084c, B:442:0x0852, B:446:0x085f, B:448:0x0867, B:450:0x086d, B:484:0x08ee, B:486:0x08f5, B:488:0x08fb, B:489:0x0903, B:491:0x0907, B:495:0x0915, B:502:0x0930, B:493:0x090e, B:496:0x0919, B:498:0x091e, B:500:0x0925, B:501:0x092b, B:451:0x0876, B:453:0x087d, B:455:0x0882, B:472:0x08c2, B:474:0x08ca, B:457:0x0889, B:460:0x0891, B:462:0x089d, B:467:0x08a8, B:475:0x08ce, B:477:0x08d5, B:479:0x08da, B:483:0x08e3, B:439:0x0845, B:503:0x0935, B:504:0x093c, B:510:0x0948, B:512:0x094c, B:513:0x0953, B:515:0x095a, B:516:0x0964, B:518:0x096b, B:521:0x0977, B:525:0x0985, B:529:0x098c), top: B:582:0x0012 }] */
    /* JADX WARN: Code duplicated, block: B:477:0x08d5 A[Catch: OutOfMemoryError -> 0x09b7, RuntimeException -> 0x09b9, IOException -> 0x09bb, kz -> 0x09c1, TryCatch #19 {IOException -> 0x09bb, blocks: (B:530:0x09b3, B:145:0x02c8, B:149:0x02f5, B:151:0x0301, B:153:0x030f, B:154:0x0322, B:155:0x0325, B:157:0x0338, B:159:0x0341, B:161:0x0345, B:163:0x0351, B:164:0x0356, B:186:0x03f6, B:190:0x0404, B:208:0x0451, B:210:0x0457, B:223:0x0499, B:193:0x0415, B:196:0x041e, B:198:0x0423, B:200:0x042d, B:202:0x043b, B:205:0x0449, B:206:0x044d, B:211:0x045c, B:213:0x0464, B:215:0x046a, B:217:0x0478, B:218:0x0483, B:222:0x048d, B:168:0x0372, B:170:0x0378, B:172:0x0396, B:173:0x039f, B:175:0x03a8, B:177:0x03b2, B:178:0x03b7, B:179:0x03d4, B:181:0x03ea, B:183:0x03f0, B:158:0x033d, B:236:0x04ba, B:238:0x04c1, B:246:0x04d3, B:247:0x04db, B:248:0x04f2, B:250:0x0504, B:297:0x05d6, B:299:0x05de, B:286:0x05bb, B:283:0x05b0, B:285:0x05b8, B:301:0x05e3, B:303:0x05f1, B:304:0x05f7, B:252:0x051b, B:255:0x0536, B:305:0x05f8, B:307:0x0604, B:309:0x0608, B:311:0x0615, B:313:0x0621, B:315:0x0650, B:316:0x0657, B:317:0x065b, B:319:0x065f, B:321:0x066c, B:323:0x0674, B:325:0x067a, B:328:0x0681, B:330:0x0686, B:332:0x0690, B:334:0x0696, B:336:0x069c, B:337:0x069f, B:338:0x06a2, B:340:0x06a8, B:342:0x06b0, B:344:0x06cd, B:346:0x06d2, B:348:0x06d7, B:350:0x06e1, B:352:0x06e7, B:356:0x06ff, B:358:0x0709, B:361:0x0711, B:362:0x0721, B:363:0x0724, B:365:0x0728, B:367:0x072c, B:369:0x0734, B:371:0x073a, B:373:0x0742, B:375:0x0748, B:381:0x0759, B:382:0x075c, B:384:0x076a, B:385:0x076d, B:389:0x0793, B:320:0x0669, B:390:0x079d, B:392:0x07a4, B:395:0x07ad, B:397:0x07b7, B:398:0x07bc, B:400:0x07ca, B:401:0x07e1, B:403:0x07e6, B:405:0x07f0, B:407:0x07f7, B:411:0x0800, B:416:0x080f, B:418:0x0815, B:424:0x0822, B:426:0x0828, B:436:0x083b, B:438:0x0840, B:440:0x084c, B:442:0x0852, B:446:0x085f, B:448:0x0867, B:450:0x086d, B:484:0x08ee, B:486:0x08f5, B:488:0x08fb, B:489:0x0903, B:491:0x0907, B:495:0x0915, B:502:0x0930, B:493:0x090e, B:496:0x0919, B:498:0x091e, B:500:0x0925, B:501:0x092b, B:451:0x0876, B:453:0x087d, B:455:0x0882, B:472:0x08c2, B:474:0x08ca, B:457:0x0889, B:460:0x0891, B:462:0x089d, B:467:0x08a8, B:475:0x08ce, B:477:0x08d5, B:479:0x08da, B:483:0x08e3, B:439:0x0845, B:503:0x0935, B:504:0x093c, B:510:0x0948, B:512:0x094c, B:513:0x0953, B:515:0x095a, B:516:0x0964, B:518:0x096b, B:521:0x0977, B:525:0x0985, B:529:0x098c), top: B:582:0x0012 }] */
    /* JADX WARN: Code duplicated, block: B:479:0x08da A[Catch: OutOfMemoryError -> 0x09b7, RuntimeException -> 0x09b9, IOException -> 0x09bb, kz -> 0x09c1, TryCatch #19 {IOException -> 0x09bb, blocks: (B:530:0x09b3, B:145:0x02c8, B:149:0x02f5, B:151:0x0301, B:153:0x030f, B:154:0x0322, B:155:0x0325, B:157:0x0338, B:159:0x0341, B:161:0x0345, B:163:0x0351, B:164:0x0356, B:186:0x03f6, B:190:0x0404, B:208:0x0451, B:210:0x0457, B:223:0x0499, B:193:0x0415, B:196:0x041e, B:198:0x0423, B:200:0x042d, B:202:0x043b, B:205:0x0449, B:206:0x044d, B:211:0x045c, B:213:0x0464, B:215:0x046a, B:217:0x0478, B:218:0x0483, B:222:0x048d, B:168:0x0372, B:170:0x0378, B:172:0x0396, B:173:0x039f, B:175:0x03a8, B:177:0x03b2, B:178:0x03b7, B:179:0x03d4, B:181:0x03ea, B:183:0x03f0, B:158:0x033d, B:236:0x04ba, B:238:0x04c1, B:246:0x04d3, B:247:0x04db, B:248:0x04f2, B:250:0x0504, B:297:0x05d6, B:299:0x05de, B:286:0x05bb, B:283:0x05b0, B:285:0x05b8, B:301:0x05e3, B:303:0x05f1, B:304:0x05f7, B:252:0x051b, B:255:0x0536, B:305:0x05f8, B:307:0x0604, B:309:0x0608, B:311:0x0615, B:313:0x0621, B:315:0x0650, B:316:0x0657, B:317:0x065b, B:319:0x065f, B:321:0x066c, B:323:0x0674, B:325:0x067a, B:328:0x0681, B:330:0x0686, B:332:0x0690, B:334:0x0696, B:336:0x069c, B:337:0x069f, B:338:0x06a2, B:340:0x06a8, B:342:0x06b0, B:344:0x06cd, B:346:0x06d2, B:348:0x06d7, B:350:0x06e1, B:352:0x06e7, B:356:0x06ff, B:358:0x0709, B:361:0x0711, B:362:0x0721, B:363:0x0724, B:365:0x0728, B:367:0x072c, B:369:0x0734, B:371:0x073a, B:373:0x0742, B:375:0x0748, B:381:0x0759, B:382:0x075c, B:384:0x076a, B:385:0x076d, B:389:0x0793, B:320:0x0669, B:390:0x079d, B:392:0x07a4, B:395:0x07ad, B:397:0x07b7, B:398:0x07bc, B:400:0x07ca, B:401:0x07e1, B:403:0x07e6, B:405:0x07f0, B:407:0x07f7, B:411:0x0800, B:416:0x080f, B:418:0x0815, B:424:0x0822, B:426:0x0828, B:436:0x083b, B:438:0x0840, B:440:0x084c, B:442:0x0852, B:446:0x085f, B:448:0x0867, B:450:0x086d, B:484:0x08ee, B:486:0x08f5, B:488:0x08fb, B:489:0x0903, B:491:0x0907, B:495:0x0915, B:502:0x0930, B:493:0x090e, B:496:0x0919, B:498:0x091e, B:500:0x0925, B:501:0x092b, B:451:0x0876, B:453:0x087d, B:455:0x0882, B:472:0x08c2, B:474:0x08ca, B:457:0x0889, B:460:0x0891, B:462:0x089d, B:467:0x08a8, B:475:0x08ce, B:477:0x08d5, B:479:0x08da, B:483:0x08e3, B:439:0x0845, B:503:0x0935, B:504:0x093c, B:510:0x0948, B:512:0x094c, B:513:0x0953, B:515:0x095a, B:516:0x0964, B:518:0x096b, B:521:0x0977, B:525:0x0985, B:529:0x098c), top: B:582:0x0012 }] */
    /* JADX WARN: Code duplicated, block: B:481:0x08e0  */
    /* JADX WARN: Code duplicated, block: B:482:0x08e1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:483:0x08e3 A[Catch: OutOfMemoryError -> 0x09b7, RuntimeException -> 0x09b9, IOException -> 0x09bb, kz -> 0x09c1, TryCatch #19 {IOException -> 0x09bb, blocks: (B:530:0x09b3, B:145:0x02c8, B:149:0x02f5, B:151:0x0301, B:153:0x030f, B:154:0x0322, B:155:0x0325, B:157:0x0338, B:159:0x0341, B:161:0x0345, B:163:0x0351, B:164:0x0356, B:186:0x03f6, B:190:0x0404, B:208:0x0451, B:210:0x0457, B:223:0x0499, B:193:0x0415, B:196:0x041e, B:198:0x0423, B:200:0x042d, B:202:0x043b, B:205:0x0449, B:206:0x044d, B:211:0x045c, B:213:0x0464, B:215:0x046a, B:217:0x0478, B:218:0x0483, B:222:0x048d, B:168:0x0372, B:170:0x0378, B:172:0x0396, B:173:0x039f, B:175:0x03a8, B:177:0x03b2, B:178:0x03b7, B:179:0x03d4, B:181:0x03ea, B:183:0x03f0, B:158:0x033d, B:236:0x04ba, B:238:0x04c1, B:246:0x04d3, B:247:0x04db, B:248:0x04f2, B:250:0x0504, B:297:0x05d6, B:299:0x05de, B:286:0x05bb, B:283:0x05b0, B:285:0x05b8, B:301:0x05e3, B:303:0x05f1, B:304:0x05f7, B:252:0x051b, B:255:0x0536, B:305:0x05f8, B:307:0x0604, B:309:0x0608, B:311:0x0615, B:313:0x0621, B:315:0x0650, B:316:0x0657, B:317:0x065b, B:319:0x065f, B:321:0x066c, B:323:0x0674, B:325:0x067a, B:328:0x0681, B:330:0x0686, B:332:0x0690, B:334:0x0696, B:336:0x069c, B:337:0x069f, B:338:0x06a2, B:340:0x06a8, B:342:0x06b0, B:344:0x06cd, B:346:0x06d2, B:348:0x06d7, B:350:0x06e1, B:352:0x06e7, B:356:0x06ff, B:358:0x0709, B:361:0x0711, B:362:0x0721, B:363:0x0724, B:365:0x0728, B:367:0x072c, B:369:0x0734, B:371:0x073a, B:373:0x0742, B:375:0x0748, B:381:0x0759, B:382:0x075c, B:384:0x076a, B:385:0x076d, B:389:0x0793, B:320:0x0669, B:390:0x079d, B:392:0x07a4, B:395:0x07ad, B:397:0x07b7, B:398:0x07bc, B:400:0x07ca, B:401:0x07e1, B:403:0x07e6, B:405:0x07f0, B:407:0x07f7, B:411:0x0800, B:416:0x080f, B:418:0x0815, B:424:0x0822, B:426:0x0828, B:436:0x083b, B:438:0x0840, B:440:0x084c, B:442:0x0852, B:446:0x085f, B:448:0x0867, B:450:0x086d, B:484:0x08ee, B:486:0x08f5, B:488:0x08fb, B:489:0x0903, B:491:0x0907, B:495:0x0915, B:502:0x0930, B:493:0x090e, B:496:0x0919, B:498:0x091e, B:500:0x0925, B:501:0x092b, B:451:0x0876, B:453:0x087d, B:455:0x0882, B:472:0x08c2, B:474:0x08ca, B:457:0x0889, B:460:0x0891, B:462:0x089d, B:467:0x08a8, B:475:0x08ce, B:477:0x08d5, B:479:0x08da, B:483:0x08e3, B:439:0x0845, B:503:0x0935, B:504:0x093c, B:510:0x0948, B:512:0x094c, B:513:0x0953, B:515:0x095a, B:516:0x0964, B:518:0x096b, B:521:0x0977, B:525:0x0985, B:529:0x098c), top: B:582:0x0012 }] */
    /* JADX WARN: Code duplicated, block: B:548:0x09d7  */
    /* JADX WARN: Code duplicated, block: B:549:0x09de  */
    /* JADX WARN: Code duplicated, block: B:559:0x0a1b  */
    /* JADX WARN: Code duplicated, block: B:560:0x0a1e  */
    /* JADX WARN: Code duplicated, block: B:562:0x0a53  */
    /* JADX WARN: Code duplicated, block: B:564:0x0a56  */
    /* JADX WARN: Code duplicated, block: B:566:0x0a59  */
    /* JADX WARN: Code duplicated, block: B:568:0x0a5c  */
    /* JADX WARN: Code duplicated, block: B:570:0x0a5f  */
    /* JADX WARN: Code duplicated, block: B:571:0x0a62  */
    /* JADX WARN: Code duplicated, block: B:573:0x0a68  */
    /* JADX WARN: Code duplicated, block: B:574:0x0a6b  */
    /* JADX WARN: Code duplicated, block: B:575:0x0a6e  */
    /* JADX WARN: Code duplicated, block: B:576:0x0a71  */
    /* JADX WARN: Code duplicated, block: B:619:0x0478 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:621:0x0464 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        String str;
        String str2;
        boolean z;
        IOException iOException;
        String str3;
        kz kzVar;
        Throwable th;
        lc lcVar;
        lc lcVar2;
        int i;
        String str4;
        String string;
        lc lcVar3;
        kz kzVarA;
        lc lcVar4;
        String str5;
        boolean z2;
        boolean z3;
        boolean zI;
        lh lhVarD;
        lh lhVarI;
        li liVarA;
        boolean z4;
        long j;
        long j2;
        tk.a aVarA;
        int i2;
        c cVar;
        long j3;
        long jA;
        tk.a aVarA2;
        long jLongValue;
        tk.a aVarA3;
        lh lhVarD2;
        long j4;
        long j5;
        boolean z5;
        final lc lcVar5 = this;
        try {
            try {
                int i3 = message.what;
                try {
                    try {
                        try {
                            try {
                                try {
                                    switch (i3) {
                                        case 0:
                                            tk tkVar = (tk) message.obj;
                                            boolean z6 = message.arg1 != 0;
                                            boolean z7 = message.arg2 != 0;
                                            lcVar5.D++;
                                            a(false, true, z6, z7, true);
                                            lcVar5.e.a();
                                            lcVar5.u = tkVar;
                                            lcVar5.a(2);
                                            tkVar.a(lcVar5, lcVar5.f.a());
                                            lcVar5.g.b(2);
                                            c();
                                            return true;
                                        case 1:
                                            str5 = "ExoPlayerImplInternal";
                                            boolean z8 = message.arg1 != 0;
                                            i3 = 0;
                                            lcVar5.y = false;
                                            lcVar5.x = z8;
                                            if (!z8) {
                                                e();
                                                f();
                                            } else if (lcVar5.t.e == 3) {
                                                d();
                                                i3 = 2;
                                                lcVar5.g.b(2);
                                            } else {
                                                i3 = 2;
                                                i3 = 2;
                                                if (lcVar5.t.e == 2) {
                                                    lcVar5.g.b(2);
                                                }
                                            }
                                            c();
                                            return true;
                                        case 2:
                                            long jB = lcVar5.q.b();
                                            if (lcVar5.u != null && lcVar5.D <= 0) {
                                                lcVar5.r.a();
                                                if (lcVar5.r.b() && (liVarA = lcVar5.r.a(lcVar5.F, lcVar5.t)) != null) {
                                                    lh lhVarA = lcVar5.r.a(lcVar5.b, lcVar5.c, lcVar5.e.d(), lcVar5.u, liVarA, lcVar5.d);
                                                    lhVarA.a.a(lcVar5, liVarA.b);
                                                    if (lcVar5.r.d() == lhVarA) {
                                                        lcVar5.a(lhVarA.c());
                                                    }
                                                    lcVar5.c(false);
                                                }
                                                if (lcVar5.z) {
                                                    lcVar5.z = o();
                                                    p();
                                                } else {
                                                    m();
                                                }
                                                lh lhVarE = lcVar5.r.e();
                                                if (lhVarE != null) {
                                                    if (lhVarE.i() == null) {
                                                        if (lhVarE.f.g) {
                                                            for (int i4 = 0; i4 < lcVar5.a.length; i4++) {
                                                                lp lpVar = lcVar5.a[i4];
                                                                tr trVar = lhVarE.c[i4];
                                                                if (trVar != null && lpVar.f() == trVar && lpVar.g()) {
                                                                    lpVar.i();
                                                                }
                                                            }
                                                        }
                                                    } else if (k() && lhVarE.i().d) {
                                                        vz vzVarK = lhVarE.k();
                                                        lh lhVarF = lcVar5.r.f();
                                                        vz vzVarK2 = lhVarF.k();
                                                        if (lhVarF.a.c() != C.TIME_UNSET) {
                                                            l();
                                                        } else {
                                                            for (int i5 = 0; i5 < lcVar5.a.length; i5++) {
                                                                lp lpVar2 = lcVar5.a[i5];
                                                                if (vzVarK.a(i5) && !lpVar2.j()) {
                                                                    vv vvVarA = vzVarK2.c.a(i5);
                                                                    boolean zA = vzVarK2.a(i5);
                                                                    boolean z9 = lcVar5.b[i5].a() == 6;
                                                                    lr lrVar = vzVarK.b[i5];
                                                                    lr lrVar2 = vzVarK2.b[i5];
                                                                    if (zA && lrVar2.equals(lrVar) && !z9) {
                                                                        lpVar2.a(a(vvVarA), lhVarF.c[i5], lhVarF.a());
                                                                    } else {
                                                                        lpVar2.i();
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                                boolean z10 = false;
                                                while (true) {
                                                    if (lcVar5.x && (lhVarD = lcVar5.r.d()) != null && (lhVarI = lhVarD.i()) != null && (lhVarD != lcVar5.r.e() || k()) && lcVar5.F >= lhVarI.c()) {
                                                        if (z10) {
                                                            c();
                                                        }
                                                        lh lhVarD3 = lcVar5.r.d();
                                                        if (lhVarD3 == lcVar5.r.e()) {
                                                            l();
                                                        }
                                                        lh lhVarG = lcVar5.r.g();
                                                        lcVar5.a(lhVarD3);
                                                        lcVar5.t = a(lhVarG.f.a, lhVarG.f.b, lhVarG.f.c);
                                                        lcVar5.o.b(lhVarD3.f.f ? 0 : 3);
                                                        f();
                                                        z10 = true;
                                                    }
                                                }
                                            }
                                            if (lcVar5.t.e == 1 || lcVar5.t.e == 4) {
                                                lcVar5.g.b();
                                            } else {
                                                lh lhVarD4 = lcVar5.r.d();
                                                if (lhVarD4 == null) {
                                                    lcVar5.a(jB, 10L);
                                                } else {
                                                    yv.a("doSomeWork");
                                                    f();
                                                    if (lhVarD4.d) {
                                                        long jElapsedRealtime = SystemClock.elapsedRealtime() * 1000;
                                                        lhVarD4.a.a(lcVar5.t.m - lcVar5.l, lcVar5.m);
                                                        z2 = true;
                                                        z3 = true;
                                                        for (int i6 = 0; i6 < lcVar5.a.length; i6++) {
                                                            lp lpVar3 = lcVar5.a[i6];
                                                            if (lpVar3.d_() != 0) {
                                                                lpVar3.a(lcVar5.F, jElapsedRealtime);
                                                                boolean z11 = z2 && lpVar3.y();
                                                                boolean z12 = lhVarD4.c[i6] != lpVar3.f();
                                                                boolean z13 = z12 || (!z12 && lhVarD4.i() != null && lpVar3.g()) || lpVar3.x() || lpVar3.y();
                                                                boolean z14 = z3 && z13;
                                                                if (!z13) {
                                                                    lpVar3.k();
                                                                }
                                                                z3 = z14;
                                                                z2 = z11;
                                                            }
                                                        }
                                                    } else {
                                                        lhVarD4.a.e_();
                                                        z2 = true;
                                                        z3 = true;
                                                    }
                                                    long j6 = lhVarD4.f.e;
                                                    if (z2 && lhVarD4.d && ((j6 == C.TIME_UNSET || j6 <= lcVar5.t.m) && lhVarD4.f.g)) {
                                                        lcVar5.a(4);
                                                        e();
                                                    } else if (lcVar5.t.e != 2) {
                                                        if (lcVar5.t.e == 3) {
                                                            if (lcVar5.v.length == 0) {
                                                                if (i()) {
                                                                    lcVar5.y = lcVar5.x;
                                                                    lcVar5.a(2);
                                                                    e();
                                                                }
                                                            } else if (!z3) {
                                                                lcVar5.y = lcVar5.x;
                                                                lcVar5.a(2);
                                                                e();
                                                            }
                                                        }
                                                    } else {
                                                        if (lcVar5.v.length == 0) {
                                                            zI = i();
                                                        } else if (z3) {
                                                            if (lcVar5.t.g) {
                                                                lh lhVarC = lcVar5.r.c();
                                                                if (!(lhVarC.d() && lhVarC.f.g) && !lcVar5.e.a(q(), lcVar5.n.d().b, lcVar5.y)) {
                                                                    zI = false;
                                                                }
                                                            }
                                                            zI = true;
                                                        } else {
                                                            zI = false;
                                                        }
                                                        if (zI) {
                                                            lcVar5.a(3);
                                                            if (lcVar5.x) {
                                                                d();
                                                            }
                                                        } else if (lcVar5.t.e == 3) {
                                                            if (lcVar5.v.length == 0) {
                                                                if (i()) {
                                                                    lcVar5.y = lcVar5.x;
                                                                    lcVar5.a(2);
                                                                    e();
                                                                }
                                                            } else if (!z3) {
                                                                lcVar5.y = lcVar5.x;
                                                                lcVar5.a(2);
                                                                e();
                                                            }
                                                        }
                                                    }
                                                    if (lcVar5.t.e == 2) {
                                                        for (lp lpVar4 : lcVar5.v) {
                                                            lpVar4.k();
                                                        }
                                                    }
                                                    if ((lcVar5.x && lcVar5.t.e == 3) || lcVar5.t.e == 2) {
                                                        lcVar5.a(jB, 10L);
                                                    } else if (lcVar5.v.length != 0 && lcVar5.t.e != 4) {
                                                        lcVar5.a(jB, 1000L);
                                                    } else {
                                                        lcVar5.g.b();
                                                    }
                                                    yv.a();
                                                }
                                            }
                                            c();
                                            return true;
                                        case 3:
                                            d dVar = (d) message.obj;
                                            lcVar5.o.a(1);
                                            Pair<Object, Long> pairA = lcVar5.a(dVar, true);
                                            try {
                                                if (pairA == null) {
                                                    aVarA = lcVar5.t.a(lcVar5.j, lcVar5.k);
                                                    j2 = C.TIME_UNSET;
                                                    j = C.TIME_UNSET;
                                                } else {
                                                    Object obj = pairA.first;
                                                    long jLongValue2 = ((Long) pairA.second).longValue();
                                                    tk.a aVarA4 = lcVar5.r.a(obj, jLongValue2);
                                                    if (aVarA4.a()) {
                                                        aVarA = aVarA4;
                                                        j = jLongValue2;
                                                        j2 = 0;
                                                    } else {
                                                        long jLongValue3 = ((Long) pairA.second).longValue();
                                                        z4 = dVar.c == C.TIME_UNSET;
                                                        j = jLongValue2;
                                                        j2 = jLongValue3;
                                                        aVarA = aVarA4;
                                                    }
                                                    if (lcVar5.u == null && lcVar5.D <= 0) {
                                                        if (j2 == C.TIME_UNSET) {
                                                            lcVar5.a(4);
                                                            a(false, false, true, false, true);
                                                        } else {
                                                            if (aVarA.equals(lcVar5.t.b)) {
                                                                lh lhVarD5 = lcVar5.r.d();
                                                                jA = (lhVarD5 == null || !lhVarD5.d || j2 == 0) ? j2 : lhVarD5.a.a(j2, lcVar5.s);
                                                                if (kv.a(jA) == kv.a(lcVar5.t.m)) {
                                                                    lcVar5.t = a(aVarA, lcVar5.t.m, j);
                                                                    if (z4) {
                                                                        cVar = lcVar5.o;
                                                                        i2 = 2;
                                                                        cVar.b(i2);
                                                                    }
                                                                }
                                                            } else {
                                                                jA = j2;
                                                            }
                                                            long jA2 = lcVar5.a(aVarA, jA);
                                                            z4 |= j2 != jA2;
                                                            j3 = jA2;
                                                            lcVar5.t = a(aVarA, j3, j);
                                                            if (z4) {
                                                                cVar = lcVar5.o;
                                                                i2 = 2;
                                                                cVar.b(i2);
                                                            }
                                                        }
                                                        c();
                                                        return true;
                                                    }
                                                    lcVar5.E = dVar;
                                                    j3 = j2;
                                                    lcVar5.t = a(aVarA, j3, j);
                                                    if (z4) {
                                                        cVar = lcVar5.o;
                                                        i2 = 2;
                                                        cVar.b(i2);
                                                    }
                                                    c();
                                                    return true;
                                                }
                                                if (lcVar5.u == null) {
                                                    lcVar5.E = dVar;
                                                    j3 = j2;
                                                    lcVar5.t = a(aVarA, j3, j);
                                                    if (z4) {
                                                        cVar = lcVar5.o;
                                                        i2 = 2;
                                                        cVar.b(i2);
                                                    }
                                                } else {
                                                    lcVar5.E = dVar;
                                                    j3 = j2;
                                                    lcVar5.t = a(aVarA, j3, j);
                                                    if (z4) {
                                                        cVar = lcVar5.o;
                                                        i2 = 2;
                                                        cVar.b(i2);
                                                    }
                                                }
                                                c();
                                                return true;
                                            } catch (Throwable th2) {
                                                lcVar5.t = a(aVarA, j2, j);
                                                if (z4) {
                                                    lcVar5.o.b(2);
                                                    throw th2;
                                                }
                                                throw th2;
                                            }
                                            z4 = true;
                                        case 4:
                                            lcVar5.n.a((lm) message.obj);
                                            lcVar5.a(lcVar5.n.d(), true);
                                            c();
                                            return true;
                                        case 5:
                                            lcVar5.s = (lt) message.obj;
                                            c();
                                            return true;
                                        case 6:
                                            str5 = "ExoPlayerImplInternal";
                                            i3 = 0;
                                            lcVar5.a(false, message.arg1 != 0, true);
                                            c();
                                            return true;
                                        case 7:
                                            g();
                                            return true;
                                        case 8:
                                            a aVar = (a) message.obj;
                                            if (aVar.a == lcVar5.u) {
                                                lcVar5.o.a(lcVar5.D);
                                                lcVar5.D = 0;
                                                lv lvVar = lcVar5.t.a;
                                                lv lvVar2 = aVar.b;
                                                lcVar5.r.a(lvVar2);
                                                ll llVar = lcVar5.t;
                                                str = "ExoPlayerImplInternal";
                                                try {
                                                    this.t = new ll(lvVar2, llVar.b, llVar.c, llVar.d, llVar.e, llVar.f, llVar.g, llVar.h, llVar.i, llVar.j, llVar.k, llVar.l, llVar.m);
                                                    for (int size = this.p.size() - 1; size >= 0; size--) {
                                                        if (!a(this.p.get(size))) {
                                                            this.p.get(size).a.a(false);
                                                            this.p.remove(size);
                                                        }
                                                    }
                                                    Collections.sort(this.p);
                                                    tk.a aVar2 = this.t.b;
                                                    long j7 = this.t.b.a() ? this.t.d : this.t.m;
                                                    if (this.E != null) {
                                                        Pair<Object, Long> pairA2 = a(this.E, true);
                                                        this.E = null;
                                                        if (pairA2 == null) {
                                                            j();
                                                        } else {
                                                            jLongValue = ((Long) pairA2.second).longValue();
                                                            aVarA3 = this.r.a(pairA2.first, jLongValue);
                                                            aVarA2 = aVarA3;
                                                            if (!this.t.b.equals(aVarA2) && j7 == jLongValue) {
                                                                lj ljVar = this.r;
                                                                long j8 = this.F;
                                                                lh lhVarE2 = this.r.e();
                                                                if (lhVarE2 == null) {
                                                                    j5 = 0;
                                                                } else {
                                                                    long jA3 = lhVarE2.a();
                                                                    if (lhVarE2.d) {
                                                                        int i7 = 0;
                                                                        while (true) {
                                                                            if (i7 < this.a.length) {
                                                                                if (this.a[i7].d_() != 0 && this.a[i7].f() == lhVarE2.c[i7]) {
                                                                                    long jH = this.a[i7].h();
                                                                                    if (jH == Long.MIN_VALUE) {
                                                                                        j5 = Long.MIN_VALUE;
                                                                                    } else {
                                                                                        jA3 = Math.max(jH, jA3);
                                                                                    }
                                                                                }
                                                                                i7++;
                                                                            } else {
                                                                                j5 = jA3;
                                                                            }
                                                                        }
                                                                    } else {
                                                                        j5 = jA3;
                                                                    }
                                                                }
                                                                if (!ljVar.a(j8, j5)) {
                                                                    b(false);
                                                                }
                                                            } else {
                                                                lhVarD2 = this.r.d();
                                                                if (lhVarD2 != null) {
                                                                    while (lhVarD2.i() != null) {
                                                                        lhVarD2 = lhVarD2.i();
                                                                        if (lhVarD2.f.a.equals(aVarA2)) {
                                                                            lhVarD2.f = this.r.a(lhVarD2.f);
                                                                        }
                                                                    }
                                                                }
                                                                if (aVarA2.a()) {
                                                                    j4 = 0;
                                                                } else {
                                                                    j4 = jLongValue;
                                                                }
                                                                this.t = a(aVarA2, a(aVarA2, j4), jLongValue);
                                                            }
                                                            c(false);
                                                        }
                                                    } else {
                                                        if (j7 == C.TIME_UNSET && !lvVar2.a()) {
                                                            Pair<Object, Long> pairA3 = a(lvVar2, lvVar2.c());
                                                            aVarA2 = this.r.a(pairA3.first, ((Long) pairA3.second).longValue());
                                                            if (!aVarA2.a()) {
                                                                jLongValue = ((Long) pairA3.second).longValue();
                                                            }
                                                            if (!this.t.b.equals(aVarA2)) {
                                                                lhVarD2 = this.r.d();
                                                                if (lhVarD2 != null) {
                                                                    while (lhVarD2.i() != null) {
                                                                        lhVarD2 = lhVarD2.i();
                                                                        if (lhVarD2.f.a.equals(aVarA2)) {
                                                                            lhVarD2.f = this.r.a(lhVarD2.f);
                                                                        }
                                                                    }
                                                                }
                                                                if (aVarA2.a()) {
                                                                    j4 = 0;
                                                                } else {
                                                                    j4 = jLongValue;
                                                                }
                                                                this.t = a(aVarA2, a(aVarA2, j4), jLongValue);
                                                            } else {
                                                                lhVarD2 = this.r.d();
                                                                if (lhVarD2 != null) {
                                                                    while (lhVarD2.i() != null) {
                                                                        lhVarD2 = lhVarD2.i();
                                                                        if (lhVarD2.f.a.equals(aVarA2)) {
                                                                            lhVarD2.f = this.r.a(lhVarD2.f);
                                                                        }
                                                                    }
                                                                }
                                                                if (aVarA2.a()) {
                                                                    j4 = 0;
                                                                } else {
                                                                    j4 = jLongValue;
                                                                }
                                                                this.t = a(aVarA2, a(aVarA2, j4), jLongValue);
                                                            }
                                                            c(false);
                                                        } else if (lvVar2.a(aVar2.a) == -1) {
                                                            Object objA = a(aVar2.a, lvVar, lvVar2);
                                                            if (objA == null) {
                                                                j();
                                                            } else {
                                                                Pair<Object, Long> pairA4 = a(lvVar2, lvVar2.a(objA, this.k).c);
                                                                jLongValue = ((Long) pairA4.second).longValue();
                                                                aVarA3 = this.r.a(pairA4.first, jLongValue);
                                                                aVarA2 = aVarA3;
                                                                if (!this.t.b.equals(aVarA2)) {
                                                                    lhVarD2 = this.r.d();
                                                                    if (lhVarD2 != null) {
                                                                        while (lhVarD2.i() != null) {
                                                                            lhVarD2 = lhVarD2.i();
                                                                            if (lhVarD2.f.a.equals(aVarA2)) {
                                                                                lhVarD2.f = this.r.a(lhVarD2.f);
                                                                            }
                                                                        }
                                                                    }
                                                                    if (aVarA2.a()) {
                                                                        j4 = 0;
                                                                    } else {
                                                                        j4 = jLongValue;
                                                                    }
                                                                    this.t = a(aVarA2, a(aVarA2, j4), jLongValue);
                                                                } else {
                                                                    lhVarD2 = this.r.d();
                                                                    if (lhVarD2 != null) {
                                                                        while (lhVarD2.i() != null) {
                                                                            lhVarD2 = lhVarD2.i();
                                                                            if (lhVarD2.f.a.equals(aVarA2)) {
                                                                                lhVarD2.f = this.r.a(lhVarD2.f);
                                                                            }
                                                                        }
                                                                    }
                                                                    if (aVarA2.a()) {
                                                                        j4 = 0;
                                                                    } else {
                                                                        j4 = jLongValue;
                                                                    }
                                                                    this.t = a(aVarA2, a(aVarA2, j4), jLongValue);
                                                                }
                                                                c(false);
                                                            }
                                                        } else {
                                                            tk.a aVarA5 = this.r.a(this.t.b.a, j7);
                                                            if (!this.t.b.a() && !aVarA5.a()) {
                                                                aVarA5 = this.t.b;
                                                            }
                                                            aVarA2 = aVarA5;
                                                        }
                                                        jLongValue = j7;
                                                        if (!this.t.b.equals(aVarA2)) {
                                                            lhVarD2 = this.r.d();
                                                            if (lhVarD2 != null) {
                                                                while (lhVarD2.i() != null) {
                                                                    lhVarD2 = lhVarD2.i();
                                                                    if (lhVarD2.f.a.equals(aVarA2)) {
                                                                        lhVarD2.f = this.r.a(lhVarD2.f);
                                                                    }
                                                                }
                                                            }
                                                            if (aVarA2.a()) {
                                                                j4 = 0;
                                                            } else {
                                                                j4 = jLongValue;
                                                            }
                                                            this.t = a(aVarA2, a(aVarA2, j4), jLongValue);
                                                        } else {
                                                            lhVarD2 = this.r.d();
                                                            if (lhVarD2 != null) {
                                                                while (lhVarD2.i() != null) {
                                                                    lhVarD2 = lhVarD2.i();
                                                                    if (lhVarD2.f.a.equals(aVarA2)) {
                                                                        lhVarD2.f = this.r.a(lhVarD2.f);
                                                                    }
                                                                }
                                                            }
                                                            if (aVarA2.a()) {
                                                                j4 = 0;
                                                            } else {
                                                                j4 = jLongValue;
                                                            }
                                                            this.t = a(aVarA2, a(aVarA2, j4), jLongValue);
                                                        }
                                                        c(false);
                                                    }
                                                } catch (kz e) {
                                                    e = e;
                                                    lcVar5 = this;
                                                    kzVar = e;
                                                    str3 = str;
                                                    lcVar2 = lcVar5;
                                                    if (kzVar.a != 1) {
                                                        string = "Playback error.";
                                                    } else {
                                                        StringBuilder sb = new StringBuilder("Renderer error: index=");
                                                        sb.append(kzVar.b);
                                                        sb.append(", type=");
                                                        sb.append(yw.g(lcVar2.a[kzVar.b].a()));
                                                        sb.append(", format=");
                                                        sb.append(kzVar.c);
                                                        sb.append(", rendererSupport=");
                                                        i = kzVar.d;
                                                        if (i != 0) {
                                                            str4 = "NO";
                                                        } else if (i != 1) {
                                                            str4 = "NO_UNSUPPORTED_TYPE";
                                                        } else if (i != 2) {
                                                            str4 = "NO_UNSUPPORTED_DRM";
                                                        } else if (i != 3) {
                                                            str4 = "NO_EXCEEDS_CAPABILITIES";
                                                        } else {
                                                            if (i == 4) {
                                                                throw new IllegalStateException();
                                                            }
                                                            str4 = "YES";
                                                        }
                                                        sb.append(str4);
                                                        string = sb.toString();
                                                    }
                                                    ye.b(str3, string, kzVar);
                                                    lcVar2.a(true, false, false);
                                                    lcVar2.t = lcVar2.t.a(kzVar);
                                                    c();
                                                    return true;
                                                } catch (IOException e2) {
                                                    e = e2;
                                                    lcVar5 = this;
                                                    iOException = e;
                                                    str2 = str;
                                                    lcVar4 = lcVar5;
                                                    z = 0;
                                                    lcVar = lcVar4;
                                                    ye.b(str2, "Source error", iOException);
                                                    lcVar.a(z, z, z);
                                                    lcVar.t = lcVar.t.a(kz.a(iOException));
                                                    c();
                                                } catch (OutOfMemoryError e3) {
                                                    e = e3;
                                                    lcVar5 = this;
                                                    th = e;
                                                    lcVar3 = lcVar5;
                                                    ye.b(str, "Internal runtime error", th);
                                                    if (th instanceof OutOfMemoryError) {
                                                        kzVarA = kz.a((OutOfMemoryError) th);
                                                    } else {
                                                        kzVarA = kz.a((RuntimeException) th);
                                                    }
                                                    lcVar3.a(true, false, false);
                                                    lcVar3.t = lcVar3.t.a(kzVarA);
                                                    c();
                                                } catch (RuntimeException e4) {
                                                    e = e4;
                                                    lcVar5 = this;
                                                    th = e;
                                                    lcVar3 = lcVar5;
                                                    ye.b(str, "Internal runtime error", th);
                                                    if (th instanceof OutOfMemoryError) {
                                                        kzVarA = kz.a((OutOfMemoryError) th);
                                                    } else {
                                                        kzVarA = kz.a((RuntimeException) th);
                                                    }
                                                    lcVar3.a(true, false, false);
                                                    lcVar3.t = lcVar3.t.a(kzVarA);
                                                    c();
                                                }
                                            }
                                            c();
                                            return true;
                                        case 9:
                                            if (lcVar5.r.a((tj) message.obj)) {
                                                lh lhVarC2 = lcVar5.r.c();
                                                lhVarC2.a(lcVar5.n.d().b);
                                                lcVar5.a(lhVarC2.k());
                                                if (lhVarC2 == lcVar5.r.d()) {
                                                    lcVar5.a(lhVarC2.f.b);
                                                    lcVar5.a((lh) null);
                                                }
                                                m();
                                            }
                                            c();
                                            return true;
                                        case 10:
                                            if (lcVar5.r.a((tj) message.obj)) {
                                                lcVar5.r.a();
                                                m();
                                            }
                                            c();
                                            return true;
                                        case 11:
                                            float f = lcVar5.n.d().b;
                                            lh lhVarE3 = lcVar5.r.e();
                                            boolean z15 = true;
                                            for (lh lhVarD6 = lcVar5.r.d(); lhVarD6 != null && lhVarD6.d; lhVarD6 = lhVarD6.i()) {
                                                vz vzVarB = lhVarD6.b(f);
                                                vz vzVarK3 = lhVarD6.k();
                                                if (vzVarK3 == null || vzVarK3.c.a != vzVarB.c.a) {
                                                    z5 = false;
                                                } else {
                                                    int i8 = 0;
                                                    while (true) {
                                                        if (i8 >= vzVarB.c.a) {
                                                            z5 = true;
                                                        } else if (vzVarB.a(vzVarK3, i8)) {
                                                            i8++;
                                                        } else {
                                                            z5 = false;
                                                        }
                                                    }
                                                }
                                                if (z5) {
                                                    if (lhVarD6 == lhVarE3) {
                                                        z15 = false;
                                                    }
                                                } else {
                                                    if (z15) {
                                                        lh lhVarD7 = lcVar5.r.d();
                                                        boolean zA2 = lcVar5.r.a(lhVarD7);
                                                        boolean[] zArr = new boolean[lcVar5.a.length];
                                                        long jA4 = lhVarD7.a(vzVarB, lcVar5.t.m, zA2, zArr);
                                                        if (lcVar5.t.e != 4 && jA4 != lcVar5.t.m) {
                                                            lcVar5.t = a(lcVar5.t.b, jA4, lcVar5.t.d);
                                                            lcVar5.o.b(4);
                                                            lcVar5.a(jA4);
                                                        }
                                                        boolean[] zArr2 = new boolean[lcVar5.a.length];
                                                        int i9 = 0;
                                                        for (int i10 = 0; i10 < lcVar5.a.length; i10++) {
                                                            lp lpVar5 = lcVar5.a[i10];
                                                            zArr2[i10] = lpVar5.d_() != 0;
                                                            tr trVar2 = lhVarD7.c[i10];
                                                            if (trVar2 != null) {
                                                                i9++;
                                                            }
                                                            if (zArr2[i10]) {
                                                                if (trVar2 != lpVar5.f()) {
                                                                    lcVar5.b(lpVar5);
                                                                } else if (zArr[i10]) {
                                                                    lpVar5.a(lcVar5.F);
                                                                }
                                                            }
                                                        }
                                                        lcVar5.t = lcVar5.t.a(lhVarD7.j(), lhVarD7.k());
                                                        lcVar5.a(zArr2, i9);
                                                    } else {
                                                        lcVar5.r.a(lhVarD6);
                                                        if (lhVarD6.d) {
                                                            lhVarD6.a(vzVarB, Math.max(lhVarD6.f.b, lhVarD6.b(lcVar5.F)));
                                                        }
                                                    }
                                                    lcVar5.c(true);
                                                    if (lcVar5.t.e != 4) {
                                                        m();
                                                        f();
                                                        lcVar5.g.b(2);
                                                    }
                                                }
                                            }
                                            c();
                                            return true;
                                        case 12:
                                            int i11 = message.arg1;
                                            lcVar5.A = i11;
                                            if (!lcVar5.r.a(i11)) {
                                                lcVar5.b(true);
                                            }
                                            lcVar5.c(false);
                                            c();
                                            return true;
                                        case 13:
                                            boolean z16 = message.arg1 != 0;
                                            lcVar5.B = z16;
                                            if (!lcVar5.r.a(z16)) {
                                                lcVar5.b(true);
                                            }
                                            lcVar5.c(false);
                                            c();
                                            return true;
                                        case 14:
                                            lcVar5.a(message.arg1 != 0, (AtomicBoolean) message.obj);
                                            c();
                                            return true;
                                        case 15:
                                            lo loVar = (lo) message.obj;
                                            if (loVar.f() == C.TIME_UNSET) {
                                                lcVar5.b(loVar);
                                            } else if (lcVar5.u == null || lcVar5.D > 0) {
                                                lcVar5.p.add(new b(loVar));
                                            } else {
                                                b bVar = new b(loVar);
                                                if (lcVar5.a(bVar)) {
                                                    lcVar5.p.add(bVar);
                                                    Collections.sort(lcVar5.p);
                                                } else {
                                                    loVar.a(false);
                                                }
                                            }
                                            c();
                                            return true;
                                        case 16:
                                            final lo loVar2 = (lo) message.obj;
                                            Handler handlerE = loVar2.e();
                                            if (!handlerE.getLooper().getThread().isAlive()) {
                                                ye.c("TAG", "Trying to send message on a dead thread.");
                                                loVar2.a(false);
                                            } else {
                                                try {
                                                    handlerE.post(new Runnable() { // from class: com.yandex.mobile.ads.impl.-$$Lambda$lc$e9Q-sW-yyxEFIawYUozOPVSssYM
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            this.f$0.d(loVar2);
                                                        }
                                                    });
                                                } catch (OutOfMemoryError e5) {
                                                    e = e5;
                                                    th = e;
                                                    str = "ExoPlayerImplInternal";
                                                    lcVar3 = lcVar5;
                                                    ye.b(str, "Internal runtime error", th);
                                                    if (th instanceof OutOfMemoryError) {
                                                        kzVarA = kz.a((OutOfMemoryError) th);
                                                    } else {
                                                        kzVarA = kz.a((RuntimeException) th);
                                                    }
                                                    lcVar3.a(true, false, false);
                                                    lcVar3.t = lcVar3.t.a(kzVarA);
                                                    c();
                                                } catch (RuntimeException e6) {
                                                    e = e6;
                                                    th = e;
                                                    str = "ExoPlayerImplInternal";
                                                    lcVar3 = lcVar5;
                                                    ye.b(str, "Internal runtime error", th);
                                                    if (th instanceof OutOfMemoryError) {
                                                        kzVarA = kz.a((OutOfMemoryError) th);
                                                    } else {
                                                        kzVarA = kz.a((RuntimeException) th);
                                                    }
                                                    lcVar3.a(true, false, false);
                                                    lcVar3.t = lcVar3.t.a(kzVarA);
                                                    c();
                                                }
                                            }
                                            c();
                                            return true;
                                        case 17:
                                            lm lmVar = (lm) message.obj;
                                            lcVar5.i.obtainMessage(1, message.arg1 != 0 ? 1 : 0, 0, lmVar).sendToTarget();
                                            float f2 = lmVar.b;
                                            for (lh lhVarD8 = lcVar5.r.d(); lhVarD8 != null; lhVarD8 = lhVarD8.i()) {
                                                for (vv vvVar : lhVarD8.k().c.a()) {
                                                    if (vvVar != null) {
                                                        vvVar.a(f2);
                                                    }
                                                }
                                            }
                                            for (lp lpVar6 : lcVar5.a) {
                                                if (lpVar6 != null) {
                                                    lpVar6.a(lmVar.b);
                                                }
                                            }
                                            c();
                                            return true;
                                        default:
                                            return false;
                                    }
                                } catch (IOException e7) {
                                    iOException = e7;
                                    str2 = str5;
                                    z = i3;
                                    lcVar = lcVar5;
                                    ye.b(str2, "Source error", iOException);
                                    lcVar.a(z, z, z);
                                    lcVar.t = lcVar.t.a(kz.a(iOException));
                                    c();
                                }
                            } catch (IOException e8) {
                                e = e8;
                            }
                        } catch (kz e9) {
                            kzVar = e9;
                            str3 = "ExoPlayerImplInternal";
                            lcVar2 = lcVar5;
                            if (kzVar.a != 1) {
                                string = "Playback error.";
                            } else {
                                StringBuilder sb2 = new StringBuilder("Renderer error: index=");
                                sb2.append(kzVar.b);
                                sb2.append(", type=");
                                sb2.append(yw.g(lcVar2.a[kzVar.b].a()));
                                sb2.append(", format=");
                                sb2.append(kzVar.c);
                                sb2.append(", rendererSupport=");
                                i = kzVar.d;
                                if (i != 0) {
                                    str4 = "NO";
                                } else if (i != 1) {
                                    str4 = "NO_UNSUPPORTED_TYPE";
                                } else if (i != 2) {
                                    str4 = "NO_UNSUPPORTED_DRM";
                                } else if (i != 3) {
                                    str4 = "NO_EXCEEDS_CAPABILITIES";
                                } else {
                                    if (i == 4) {
                                        throw new IllegalStateException();
                                    }
                                    str4 = "YES";
                                }
                                sb2.append(str4);
                                string = sb2.toString();
                            }
                            ye.b(str3, string, kzVar);
                            lcVar2.a(true, false, false);
                            lcVar2.t = lcVar2.t.a(kzVar);
                            c();
                            return true;
                        } catch (IOException e10) {
                            iOException = e10;
                            str2 = "ExoPlayerImplInternal";
                            lcVar4 = lcVar5;
                            z = 0;
                            lcVar = lcVar4;
                            ye.b(str2, "Source error", iOException);
                            lcVar.a(z, z, z);
                            lcVar.t = lcVar.t.a(kz.a(iOException));
                            c();
                        }
                    } catch (OutOfMemoryError e11) {
                        e = e11;
                    } catch (RuntimeException e12) {
                        e = e12;
                    }
                } catch (kz e13) {
                    e = e13;
                } catch (OutOfMemoryError e14) {
                    e = e14;
                } catch (RuntimeException e15) {
                    e = e15;
                }
            } catch (kz e16) {
                str3 = "ExoPlayerImplInternal";
                kzVar = e16;
                lcVar2 = lcVar5;
            } catch (IOException e17) {
                str2 = "ExoPlayerImplInternal";
                z = 0;
                iOException = e17;
                lcVar = lcVar5;
            }
        } catch (OutOfMemoryError | RuntimeException e18) {
            e = e18;
            str = "ExoPlayerImplInternal";
        }
    }

    private void a(int i) {
        if (this.t.e != i) {
            this.t = this.t.a(i);
        }
    }

    private void c() {
        if (this.o.a(this.t)) {
            this.i.obtainMessage(0, this.o.b, this.o.c ? this.o.d : -1, this.t).sendToTarget();
            this.o.b(this.t);
        }
    }

    private void b(boolean z) throws kz {
        tk.a aVar = this.r.d().f.a;
        long jA = a(aVar, this.t.m, true);
        if (jA != this.t.m) {
            this.t = a(aVar, jA, this.t.d);
            if (z) {
                this.o.b(4);
            }
        }
    }

    private void d() throws kz {
        this.y = false;
        this.n.a();
        for (lp lpVar : this.v) {
            lpVar.e();
        }
    }

    private void e() throws kz {
        this.n.b();
        for (lp lpVar : this.v) {
            a(lpVar);
        }
    }

    private void f() throws kz {
        lh lhVarD = this.r.d();
        if (lhVarD == null) {
            return;
        }
        long jC = lhVarD.d ? lhVarD.a.c() : -9223372036854775807L;
        if (jC != C.TIME_UNSET) {
            a(jC);
            if (jC != this.t.m) {
                this.t = a(this.t.b, jC, this.t.d);
                this.o.b(4);
            }
        } else {
            long jA = this.n.a(lhVarD != this.r.e());
            this.F = jA;
            long jB = lhVarD.b(jA);
            b(this.t.m, jB);
            this.t.m = jB;
        }
        this.t.k = this.r.c().e();
        this.t.l = q();
    }

    private void a(long j, long j2) {
        this.g.b();
        this.g.a(j + j2);
    }

    private long a(tk.a aVar, long j) throws kz {
        return a(aVar, j, this.r.d() != this.r.e());
    }

    private long a(tk.a aVar, long j, boolean z) throws kz {
        e();
        this.y = false;
        if (this.t.e != 1 && !this.t.a.a()) {
            a(2);
        }
        lh lhVarD = this.r.d();
        lh lhVarG = lhVarD;
        while (lhVarG != null) {
            if (aVar.equals(lhVarG.f.a) && lhVarG.d) {
                this.r.a(lhVarG);
                break;
            }
            lhVarG = this.r.g();
        }
        if (z || lhVarD != lhVarG || (lhVarG != null && lhVarG.a(j) < 0)) {
            for (lp lpVar : this.v) {
                b(lpVar);
            }
            this.v = new lp[0];
            lhVarD = null;
            if (lhVarG != null) {
                lhVarG.b();
            }
        }
        if (lhVarG != null) {
            a(lhVarD);
            if (lhVarG.e) {
                long jA = lhVarG.a.a(j);
                lhVarG.a.a(jA - this.l, this.m);
                j = jA;
            }
            a(j);
            m();
        } else {
            this.r.b(true);
            this.t = this.t.a(tv.a, this.d);
            a(j);
        }
        c(false);
        this.g.b(2);
        return j;
    }

    private void a(long j) throws kz {
        lh lhVarD = this.r.d();
        if (lhVarD != null) {
            j = lhVarD.a(j);
        }
        this.F = j;
        this.n.a(j);
        for (lp lpVar : this.v) {
            lpVar.a(this.F);
        }
        h();
    }

    private void a(boolean z, AtomicBoolean atomicBoolean) {
        if (this.C != z) {
            this.C = z;
            if (!z) {
                for (lp lpVar : this.a) {
                    if (lpVar.d_() == 0) {
                        lpVar.n();
                    }
                }
            }
        }
        if (atomicBoolean != null) {
            synchronized (this) {
                atomicBoolean.set(true);
                notifyAll();
            }
        }
    }

    private void a(boolean z, boolean z2, boolean z3) {
        a(z || !this.C, true, z2, z2, z2);
        this.o.a(this.D + (z3 ? 1 : 0));
        this.D = 0;
        this.e.b();
        a(1);
    }

    private void g() {
        a(true, true, true, true, false);
        this.e.c();
        a(1);
        this.h.quit();
        synchronized (this) {
            this.w = true;
            notifyAll();
        }
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0094  */
    /* JADX WARN: Code duplicated, block: B:38:0x00a7 A[LOOP:2: B:36:0x00a1->B:38:0x00a7, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:41:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:42:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:45:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:46:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:49:0x00de  */
    /* JADX WARN: Code duplicated, block: B:52:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:53:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:56:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:57:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:60:0x0100  */
    /* JADX WARN: Code duplicated, block: B:61:0x0103  */
    /* JADX WARN: Code duplicated, block: B:64:0x010b  */
    /* JADX WARN: Code duplicated, block: B:65:0x010e  */
    private void a(boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        boolean z6;
        tk.a aVarA;
        long j;
        long j2;
        lv lvVar;
        kz kzVar;
        tv tvVar;
        vz vzVar;
        tk tkVar;
        Iterator<b> it;
        this.g.b();
        this.y = false;
        this.n.b();
        this.F = 0L;
        for (lp lpVar : this.v) {
            try {
                b(lpVar);
            } catch (kz | RuntimeException e) {
                ye.b("ExoPlayerImplInternal", "Disable failed.", e);
            }
        }
        if (z) {
            for (lp lpVar2 : this.a) {
                try {
                    lpVar2.n();
                } catch (RuntimeException e2) {
                    ye.b("ExoPlayerImplInternal", "Reset failed.", e2);
                }
            }
        }
        this.v = new lp[0];
        if (z3) {
            this.E = null;
        } else {
            if (z4) {
                if (this.E == null && !this.t.a.a()) {
                    this.t.a.a(this.t.b.a, this.k);
                    this.E = new d(lv.a, this.k.c, this.t.m + this.k.b());
                }
                z6 = true;
            }
            this.r.b(!z4);
            this.z = false;
            if (z4) {
                this.r.a(lv.a);
                it = this.p.iterator();
                while (it.hasNext()) {
                    it.next().a.a(false);
                }
                this.p.clear();
            }
            if (z6) {
                aVarA = this.t.a(this.j, this.k);
            } else {
                aVarA = this.t.b;
            }
            tk.a aVar = aVarA;
            j = C.TIME_UNSET;
            if (z6) {
                j2 = -9223372036854775807L;
            } else {
                j2 = this.t.m;
            }
            if (!z6) {
                j = this.t.d;
            }
            long j3 = j;
            if (z4) {
                lvVar = lv.a;
            } else {
                lvVar = this.t.a;
            }
            lv lvVar2 = lvVar;
            int i = this.t.e;
            if (z5) {
                kzVar = null;
            } else {
                kzVar = this.t.f;
            }
            if (z4) {
                tvVar = tv.a;
            } else {
                tvVar = this.t.h;
            }
            tv tvVar2 = tvVar;
            if (z4) {
                vzVar = this.d;
            } else {
                vzVar = this.t.i;
            }
            this.t = new ll(lvVar2, aVar, j2, j3, i, kzVar, false, tvVar2, vzVar, aVar, j2, 0L, j2);
            if (z2 || (tkVar = this.u) == null) {
            }
            try {
                tkVar.a(this);
            } catch (RuntimeException e3) {
                ye.b("ExoPlayerImplInternal", "Failed to release child source.", e3);
            }
            this.u = null;
            return;
        }
        z6 = z3;
        this.r.b(!z4);
        this.z = false;
        if (z4) {
            this.r.a(lv.a);
            it = this.p.iterator();
            while (it.hasNext()) {
                it.next().a.a(false);
            }
            this.p.clear();
        }
        if (z6) {
            aVarA = this.t.a(this.j, this.k);
        } else {
            aVarA = this.t.b;
        }
        tk.a aVar2 = aVarA;
        j = C.TIME_UNSET;
        if (z6) {
            j2 = -9223372036854775807L;
        } else {
            j2 = this.t.m;
        }
        if (!z6) {
            j = this.t.d;
        }
        long j4 = j;
        if (z4) {
            lvVar = lv.a;
        } else {
            lvVar = this.t.a;
        }
        lv lvVar3 = lvVar;
        int i2 = this.t.e;
        if (z5) {
            kzVar = null;
        } else {
            kzVar = this.t.f;
        }
        if (z4) {
            tvVar = tv.a;
        } else {
            tvVar = this.t.h;
        }
        tv tvVar3 = tvVar;
        if (z4) {
            vzVar = this.d;
        } else {
            vzVar = this.t.i;
        }
        this.t = new ll(lvVar3, aVar2, j2, j4, i2, kzVar, false, tvVar3, vzVar, aVar2, j2, 0L, j2);
        if (z2) {
        }
    }

    private void b(lo loVar) throws kz {
        if (loVar.e().getLooper() == this.g.a()) {
            c(loVar);
            if (this.t.e == 3 || this.t.e == 2) {
                this.g.b(2);
                return;
            }
            return;
        }
        this.g.a(16, loVar).sendToTarget();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d(lo loVar) {
        try {
            c(loVar);
        } catch (kz e) {
            ye.b("ExoPlayerImplInternal", "Unexpected error delivering message on external thread.", e);
            throw new RuntimeException(e);
        }
    }

    private static void c(lo loVar) throws kz {
        if (loVar.j()) {
            return;
        }
        try {
            loVar.b().a(loVar.c(), loVar.d());
        } finally {
            loVar.a(true);
        }
    }

    private boolean a(b bVar) {
        if (bVar.d == null) {
            Pair<Object, Long> pairA = a(new d(bVar.a.a(), bVar.a.g(), kv.b(bVar.a.f())), false);
            if (pairA == null) {
                return false;
            }
            bVar.a(this.t.a.a(pairA.first), ((Long) pairA.second).longValue(), pairA.first);
            return true;
        }
        int iA = this.t.a.a(bVar.d);
        if (iA == -1) {
            return false;
        }
        bVar.b = iA;
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:74:0x004f, code lost:
    
        r3 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0080, code lost:
    
        r3 = null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void b(long r8, long r10) throws com.yandex.mobile.ads.impl.kz {
        /*
            Method dump skipped, instruction units count: 264
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.yandex.mobile.ads.impl.lc.b(long, long):void");
    }

    private static void a(lp lpVar) throws kz {
        if (lpVar.d_() == 2) {
            lpVar.l();
        }
    }

    private void b(lp lpVar) throws kz {
        this.n.b(lpVar);
        a(lpVar);
        lpVar.m();
    }

    private void h() {
        for (lh lhVarD = this.r.d(); lhVarD != null; lhVarD = lhVarD.i()) {
            lhVarD.k().c.a();
        }
    }

    private boolean i() {
        lh lhVarD = this.r.d();
        long j = lhVarD.f.e;
        if (lhVarD.d) {
            return j == C.TIME_UNSET || this.t.m < j;
        }
        return false;
    }

    private void j() {
        if (this.t.e != 1) {
            a(4);
        }
        a(false, false, true, false, true);
    }

    private Object a(Object obj, lv lvVar, lv lvVar2) {
        int iA = lvVar.a(obj);
        int iD = lvVar.d();
        int iA2 = -1;
        for (int i = 0; i < iD && iA2 == -1; i++) {
            iA = lvVar.a(iA, this.k, this.j, this.A);
            if (iA == -1) {
                break;
            }
            iA2 = lvVar2.a(lvVar.a(iA));
        }
        if (iA2 == -1) {
            return null;
        }
        return lvVar2.a(iA2);
    }

    private Pair<Object, Long> a(d dVar, boolean z) {
        Object objA;
        lv lvVar = this.t.a;
        lv lvVar2 = dVar.a;
        if (lvVar.a()) {
            return null;
        }
        if (lvVar2.a()) {
            lvVar2 = lvVar;
        }
        try {
            Pair<Object, Long> pairA = lvVar2.a(this.j, this.k, dVar.b, dVar.c);
            if (lvVar == lvVar2 || lvVar.a(pairA.first) != -1) {
                return pairA;
            }
            if (z && (objA = a(pairA.first, lvVar2, lvVar)) != null) {
                return a(lvVar, lvVar.a(objA, this.k).c);
            }
            return null;
        } catch (IndexOutOfBoundsException unused) {
        }
    }

    private Pair<Object, Long> a(lv lvVar, int i) {
        return lvVar.a(this.j, this.k, i, C.TIME_UNSET);
    }

    private boolean k() {
        lh lhVarE = this.r.e();
        if (!lhVarE.d) {
            return false;
        }
        int i = 0;
        while (true) {
            lp[] lpVarArr = this.a;
            if (i >= lpVarArr.length) {
                return true;
            }
            lp lpVar = lpVarArr[i];
            tr trVar = lhVarE.c[i];
            if (lpVar.f() != trVar || (trVar != null && !lpVar.g())) {
                return false;
            }
            i++;
        }
    }

    private void l() {
        for (lp lpVar : this.a) {
            if (lpVar.f() != null) {
                lpVar.i();
            }
        }
    }

    private void m() {
        boolean zN = n();
        this.z = zN;
        if (zN) {
            this.r.c().c(this.F);
        }
        p();
    }

    private boolean n() {
        if (!o()) {
            return false;
        }
        return this.e.a(b(this.r.c().f()), this.n.d().b);
    }

    private boolean o() {
        lh lhVarC = this.r.c();
        return (lhVarC == null || lhVarC.f() == Long.MIN_VALUE) ? false : true;
    }

    private void p() {
        lh lhVarC = this.r.c();
        boolean z = this.z || (lhVarC != null && lhVarC.a.f());
        if (z != this.t.g) {
            this.t = this.t.a(z);
        }
    }

    private ll a(tk.a aVar, long j, long j2) {
        this.H = true;
        return this.t.a(aVar, j, j2, q());
    }

    private void a(lh lhVar) throws kz {
        lh lhVarD = this.r.d();
        if (lhVarD == null || lhVar == lhVarD) {
            return;
        }
        boolean[] zArr = new boolean[this.a.length];
        int i = 0;
        int i2 = 0;
        while (true) {
            lp[] lpVarArr = this.a;
            if (i < lpVarArr.length) {
                lp lpVar = lpVarArr[i];
                zArr[i] = lpVar.d_() != 0;
                if (lhVarD.k().a(i)) {
                    i2++;
                }
                if (zArr[i] && (!lhVarD.k().a(i) || (lpVar.j() && lpVar.f() == lhVar.c[i]))) {
                    b(lpVar);
                }
                i++;
            } else {
                this.t = this.t.a(lhVarD.j(), lhVarD.k());
                a(zArr, i2);
                return;
            }
        }
    }

    private void a(boolean[] zArr, int i) throws kz {
        this.v = new lp[i];
        vz vzVarK = this.r.d().k();
        for (int i2 = 0; i2 < this.a.length; i2++) {
            if (!vzVarK.a(i2)) {
                this.a[i2].n();
            }
        }
        int i3 = 0;
        for (int i4 = 0; i4 < this.a.length; i4++) {
            if (vzVarK.a(i4)) {
                a(i4, zArr[i4], i3);
                i3++;
            }
        }
    }

    private void a(int i, boolean z, int i2) throws kz {
        lh lhVarD = this.r.d();
        lp lpVar = this.a[i];
        this.v[i2] = lpVar;
        if (lpVar.d_() == 0) {
            vz vzVarK = lhVarD.k();
            lr lrVar = vzVarK.b[i];
            le[] leVarArrA = a(vzVarK.c.a(i));
            boolean z2 = this.x && this.t.e == 3;
            lpVar.a(lrVar, leVarArrA, lhVarD.c[i], this.F, !z && z2, lhVarD.a());
            this.n.a(lpVar);
            if (z2) {
                lpVar.e();
            }
        }
    }

    private void c(boolean z) {
        lh lhVarC = this.r.c();
        tk.a aVar = lhVarC == null ? this.t.b : lhVarC.f.a;
        boolean z2 = !this.t.j.equals(aVar);
        if (z2) {
            this.t = this.t.a(aVar);
        }
        ll llVar = this.t;
        llVar.k = lhVarC == null ? llVar.m : lhVarC.e();
        this.t.l = q();
        if ((z2 || z) && lhVarC != null && lhVarC.d) {
            a(lhVarC.k());
        }
    }

    private long q() {
        return b(this.t.k);
    }

    private long b(long j) {
        lh lhVarC = this.r.c();
        if (lhVarC == null) {
            return 0L;
        }
        return Math.max(0L, j - lhVarC.b(this.F));
    }

    private void a(vz vzVar) {
        this.e.a(this.a, vzVar.c);
    }

    private void a(lm lmVar, boolean z) {
        this.g.a(17, z ? 1 : 0, 0, lmVar).sendToTarget();
    }

    private static le[] a(vv vvVar) {
        int iD = vvVar != null ? vvVar.d() : 0;
        le[] leVarArr = new le[iD];
        for (int i = 0; i < iD; i++) {
            leVarArr[i] = vvVar.a(i);
        }
        return leVarArr;
    }

    private static final class d {
        public final lv a;
        public final int b;
        public final long c;

        public d(lv lvVar, int i, long j) {
            this.a = lvVar;
            this.b = i;
            this.c = j;
        }
    }

    private static final class b implements Comparable<b> {
        public final lo a;
        public int b;
        public long c;
        public Object d;

        @Override // java.lang.Comparable
        public final /* synthetic */ int compareTo(b bVar) {
            b bVar2 = bVar;
            if ((this.d == null) != (bVar2.d == null)) {
                return this.d != null ? -1 : 1;
            }
            if (this.d == null) {
                return 0;
            }
            int i = this.b - bVar2.b;
            return i != 0 ? i : yw.a(this.c, bVar2.c);
        }

        public b(lo loVar) {
            this.a = loVar;
        }

        public final void a(int i, long j, Object obj) {
            this.b = i;
            this.c = j;
            this.d = obj;
        }
    }

    private static final class a {
        public final tk a;
        public final lv b;

        public a(tk tkVar, lv lvVar) {
            this.a = tkVar;
            this.b = lvVar;
        }
    }

    private static final class c {
        private ll a;
        private int b;
        private boolean c;
        private int d;

        private c() {
        }

        /* synthetic */ c(byte b) {
            this();
        }

        public final boolean a(ll llVar) {
            return llVar != this.a || this.b > 0 || this.c;
        }

        public final void b(ll llVar) {
            this.a = llVar;
            this.b = 0;
            this.c = false;
        }

        public final void a(int i) {
            this.b += i;
        }

        public final void b(int i) {
            if (this.c && this.d != 4) {
                xu.a(i == 4);
            } else {
                this.c = true;
                this.d = i;
            }
        }
    }
}
