package com.google.android.gms.internal.ads;

import android.content.Context;
import android.graphics.Point;
import android.media.MediaCodecInfo;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.os.SystemClock;
import android.util.Log;
import android.util.Pair;
import android.view.Surface;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.extractor.ts.TsExtractor;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.gms.common.Scopes;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzaii extends zzwz {
    private static final int[] zzc = {1920, 1600, 1440, 1280, 960, 854, 640, 540, 480};
    private static boolean zzd;
    private static boolean zze;
    private long zzA;
    private long zzB;
    private int zzC;
    private int zzD;
    private int zzE;
    private int zzF;
    private float zzG;
    private int zzH;
    private int zzI;
    private int zzJ;
    private float zzK;
    private boolean zzL;
    private int zzM;
    private zzaij zzN;
    zzaih zzb;
    private final Context zzf;
    private final zzaim zzg;
    private final zzaix zzh;
    private final boolean zzi;
    private zzaig zzj;
    private boolean zzk;
    private boolean zzl;
    private Surface zzm;
    private Surface zzn;
    private boolean zzo;
    private int zzp;
    private boolean zzq;
    private boolean zzr;
    private boolean zzs;
    private long zzt;
    private long zzu;
    private long zzv;
    private int zzw;
    private int zzx;
    private int zzy;
    private long zzz;

    public zzaii(Context context, zzwu zzwuVar, zzxb zzxbVar, long j, boolean z, Handler handler, zzaiy zzaiyVar, int i) {
        super(2, zzwuVar, zzxbVar, false, 30.0f);
        Context applicationContext = context.getApplicationContext();
        this.zzf = applicationContext;
        this.zzg = new zzaim(applicationContext);
        this.zzh = new zzaix(handler, zzaiyVar);
        this.zzi = "NVIDIA".equals(zzaht.zzc);
        this.zzu = C.TIME_UNSET;
        this.zzD = -1;
        this.zzE = -1;
        this.zzG = -1.0f;
        this.zzp = 1;
        this.zzM = 0;
        zzaL();
    }

    protected static int zzaA(zzwx zzwxVar, zzjq zzjqVar) {
        if (zzjqVar.zzm == -1) {
            return zzaP(zzwxVar, zzjqVar.zzl, zzjqVar.zzq, zzjqVar.zzr);
        }
        int size = zzjqVar.zzn.size();
        int length = 0;
        for (int i = 0; i < size; i++) {
            length += zzjqVar.zzn.get(i).length;
        }
        return zzjqVar.zzm + length;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:100:0x0164  */
    /* JADX WARN: Code duplicated, block: B:102:0x016c  */
    /* JADX WARN: Code duplicated, block: B:103:0x0170  */
    /* JADX WARN: Code duplicated, block: B:105:0x0178  */
    /* JADX WARN: Code duplicated, block: B:106:0x017c  */
    /* JADX WARN: Code duplicated, block: B:108:0x0184  */
    /* JADX WARN: Code duplicated, block: B:109:0x0188  */
    /* JADX WARN: Code duplicated, block: B:111:0x0190  */
    /* JADX WARN: Code duplicated, block: B:112:0x0194  */
    /* JADX WARN: Code duplicated, block: B:114:0x019c  */
    /* JADX WARN: Code duplicated, block: B:115:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:117:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:118:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:120:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:121:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:123:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:124:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:126:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:127:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:129:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:130:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:132:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:133:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:135:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:136:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:138:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:139:0x0200  */
    /* JADX WARN: Code duplicated, block: B:141:0x0208  */
    /* JADX WARN: Code duplicated, block: B:142:0x020c  */
    /* JADX WARN: Code duplicated, block: B:144:0x0214  */
    /* JADX WARN: Code duplicated, block: B:145:0x0218  */
    /* JADX WARN: Code duplicated, block: B:147:0x0220  */
    /* JADX WARN: Code duplicated, block: B:148:0x0224  */
    /* JADX WARN: Code duplicated, block: B:150:0x022c  */
    /* JADX WARN: Code duplicated, block: B:151:0x0230  */
    /* JADX WARN: Code duplicated, block: B:153:0x0238  */
    /* JADX WARN: Code duplicated, block: B:154:0x023c  */
    /* JADX WARN: Code duplicated, block: B:156:0x0244  */
    /* JADX WARN: Code duplicated, block: B:157:0x0248  */
    /* JADX WARN: Code duplicated, block: B:159:0x0250  */
    /* JADX WARN: Code duplicated, block: B:160:0x0254  */
    /* JADX WARN: Code duplicated, block: B:162:0x025c  */
    /* JADX WARN: Code duplicated, block: B:163:0x0260  */
    /* JADX WARN: Code duplicated, block: B:165:0x0268  */
    /* JADX WARN: Code duplicated, block: B:166:0x026c  */
    /* JADX WARN: Code duplicated, block: B:168:0x0274  */
    /* JADX WARN: Code duplicated, block: B:169:0x0278  */
    /* JADX WARN: Code duplicated, block: B:171:0x0280  */
    /* JADX WARN: Code duplicated, block: B:172:0x0284  */
    /* JADX WARN: Code duplicated, block: B:174:0x028c  */
    /* JADX WARN: Code duplicated, block: B:175:0x0290  */
    /* JADX WARN: Code duplicated, block: B:177:0x0298  */
    /* JADX WARN: Code duplicated, block: B:178:0x029c  */
    /* JADX WARN: Code duplicated, block: B:180:0x02a4  */
    /* JADX WARN: Code duplicated, block: B:181:0x02a8  */
    /* JADX WARN: Code duplicated, block: B:183:0x02b0  */
    /* JADX WARN: Code duplicated, block: B:184:0x02b4  */
    /* JADX WARN: Code duplicated, block: B:186:0x02bc  */
    /* JADX WARN: Code duplicated, block: B:187:0x02c0  */
    /* JADX WARN: Code duplicated, block: B:189:0x02c8  */
    /* JADX WARN: Code duplicated, block: B:190:0x02cc  */
    /* JADX WARN: Code duplicated, block: B:192:0x02d4  */
    /* JADX WARN: Code duplicated, block: B:193:0x02d8  */
    /* JADX WARN: Code duplicated, block: B:195:0x02e0  */
    /* JADX WARN: Code duplicated, block: B:196:0x02e4  */
    /* JADX WARN: Code duplicated, block: B:198:0x02ec  */
    /* JADX WARN: Code duplicated, block: B:199:0x02f0  */
    /* JADX WARN: Code duplicated, block: B:201:0x02f8  */
    /* JADX WARN: Code duplicated, block: B:202:0x02fc  */
    /* JADX WARN: Code duplicated, block: B:204:0x0304  */
    /* JADX WARN: Code duplicated, block: B:205:0x0308  */
    /* JADX WARN: Code duplicated, block: B:207:0x0310  */
    /* JADX WARN: Code duplicated, block: B:208:0x0314  */
    /* JADX WARN: Code duplicated, block: B:210:0x031c  */
    /* JADX WARN: Code duplicated, block: B:211:0x0320  */
    /* JADX WARN: Code duplicated, block: B:213:0x0328  */
    /* JADX WARN: Code duplicated, block: B:214:0x032c  */
    /* JADX WARN: Code duplicated, block: B:216:0x0334  */
    /* JADX WARN: Code duplicated, block: B:217:0x0338  */
    /* JADX WARN: Code duplicated, block: B:219:0x0340  */
    /* JADX WARN: Code duplicated, block: B:220:0x0343  */
    /* JADX WARN: Code duplicated, block: B:222:0x034b  */
    /* JADX WARN: Code duplicated, block: B:223:0x034f  */
    /* JADX WARN: Code duplicated, block: B:226:0x0359  */
    /* JADX WARN: Code duplicated, block: B:228:0x0361  */
    /* JADX WARN: Code duplicated, block: B:229:0x0364  */
    /* JADX WARN: Code duplicated, block: B:231:0x036c  */
    /* JADX WARN: Code duplicated, block: B:232:0x0370  */
    /* JADX WARN: Code duplicated, block: B:234:0x0378  */
    /* JADX WARN: Code duplicated, block: B:235:0x037c  */
    /* JADX WARN: Code duplicated, block: B:237:0x0384  */
    /* JADX WARN: Code duplicated, block: B:238:0x0388  */
    /* JADX WARN: Code duplicated, block: B:240:0x0390  */
    /* JADX WARN: Code duplicated, block: B:241:0x0394  */
    /* JADX WARN: Code duplicated, block: B:243:0x039c  */
    /* JADX WARN: Code duplicated, block: B:244:0x03a0  */
    /* JADX WARN: Code duplicated, block: B:246:0x03a8  */
    /* JADX WARN: Code duplicated, block: B:247:0x03ac  */
    /* JADX WARN: Code duplicated, block: B:249:0x03b4  */
    /* JADX WARN: Code duplicated, block: B:250:0x03b8  */
    /* JADX WARN: Code duplicated, block: B:252:0x03c0  */
    /* JADX WARN: Code duplicated, block: B:253:0x03c4  */
    /* JADX WARN: Code duplicated, block: B:255:0x03cc  */
    /* JADX WARN: Code duplicated, block: B:256:0x03d0  */
    /* JADX WARN: Code duplicated, block: B:258:0x03d8  */
    /* JADX WARN: Code duplicated, block: B:259:0x03dc  */
    /* JADX WARN: Code duplicated, block: B:261:0x03e4  */
    /* JADX WARN: Code duplicated, block: B:262:0x03e8  */
    /* JADX WARN: Code duplicated, block: B:264:0x03f0  */
    /* JADX WARN: Code duplicated, block: B:265:0x03f4  */
    /* JADX WARN: Code duplicated, block: B:267:0x03fc  */
    /* JADX WARN: Code duplicated, block: B:268:0x0400  */
    /* JADX WARN: Code duplicated, block: B:270:0x0408  */
    /* JADX WARN: Code duplicated, block: B:271:0x040c  */
    /* JADX WARN: Code duplicated, block: B:273:0x0414  */
    /* JADX WARN: Code duplicated, block: B:274:0x0418  */
    /* JADX WARN: Code duplicated, block: B:276:0x0420  */
    /* JADX WARN: Code duplicated, block: B:277:0x0423  */
    /* JADX WARN: Code duplicated, block: B:279:0x042b  */
    /* JADX WARN: Code duplicated, block: B:280:0x042e  */
    /* JADX WARN: Code duplicated, block: B:282:0x0436  */
    /* JADX WARN: Code duplicated, block: B:283:0x0439  */
    /* JADX WARN: Code duplicated, block: B:285:0x0441  */
    /* JADX WARN: Code duplicated, block: B:286:0x0445  */
    /* JADX WARN: Code duplicated, block: B:288:0x044d  */
    /* JADX WARN: Code duplicated, block: B:289:0x0451  */
    /* JADX WARN: Code duplicated, block: B:291:0x0459  */
    /* JADX WARN: Code duplicated, block: B:292:0x045d  */
    /* JADX WARN: Code duplicated, block: B:294:0x0465  */
    /* JADX WARN: Code duplicated, block: B:295:0x0469  */
    /* JADX WARN: Code duplicated, block: B:297:0x0471  */
    /* JADX WARN: Code duplicated, block: B:298:0x0475  */
    /* JADX WARN: Code duplicated, block: B:300:0x047d  */
    /* JADX WARN: Code duplicated, block: B:301:0x0481  */
    /* JADX WARN: Code duplicated, block: B:303:0x0489  */
    /* JADX WARN: Code duplicated, block: B:304:0x048d  */
    /* JADX WARN: Code duplicated, block: B:306:0x0495  */
    /* JADX WARN: Code duplicated, block: B:307:0x0499  */
    /* JADX WARN: Code duplicated, block: B:309:0x04a1  */
    /* JADX WARN: Code duplicated, block: B:310:0x04a5  */
    /* JADX WARN: Code duplicated, block: B:312:0x04ad  */
    /* JADX WARN: Code duplicated, block: B:313:0x04b1  */
    /* JADX WARN: Code duplicated, block: B:315:0x04b9  */
    /* JADX WARN: Code duplicated, block: B:316:0x04bd  */
    /* JADX WARN: Code duplicated, block: B:318:0x04c5  */
    /* JADX WARN: Code duplicated, block: B:319:0x04c9  */
    /* JADX WARN: Code duplicated, block: B:321:0x04d1  */
    /* JADX WARN: Code duplicated, block: B:322:0x04d5  */
    /* JADX WARN: Code duplicated, block: B:324:0x04dd  */
    /* JADX WARN: Code duplicated, block: B:325:0x04e1  */
    /* JADX WARN: Code duplicated, block: B:327:0x04e9  */
    /* JADX WARN: Code duplicated, block: B:328:0x04ed  */
    /* JADX WARN: Code duplicated, block: B:330:0x04f5  */
    /* JADX WARN: Code duplicated, block: B:331:0x04f9  */
    /* JADX WARN: Code duplicated, block: B:333:0x0501  */
    /* JADX WARN: Code duplicated, block: B:334:0x0505  */
    /* JADX WARN: Code duplicated, block: B:336:0x050d  */
    /* JADX WARN: Code duplicated, block: B:337:0x0511  */
    /* JADX WARN: Code duplicated, block: B:339:0x0519  */
    /* JADX WARN: Code duplicated, block: B:340:0x051d  */
    /* JADX WARN: Code duplicated, block: B:342:0x0525  */
    /* JADX WARN: Code duplicated, block: B:343:0x0529  */
    /* JADX WARN: Code duplicated, block: B:345:0x0531  */
    /* JADX WARN: Code duplicated, block: B:346:0x0535  */
    /* JADX WARN: Code duplicated, block: B:348:0x053d  */
    /* JADX WARN: Code duplicated, block: B:349:0x0541  */
    /* JADX WARN: Code duplicated, block: B:351:0x0549  */
    /* JADX WARN: Code duplicated, block: B:352:0x054d  */
    /* JADX WARN: Code duplicated, block: B:354:0x0555  */
    /* JADX WARN: Code duplicated, block: B:355:0x0559  */
    /* JADX WARN: Code duplicated, block: B:357:0x0561  */
    /* JADX WARN: Code duplicated, block: B:358:0x0565  */
    /* JADX WARN: Code duplicated, block: B:35:0x006e  */
    /* JADX WARN: Code duplicated, block: B:360:0x056d  */
    /* JADX WARN: Code duplicated, block: B:361:0x0571  */
    /* JADX WARN: Code duplicated, block: B:363:0x0579  */
    /* JADX WARN: Code duplicated, block: B:364:0x057d  */
    /* JADX WARN: Code duplicated, block: B:366:0x0585  */
    /* JADX WARN: Code duplicated, block: B:367:0x0589  */
    /* JADX WARN: Code duplicated, block: B:369:0x0591  */
    /* JADX WARN: Code duplicated, block: B:370:0x0595  */
    /* JADX WARN: Code duplicated, block: B:372:0x059d  */
    /* JADX WARN: Code duplicated, block: B:373:0x05a1  */
    /* JADX WARN: Code duplicated, block: B:375:0x05a9  */
    /* JADX WARN: Code duplicated, block: B:376:0x05ad  */
    /* JADX WARN: Code duplicated, block: B:378:0x05b5  */
    /* JADX WARN: Code duplicated, block: B:379:0x05b9  */
    /* JADX WARN: Code duplicated, block: B:381:0x05c1  */
    /* JADX WARN: Code duplicated, block: B:382:0x05c5  */
    /* JADX WARN: Code duplicated, block: B:384:0x05cd  */
    /* JADX WARN: Code duplicated, block: B:385:0x05d1  */
    /* JADX WARN: Code duplicated, block: B:387:0x05d9  */
    /* JADX WARN: Code duplicated, block: B:388:0x05dd  */
    /* JADX WARN: Code duplicated, block: B:38:0x0073 A[FALL_THROUGH] */
    /* JADX WARN: Code duplicated, block: B:390:0x05e5  */
    /* JADX WARN: Code duplicated, block: B:391:0x05e8  */
    /* JADX WARN: Code duplicated, block: B:393:0x05f0  */
    /* JADX WARN: Code duplicated, block: B:394:0x05f3  */
    /* JADX WARN: Code duplicated, block: B:396:0x05fb  */
    /* JADX WARN: Code duplicated, block: B:397:0x05ff  */
    /* JADX WARN: Code duplicated, block: B:399:0x0607  */
    /* JADX WARN: Code duplicated, block: B:39:0x0076 A[Catch: all -> 0x075b, TRY_ENTER, TryCatch #0 {, blocks: (B:7:0x000d, B:9:0x0011, B:11:0x001e, B:491:0x0753, B:39:0x0076, B:41:0x007c, B:44:0x0087, B:46:0x008d, B:471:0x071a, B:492:0x0757), top: B:500:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:400:0x060b  */
    /* JADX WARN: Code duplicated, block: B:402:0x0613  */
    /* JADX WARN: Code duplicated, block: B:403:0x0617  */
    /* JADX WARN: Code duplicated, block: B:405:0x061f  */
    /* JADX WARN: Code duplicated, block: B:406:0x0623  */
    /* JADX WARN: Code duplicated, block: B:408:0x062b  */
    /* JADX WARN: Code duplicated, block: B:409:0x062f  */
    /* JADX WARN: Code duplicated, block: B:411:0x0637  */
    /* JADX WARN: Code duplicated, block: B:412:0x063b  */
    /* JADX WARN: Code duplicated, block: B:414:0x0643  */
    /* JADX WARN: Code duplicated, block: B:415:0x0647  */
    /* JADX WARN: Code duplicated, block: B:417:0x064f  */
    /* JADX WARN: Code duplicated, block: B:418:0x0653  */
    /* JADX WARN: Code duplicated, block: B:420:0x065b  */
    /* JADX WARN: Code duplicated, block: B:421:0x065f  */
    /* JADX WARN: Code duplicated, block: B:423:0x0667  */
    /* JADX WARN: Code duplicated, block: B:424:0x066b  */
    /* JADX WARN: Code duplicated, block: B:426:0x0673  */
    /* JADX WARN: Code duplicated, block: B:427:0x0677  */
    /* JADX WARN: Code duplicated, block: B:429:0x067f  */
    /* JADX WARN: Code duplicated, block: B:430:0x0683  */
    /* JADX WARN: Code duplicated, block: B:432:0x068b  */
    /* JADX WARN: Code duplicated, block: B:433:0x068f  */
    /* JADX WARN: Code duplicated, block: B:435:0x0697  */
    /* JADX WARN: Code duplicated, block: B:436:0x069b  */
    /* JADX WARN: Code duplicated, block: B:438:0x06a3  */
    /* JADX WARN: Code duplicated, block: B:439:0x06a7  */
    /* JADX WARN: Code duplicated, block: B:441:0x06af  */
    /* JADX WARN: Code duplicated, block: B:442:0x06b3  */
    /* JADX WARN: Code duplicated, block: B:444:0x06bb  */
    /* JADX WARN: Code duplicated, block: B:445:0x06be  */
    /* JADX WARN: Code duplicated, block: B:447:0x06c6  */
    /* JADX WARN: Code duplicated, block: B:448:0x06c9  */
    /* JADX WARN: Code duplicated, block: B:44:0x0087 A[Catch: all -> 0x075b, TryCatch #0 {, blocks: (B:7:0x000d, B:9:0x0011, B:11:0x001e, B:491:0x0753, B:39:0x0076, B:41:0x007c, B:44:0x0087, B:46:0x008d, B:471:0x071a, B:492:0x0757), top: B:500:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:450:0x06d1  */
    /* JADX WARN: Code duplicated, block: B:451:0x06d4  */
    /* JADX WARN: Code duplicated, block: B:453:0x06dc  */
    /* JADX WARN: Code duplicated, block: B:454:0x06df  */
    /* JADX WARN: Code duplicated, block: B:456:0x06e7  */
    /* JADX WARN: Code duplicated, block: B:457:0x06ea  */
    /* JADX WARN: Code duplicated, block: B:459:0x06f2  */
    /* JADX WARN: Code duplicated, block: B:460:0x06f5  */
    /* JADX WARN: Code duplicated, block: B:462:0x06fd  */
    /* JADX WARN: Code duplicated, block: B:463:0x0700  */
    /* JADX WARN: Code duplicated, block: B:465:0x0708  */
    /* JADX WARN: Code duplicated, block: B:466:0x070b  */
    /* JADX WARN: Code duplicated, block: B:468:0x0713  */
    /* JADX WARN: Code duplicated, block: B:469:0x0716  */
    /* JADX WARN: Code duplicated, block: B:46:0x008d A[Catch: all -> 0x075b, TRY_LEAVE, TryCatch #0 {, blocks: (B:7:0x000d, B:9:0x0011, B:11:0x001e, B:491:0x0753, B:39:0x0076, B:41:0x007c, B:44:0x0087, B:46:0x008d, B:471:0x071a, B:492:0x0757), top: B:500:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:471:0x071a A[Catch: all -> 0x075b, TRY_ENTER, TRY_LEAVE, TryCatch #0 {, blocks: (B:7:0x000d, B:9:0x0011, B:11:0x001e, B:491:0x0753, B:39:0x0076, B:41:0x007c, B:44:0x0087, B:46:0x008d, B:471:0x071a, B:492:0x0757), top: B:500:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:474:0x0725  */
    /* JADX WARN: Code duplicated, block: B:476:0x072a  */
    /* JADX WARN: Code duplicated, block: B:479:0x0730  */
    /* JADX WARN: Code duplicated, block: B:482:0x073a  */
    /* JADX WARN: Code duplicated, block: B:484:0x0742  */
    /* JADX WARN: Code duplicated, block: B:485:0x0744  */
    /* JADX WARN: Code duplicated, block: B:487:0x074c  */
    /* JADX WARN: Code duplicated, block: B:489:0x074f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:49:0x0098  */
    /* JADX WARN: Code duplicated, block: B:51:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:52:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:54:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:55:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:57:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:58:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:60:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:61:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:63:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:64:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:66:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:67:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:69:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:70:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:72:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:73:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:75:0x0100  */
    /* JADX WARN: Code duplicated, block: B:76:0x0104  */
    /* JADX WARN: Code duplicated, block: B:78:0x010c  */
    /* JADX WARN: Code duplicated, block: B:79:0x0110  */
    /* JADX WARN: Code duplicated, block: B:81:0x0118  */
    /* JADX WARN: Code duplicated, block: B:82:0x011c  */
    /* JADX WARN: Code duplicated, block: B:84:0x0124  */
    /* JADX WARN: Code duplicated, block: B:85:0x0128  */
    /* JADX WARN: Code duplicated, block: B:87:0x0130  */
    /* JADX WARN: Code duplicated, block: B:88:0x0134  */
    /* JADX WARN: Code duplicated, block: B:90:0x013c  */
    /* JADX WARN: Code duplicated, block: B:91:0x0140  */
    /* JADX WARN: Code duplicated, block: B:93:0x0148  */
    /* JADX WARN: Code duplicated, block: B:94:0x014c  */
    /* JADX WARN: Code duplicated, block: B:96:0x0154  */
    /* JADX WARN: Code duplicated, block: B:97:0x0158  */
    /* JADX WARN: Code duplicated, block: B:99:0x0160  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    protected static final boolean zzaG(String str) {
        String str2;
        String str3;
        int iHashCode;
        byte b;
        boolean z = false;
        if (str.startsWith("OMX.google")) {
            return false;
        }
        synchronized (zzaii.class) {
            if (!zzd) {
                byte b2 = 4;
                byte b3 = -1;
                if (zzaht.zza <= 28) {
                    String str4 = zzaht.zzb;
                    switch (str4.hashCode()) {
                        case -1339091551:
                            if (!str4.equals("dangal")) {
                                b = -1;
                            } else {
                                b = 0;
                            }
                            break;
                        case -1220081023:
                            if (!str4.equals("dangalFHD")) {
                                b = -1;
                            } else {
                                b = 2;
                            }
                            break;
                        case -1220066608:
                            if (!str4.equals("dangalUHD")) {
                                b = -1;
                            } else {
                                b = 1;
                            }
                            break;
                        case -1012436106:
                            if (!str4.equals("oneday")) {
                                b = -1;
                            } else {
                                b = 6;
                            }
                            break;
                        case -64886864:
                            if (!str4.equals("magnolia")) {
                                b = -1;
                            } else {
                                b = 3;
                            }
                            break;
                        case 3415681:
                            if (!str4.equals("once")) {
                                b = -1;
                            } else {
                                b = 5;
                            }
                            break;
                        case 825323514:
                            if (!str4.equals("machuca")) {
                                b = -1;
                            } else {
                                b = 4;
                            }
                            break;
                        default:
                            b = -1;
                            break;
                    }
                    switch (b) {
                        default:
                            if (zzaht.zza <= 27 || !"HWEML".equals(zzaht.zzb)) {
                                if (zzaht.zza <= 26) {
                                    str2 = zzaht.zzb;
                                    switch (str2.hashCode()) {
                                        case -2144781245:
                                            if (!str2.equals("GIONEE_SWW1609")) {
                                                b2 = -1;
                                            } else {
                                                b2 = 54;
                                            }
                                            break;
                                        case -2144781185:
                                            if (!str2.equals("GIONEE_SWW1627")) {
                                                b2 = -1;
                                            } else {
                                                b2 = 55;
                                            }
                                            break;
                                        case -2144781160:
                                            if (!str2.equals("GIONEE_SWW1631")) {
                                                b2 = -1;
                                            } else {
                                                b2 = 56;
                                            }
                                            break;
                                        case -2097309513:
                                            if (!str2.equals("K50a40")) {
                                                b2 = -1;
                                            } else {
                                                b2 = 74;
                                            }
                                            break;
                                        case -2022874474:
                                            if (!str2.equals("CP8676_I02")) {
                                                b2 = -1;
                                            } else {
                                                b2 = Ascii.SYN;
                                            }
                                            break;
                                        case -1978993182:
                                            if (!str2.equals("NX541J")) {
                                                b2 = -1;
                                            } else {
                                                b2 = 89;
                                            }
                                            break;
                                        case -1978990237:
                                            if (!str2.equals("NX573J")) {
                                                b2 = -1;
                                            } else {
                                                b2 = 90;
                                            }
                                            break;
                                        case -1936688988:
                                            if (!str2.equals("PGN528")) {
                                                b2 = -1;
                                            } else {
                                                b2 = 101;
                                            }
                                            break;
                                        case -1936688066:
                                            if (!str2.equals("PGN610")) {
                                                b2 = -1;
                                            } else {
                                                b2 = 102;
                                            }
                                            break;
                                        case -1936688065:
                                            if (!str2.equals("PGN611")) {
                                                b2 = -1;
                                            } else {
                                                b2 = 103;
                                            }
                                            break;
                                        case -1931988508:
                                            if (!str2.equals("AquaPowerM")) {
                                                b2 = -1;
                                            } else {
                                                b2 = Ascii.CR;
                                            }
                                            break;
                                        case -1885099851:
                                            if (!str2.equals("RAIJIN")) {
                                                b2 = -1;
                                            } else {
                                                b2 = 116;
                                            }
                                            break;
                                        case -1696512866:
                                            if (!str2.equals("XT1663")) {
                                                b2 = -1;
                                            } else {
                                                b2 = 137;
                                            }
                                            break;
                                        case -1680025915:
                                            if (!str2.equals("ComioS1")) {
                                                b2 = -1;
                                            } else {
                                                b2 = Ascii.NAK;
                                            }
                                            break;
                                        case -1615810839:
                                            if (!str2.equals("Phantom6")) {
                                                b2 = -1;
                                            } else {
                                                b2 = 104;
                                            }
                                            break;
                                        case -1600724499:
                                            if (!str2.equals("pacificrim")) {
                                                b2 = -1;
                                            } else {
                                                b2 = 95;
                                            }
                                            break;
                                        case -1554255044:
                                            if (!str2.equals("vernee_M5")) {
                                                b2 = -1;
                                            } else {
                                                b2 = 130;
                                            }
                                            break;
                                        case -1481772737:
                                            if (!str2.equals("panell_dl")) {
                                                b2 = -1;
                                            } else {
                                                b2 = 97;
                                            }
                                            break;
                                        case -1481772730:
                                            if (!str2.equals("panell_ds")) {
                                                b2 = -1;
                                            } else {
                                                b2 = 98;
                                            }
                                            break;
                                        case -1481772729:
                                            if (!str2.equals("panell_dt")) {
                                                b2 = -1;
                                            } else {
                                                b2 = 99;
                                            }
                                            break;
                                        case -1320080169:
                                            if (!str2.equals("GiONEE_GBL7319")) {
                                                b2 = -1;
                                            } else {
                                                b2 = 52;
                                            }
                                            break;
                                        case -1217592143:
                                            if (!str2.equals("BRAVIA_ATV2")) {
                                                b2 = -1;
                                            } else {
                                                b2 = Ascii.DC2;
                                            }
                                            break;
                                        case -1180384755:
                                            if (!str2.equals("iris60")) {
                                                b2 = -1;
                                            } else {
                                                b2 = 70;
                                            }
                                            break;
                                        case -1139198265:
                                            if (!str2.equals("Slate_Pro")) {
                                                b2 = -1;
                                            } else {
                                                b2 = 118;
                                            }
                                            break;
                                        case -1052835013:
                                            if (!str2.equals("namath")) {
                                                b2 = -1;
                                            } else {
                                                b2 = 87;
                                            }
                                            break;
                                        case -993250464:
                                            if (!str2.equals("A10-70F")) {
                                                b2 = -1;
                                            } else {
                                                b2 = 5;
                                            }
                                            break;
                                        case -993250458:
                                            if (!str2.equals("A10-70L")) {
                                                b2 = -1;
                                            } else {
                                                b2 = 6;
                                            }
                                            break;
                                        case -965403638:
                                            if (!str2.equals("s905x018")) {
                                                b2 = -1;
                                            } else {
                                                b2 = 120;
                                            }
                                            break;
                                        case -958336948:
                                            if (!str2.equals("ELUGA_Ray_X")) {
                                                b2 = -1;
                                            } else {
                                                b2 = 34;
                                            }
                                            break;
                                        case -879245230:
                                            if (!str2.equals("tcl_eu")) {
                                                b2 = -1;
                                            } else {
                                                b2 = 126;
                                            }
                                            break;
                                        case -842500323:
                                            if (!str2.equals("nicklaus_f")) {
                                                b2 = -1;
                                            } else {
                                                b2 = 88;
                                            }
                                            break;
                                        case -821392978:
                                            if (!str2.equals("A7000-a")) {
                                                b2 = -1;
                                            } else {
                                                b2 = 9;
                                            }
                                            break;
                                        case -797483286:
                                            if (!str2.equals("SVP-DTV15")) {
                                                b2 = -1;
                                            } else {
                                                b2 = 119;
                                            }
                                            break;
                                        case -794946968:
                                            if (!str2.equals("watson")) {
                                                b2 = -1;
                                            } else {
                                                b2 = 131;
                                            }
                                            break;
                                        case -788334647:
                                            if (!str2.equals("whyred")) {
                                                b2 = -1;
                                            } else {
                                                b2 = 132;
                                            }
                                            break;
                                        case -782144577:
                                            if (!str2.equals("OnePlus5T")) {
                                                b2 = -1;
                                            } else {
                                                b2 = 91;
                                            }
                                            break;
                                        case -575125681:
                                            if (!str2.equals("GiONEE_CBL7513")) {
                                                b2 = -1;
                                            } else {
                                                b2 = 51;
                                            }
                                            break;
                                        case -521118391:
                                            if (!str2.equals("GIONEE_GBL7360")) {
                                                b2 = -1;
                                            } else {
                                                b2 = 53;
                                            }
                                            break;
                                        case -430914369:
                                            if (!str2.equals("Pixi4-7_3G")) {
                                                b2 = -1;
                                            } else {
                                                b2 = 105;
                                            }
                                            break;
                                        case -290434366:
                                            if (!str2.equals("taido_row")) {
                                                b2 = -1;
                                            } else {
                                                b2 = 121;
                                            }
                                            break;
                                        case -282781963:
                                            if (!str2.equals("BLACK-1X")) {
                                                b2 = -1;
                                            } else {
                                                b2 = 17;
                                            }
                                            break;
                                        case -277133239:
                                            if (!str2.equals("Z12_PRO")) {
                                                b2 = -1;
                                            } else {
                                                b2 = 138;
                                            }
                                            break;
                                        case -173639913:
                                            if (!str2.equals("ELUGA_A3_Pro")) {
                                                b2 = -1;
                                            } else {
                                                b2 = Ascii.US;
                                            }
                                            break;
                                        case -56598463:
                                            if (!str2.equals("woods_fn")) {
                                                b2 = -1;
                                            } else {
                                                b2 = 134;
                                            }
                                            break;
                                        case 2126:
                                            if (!str2.equals("C1")) {
                                                b2 = -1;
                                            } else {
                                                b2 = Ascii.DC4;
                                            }
                                            break;
                                        case 2564:
                                            if (!str2.equals("Q5")) {
                                                b2 = -1;
                                            } else {
                                                b2 = 113;
                                            }
                                            break;
                                        case 2715:
                                            if (!str2.equals("V1")) {
                                                b2 = -1;
                                            } else {
                                                b2 = 127;
                                            }
                                            break;
                                        case 2719:
                                            if (!str2.equals("V5")) {
                                                b2 = -1;
                                            } else {
                                                b2 = 129;
                                            }
                                            break;
                                        case 3091:
                                            if (!str2.equals("b5")) {
                                                b2 = -1;
                                            } else {
                                                b2 = Ascii.DLE;
                                            }
                                            break;
                                        case 3483:
                                            if (!str2.equals("mh")) {
                                                b2 = -1;
                                            } else {
                                                b2 = 84;
                                            }
                                            break;
                                        case 73405:
                                            if (!str2.equals("JGZ")) {
                                                b2 = -1;
                                            } else {
                                                b2 = 73;
                                            }
                                            break;
                                        case 75537:
                                            if (!str2.equals("M04")) {
                                                b2 = -1;
                                            } else {
                                                b2 = 79;
                                            }
                                            break;
                                        case 75739:
                                            if (!str2.equals("M5c")) {
                                                b2 = -1;
                                            } else {
                                                b2 = 80;
                                            }
                                            break;
                                        case 76779:
                                            if (!str2.equals("MX6")) {
                                                b2 = -1;
                                            } else {
                                                b2 = 86;
                                            }
                                            break;
                                        case 78669:
                                            if (!str2.equals("P85")) {
                                                b2 = -1;
                                            } else {
                                                b2 = 94;
                                            }
                                            break;
                                        case 79305:
                                            if (!str2.equals("PLE")) {
                                                b2 = -1;
                                            } else {
                                                b2 = 107;
                                            }
                                            break;
                                        case 80618:
                                            if (!str2.equals("QX1")) {
                                                b2 = -1;
                                            } else {
                                                b2 = 115;
                                            }
                                            break;
                                        case 88274:
                                            if (!str2.equals("Z80")) {
                                                b2 = -1;
                                            } else {
                                                b2 = 139;
                                            }
                                            break;
                                        case 98846:
                                            if (!str2.equals("cv1")) {
                                                b2 = -1;
                                            } else {
                                                b2 = Ascii.SUB;
                                            }
                                            break;
                                        case 98848:
                                            if (!str2.equals("cv3")) {
                                                b2 = -1;
                                            } else {
                                                b2 = Ascii.ESC;
                                            }
                                            break;
                                        case 99329:
                                            if (!str2.equals("deb")) {
                                                b2 = -1;
                                            } else {
                                                b2 = Ascii.FS;
                                            }
                                            break;
                                        case 101481:
                                            if (!str2.equals("flo")) {
                                                b2 = -1;
                                            } else {
                                                b2 = 49;
                                            }
                                            break;
                                        case 1513190:
                                            if (!str2.equals("1601")) {
                                                b2 = -1;
                                            } else {
                                                b2 = 0;
                                            }
                                            break;
                                        case 1514184:
                                            if (!str2.equals("1713")) {
                                                b2 = -1;
                                            } else {
                                                b2 = 1;
                                            }
                                            break;
                                        case 1514185:
                                            if (!str2.equals("1714")) {
                                                b2 = -1;
                                            } else {
                                                b2 = 2;
                                            }
                                            break;
                                        case 2133089:
                                            if (!str2.equals("F01H")) {
                                                b2 = -1;
                                            } else {
                                                b2 = 36;
                                            }
                                            break;
                                        case 2133091:
                                            if (!str2.equals("F01J")) {
                                                b2 = -1;
                                            } else {
                                                b2 = 37;
                                            }
                                            break;
                                        case 2133120:
                                            if (!str2.equals("F02H")) {
                                                b2 = -1;
                                            } else {
                                                b2 = 38;
                                            }
                                            break;
                                        case 2133151:
                                            if (!str2.equals("F03H")) {
                                                b2 = -1;
                                            } else {
                                                b2 = 39;
                                            }
                                            break;
                                        case 2133182:
                                            if (!str2.equals("F04H")) {
                                                b2 = -1;
                                            } else {
                                                b2 = 40;
                                            }
                                            break;
                                        case 2133184:
                                            if (!str2.equals("F04J")) {
                                                b2 = -1;
                                            } else {
                                                b2 = 41;
                                            }
                                            break;
                                        case 2436959:
                                            if (!str2.equals("P681")) {
                                                b2 = -1;
                                            } else {
                                                b2 = 93;
                                            }
                                            break;
                                        case 2463773:
                                            if (!str2.equals("Q350")) {
                                                b2 = -1;
                                            } else {
                                                b2 = 109;
                                            }
                                            break;
                                        case 2464648:
                                            if (!str2.equals("Q427")) {
                                                b2 = -1;
                                            } else {
                                                b2 = 111;
                                            }
                                            break;
                                        case 2689555:
                                            if (!str2.equals("XE2X")) {
                                                b2 = -1;
                                            } else {
                                                b2 = 136;
                                            }
                                            break;
                                        case 3154429:
                                            if (!str2.equals("fugu")) {
                                                b2 = -1;
                                            } else {
                                                b2 = 50;
                                            }
                                            break;
                                        case 3284551:
                                            if (!str2.equals("kate")) {
                                                b2 = -1;
                                            } else {
                                                b2 = 75;
                                            }
                                            break;
                                        case 3351335:
                                            if (!str2.equals("mido")) {
                                                b2 = -1;
                                            } else {
                                                b2 = 85;
                                            }
                                            break;
                                        case 3386211:
                                            if (!str2.equals("p212")) {
                                                b2 = -1;
                                            } else {
                                                b2 = 92;
                                            }
                                            break;
                                        case 41325051:
                                            if (!str2.equals("MEIZU_M5")) {
                                                b2 = -1;
                                            } else {
                                                b2 = 83;
                                            }
                                            break;
                                        case 51349633:
                                            if (!str2.equals("601LV")) {
                                                b2 = -1;
                                            } else {
                                                b2 = 3;
                                            }
                                            break;
                                        case 51350594:
                                            if (!str2.equals("602LV")) {
                                                b2 = -1;
                                            }
                                            break;
                                        case 55178625:
                                            if (!str2.equals("Aura_Note_2")) {
                                                b2 = -1;
                                            } else {
                                                b2 = Ascii.SI;
                                            }
                                            break;
                                        case 61542055:
                                            if (!str2.equals("A1601")) {
                                                b2 = -1;
                                            } else {
                                                b2 = 7;
                                            }
                                            break;
                                        case 65355429:
                                            if (!str2.equals("E5643")) {
                                                b2 = -1;
                                            } else {
                                                b2 = Ascii.RS;
                                            }
                                            break;
                                        case 66214468:
                                            if (!str2.equals("F3111")) {
                                                b2 = -1;
                                            } else {
                                                b2 = 42;
                                            }
                                            break;
                                        case 66214470:
                                            if (!str2.equals("F3113")) {
                                                b2 = -1;
                                            } else {
                                                b2 = 43;
                                            }
                                            break;
                                        case 66214473:
                                            if (!str2.equals("F3116")) {
                                                b2 = -1;
                                            } else {
                                                b2 = 44;
                                            }
                                            break;
                                        case 66215429:
                                            if (!str2.equals("F3211")) {
                                                b2 = -1;
                                            } else {
                                                b2 = 45;
                                            }
                                            break;
                                        case 66215431:
                                            if (!str2.equals("F3213")) {
                                                b2 = -1;
                                            } else {
                                                b2 = 46;
                                            }
                                            break;
                                        case 66215433:
                                            if (!str2.equals("F3215")) {
                                                b2 = -1;
                                            } else {
                                                b2 = 47;
                                            }
                                            break;
                                        case 66216390:
                                            if (!str2.equals("F3311")) {
                                                b2 = -1;
                                            } else {
                                                b2 = 48;
                                            }
                                            break;
                                        case 76402249:
                                            if (!str2.equals("PRO7S")) {
                                                b2 = -1;
                                            } else {
                                                b2 = 108;
                                            }
                                            break;
                                        case 76404105:
                                            if (!str2.equals("Q4260")) {
                                                b2 = -1;
                                            } else {
                                                b2 = 110;
                                            }
                                            break;
                                        case 76404911:
                                            if (!str2.equals("Q4310")) {
                                                b2 = -1;
                                            } else {
                                                b2 = 112;
                                            }
                                            break;
                                        case 80963634:
                                            if (!str2.equals("V23GB")) {
                                                b2 = -1;
                                            } else {
                                                b2 = 128;
                                            }
                                            break;
                                        case 82882791:
                                            if (!str2.equals("X3_HK")) {
                                                b2 = -1;
                                            } else {
                                                b2 = 135;
                                            }
                                            break;
                                        case 98715550:
                                            if (!str2.equals("i9031")) {
                                                b2 = -1;
                                            } else {
                                                b2 = 67;
                                            }
                                            break;
                                        case 101370885:
                                            if (!str2.equals("l5460")) {
                                                b2 = -1;
                                            } else {
                                                b2 = 76;
                                            }
                                            break;
                                        case 102844228:
                                            if (!str2.equals("le_x6")) {
                                                b2 = -1;
                                            } else {
                                                b2 = 77;
                                            }
                                            break;
                                        case 165221241:
                                            if (!str2.equals("A2016a40")) {
                                                b2 = -1;
                                            } else {
                                                b2 = 8;
                                            }
                                            break;
                                        case 182191441:
                                            if (!str2.equals("CPY83_I00")) {
                                                b2 = -1;
                                            } else {
                                                b2 = Ascii.EM;
                                            }
                                            break;
                                        case 245388979:
                                            if (!str2.equals("marino_f")) {
                                                b2 = -1;
                                            } else {
                                                b2 = 82;
                                            }
                                            break;
                                        case 287431619:
                                            if (!str2.equals("griffin")) {
                                                b2 = -1;
                                            } else {
                                                b2 = 60;
                                            }
                                            break;
                                        case 307593612:
                                            if (!str2.equals("A7010a48")) {
                                                b2 = -1;
                                            } else {
                                                b2 = Ascii.VT;
                                            }
                                            break;
                                        case 308517133:
                                            if (!str2.equals("A7020a48")) {
                                                b2 = -1;
                                            } else {
                                                b2 = Ascii.FF;
                                            }
                                            break;
                                        case 316215098:
                                            if (!str2.equals("TB3-730F")) {
                                                b2 = -1;
                                            } else {
                                                b2 = 122;
                                            }
                                            break;
                                        case 316215116:
                                            if (!str2.equals("TB3-730X")) {
                                                b2 = -1;
                                            } else {
                                                b2 = 123;
                                            }
                                            break;
                                        case 316246811:
                                            if (!str2.equals("TB3-850F")) {
                                                b2 = -1;
                                            } else {
                                                b2 = 124;
                                            }
                                            break;
                                        case 316246818:
                                            if (!str2.equals("TB3-850M")) {
                                                b2 = -1;
                                            } else {
                                                b2 = 125;
                                            }
                                            break;
                                        case 407160593:
                                            if (!str2.equals("Pixi5-10_4G")) {
                                                b2 = -1;
                                            } else {
                                                b2 = 106;
                                            }
                                            break;
                                        case 507412548:
                                            if (!str2.equals("QM16XE_U")) {
                                                b2 = -1;
                                            } else {
                                                b2 = 114;
                                            }
                                            break;
                                        case 793982701:
                                            if (!str2.equals("GIONEE_WBL5708")) {
                                                b2 = -1;
                                            } else {
                                                b2 = 57;
                                            }
                                            break;
                                        case 794038622:
                                            if (!str2.equals("GIONEE_WBL7365")) {
                                                b2 = -1;
                                            } else {
                                                b2 = 58;
                                            }
                                            break;
                                        case 794040393:
                                            if (!str2.equals("GIONEE_WBL7519")) {
                                                b2 = -1;
                                            } else {
                                                b2 = 59;
                                            }
                                            break;
                                        case 835649806:
                                            if (!str2.equals("manning")) {
                                                b2 = -1;
                                            } else {
                                                b2 = 81;
                                            }
                                            break;
                                        case 917340916:
                                            if (!str2.equals("A7000plus")) {
                                                b2 = -1;
                                            } else {
                                                b2 = 10;
                                            }
                                            break;
                                        case 958008161:
                                            if (!str2.equals("j2xlteins")) {
                                                b2 = -1;
                                            } else {
                                                b2 = 72;
                                            }
                                            break;
                                        case 1060579533:
                                            if (!str2.equals("panell_d")) {
                                                b2 = -1;
                                            } else {
                                                b2 = 96;
                                            }
                                            break;
                                        case 1150207623:
                                            if (!str2.equals("LS-5017")) {
                                                b2 = -1;
                                            } else {
                                                b2 = 78;
                                            }
                                            break;
                                        case 1176899427:
                                            if (!str2.equals("itel_S41")) {
                                                b2 = -1;
                                            } else {
                                                b2 = 71;
                                            }
                                            break;
                                        case 1280332038:
                                            if (!str2.equals("hwALE-H")) {
                                                b2 = -1;
                                            } else {
                                                b2 = 62;
                                            }
                                            break;
                                        case 1306947716:
                                            if (!str2.equals("EverStar_S")) {
                                                b2 = -1;
                                            } else {
                                                b2 = 35;
                                            }
                                            break;
                                        case 1349174697:
                                            if (!str2.equals("htc_e56ml_dtul")) {
                                                b2 = -1;
                                            } else {
                                                b2 = 61;
                                            }
                                            break;
                                        case 1522194893:
                                            if (!str2.equals("woods_f")) {
                                                b2 = -1;
                                            } else {
                                                b2 = 133;
                                            }
                                            break;
                                        case 1691543273:
                                            if (!str2.equals("CPH1609")) {
                                                b2 = -1;
                                            } else {
                                                b2 = Ascii.ETB;
                                            }
                                            break;
                                        case 1691544261:
                                            if (!str2.equals("CPH1715")) {
                                                b2 = -1;
                                            } else {
                                                b2 = Ascii.CAN;
                                            }
                                            break;
                                        case 1709443163:
                                            if (!str2.equals("iball8735_9806")) {
                                                b2 = -1;
                                            } else {
                                                b2 = 68;
                                            }
                                            break;
                                        case 1865889110:
                                            if (!str2.equals("santoni")) {
                                                b2 = -1;
                                            } else {
                                                b2 = 117;
                                            }
                                            break;
                                        case 1906253259:
                                            if (!str2.equals("PB2-670M")) {
                                                b2 = -1;
                                            } else {
                                                b2 = 100;
                                            }
                                            break;
                                        case 1977196784:
                                            if (!str2.equals("Infinix-X572")) {
                                                b2 = -1;
                                            } else {
                                                b2 = 69;
                                            }
                                            break;
                                        case 2006372676:
                                            if (!str2.equals("BRAVIA_ATV3_4K")) {
                                                b2 = -1;
                                            } else {
                                                b2 = 19;
                                            }
                                            break;
                                        case 2019281702:
                                            if (!str2.equals("DM-01K")) {
                                                b2 = -1;
                                            } else {
                                                b2 = Ascii.GS;
                                            }
                                            break;
                                        case 2029784656:
                                            if (!str2.equals("HWBLN-H")) {
                                                b2 = -1;
                                            } else {
                                                b2 = 63;
                                            }
                                            break;
                                        case 2030379515:
                                            if (!str2.equals("HWCAM-H")) {
                                                b2 = -1;
                                            } else {
                                                b2 = SignedBytes.MAX_POWER_OF_TWO;
                                            }
                                            break;
                                        case 2033393791:
                                            if (!str2.equals("ASUS_X00AD_2")) {
                                                b2 = -1;
                                            } else {
                                                b2 = Ascii.SO;
                                            }
                                            break;
                                        case 2047190025:
                                            if (!str2.equals("ELUGA_Note")) {
                                                b2 = -1;
                                            } else {
                                                b2 = 32;
                                            }
                                            break;
                                        case 2047252157:
                                            if (!str2.equals("ELUGA_Prim")) {
                                                b2 = -1;
                                            } else {
                                                b2 = 33;
                                            }
                                            break;
                                        case 2048319463:
                                            if (!str2.equals("HWVNS-H")) {
                                                b2 = -1;
                                            } else {
                                                b2 = 65;
                                            }
                                            break;
                                        case 2048855701:
                                            if (!str2.equals("HWWAS-H")) {
                                                b2 = -1;
                                            } else {
                                                b2 = 66;
                                            }
                                            break;
                                        default:
                                            b2 = -1;
                                            break;
                                    }
                                    switch (b2) {
                                        default:
                                            str3 = zzaht.zzd;
                                            iHashCode = str3.hashCode();
                                            if (iHashCode != -594534941) {
                                                if (iHashCode != 2006354) {
                                                    if (iHashCode == 2006367 && str3.equals("AFTN")) {
                                                        b3 = 1;
                                                    }
                                                } else if (str3.equals("AFTA")) {
                                                    b3 = 0;
                                                }
                                            } else if (str3.equals("JSN-L21")) {
                                                b3 = 2;
                                            }
                                            if (b3 != 0 || b3 == 1 || b3 == 2) {
                                            }
                                        case 0:
                                        case 1:
                                        case 2:
                                        case 3:
                                        case 4:
                                        case 5:
                                        case 6:
                                        case 7:
                                        case 8:
                                        case 9:
                                        case 10:
                                        case 11:
                                        case 12:
                                        case 13:
                                        case 14:
                                        case 15:
                                        case 16:
                                        case 17:
                                        case 18:
                                        case 19:
                                        case 20:
                                        case 21:
                                        case 22:
                                        case 23:
                                        case 24:
                                        case 25:
                                        case 26:
                                        case 27:
                                        case 28:
                                        case 29:
                                        case 30:
                                        case 31:
                                        case 32:
                                        case 33:
                                        case 34:
                                        case 35:
                                        case 36:
                                        case 37:
                                        case 38:
                                        case 39:
                                        case 40:
                                        case 41:
                                        case 42:
                                        case 43:
                                        case 44:
                                        case 45:
                                        case 46:
                                        case 47:
                                        case 48:
                                        case 49:
                                        case 50:
                                        case 51:
                                        case 52:
                                        case 53:
                                        case 54:
                                        case 55:
                                        case 56:
                                        case 57:
                                        case 58:
                                        case 59:
                                        case 60:
                                        case 61:
                                        case 62:
                                        case 63:
                                        case 64:
                                        case 65:
                                        case 66:
                                        case 67:
                                        case 68:
                                        case 69:
                                        case 70:
                                        case 71:
                                        case 72:
                                        case 73:
                                        case 74:
                                        case 75:
                                        case 76:
                                        case 77:
                                        case 78:
                                        case 79:
                                        case 80:
                                        case 81:
                                        case 82:
                                        case 83:
                                        case 84:
                                        case 85:
                                        case 86:
                                        case 87:
                                        case 88:
                                        case 89:
                                        case 90:
                                        case 91:
                                        case 92:
                                        case 93:
                                        case 94:
                                        case 95:
                                        case 96:
                                        case 97:
                                        case 98:
                                        case 99:
                                        case 100:
                                        case 101:
                                        case 102:
                                        case 103:
                                        case 104:
                                        case 105:
                                        case 106:
                                        case 107:
                                        case 108:
                                        case 109:
                                        case 110:
                                        case 111:
                                        case 112:
                                        case 113:
                                        case 114:
                                        case 115:
                                        case 116:
                                        case 117:
                                        case 118:
                                        case 119:
                                        case 120:
                                        case 121:
                                        case 122:
                                        case 123:
                                        case 124:
                                        case 125:
                                        case 126:
                                        case 127:
                                        case 128:
                                        case TsExtractor.TS_STREAM_TYPE_AC3 /* 129 */:
                                        case TsExtractor.TS_STREAM_TYPE_HDMV_DTS /* 130 */:
                                        case 131:
                                        case 132:
                                        case 133:
                                        case TsExtractor.TS_STREAM_TYPE_SPLICE_INFO /* 134 */:
                                        case TsExtractor.TS_STREAM_TYPE_E_AC3 /* 135 */:
                                        case 136:
                                        case 137:
                                        case TsExtractor.TS_STREAM_TYPE_DTS /* 138 */:
                                        case 139:
                                            z = true;
                                            break;
                                    }
                                }
                            }
                        case 0:
                        case 1:
                        case 2:
                        case 3:
                        case 4:
                        case 5:
                        case 6:
                            z = true;
                            break;
                    }
                } else if (zzaht.zza <= 27) {
                    if (zzaht.zza <= 26) {
                        str2 = zzaht.zzb;
                        switch (str2.hashCode()) {
                            case -2144781245:
                                if (!str2.equals("GIONEE_SWW1609")) {
                                    b2 = -1;
                                } else {
                                    b2 = 54;
                                }
                                break;
                            case -2144781185:
                                if (!str2.equals("GIONEE_SWW1627")) {
                                    b2 = -1;
                                } else {
                                    b2 = 55;
                                }
                                break;
                            case -2144781160:
                                if (!str2.equals("GIONEE_SWW1631")) {
                                    b2 = -1;
                                } else {
                                    b2 = 56;
                                }
                                break;
                            case -2097309513:
                                if (!str2.equals("K50a40")) {
                                    b2 = -1;
                                } else {
                                    b2 = 74;
                                }
                                break;
                            case -2022874474:
                                if (!str2.equals("CP8676_I02")) {
                                    b2 = -1;
                                } else {
                                    b2 = Ascii.SYN;
                                }
                                break;
                            case -1978993182:
                                if (!str2.equals("NX541J")) {
                                    b2 = -1;
                                } else {
                                    b2 = 89;
                                }
                                break;
                            case -1978990237:
                                if (!str2.equals("NX573J")) {
                                    b2 = -1;
                                } else {
                                    b2 = 90;
                                }
                                break;
                            case -1936688988:
                                if (!str2.equals("PGN528")) {
                                    b2 = -1;
                                } else {
                                    b2 = 101;
                                }
                                break;
                            case -1936688066:
                                if (!str2.equals("PGN610")) {
                                    b2 = -1;
                                } else {
                                    b2 = 102;
                                }
                                break;
                            case -1936688065:
                                if (!str2.equals("PGN611")) {
                                    b2 = -1;
                                } else {
                                    b2 = 103;
                                }
                                break;
                            case -1931988508:
                                if (!str2.equals("AquaPowerM")) {
                                    b2 = -1;
                                } else {
                                    b2 = Ascii.CR;
                                }
                                break;
                            case -1885099851:
                                if (!str2.equals("RAIJIN")) {
                                    b2 = -1;
                                } else {
                                    b2 = 116;
                                }
                                break;
                            case -1696512866:
                                if (!str2.equals("XT1663")) {
                                    b2 = -1;
                                } else {
                                    b2 = 137;
                                }
                                break;
                            case -1680025915:
                                if (!str2.equals("ComioS1")) {
                                    b2 = -1;
                                } else {
                                    b2 = Ascii.NAK;
                                }
                                break;
                            case -1615810839:
                                if (!str2.equals("Phantom6")) {
                                    b2 = -1;
                                } else {
                                    b2 = 104;
                                }
                                break;
                            case -1600724499:
                                if (!str2.equals("pacificrim")) {
                                    b2 = -1;
                                } else {
                                    b2 = 95;
                                }
                                break;
                            case -1554255044:
                                if (!str2.equals("vernee_M5")) {
                                    b2 = -1;
                                } else {
                                    b2 = 130;
                                }
                                break;
                            case -1481772737:
                                if (!str2.equals("panell_dl")) {
                                    b2 = -1;
                                } else {
                                    b2 = 97;
                                }
                                break;
                            case -1481772730:
                                if (!str2.equals("panell_ds")) {
                                    b2 = -1;
                                } else {
                                    b2 = 98;
                                }
                                break;
                            case -1481772729:
                                if (!str2.equals("panell_dt")) {
                                    b2 = -1;
                                } else {
                                    b2 = 99;
                                }
                                break;
                            case -1320080169:
                                if (!str2.equals("GiONEE_GBL7319")) {
                                    b2 = -1;
                                } else {
                                    b2 = 52;
                                }
                                break;
                            case -1217592143:
                                if (!str2.equals("BRAVIA_ATV2")) {
                                    b2 = -1;
                                } else {
                                    b2 = Ascii.DC2;
                                }
                                break;
                            case -1180384755:
                                if (!str2.equals("iris60")) {
                                    b2 = -1;
                                } else {
                                    b2 = 70;
                                }
                                break;
                            case -1139198265:
                                if (!str2.equals("Slate_Pro")) {
                                    b2 = -1;
                                } else {
                                    b2 = 118;
                                }
                                break;
                            case -1052835013:
                                if (!str2.equals("namath")) {
                                    b2 = -1;
                                } else {
                                    b2 = 87;
                                }
                                break;
                            case -993250464:
                                if (!str2.equals("A10-70F")) {
                                    b2 = -1;
                                } else {
                                    b2 = 5;
                                }
                                break;
                            case -993250458:
                                if (!str2.equals("A10-70L")) {
                                    b2 = -1;
                                } else {
                                    b2 = 6;
                                }
                                break;
                            case -965403638:
                                if (!str2.equals("s905x018")) {
                                    b2 = -1;
                                } else {
                                    b2 = 120;
                                }
                                break;
                            case -958336948:
                                if (!str2.equals("ELUGA_Ray_X")) {
                                    b2 = -1;
                                } else {
                                    b2 = 34;
                                }
                                break;
                            case -879245230:
                                if (!str2.equals("tcl_eu")) {
                                    b2 = -1;
                                } else {
                                    b2 = 126;
                                }
                                break;
                            case -842500323:
                                if (!str2.equals("nicklaus_f")) {
                                    b2 = -1;
                                } else {
                                    b2 = 88;
                                }
                                break;
                            case -821392978:
                                if (!str2.equals("A7000-a")) {
                                    b2 = -1;
                                } else {
                                    b2 = 9;
                                }
                                break;
                            case -797483286:
                                if (!str2.equals("SVP-DTV15")) {
                                    b2 = -1;
                                } else {
                                    b2 = 119;
                                }
                                break;
                            case -794946968:
                                if (!str2.equals("watson")) {
                                    b2 = -1;
                                } else {
                                    b2 = 131;
                                }
                                break;
                            case -788334647:
                                if (!str2.equals("whyred")) {
                                    b2 = -1;
                                } else {
                                    b2 = 132;
                                }
                                break;
                            case -782144577:
                                if (!str2.equals("OnePlus5T")) {
                                    b2 = -1;
                                } else {
                                    b2 = 91;
                                }
                                break;
                            case -575125681:
                                if (!str2.equals("GiONEE_CBL7513")) {
                                    b2 = -1;
                                } else {
                                    b2 = 51;
                                }
                                break;
                            case -521118391:
                                if (!str2.equals("GIONEE_GBL7360")) {
                                    b2 = -1;
                                } else {
                                    b2 = 53;
                                }
                                break;
                            case -430914369:
                                if (!str2.equals("Pixi4-7_3G")) {
                                    b2 = -1;
                                } else {
                                    b2 = 105;
                                }
                                break;
                            case -290434366:
                                if (!str2.equals("taido_row")) {
                                    b2 = -1;
                                } else {
                                    b2 = 121;
                                }
                                break;
                            case -282781963:
                                if (!str2.equals("BLACK-1X")) {
                                    b2 = -1;
                                } else {
                                    b2 = 17;
                                }
                                break;
                            case -277133239:
                                if (!str2.equals("Z12_PRO")) {
                                    b2 = -1;
                                } else {
                                    b2 = 138;
                                }
                                break;
                            case -173639913:
                                if (!str2.equals("ELUGA_A3_Pro")) {
                                    b2 = -1;
                                } else {
                                    b2 = Ascii.US;
                                }
                                break;
                            case -56598463:
                                if (!str2.equals("woods_fn")) {
                                    b2 = -1;
                                } else {
                                    b2 = 134;
                                }
                                break;
                            case 2126:
                                if (!str2.equals("C1")) {
                                    b2 = -1;
                                } else {
                                    b2 = Ascii.DC4;
                                }
                                break;
                            case 2564:
                                if (!str2.equals("Q5")) {
                                    b2 = -1;
                                } else {
                                    b2 = 113;
                                }
                                break;
                            case 2715:
                                if (!str2.equals("V1")) {
                                    b2 = -1;
                                } else {
                                    b2 = 127;
                                }
                                break;
                            case 2719:
                                if (!str2.equals("V5")) {
                                    b2 = -1;
                                } else {
                                    b2 = 129;
                                }
                                break;
                            case 3091:
                                if (!str2.equals("b5")) {
                                    b2 = -1;
                                } else {
                                    b2 = Ascii.DLE;
                                }
                                break;
                            case 3483:
                                if (!str2.equals("mh")) {
                                    b2 = -1;
                                } else {
                                    b2 = 84;
                                }
                                break;
                            case 73405:
                                if (!str2.equals("JGZ")) {
                                    b2 = -1;
                                } else {
                                    b2 = 73;
                                }
                                break;
                            case 75537:
                                if (!str2.equals("M04")) {
                                    b2 = -1;
                                } else {
                                    b2 = 79;
                                }
                                break;
                            case 75739:
                                if (!str2.equals("M5c")) {
                                    b2 = -1;
                                } else {
                                    b2 = 80;
                                }
                                break;
                            case 76779:
                                if (!str2.equals("MX6")) {
                                    b2 = -1;
                                } else {
                                    b2 = 86;
                                }
                                break;
                            case 78669:
                                if (!str2.equals("P85")) {
                                    b2 = -1;
                                } else {
                                    b2 = 94;
                                }
                                break;
                            case 79305:
                                if (!str2.equals("PLE")) {
                                    b2 = -1;
                                } else {
                                    b2 = 107;
                                }
                                break;
                            case 80618:
                                if (!str2.equals("QX1")) {
                                    b2 = -1;
                                } else {
                                    b2 = 115;
                                }
                                break;
                            case 88274:
                                if (!str2.equals("Z80")) {
                                    b2 = -1;
                                } else {
                                    b2 = 139;
                                }
                                break;
                            case 98846:
                                if (!str2.equals("cv1")) {
                                    b2 = -1;
                                } else {
                                    b2 = Ascii.SUB;
                                }
                                break;
                            case 98848:
                                if (!str2.equals("cv3")) {
                                    b2 = -1;
                                } else {
                                    b2 = Ascii.ESC;
                                }
                                break;
                            case 99329:
                                if (!str2.equals("deb")) {
                                    b2 = -1;
                                } else {
                                    b2 = Ascii.FS;
                                }
                                break;
                            case 101481:
                                if (!str2.equals("flo")) {
                                    b2 = -1;
                                } else {
                                    b2 = 49;
                                }
                                break;
                            case 1513190:
                                if (!str2.equals("1601")) {
                                    b2 = -1;
                                } else {
                                    b2 = 0;
                                }
                                break;
                            case 1514184:
                                if (!str2.equals("1713")) {
                                    b2 = -1;
                                } else {
                                    b2 = 1;
                                }
                                break;
                            case 1514185:
                                if (!str2.equals("1714")) {
                                    b2 = -1;
                                } else {
                                    b2 = 2;
                                }
                                break;
                            case 2133089:
                                if (!str2.equals("F01H")) {
                                    b2 = -1;
                                } else {
                                    b2 = 36;
                                }
                                break;
                            case 2133091:
                                if (!str2.equals("F01J")) {
                                    b2 = -1;
                                } else {
                                    b2 = 37;
                                }
                                break;
                            case 2133120:
                                if (!str2.equals("F02H")) {
                                    b2 = -1;
                                } else {
                                    b2 = 38;
                                }
                                break;
                            case 2133151:
                                if (!str2.equals("F03H")) {
                                    b2 = -1;
                                } else {
                                    b2 = 39;
                                }
                                break;
                            case 2133182:
                                if (!str2.equals("F04H")) {
                                    b2 = -1;
                                } else {
                                    b2 = 40;
                                }
                                break;
                            case 2133184:
                                if (!str2.equals("F04J")) {
                                    b2 = -1;
                                } else {
                                    b2 = 41;
                                }
                                break;
                            case 2436959:
                                if (!str2.equals("P681")) {
                                    b2 = -1;
                                } else {
                                    b2 = 93;
                                }
                                break;
                            case 2463773:
                                if (!str2.equals("Q350")) {
                                    b2 = -1;
                                } else {
                                    b2 = 109;
                                }
                                break;
                            case 2464648:
                                if (!str2.equals("Q427")) {
                                    b2 = -1;
                                } else {
                                    b2 = 111;
                                }
                                break;
                            case 2689555:
                                if (!str2.equals("XE2X")) {
                                    b2 = -1;
                                } else {
                                    b2 = 136;
                                }
                                break;
                            case 3154429:
                                if (!str2.equals("fugu")) {
                                    b2 = -1;
                                } else {
                                    b2 = 50;
                                }
                                break;
                            case 3284551:
                                if (!str2.equals("kate")) {
                                    b2 = -1;
                                } else {
                                    b2 = 75;
                                }
                                break;
                            case 3351335:
                                if (!str2.equals("mido")) {
                                    b2 = -1;
                                } else {
                                    b2 = 85;
                                }
                                break;
                            case 3386211:
                                if (!str2.equals("p212")) {
                                    b2 = -1;
                                } else {
                                    b2 = 92;
                                }
                                break;
                            case 41325051:
                                if (!str2.equals("MEIZU_M5")) {
                                    b2 = -1;
                                } else {
                                    b2 = 83;
                                }
                                break;
                            case 51349633:
                                if (!str2.equals("601LV")) {
                                    b2 = -1;
                                } else {
                                    b2 = 3;
                                }
                                break;
                            case 51350594:
                                if (!str2.equals("602LV")) {
                                    b2 = -1;
                                }
                                break;
                            case 55178625:
                                if (!str2.equals("Aura_Note_2")) {
                                    b2 = -1;
                                } else {
                                    b2 = Ascii.SI;
                                }
                                break;
                            case 61542055:
                                if (!str2.equals("A1601")) {
                                    b2 = -1;
                                } else {
                                    b2 = 7;
                                }
                                break;
                            case 65355429:
                                if (!str2.equals("E5643")) {
                                    b2 = -1;
                                } else {
                                    b2 = Ascii.RS;
                                }
                                break;
                            case 66214468:
                                if (!str2.equals("F3111")) {
                                    b2 = -1;
                                } else {
                                    b2 = 42;
                                }
                                break;
                            case 66214470:
                                if (!str2.equals("F3113")) {
                                    b2 = -1;
                                } else {
                                    b2 = 43;
                                }
                                break;
                            case 66214473:
                                if (!str2.equals("F3116")) {
                                    b2 = -1;
                                } else {
                                    b2 = 44;
                                }
                                break;
                            case 66215429:
                                if (!str2.equals("F3211")) {
                                    b2 = -1;
                                } else {
                                    b2 = 45;
                                }
                                break;
                            case 66215431:
                                if (!str2.equals("F3213")) {
                                    b2 = -1;
                                } else {
                                    b2 = 46;
                                }
                                break;
                            case 66215433:
                                if (!str2.equals("F3215")) {
                                    b2 = -1;
                                } else {
                                    b2 = 47;
                                }
                                break;
                            case 66216390:
                                if (!str2.equals("F3311")) {
                                    b2 = -1;
                                } else {
                                    b2 = 48;
                                }
                                break;
                            case 76402249:
                                if (!str2.equals("PRO7S")) {
                                    b2 = -1;
                                } else {
                                    b2 = 108;
                                }
                                break;
                            case 76404105:
                                if (!str2.equals("Q4260")) {
                                    b2 = -1;
                                } else {
                                    b2 = 110;
                                }
                                break;
                            case 76404911:
                                if (!str2.equals("Q4310")) {
                                    b2 = -1;
                                } else {
                                    b2 = 112;
                                }
                                break;
                            case 80963634:
                                if (!str2.equals("V23GB")) {
                                    b2 = -1;
                                } else {
                                    b2 = 128;
                                }
                                break;
                            case 82882791:
                                if (!str2.equals("X3_HK")) {
                                    b2 = -1;
                                } else {
                                    b2 = 135;
                                }
                                break;
                            case 98715550:
                                if (!str2.equals("i9031")) {
                                    b2 = -1;
                                } else {
                                    b2 = 67;
                                }
                                break;
                            case 101370885:
                                if (!str2.equals("l5460")) {
                                    b2 = -1;
                                } else {
                                    b2 = 76;
                                }
                                break;
                            case 102844228:
                                if (!str2.equals("le_x6")) {
                                    b2 = -1;
                                } else {
                                    b2 = 77;
                                }
                                break;
                            case 165221241:
                                if (!str2.equals("A2016a40")) {
                                    b2 = -1;
                                } else {
                                    b2 = 8;
                                }
                                break;
                            case 182191441:
                                if (!str2.equals("CPY83_I00")) {
                                    b2 = -1;
                                } else {
                                    b2 = Ascii.EM;
                                }
                                break;
                            case 245388979:
                                if (!str2.equals("marino_f")) {
                                    b2 = -1;
                                } else {
                                    b2 = 82;
                                }
                                break;
                            case 287431619:
                                if (!str2.equals("griffin")) {
                                    b2 = -1;
                                } else {
                                    b2 = 60;
                                }
                                break;
                            case 307593612:
                                if (!str2.equals("A7010a48")) {
                                    b2 = -1;
                                } else {
                                    b2 = Ascii.VT;
                                }
                                break;
                            case 308517133:
                                if (!str2.equals("A7020a48")) {
                                    b2 = -1;
                                } else {
                                    b2 = Ascii.FF;
                                }
                                break;
                            case 316215098:
                                if (!str2.equals("TB3-730F")) {
                                    b2 = -1;
                                } else {
                                    b2 = 122;
                                }
                                break;
                            case 316215116:
                                if (!str2.equals("TB3-730X")) {
                                    b2 = -1;
                                } else {
                                    b2 = 123;
                                }
                                break;
                            case 316246811:
                                if (!str2.equals("TB3-850F")) {
                                    b2 = -1;
                                } else {
                                    b2 = 124;
                                }
                                break;
                            case 316246818:
                                if (!str2.equals("TB3-850M")) {
                                    b2 = -1;
                                } else {
                                    b2 = 125;
                                }
                                break;
                            case 407160593:
                                if (!str2.equals("Pixi5-10_4G")) {
                                    b2 = -1;
                                } else {
                                    b2 = 106;
                                }
                                break;
                            case 507412548:
                                if (!str2.equals("QM16XE_U")) {
                                    b2 = -1;
                                } else {
                                    b2 = 114;
                                }
                                break;
                            case 793982701:
                                if (!str2.equals("GIONEE_WBL5708")) {
                                    b2 = -1;
                                } else {
                                    b2 = 57;
                                }
                                break;
                            case 794038622:
                                if (!str2.equals("GIONEE_WBL7365")) {
                                    b2 = -1;
                                } else {
                                    b2 = 58;
                                }
                                break;
                            case 794040393:
                                if (!str2.equals("GIONEE_WBL7519")) {
                                    b2 = -1;
                                } else {
                                    b2 = 59;
                                }
                                break;
                            case 835649806:
                                if (!str2.equals("manning")) {
                                    b2 = -1;
                                } else {
                                    b2 = 81;
                                }
                                break;
                            case 917340916:
                                if (!str2.equals("A7000plus")) {
                                    b2 = -1;
                                } else {
                                    b2 = 10;
                                }
                                break;
                            case 958008161:
                                if (!str2.equals("j2xlteins")) {
                                    b2 = -1;
                                } else {
                                    b2 = 72;
                                }
                                break;
                            case 1060579533:
                                if (!str2.equals("panell_d")) {
                                    b2 = -1;
                                } else {
                                    b2 = 96;
                                }
                                break;
                            case 1150207623:
                                if (!str2.equals("LS-5017")) {
                                    b2 = -1;
                                } else {
                                    b2 = 78;
                                }
                                break;
                            case 1176899427:
                                if (!str2.equals("itel_S41")) {
                                    b2 = -1;
                                } else {
                                    b2 = 71;
                                }
                                break;
                            case 1280332038:
                                if (!str2.equals("hwALE-H")) {
                                    b2 = -1;
                                } else {
                                    b2 = 62;
                                }
                                break;
                            case 1306947716:
                                if (!str2.equals("EverStar_S")) {
                                    b2 = -1;
                                } else {
                                    b2 = 35;
                                }
                                break;
                            case 1349174697:
                                if (!str2.equals("htc_e56ml_dtul")) {
                                    b2 = -1;
                                } else {
                                    b2 = 61;
                                }
                                break;
                            case 1522194893:
                                if (!str2.equals("woods_f")) {
                                    b2 = -1;
                                } else {
                                    b2 = 133;
                                }
                                break;
                            case 1691543273:
                                if (!str2.equals("CPH1609")) {
                                    b2 = -1;
                                } else {
                                    b2 = Ascii.ETB;
                                }
                                break;
                            case 1691544261:
                                if (!str2.equals("CPH1715")) {
                                    b2 = -1;
                                } else {
                                    b2 = Ascii.CAN;
                                }
                                break;
                            case 1709443163:
                                if (!str2.equals("iball8735_9806")) {
                                    b2 = -1;
                                } else {
                                    b2 = 68;
                                }
                                break;
                            case 1865889110:
                                if (!str2.equals("santoni")) {
                                    b2 = -1;
                                } else {
                                    b2 = 117;
                                }
                                break;
                            case 1906253259:
                                if (!str2.equals("PB2-670M")) {
                                    b2 = -1;
                                } else {
                                    b2 = 100;
                                }
                                break;
                            case 1977196784:
                                if (!str2.equals("Infinix-X572")) {
                                    b2 = -1;
                                } else {
                                    b2 = 69;
                                }
                                break;
                            case 2006372676:
                                if (!str2.equals("BRAVIA_ATV3_4K")) {
                                    b2 = -1;
                                } else {
                                    b2 = 19;
                                }
                                break;
                            case 2019281702:
                                if (!str2.equals("DM-01K")) {
                                    b2 = -1;
                                } else {
                                    b2 = Ascii.GS;
                                }
                                break;
                            case 2029784656:
                                if (!str2.equals("HWBLN-H")) {
                                    b2 = -1;
                                } else {
                                    b2 = 63;
                                }
                                break;
                            case 2030379515:
                                if (!str2.equals("HWCAM-H")) {
                                    b2 = -1;
                                } else {
                                    b2 = SignedBytes.MAX_POWER_OF_TWO;
                                }
                                break;
                            case 2033393791:
                                if (!str2.equals("ASUS_X00AD_2")) {
                                    b2 = -1;
                                } else {
                                    b2 = Ascii.SO;
                                }
                                break;
                            case 2047190025:
                                if (!str2.equals("ELUGA_Note")) {
                                    b2 = -1;
                                } else {
                                    b2 = 32;
                                }
                                break;
                            case 2047252157:
                                if (!str2.equals("ELUGA_Prim")) {
                                    b2 = -1;
                                } else {
                                    b2 = 33;
                                }
                                break;
                            case 2048319463:
                                if (!str2.equals("HWVNS-H")) {
                                    b2 = -1;
                                } else {
                                    b2 = 65;
                                }
                                break;
                            case 2048855701:
                                if (!str2.equals("HWWAS-H")) {
                                    b2 = -1;
                                } else {
                                    b2 = 66;
                                }
                                break;
                            default:
                                b2 = -1;
                                break;
                        }
                        switch (b2) {
                            default:
                                str3 = zzaht.zzd;
                                iHashCode = str3.hashCode();
                                if (iHashCode != -594534941) {
                                    if (iHashCode != 2006354) {
                                        if (iHashCode == 2006367) {
                                            b3 = 1;
                                        }
                                    } else if (str3.equals("AFTA")) {
                                        b3 = 0;
                                    }
                                } else if (str3.equals("JSN-L21")) {
                                    b3 = 2;
                                }
                                if (b3 != 0) {
                                }
                            case 0:
                            case 1:
                            case 2:
                            case 3:
                            case 4:
                            case 5:
                            case 6:
                            case 7:
                            case 8:
                            case 9:
                            case 10:
                            case 11:
                            case 12:
                            case 13:
                            case 14:
                            case 15:
                            case 16:
                            case 17:
                            case 18:
                            case 19:
                            case 20:
                            case 21:
                            case 22:
                            case 23:
                            case 24:
                            case 25:
                            case 26:
                            case 27:
                            case 28:
                            case 29:
                            case 30:
                            case 31:
                            case 32:
                            case 33:
                            case 34:
                            case 35:
                            case 36:
                            case 37:
                            case 38:
                            case 39:
                            case 40:
                            case 41:
                            case 42:
                            case 43:
                            case 44:
                            case 45:
                            case 46:
                            case 47:
                            case 48:
                            case 49:
                            case 50:
                            case 51:
                            case 52:
                            case 53:
                            case 54:
                            case 55:
                            case 56:
                            case 57:
                            case 58:
                            case 59:
                            case 60:
                            case 61:
                            case 62:
                            case 63:
                            case 64:
                            case 65:
                            case 66:
                            case 67:
                            case 68:
                            case 69:
                            case 70:
                            case 71:
                            case 72:
                            case 73:
                            case 74:
                            case 75:
                            case 76:
                            case 77:
                            case 78:
                            case 79:
                            case 80:
                            case 81:
                            case 82:
                            case 83:
                            case 84:
                            case 85:
                            case 86:
                            case 87:
                            case 88:
                            case 89:
                            case 90:
                            case 91:
                            case 92:
                            case 93:
                            case 94:
                            case 95:
                            case 96:
                            case 97:
                            case 98:
                            case 99:
                            case 100:
                            case 101:
                            case 102:
                            case 103:
                            case 104:
                            case 105:
                            case 106:
                            case 107:
                            case 108:
                            case 109:
                            case 110:
                            case 111:
                            case 112:
                            case 113:
                            case 114:
                            case 115:
                            case 116:
                            case 117:
                            case 118:
                            case 119:
                            case 120:
                            case 121:
                            case 122:
                            case 123:
                            case 124:
                            case 125:
                            case 126:
                            case 127:
                            case 128:
                            case TsExtractor.TS_STREAM_TYPE_AC3 /* 129 */:
                            case TsExtractor.TS_STREAM_TYPE_HDMV_DTS /* 130 */:
                            case 131:
                            case 132:
                            case 133:
                            case TsExtractor.TS_STREAM_TYPE_SPLICE_INFO /* 134 */:
                            case TsExtractor.TS_STREAM_TYPE_E_AC3 /* 135 */:
                            case 136:
                            case 137:
                            case TsExtractor.TS_STREAM_TYPE_DTS /* 138 */:
                            case 139:
                                z = true;
                                break;
                        }
                    }
                } else if (zzaht.zza <= 26) {
                    str2 = zzaht.zzb;
                    switch (str2.hashCode()) {
                        case -2144781245:
                            if (!str2.equals("GIONEE_SWW1609")) {
                                b2 = -1;
                            } else {
                                b2 = 54;
                            }
                            break;
                        case -2144781185:
                            if (!str2.equals("GIONEE_SWW1627")) {
                                b2 = -1;
                            } else {
                                b2 = 55;
                            }
                            break;
                        case -2144781160:
                            if (!str2.equals("GIONEE_SWW1631")) {
                                b2 = -1;
                            } else {
                                b2 = 56;
                            }
                            break;
                        case -2097309513:
                            if (!str2.equals("K50a40")) {
                                b2 = -1;
                            } else {
                                b2 = 74;
                            }
                            break;
                        case -2022874474:
                            if (!str2.equals("CP8676_I02")) {
                                b2 = -1;
                            } else {
                                b2 = Ascii.SYN;
                            }
                            break;
                        case -1978993182:
                            if (!str2.equals("NX541J")) {
                                b2 = -1;
                            } else {
                                b2 = 89;
                            }
                            break;
                        case -1978990237:
                            if (!str2.equals("NX573J")) {
                                b2 = -1;
                            } else {
                                b2 = 90;
                            }
                            break;
                        case -1936688988:
                            if (!str2.equals("PGN528")) {
                                b2 = -1;
                            } else {
                                b2 = 101;
                            }
                            break;
                        case -1936688066:
                            if (!str2.equals("PGN610")) {
                                b2 = -1;
                            } else {
                                b2 = 102;
                            }
                            break;
                        case -1936688065:
                            if (!str2.equals("PGN611")) {
                                b2 = -1;
                            } else {
                                b2 = 103;
                            }
                            break;
                        case -1931988508:
                            if (!str2.equals("AquaPowerM")) {
                                b2 = -1;
                            } else {
                                b2 = Ascii.CR;
                            }
                            break;
                        case -1885099851:
                            if (!str2.equals("RAIJIN")) {
                                b2 = -1;
                            } else {
                                b2 = 116;
                            }
                            break;
                        case -1696512866:
                            if (!str2.equals("XT1663")) {
                                b2 = -1;
                            } else {
                                b2 = 137;
                            }
                            break;
                        case -1680025915:
                            if (!str2.equals("ComioS1")) {
                                b2 = -1;
                            } else {
                                b2 = Ascii.NAK;
                            }
                            break;
                        case -1615810839:
                            if (!str2.equals("Phantom6")) {
                                b2 = -1;
                            } else {
                                b2 = 104;
                            }
                            break;
                        case -1600724499:
                            if (!str2.equals("pacificrim")) {
                                b2 = -1;
                            } else {
                                b2 = 95;
                            }
                            break;
                        case -1554255044:
                            if (!str2.equals("vernee_M5")) {
                                b2 = -1;
                            } else {
                                b2 = 130;
                            }
                            break;
                        case -1481772737:
                            if (!str2.equals("panell_dl")) {
                                b2 = -1;
                            } else {
                                b2 = 97;
                            }
                            break;
                        case -1481772730:
                            if (!str2.equals("panell_ds")) {
                                b2 = -1;
                            } else {
                                b2 = 98;
                            }
                            break;
                        case -1481772729:
                            if (!str2.equals("panell_dt")) {
                                b2 = -1;
                            } else {
                                b2 = 99;
                            }
                            break;
                        case -1320080169:
                            if (!str2.equals("GiONEE_GBL7319")) {
                                b2 = -1;
                            } else {
                                b2 = 52;
                            }
                            break;
                        case -1217592143:
                            if (!str2.equals("BRAVIA_ATV2")) {
                                b2 = -1;
                            } else {
                                b2 = Ascii.DC2;
                            }
                            break;
                        case -1180384755:
                            if (!str2.equals("iris60")) {
                                b2 = -1;
                            } else {
                                b2 = 70;
                            }
                            break;
                        case -1139198265:
                            if (!str2.equals("Slate_Pro")) {
                                b2 = -1;
                            } else {
                                b2 = 118;
                            }
                            break;
                        case -1052835013:
                            if (!str2.equals("namath")) {
                                b2 = -1;
                            } else {
                                b2 = 87;
                            }
                            break;
                        case -993250464:
                            if (!str2.equals("A10-70F")) {
                                b2 = -1;
                            } else {
                                b2 = 5;
                            }
                            break;
                        case -993250458:
                            if (!str2.equals("A10-70L")) {
                                b2 = -1;
                            } else {
                                b2 = 6;
                            }
                            break;
                        case -965403638:
                            if (!str2.equals("s905x018")) {
                                b2 = -1;
                            } else {
                                b2 = 120;
                            }
                            break;
                        case -958336948:
                            if (!str2.equals("ELUGA_Ray_X")) {
                                b2 = -1;
                            } else {
                                b2 = 34;
                            }
                            break;
                        case -879245230:
                            if (!str2.equals("tcl_eu")) {
                                b2 = -1;
                            } else {
                                b2 = 126;
                            }
                            break;
                        case -842500323:
                            if (!str2.equals("nicklaus_f")) {
                                b2 = -1;
                            } else {
                                b2 = 88;
                            }
                            break;
                        case -821392978:
                            if (!str2.equals("A7000-a")) {
                                b2 = -1;
                            } else {
                                b2 = 9;
                            }
                            break;
                        case -797483286:
                            if (!str2.equals("SVP-DTV15")) {
                                b2 = -1;
                            } else {
                                b2 = 119;
                            }
                            break;
                        case -794946968:
                            if (!str2.equals("watson")) {
                                b2 = -1;
                            } else {
                                b2 = 131;
                            }
                            break;
                        case -788334647:
                            if (!str2.equals("whyred")) {
                                b2 = -1;
                            } else {
                                b2 = 132;
                            }
                            break;
                        case -782144577:
                            if (!str2.equals("OnePlus5T")) {
                                b2 = -1;
                            } else {
                                b2 = 91;
                            }
                            break;
                        case -575125681:
                            if (!str2.equals("GiONEE_CBL7513")) {
                                b2 = -1;
                            } else {
                                b2 = 51;
                            }
                            break;
                        case -521118391:
                            if (!str2.equals("GIONEE_GBL7360")) {
                                b2 = -1;
                            } else {
                                b2 = 53;
                            }
                            break;
                        case -430914369:
                            if (!str2.equals("Pixi4-7_3G")) {
                                b2 = -1;
                            } else {
                                b2 = 105;
                            }
                            break;
                        case -290434366:
                            if (!str2.equals("taido_row")) {
                                b2 = -1;
                            } else {
                                b2 = 121;
                            }
                            break;
                        case -282781963:
                            if (!str2.equals("BLACK-1X")) {
                                b2 = -1;
                            } else {
                                b2 = 17;
                            }
                            break;
                        case -277133239:
                            if (!str2.equals("Z12_PRO")) {
                                b2 = -1;
                            } else {
                                b2 = 138;
                            }
                            break;
                        case -173639913:
                            if (!str2.equals("ELUGA_A3_Pro")) {
                                b2 = -1;
                            } else {
                                b2 = Ascii.US;
                            }
                            break;
                        case -56598463:
                            if (!str2.equals("woods_fn")) {
                                b2 = -1;
                            } else {
                                b2 = 134;
                            }
                            break;
                        case 2126:
                            if (!str2.equals("C1")) {
                                b2 = -1;
                            } else {
                                b2 = Ascii.DC4;
                            }
                            break;
                        case 2564:
                            if (!str2.equals("Q5")) {
                                b2 = -1;
                            } else {
                                b2 = 113;
                            }
                            break;
                        case 2715:
                            if (!str2.equals("V1")) {
                                b2 = -1;
                            } else {
                                b2 = 127;
                            }
                            break;
                        case 2719:
                            if (!str2.equals("V5")) {
                                b2 = -1;
                            } else {
                                b2 = 129;
                            }
                            break;
                        case 3091:
                            if (!str2.equals("b5")) {
                                b2 = -1;
                            } else {
                                b2 = Ascii.DLE;
                            }
                            break;
                        case 3483:
                            if (!str2.equals("mh")) {
                                b2 = -1;
                            } else {
                                b2 = 84;
                            }
                            break;
                        case 73405:
                            if (!str2.equals("JGZ")) {
                                b2 = -1;
                            } else {
                                b2 = 73;
                            }
                            break;
                        case 75537:
                            if (!str2.equals("M04")) {
                                b2 = -1;
                            } else {
                                b2 = 79;
                            }
                            break;
                        case 75739:
                            if (!str2.equals("M5c")) {
                                b2 = -1;
                            } else {
                                b2 = 80;
                            }
                            break;
                        case 76779:
                            if (!str2.equals("MX6")) {
                                b2 = -1;
                            } else {
                                b2 = 86;
                            }
                            break;
                        case 78669:
                            if (!str2.equals("P85")) {
                                b2 = -1;
                            } else {
                                b2 = 94;
                            }
                            break;
                        case 79305:
                            if (!str2.equals("PLE")) {
                                b2 = -1;
                            } else {
                                b2 = 107;
                            }
                            break;
                        case 80618:
                            if (!str2.equals("QX1")) {
                                b2 = -1;
                            } else {
                                b2 = 115;
                            }
                            break;
                        case 88274:
                            if (!str2.equals("Z80")) {
                                b2 = -1;
                            } else {
                                b2 = 139;
                            }
                            break;
                        case 98846:
                            if (!str2.equals("cv1")) {
                                b2 = -1;
                            } else {
                                b2 = Ascii.SUB;
                            }
                            break;
                        case 98848:
                            if (!str2.equals("cv3")) {
                                b2 = -1;
                            } else {
                                b2 = Ascii.ESC;
                            }
                            break;
                        case 99329:
                            if (!str2.equals("deb")) {
                                b2 = -1;
                            } else {
                                b2 = Ascii.FS;
                            }
                            break;
                        case 101481:
                            if (!str2.equals("flo")) {
                                b2 = -1;
                            } else {
                                b2 = 49;
                            }
                            break;
                        case 1513190:
                            if (!str2.equals("1601")) {
                                b2 = -1;
                            } else {
                                b2 = 0;
                            }
                            break;
                        case 1514184:
                            if (!str2.equals("1713")) {
                                b2 = -1;
                            } else {
                                b2 = 1;
                            }
                            break;
                        case 1514185:
                            if (!str2.equals("1714")) {
                                b2 = -1;
                            } else {
                                b2 = 2;
                            }
                            break;
                        case 2133089:
                            if (!str2.equals("F01H")) {
                                b2 = -1;
                            } else {
                                b2 = 36;
                            }
                            break;
                        case 2133091:
                            if (!str2.equals("F01J")) {
                                b2 = -1;
                            } else {
                                b2 = 37;
                            }
                            break;
                        case 2133120:
                            if (!str2.equals("F02H")) {
                                b2 = -1;
                            } else {
                                b2 = 38;
                            }
                            break;
                        case 2133151:
                            if (!str2.equals("F03H")) {
                                b2 = -1;
                            } else {
                                b2 = 39;
                            }
                            break;
                        case 2133182:
                            if (!str2.equals("F04H")) {
                                b2 = -1;
                            } else {
                                b2 = 40;
                            }
                            break;
                        case 2133184:
                            if (!str2.equals("F04J")) {
                                b2 = -1;
                            } else {
                                b2 = 41;
                            }
                            break;
                        case 2436959:
                            if (!str2.equals("P681")) {
                                b2 = -1;
                            } else {
                                b2 = 93;
                            }
                            break;
                        case 2463773:
                            if (!str2.equals("Q350")) {
                                b2 = -1;
                            } else {
                                b2 = 109;
                            }
                            break;
                        case 2464648:
                            if (!str2.equals("Q427")) {
                                b2 = -1;
                            } else {
                                b2 = 111;
                            }
                            break;
                        case 2689555:
                            if (!str2.equals("XE2X")) {
                                b2 = -1;
                            } else {
                                b2 = 136;
                            }
                            break;
                        case 3154429:
                            if (!str2.equals("fugu")) {
                                b2 = -1;
                            } else {
                                b2 = 50;
                            }
                            break;
                        case 3284551:
                            if (!str2.equals("kate")) {
                                b2 = -1;
                            } else {
                                b2 = 75;
                            }
                            break;
                        case 3351335:
                            if (!str2.equals("mido")) {
                                b2 = -1;
                            } else {
                                b2 = 85;
                            }
                            break;
                        case 3386211:
                            if (!str2.equals("p212")) {
                                b2 = -1;
                            } else {
                                b2 = 92;
                            }
                            break;
                        case 41325051:
                            if (!str2.equals("MEIZU_M5")) {
                                b2 = -1;
                            } else {
                                b2 = 83;
                            }
                            break;
                        case 51349633:
                            if (!str2.equals("601LV")) {
                                b2 = -1;
                            } else {
                                b2 = 3;
                            }
                            break;
                        case 51350594:
                            if (!str2.equals("602LV")) {
                                b2 = -1;
                            }
                            break;
                        case 55178625:
                            if (!str2.equals("Aura_Note_2")) {
                                b2 = -1;
                            } else {
                                b2 = Ascii.SI;
                            }
                            break;
                        case 61542055:
                            if (!str2.equals("A1601")) {
                                b2 = -1;
                            } else {
                                b2 = 7;
                            }
                            break;
                        case 65355429:
                            if (!str2.equals("E5643")) {
                                b2 = -1;
                            } else {
                                b2 = Ascii.RS;
                            }
                            break;
                        case 66214468:
                            if (!str2.equals("F3111")) {
                                b2 = -1;
                            } else {
                                b2 = 42;
                            }
                            break;
                        case 66214470:
                            if (!str2.equals("F3113")) {
                                b2 = -1;
                            } else {
                                b2 = 43;
                            }
                            break;
                        case 66214473:
                            if (!str2.equals("F3116")) {
                                b2 = -1;
                            } else {
                                b2 = 44;
                            }
                            break;
                        case 66215429:
                            if (!str2.equals("F3211")) {
                                b2 = -1;
                            } else {
                                b2 = 45;
                            }
                            break;
                        case 66215431:
                            if (!str2.equals("F3213")) {
                                b2 = -1;
                            } else {
                                b2 = 46;
                            }
                            break;
                        case 66215433:
                            if (!str2.equals("F3215")) {
                                b2 = -1;
                            } else {
                                b2 = 47;
                            }
                            break;
                        case 66216390:
                            if (!str2.equals("F3311")) {
                                b2 = -1;
                            } else {
                                b2 = 48;
                            }
                            break;
                        case 76402249:
                            if (!str2.equals("PRO7S")) {
                                b2 = -1;
                            } else {
                                b2 = 108;
                            }
                            break;
                        case 76404105:
                            if (!str2.equals("Q4260")) {
                                b2 = -1;
                            } else {
                                b2 = 110;
                            }
                            break;
                        case 76404911:
                            if (!str2.equals("Q4310")) {
                                b2 = -1;
                            } else {
                                b2 = 112;
                            }
                            break;
                        case 80963634:
                            if (!str2.equals("V23GB")) {
                                b2 = -1;
                            } else {
                                b2 = 128;
                            }
                            break;
                        case 82882791:
                            if (!str2.equals("X3_HK")) {
                                b2 = -1;
                            } else {
                                b2 = 135;
                            }
                            break;
                        case 98715550:
                            if (!str2.equals("i9031")) {
                                b2 = -1;
                            } else {
                                b2 = 67;
                            }
                            break;
                        case 101370885:
                            if (!str2.equals("l5460")) {
                                b2 = -1;
                            } else {
                                b2 = 76;
                            }
                            break;
                        case 102844228:
                            if (!str2.equals("le_x6")) {
                                b2 = -1;
                            } else {
                                b2 = 77;
                            }
                            break;
                        case 165221241:
                            if (!str2.equals("A2016a40")) {
                                b2 = -1;
                            } else {
                                b2 = 8;
                            }
                            break;
                        case 182191441:
                            if (!str2.equals("CPY83_I00")) {
                                b2 = -1;
                            } else {
                                b2 = Ascii.EM;
                            }
                            break;
                        case 245388979:
                            if (!str2.equals("marino_f")) {
                                b2 = -1;
                            } else {
                                b2 = 82;
                            }
                            break;
                        case 287431619:
                            if (!str2.equals("griffin")) {
                                b2 = -1;
                            } else {
                                b2 = 60;
                            }
                            break;
                        case 307593612:
                            if (!str2.equals("A7010a48")) {
                                b2 = -1;
                            } else {
                                b2 = Ascii.VT;
                            }
                            break;
                        case 308517133:
                            if (!str2.equals("A7020a48")) {
                                b2 = -1;
                            } else {
                                b2 = Ascii.FF;
                            }
                            break;
                        case 316215098:
                            if (!str2.equals("TB3-730F")) {
                                b2 = -1;
                            } else {
                                b2 = 122;
                            }
                            break;
                        case 316215116:
                            if (!str2.equals("TB3-730X")) {
                                b2 = -1;
                            } else {
                                b2 = 123;
                            }
                            break;
                        case 316246811:
                            if (!str2.equals("TB3-850F")) {
                                b2 = -1;
                            } else {
                                b2 = 124;
                            }
                            break;
                        case 316246818:
                            if (!str2.equals("TB3-850M")) {
                                b2 = -1;
                            } else {
                                b2 = 125;
                            }
                            break;
                        case 407160593:
                            if (!str2.equals("Pixi5-10_4G")) {
                                b2 = -1;
                            } else {
                                b2 = 106;
                            }
                            break;
                        case 507412548:
                            if (!str2.equals("QM16XE_U")) {
                                b2 = -1;
                            } else {
                                b2 = 114;
                            }
                            break;
                        case 793982701:
                            if (!str2.equals("GIONEE_WBL5708")) {
                                b2 = -1;
                            } else {
                                b2 = 57;
                            }
                            break;
                        case 794038622:
                            if (!str2.equals("GIONEE_WBL7365")) {
                                b2 = -1;
                            } else {
                                b2 = 58;
                            }
                            break;
                        case 794040393:
                            if (!str2.equals("GIONEE_WBL7519")) {
                                b2 = -1;
                            } else {
                                b2 = 59;
                            }
                            break;
                        case 835649806:
                            if (!str2.equals("manning")) {
                                b2 = -1;
                            } else {
                                b2 = 81;
                            }
                            break;
                        case 917340916:
                            if (!str2.equals("A7000plus")) {
                                b2 = -1;
                            } else {
                                b2 = 10;
                            }
                            break;
                        case 958008161:
                            if (!str2.equals("j2xlteins")) {
                                b2 = -1;
                            } else {
                                b2 = 72;
                            }
                            break;
                        case 1060579533:
                            if (!str2.equals("panell_d")) {
                                b2 = -1;
                            } else {
                                b2 = 96;
                            }
                            break;
                        case 1150207623:
                            if (!str2.equals("LS-5017")) {
                                b2 = -1;
                            } else {
                                b2 = 78;
                            }
                            break;
                        case 1176899427:
                            if (!str2.equals("itel_S41")) {
                                b2 = -1;
                            } else {
                                b2 = 71;
                            }
                            break;
                        case 1280332038:
                            if (!str2.equals("hwALE-H")) {
                                b2 = -1;
                            } else {
                                b2 = 62;
                            }
                            break;
                        case 1306947716:
                            if (!str2.equals("EverStar_S")) {
                                b2 = -1;
                            } else {
                                b2 = 35;
                            }
                            break;
                        case 1349174697:
                            if (!str2.equals("htc_e56ml_dtul")) {
                                b2 = -1;
                            } else {
                                b2 = 61;
                            }
                            break;
                        case 1522194893:
                            if (!str2.equals("woods_f")) {
                                b2 = -1;
                            } else {
                                b2 = 133;
                            }
                            break;
                        case 1691543273:
                            if (!str2.equals("CPH1609")) {
                                b2 = -1;
                            } else {
                                b2 = Ascii.ETB;
                            }
                            break;
                        case 1691544261:
                            if (!str2.equals("CPH1715")) {
                                b2 = -1;
                            } else {
                                b2 = Ascii.CAN;
                            }
                            break;
                        case 1709443163:
                            if (!str2.equals("iball8735_9806")) {
                                b2 = -1;
                            } else {
                                b2 = 68;
                            }
                            break;
                        case 1865889110:
                            if (!str2.equals("santoni")) {
                                b2 = -1;
                            } else {
                                b2 = 117;
                            }
                            break;
                        case 1906253259:
                            if (!str2.equals("PB2-670M")) {
                                b2 = -1;
                            } else {
                                b2 = 100;
                            }
                            break;
                        case 1977196784:
                            if (!str2.equals("Infinix-X572")) {
                                b2 = -1;
                            } else {
                                b2 = 69;
                            }
                            break;
                        case 2006372676:
                            if (!str2.equals("BRAVIA_ATV3_4K")) {
                                b2 = -1;
                            } else {
                                b2 = 19;
                            }
                            break;
                        case 2019281702:
                            if (!str2.equals("DM-01K")) {
                                b2 = -1;
                            } else {
                                b2 = Ascii.GS;
                            }
                            break;
                        case 2029784656:
                            if (!str2.equals("HWBLN-H")) {
                                b2 = -1;
                            } else {
                                b2 = 63;
                            }
                            break;
                        case 2030379515:
                            if (!str2.equals("HWCAM-H")) {
                                b2 = -1;
                            } else {
                                b2 = SignedBytes.MAX_POWER_OF_TWO;
                            }
                            break;
                        case 2033393791:
                            if (!str2.equals("ASUS_X00AD_2")) {
                                b2 = -1;
                            } else {
                                b2 = Ascii.SO;
                            }
                            break;
                        case 2047190025:
                            if (!str2.equals("ELUGA_Note")) {
                                b2 = -1;
                            } else {
                                b2 = 32;
                            }
                            break;
                        case 2047252157:
                            if (!str2.equals("ELUGA_Prim")) {
                                b2 = -1;
                            } else {
                                b2 = 33;
                            }
                            break;
                        case 2048319463:
                            if (!str2.equals("HWVNS-H")) {
                                b2 = -1;
                            } else {
                                b2 = 65;
                            }
                            break;
                        case 2048855701:
                            if (!str2.equals("HWWAS-H")) {
                                b2 = -1;
                            } else {
                                b2 = 66;
                            }
                            break;
                        default:
                            b2 = -1;
                            break;
                    }
                    switch (b2) {
                        default:
                            str3 = zzaht.zzd;
                            iHashCode = str3.hashCode();
                            if (iHashCode != -594534941) {
                                if (iHashCode != 2006354) {
                                    if (iHashCode == 2006367) {
                                        b3 = 1;
                                    }
                                } else if (str3.equals("AFTA")) {
                                    b3 = 0;
                                }
                            } else if (str3.equals("JSN-L21")) {
                                b3 = 2;
                            }
                            if (b3 != 0) {
                            }
                        case 0:
                        case 1:
                        case 2:
                        case 3:
                        case 4:
                        case 5:
                        case 6:
                        case 7:
                        case 8:
                        case 9:
                        case 10:
                        case 11:
                        case 12:
                        case 13:
                        case 14:
                        case 15:
                        case 16:
                        case 17:
                        case 18:
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                        case 23:
                        case 24:
                        case 25:
                        case 26:
                        case 27:
                        case 28:
                        case 29:
                        case 30:
                        case 31:
                        case 32:
                        case 33:
                        case 34:
                        case 35:
                        case 36:
                        case 37:
                        case 38:
                        case 39:
                        case 40:
                        case 41:
                        case 42:
                        case 43:
                        case 44:
                        case 45:
                        case 46:
                        case 47:
                        case 48:
                        case 49:
                        case 50:
                        case 51:
                        case 52:
                        case 53:
                        case 54:
                        case 55:
                        case 56:
                        case 57:
                        case 58:
                        case 59:
                        case 60:
                        case 61:
                        case 62:
                        case 63:
                        case 64:
                        case 65:
                        case 66:
                        case 67:
                        case 68:
                        case 69:
                        case 70:
                        case 71:
                        case 72:
                        case 73:
                        case 74:
                        case 75:
                        case 76:
                        case 77:
                        case 78:
                        case 79:
                        case 80:
                        case 81:
                        case 82:
                        case 83:
                        case 84:
                        case 85:
                        case 86:
                        case 87:
                        case 88:
                        case 89:
                        case 90:
                        case 91:
                        case 92:
                        case 93:
                        case 94:
                        case 95:
                        case 96:
                        case 97:
                        case 98:
                        case 99:
                        case 100:
                        case 101:
                        case 102:
                        case 103:
                        case 104:
                        case 105:
                        case 106:
                        case 107:
                        case 108:
                        case 109:
                        case 110:
                        case 111:
                        case 112:
                        case 113:
                        case 114:
                        case 115:
                        case 116:
                        case 117:
                        case 118:
                        case 119:
                        case 120:
                        case 121:
                        case 122:
                        case 123:
                        case 124:
                        case 125:
                        case 126:
                        case 127:
                        case 128:
                        case TsExtractor.TS_STREAM_TYPE_AC3 /* 129 */:
                        case TsExtractor.TS_STREAM_TYPE_HDMV_DTS /* 130 */:
                        case 131:
                        case 132:
                        case 133:
                        case TsExtractor.TS_STREAM_TYPE_SPLICE_INFO /* 134 */:
                        case TsExtractor.TS_STREAM_TYPE_E_AC3 /* 135 */:
                        case 136:
                        case 137:
                        case TsExtractor.TS_STREAM_TYPE_DTS /* 138 */:
                        case 139:
                            z = true;
                            break;
                    }
                }
                zze = z;
                zzd = true;
            }
        }
        return zze;
    }

    private static List<zzwx> zzaH(zzxb zzxbVar, zzjq zzjqVar, boolean z, boolean z2) throws zzxi {
        Pair<Integer, Integer> pairZzf;
        String str = zzjqVar.zzl;
        if (str == null) {
            return Collections.emptyList();
        }
        List<zzwx> listZzd = zzxn.zzd(zzxn.zzc(str, z, z2), zzjqVar);
        if (MimeTypes.VIDEO_DOLBY_VISION.equals(str) && (pairZzf = zzxn.zzf(zzjqVar)) != null) {
            int iIntValue = ((Integer) pairZzf.first).intValue();
            if (iIntValue == 16 || iIntValue == 256) {
                listZzd.addAll(zzxn.zzc(MimeTypes.VIDEO_H265, z, z2));
            } else if (iIntValue == 512) {
                listZzd.addAll(zzxn.zzc(MimeTypes.VIDEO_H264, z, z2));
            }
        }
        return Collections.unmodifiableList(listZzd);
    }

    private final void zzaI(long j, long j2, zzjq zzjqVar) {
        zzaij zzaijVar = this.zzN;
        if (zzaijVar != null) {
            zzaijVar.zza();
        }
    }

    private final boolean zzaJ(zzwx zzwxVar) {
        return zzaht.zza >= 23 && !this.zzL && !zzaG(zzwxVar.zza) && (!zzwxVar.zzf || zzaib.zza(this.zzf));
    }

    private final void zzaK() {
        zzxr zzxrVarZzay;
        this.zzq = false;
        if (zzaht.zza < 23 || !this.zzL || (zzxrVarZzay = zzay()) == null) {
            return;
        }
        this.zzb = new zzaih(this, zzxrVarZzay, null);
    }

    private final void zzaL() {
        this.zzH = -1;
        this.zzI = -1;
        this.zzK = -1.0f;
        this.zzJ = -1;
    }

    private final void zzaM() {
        int i = this.zzD;
        if (i == -1) {
            if (this.zzE == -1) {
                return;
            } else {
                i = -1;
            }
        }
        if (this.zzH == i && this.zzI == this.zzE && this.zzJ == this.zzF && this.zzK == this.zzG) {
            return;
        }
        this.zzh.zzf(i, this.zzE, this.zzF, this.zzG);
        this.zzH = this.zzD;
        this.zzI = this.zzE;
        this.zzJ = this.zzF;
        this.zzK = this.zzG;
    }

    private final void zzaN() {
        int i = this.zzH;
        if (i == -1) {
            if (this.zzI == -1) {
                return;
            } else {
                i = -1;
            }
        }
        this.zzh.zzf(i, this.zzI, this.zzJ, this.zzK);
    }

    private static boolean zzaO(long j) {
        return j < -30000;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:30:0x0058  */
    private static int zzaP(zzwx zzwxVar, String str, int i, int i2) {
        int iZzx;
        if (i == -1 || i2 == -1) {
            return -1;
        }
        int i3 = 4;
        switch (str) {
            case "video/3gpp":
            case "video/mp4v-es":
            case "video/x-vnd.on2.vp8":
                iZzx = i * i2;
                i3 = 2;
                return (iZzx * 3) / (i3 + i3);
            case "video/dolby-vision":
            case "video/avc":
                if ("BRAVIA 4K 2015".equals(zzaht.zzd) || ("Amazon".equals(zzaht.zzc) && ("KFSOWI".equals(zzaht.zzd) || ("AFTS".equals(zzaht.zzd) && zzwxVar.zzf)))) {
                    return -1;
                }
                iZzx = zzaht.zzx(i, 16) * zzaht.zzx(i2, 16) * 256;
                i3 = 2;
                return (iZzx * 3) / (i3 + i3);
            case "video/hevc":
            case "video/x-vnd.on2.vp9":
                iZzx = i * i2;
                return (iZzx * 3) / (i3 + i3);
            default:
                return -1;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzwz, com.google.android.gms.internal.ads.zzhv
    protected final void zzA() {
        try {
            super.zzA();
        } finally {
            Surface surface = this.zzn;
            if (surface != null) {
                if (this.zzm == surface) {
                    this.zzm = null;
                }
                surface.release();
                this.zzn = null;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzwz, com.google.android.gms.internal.ads.zzhv, com.google.android.gms.internal.ads.zzlg
    public final void zzI(float f, float f2) throws zzid {
        super.zzI(f, f2);
        this.zzg.zze(f);
    }

    @Override // com.google.android.gms.internal.ads.zzlg, com.google.android.gms.internal.ads.zzlh
    public final String zzJ() {
        return "MediaCodecVideoRenderer";
    }

    @Override // com.google.android.gms.internal.ads.zzwz, com.google.android.gms.internal.ads.zzlg
    public final boolean zzL() {
        Surface surface;
        if (super.zzL() && (this.zzq || (((surface = this.zzn) != null && this.zzm == surface) || zzay() == null || this.zzL))) {
            this.zzu = C.TIME_UNSET;
            return true;
        }
        if (this.zzu == C.TIME_UNSET) {
            return false;
        }
        if (SystemClock.elapsedRealtime() < this.zzu) {
            return true;
        }
        this.zzu = C.TIME_UNSET;
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzwz
    protected final int zzO(zzxb zzxbVar, zzjq zzjqVar) throws zzxi {
        int i = 0;
        if (!zzags.zzb(zzjqVar.zzl)) {
            return 0;
        }
        boolean z = zzjqVar.zzo != null;
        List<zzwx> listZzaH = zzaH(zzxbVar, zzjqVar, z, false);
        if (z && listZzaH.isEmpty()) {
            listZzaH = zzaH(zzxbVar, zzjqVar, false, false);
        }
        if (listZzaH.isEmpty()) {
            return 1;
        }
        if (!zzax(zzjqVar)) {
            return 2;
        }
        zzwx zzwxVar = listZzaH.get(0);
        boolean zZzc = zzwxVar.zzc(zzjqVar);
        int i2 = true != zzwxVar.zzd(zzjqVar) ? 8 : 16;
        if (zZzc) {
            List<zzwx> listZzaH2 = zzaH(zzxbVar, zzjqVar, z, true);
            if (!listZzaH2.isEmpty()) {
                zzwx zzwxVar2 = listZzaH2.get(0);
                if (zzwxVar2.zzc(zzjqVar) && zzwxVar2.zzd(zzjqVar)) {
                    i = 32;
                }
            }
        }
        return (true != zZzc ? 3 : 4) | i2 | i;
    }

    @Override // com.google.android.gms.internal.ads.zzwz
    protected final List<zzwx> zzP(zzxb zzxbVar, zzjq zzjqVar, boolean z) throws zzxi {
        return zzaH(zzxbVar, zzjqVar, false, this.zzL);
    }

    @Override // com.google.android.gms.internal.ads.zzwz
    protected final zzom zzR(zzwx zzwxVar, zzjq zzjqVar, zzjq zzjqVar2) {
        int i;
        int i2;
        zzom zzomVarZze = zzwxVar.zze(zzjqVar, zzjqVar2);
        int i3 = zzomVarZze.zze;
        int i4 = zzjqVar2.zzq;
        zzaig zzaigVar = this.zzj;
        if (i4 > zzaigVar.zza || zzjqVar2.zzr > zzaigVar.zzb) {
            i3 |= 256;
        }
        if (zzaA(zzwxVar, zzjqVar2) > this.zzj.zzc) {
            i3 |= 64;
        }
        String str = zzwxVar.zza;
        if (i3 != 0) {
            i2 = i3;
            i = 0;
        } else {
            i = zzomVarZze.zzd;
            i2 = 0;
        }
        return new zzom(str, zzjqVar, zzjqVar2, i, i2);
    }

    @Override // com.google.android.gms.internal.ads.zzwz
    protected final float zzS(float f, zzjq zzjqVar, zzjq[] zzjqVarArr) {
        float fMax = -1.0f;
        for (zzjq zzjqVar2 : zzjqVarArr) {
            float f2 = zzjqVar2.zzs;
            if (f2 != -1.0f) {
                fMax = Math.max(fMax, f2);
            }
        }
        if (fMax == -1.0f) {
            return -1.0f;
        }
        return fMax * f;
    }

    @Override // com.google.android.gms.internal.ads.zzwz
    protected final void zzT(String str, long j, long j2) {
        this.zzh.zzb(str, j, j2);
        this.zzk = zzaG(str);
        zzwx zzwxVarZzal = zzal();
        if (zzwxVarZzal == null) {
            throw null;
        }
        boolean z = false;
        if (zzaht.zza >= 29 && MimeTypes.VIDEO_VP9.equals(zzwxVarZzal.zzb)) {
            for (MediaCodecInfo.CodecProfileLevel codecProfileLevel : zzwxVarZzal.zzb()) {
                if (codecProfileLevel.profile == 16384) {
                    z = true;
                    break;
                }
            }
        }
        this.zzl = z;
    }

    @Override // com.google.android.gms.internal.ads.zzwz
    protected final void zzU(String str) {
        this.zzh.zzh(str);
    }

    @Override // com.google.android.gms.internal.ads.zzwz
    protected final void zzV(Exception exc) {
        zzagm.zzb("MediaCodecVideoRenderer", "Video codec error", exc);
        this.zzh.zzj(exc);
    }

    @Override // com.google.android.gms.internal.ads.zzwz
    protected final zzom zzW(zzjr zzjrVar) throws zzid {
        zzom zzomVarZzW = super.zzW(zzjrVar);
        this.zzh.zzc(zzjrVar.zza, zzomVarZzW);
        return zzomVarZzW;
    }

    @Override // com.google.android.gms.internal.ads.zzwz
    protected final void zzX(zzjq zzjqVar, MediaFormat mediaFormat) {
        zzxr zzxrVarZzay = zzay();
        if (zzxrVarZzay != null) {
            zzxrVarZzay.zzq(this.zzp);
        }
        if (this.zzL) {
            this.zzD = zzjqVar.zzq;
            this.zzE = zzjqVar.zzr;
        } else {
            if (mediaFormat == null) {
                throw null;
            }
            boolean z = false;
            if (mediaFormat.containsKey("crop-right") && mediaFormat.containsKey("crop-left") && mediaFormat.containsKey("crop-bottom") && mediaFormat.containsKey("crop-top")) {
                z = true;
            }
            this.zzD = z ? (mediaFormat.getInteger("crop-right") - mediaFormat.getInteger("crop-left")) + 1 : mediaFormat.getInteger("width");
            this.zzE = z ? (mediaFormat.getInteger("crop-bottom") - mediaFormat.getInteger("crop-top")) + 1 : mediaFormat.getInteger("height");
        }
        this.zzG = zzjqVar.zzu;
        if (zzaht.zza >= 21) {
            int i = zzjqVar.zzt;
            if (i == 90 || i == 270) {
                int i2 = this.zzD;
                this.zzD = this.zzE;
                this.zzE = i2;
                this.zzG = 1.0f / this.zzG;
            }
        } else {
            this.zzF = zzjqVar.zzt;
        }
        this.zzg.zzf(zzjqVar.zzs);
    }

    protected final void zzY(long j) throws zzid {
        zzak(j);
        zzaM();
        this.zza.zze++;
        zzaz();
        zzat(j);
    }

    @Override // com.google.android.gms.internal.ads.zzwz
    protected final void zzZ(zzol zzolVar) throws zzid {
        if (!this.zzL) {
            this.zzy++;
        }
        if (zzaht.zza >= 23 || !this.zzL) {
            return;
        }
        zzY(zzolVar.zzd);
    }

    protected final void zzaD(zzxr zzxrVar, int i, long j) {
        zzahr.zza("skipVideoBuffer");
        zzxrVar.zzj(i, false);
        zzahr.zzb();
        this.zza.zzf++;
    }

    protected final void zzaE(zzxr zzxrVar, int i, long j) {
        zzaM();
        zzahr.zza("releaseOutputBuffer");
        zzxrVar.zzj(i, true);
        zzahr.zzb();
        this.zzA = SystemClock.elapsedRealtime() * 1000;
        this.zza.zze++;
        this.zzx = 0;
        zzaz();
    }

    protected final void zzaF(zzxr zzxrVar, int i, long j, long j2) {
        zzaM();
        zzahr.zza("releaseOutputBuffer");
        zzxrVar.zzk(i, j2);
        zzahr.zzb();
        this.zzA = SystemClock.elapsedRealtime() * 1000;
        this.zza.zze++;
        this.zzx = 0;
        zzaz();
    }

    @Override // com.google.android.gms.internal.ads.zzwz
    protected final void zzaa() {
        zzaK();
    }

    protected final void zzac(int i) {
        zzoi zzoiVar = this.zza;
        zzoiVar.zzg += i;
        this.zzw += i;
        int i2 = this.zzx + i;
        this.zzx = i2;
        zzoiVar.zzh = Math.max(i2, zzoiVar.zzh);
    }

    protected final void zzad(long j) {
        zzoi zzoiVar = this.zza;
        zzoiVar.zzj += j;
        zzoiVar.zzk++;
        this.zzB += j;
        this.zzC++;
    }

    /* JADX WARN: Code duplicated, block: B:67:0x0135  */
    @Override // com.google.android.gms.internal.ads.zzwz
    protected final void zzae(zzwx zzwxVar, zzxr zzxrVar, zzjq zzjqVar, MediaCrypto mediaCrypto, float f) {
        String str;
        zzaig zzaigVar;
        String str2;
        String str3;
        Point point;
        boolean z;
        Pair<Integer, Integer> pairZzf;
        int iZzaP;
        String str4 = zzwxVar.zzc;
        zzjq[] zzjqVarArrZzC = zzC();
        int iMax = zzjqVar.zzq;
        int iMax2 = zzjqVar.zzr;
        int iZzaA = zzaA(zzwxVar, zzjqVar);
        int length = zzjqVarArrZzC.length;
        if (length == 1) {
            if (iZzaA != -1 && (iZzaP = zzaP(zzwxVar, zzjqVar.zzl, zzjqVar.zzq, zzjqVar.zzr)) != -1) {
                iZzaA = Math.min((int) (iZzaA * 1.5f), iZzaP);
            }
            zzaigVar = new zzaig(iMax, iMax2, iZzaA);
            str = str4;
        } else {
            boolean z2 = false;
            for (int i = 0; i < length; i++) {
                zzjq zzjqVarZzD = zzjqVarArrZzC[i];
                if (zzjqVar.zzx != null && zzjqVarZzD.zzx == null) {
                    zzjp zzjpVarZza = zzjqVarZzD.zza();
                    zzjpVarZza.zzv(zzjqVar.zzx);
                    zzjqVarZzD = zzjpVarZza.zzD();
                }
                if (zzwxVar.zze(zzjqVar, zzjqVarZzD).zzd != 0) {
                    int i2 = zzjqVarZzD.zzq;
                    z2 |= i2 == -1 || zzjqVarZzD.zzr == -1;
                    iMax = Math.max(iMax, i2);
                    iMax2 = Math.max(iMax2, zzjqVarZzD.zzr);
                    iZzaA = Math.max(iZzaA, zzaA(zzwxVar, zzjqVarZzD));
                }
            }
            if (z2) {
                StringBuilder sb = new StringBuilder(66);
                sb.append("Resolutions unknown. Codec max resolution: ");
                sb.append(iMax);
                String str5 = "x";
                sb.append("x");
                sb.append(iMax2);
                String str6 = "MediaCodecVideoRenderer";
                Log.w("MediaCodecVideoRenderer", sb.toString());
                int i3 = zzjqVar.zzr;
                int i4 = zzjqVar.zzq;
                int i5 = i3 > i4 ? i3 : i4;
                int i6 = i3 <= i4 ? i3 : i4;
                float f2 = i6 / i5;
                int[] iArr = zzc;
                str = str4;
                int i7 = 0;
                while (true) {
                    if (i7 < 9) {
                        int i8 = iArr[i7];
                        int[] iArr2 = iArr;
                        int i9 = (int) (i8 * f2);
                        if (i8 > i5 && i9 > i6) {
                            int i10 = i5;
                            int i11 = i6;
                            if (zzaht.zza >= 21) {
                                int i12 = i3 <= i4 ? i8 : i9;
                                if (i3 <= i4) {
                                    i8 = i9;
                                }
                                point = zzwxVar.zzg(i12, i8);
                                str2 = str5;
                                str3 = str6;
                                if (!zzwxVar.zzf(point.x, point.y, zzjqVar.zzs)) {
                                    i7++;
                                    iArr = iArr2;
                                    i5 = i10;
                                    i6 = i11;
                                    str5 = str2;
                                    str6 = str3;
                                }
                            } else {
                                str2 = str5;
                                str3 = str6;
                                try {
                                    int iZzx = zzaht.zzx(i8, 16) * 16;
                                    int iZzx2 = zzaht.zzx(i9, 16) * 16;
                                    if (iZzx * iZzx2 <= zzxn.zze()) {
                                        int i13 = i3 <= i4 ? iZzx : iZzx2;
                                        if (i3 <= i4) {
                                            iZzx = iZzx2;
                                        }
                                        point = new Point(i13, iZzx);
                                    } else {
                                        i7++;
                                        iArr = iArr2;
                                        i5 = i10;
                                        i6 = i11;
                                        str5 = str2;
                                        str6 = str3;
                                    }
                                } catch (zzxi unused) {
                                    point = null;
                                }
                            }
                        }
                        if (point != null) {
                            iMax = Math.max(iMax, point.x);
                            iMax2 = Math.max(iMax2, point.y);
                            iZzaA = Math.max(iZzaA, zzaP(zzwxVar, zzjqVar.zzl, iMax, iMax2));
                            StringBuilder sb2 = new StringBuilder(57);
                            sb2.append("Codec max resolution adjusted to: ");
                            sb2.append(iMax);
                            sb2.append(str2);
                            sb2.append(iMax2);
                            Log.w(str3, sb2.toString());
                        }
                    }
                    str2 = str5;
                    str3 = str6;
                    point = null;
                    if (point != null) {
                        iMax = Math.max(iMax, point.x);
                        iMax2 = Math.max(iMax2, point.y);
                        iZzaA = Math.max(iZzaA, zzaP(zzwxVar, zzjqVar.zzl, iMax, iMax2));
                        StringBuilder sb3 = new StringBuilder(57);
                        sb3.append("Codec max resolution adjusted to: ");
                        sb3.append(iMax);
                        sb3.append(str2);
                        sb3.append(iMax2);
                        Log.w(str3, sb3.toString());
                    }
                }
            } else {
                str = str4;
            }
            zzaigVar = new zzaig(iMax, iMax2, iZzaA);
        }
        this.zzj = zzaigVar;
        boolean z3 = this.zzi;
        int i14 = this.zzL ? this.zzM : 0;
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString("mime", str);
        mediaFormat.setInteger("width", zzjqVar.zzq);
        mediaFormat.setInteger("height", zzjqVar.zzr);
        zzagp.zza(mediaFormat, zzjqVar.zzn);
        float f3 = zzjqVar.zzs;
        if (f3 != -1.0f) {
            mediaFormat.setFloat("frame-rate", f3);
        }
        zzagp.zzb(mediaFormat, "rotation-degrees", zzjqVar.zzt);
        zzahx zzahxVar = zzjqVar.zzx;
        if (zzahxVar != null) {
            zzagp.zzb(mediaFormat, "color-transfer", zzahxVar.zzc);
            zzagp.zzb(mediaFormat, "color-standard", zzahxVar.zza);
            zzagp.zzb(mediaFormat, "color-range", zzahxVar.zzb);
            byte[] bArr = zzahxVar.zzd;
            if (bArr != null) {
                mediaFormat.setByteBuffer("hdr-static-info", ByteBuffer.wrap(bArr));
            }
        }
        if (MimeTypes.VIDEO_DOLBY_VISION.equals(zzjqVar.zzl) && (pairZzf = zzxn.zzf(zzjqVar)) != null) {
            zzagp.zzb(mediaFormat, Scopes.PROFILE, ((Integer) pairZzf.first).intValue());
        }
        mediaFormat.setInteger("max-width", zzaigVar.zza);
        mediaFormat.setInteger("max-height", zzaigVar.zzb);
        zzagp.zzb(mediaFormat, "max-input-size", zzaigVar.zzc);
        if (zzaht.zza >= 23) {
            mediaFormat.setInteger("priority", 0);
            if (f != -1.0f) {
                mediaFormat.setFloat("operating-rate", f);
            }
        }
        if (z3) {
            z = true;
            mediaFormat.setInteger("no-post-process", 1);
            mediaFormat.setInteger("auto-frc", 0);
        } else {
            z = true;
        }
        if (i14 != 0) {
            mediaFormat.setFeatureEnabled("tunneled-playback", z);
            mediaFormat.setInteger("audio-session-id", i14);
        }
        if (this.zzm == null) {
            if (!zzaJ(zzwxVar)) {
                throw new IllegalStateException();
            }
            if (this.zzn == null) {
                this.zzn = zzaib.zzb(this.zzf, zzwxVar.zzf);
            }
            this.zzm = this.zzn;
        }
        zzxrVar.zza(mediaFormat, this.zzm, null, 0);
        if (zzaht.zza < 23 || !this.zzL) {
            return;
        }
        this.zzb = new zzaih(this, zzxrVar, null);
    }

    @Override // com.google.android.gms.internal.ads.zzwz
    protected final boolean zzaf(long j, long j2, zzxr zzxrVar, ByteBuffer byteBuffer, int i, int i2, int i3, long j3, boolean z, boolean z2, zzjq zzjqVar) throws zzid {
        boolean z3;
        int iZzG;
        if (zzxrVar == null) {
            throw null;
        }
        if (this.zzt == C.TIME_UNSET) {
            this.zzt = j;
        }
        if (j3 != this.zzz) {
            this.zzg.zzg(j3);
            this.zzz = j3;
        }
        long jZzaw = zzaw();
        long j4 = j3 - jZzaw;
        if (z && !z2) {
            zzaD(zzxrVar, i, j4);
            return true;
        }
        float fZzau = zzau();
        int iZze = zze();
        long jElapsedRealtime = SystemClock.elapsedRealtime() * 1000;
        double d = j3 - j;
        double d2 = fZzau;
        Double.isNaN(d);
        Double.isNaN(d2);
        long j5 = (long) (d / d2);
        if (iZze == 2) {
            j5 -= jElapsedRealtime - j2;
        }
        if (this.zzm == this.zzn) {
            if (!zzaO(j5)) {
                return false;
            }
            zzaD(zzxrVar, i, j4);
            zzad(j5);
            return true;
        }
        long j6 = jElapsedRealtime - this.zzA;
        boolean z4 = this.zzs ? !this.zzq : iZze == 2 || this.zzr;
        if (this.zzu == C.TIME_UNSET && j >= jZzaw && (z4 || (iZze == 2 && zzaO(j5) && j6 > 100000))) {
            long jNanoTime = System.nanoTime();
            zzaI(j4, jNanoTime, zzjqVar);
            if (zzaht.zza >= 21) {
                zzaF(zzxrVar, i, j4, jNanoTime);
            } else {
                zzaE(zzxrVar, i, j4);
            }
            zzad(j5);
            return true;
        }
        if (iZze != 2 || j == this.zzt) {
            return false;
        }
        long jNanoTime2 = System.nanoTime();
        long jZzj = this.zzg.zzj((j5 * 1000) + jNanoTime2);
        long j7 = (jZzj - jNanoTime2) / 1000;
        long j8 = this.zzu;
        if (j7 < -500000 && !z2 && (iZzG = zzG(j)) != 0) {
            zzoi zzoiVar = this.zza;
            zzoiVar.zzi++;
            int i4 = this.zzy + iZzG;
            if (j8 != C.TIME_UNSET) {
                zzoiVar.zzf += i4;
            } else {
                zzac(i4);
            }
            zzan();
            return false;
        }
        if (zzaO(j7) && !z2) {
            if (j8 != C.TIME_UNSET) {
                zzaD(zzxrVar, i, j4);
                z3 = true;
            } else {
                zzahr.zza("dropVideoBuffer");
                zzxrVar.zzj(i, false);
                zzahr.zzb();
                z3 = true;
                zzac(1);
            }
            zzad(j7);
            return z3;
        }
        if (zzaht.zza >= 21) {
            if (j7 >= 50000) {
                return false;
            }
            zzaI(j4, jZzj, zzjqVar);
            zzaF(zzxrVar, i, j4, jZzj);
            zzad(j7);
            return true;
        }
        if (j7 >= 30000) {
            return false;
        }
        if (j7 > 11000) {
            try {
                Thread.sleep(((-10000) + j7) / 1000);
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
                return false;
            }
        }
        zzaI(j4, jZzj, zzjqVar);
        zzaE(zzxrVar, i, j4);
        zzad(j7);
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzwz
    protected final boolean zzah(zzwx zzwxVar) {
        return this.zzm != null || zzaJ(zzwxVar);
    }

    @Override // com.google.android.gms.internal.ads.zzwz
    protected final boolean zzai() {
        return this.zzL && zzaht.zza < 23;
    }

    @Override // com.google.android.gms.internal.ads.zzwz
    protected final void zzap() {
        super.zzap();
        this.zzy = 0;
    }

    @Override // com.google.android.gms.internal.ads.zzwz
    protected final zzww zzar(Throwable th, zzwx zzwxVar) {
        return new zzaif(th, zzwxVar, this.zzm);
    }

    @Override // com.google.android.gms.internal.ads.zzwz
    protected final void zzas(zzol zzolVar) throws zzid {
        if (this.zzl) {
            ByteBuffer byteBuffer = zzolVar.zze;
            if (byteBuffer == null) {
                throw null;
            }
            if (byteBuffer.remaining() >= 7) {
                byte b = byteBuffer.get();
                short s = byteBuffer.getShort();
                short s2 = byteBuffer.getShort();
                byte b2 = byteBuffer.get();
                byte b3 = byteBuffer.get();
                byteBuffer.position(0);
                if (b == -75 && s == 60 && s2 == 1 && b2 == 4 && b3 == 0) {
                    byte[] bArr = new byte[byteBuffer.remaining()];
                    byteBuffer.get(bArr);
                    byteBuffer.position(0);
                    zzxr zzxrVarZzay = zzay();
                    Bundle bundle = new Bundle();
                    bundle.putByteArray("hdr10-plus-info", bArr);
                    zzxrVarZzay.zzp(bundle);
                }
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzwz
    protected final void zzat(long j) {
        super.zzat(j);
        if (this.zzL) {
            return;
        }
        this.zzy--;
    }

    final void zzaz() {
        this.zzs = true;
        if (this.zzq) {
            return;
        }
        this.zzq = true;
        this.zzh.zzg(this.zzm);
        this.zzo = true;
    }

    @Override // com.google.android.gms.internal.ads.zzhv, com.google.android.gms.internal.ads.zzlc
    public final void zzt(int i, Object obj) throws zzid {
        int iIntValue;
        if (i != 1) {
            if (i == 4) {
                this.zzp = ((Integer) obj).intValue();
                zzxr zzxrVarZzay = zzay();
                if (zzxrVarZzay != null) {
                    zzxrVarZzay.zzq(this.zzp);
                    return;
                }
                return;
            }
            if (i == 6) {
                this.zzN = (zzaij) obj;
                return;
            }
            if (i == 102 && this.zzM != (iIntValue = ((Integer) obj).intValue())) {
                this.zzM = iIntValue;
                if (this.zzL) {
                    zzam();
                    return;
                }
                return;
            }
            return;
        }
        Surface surfaceZzb = (Surface) obj;
        if (surfaceZzb == null) {
            Surface surface = this.zzn;
            if (surface != null) {
                surfaceZzb = surface;
            } else {
                zzwx zzwxVarZzal = zzal();
                if (zzwxVarZzal != null && zzaJ(zzwxVarZzal)) {
                    surfaceZzb = zzaib.zzb(this.zzf, zzwxVarZzal.zzf);
                    this.zzn = surfaceZzb;
                }
            }
        }
        if (this.zzm == surfaceZzb) {
            if (surfaceZzb == null || surfaceZzb == this.zzn) {
                return;
            }
            zzaN();
            if (this.zzo) {
                this.zzh.zzg(this.zzm);
                return;
            }
            return;
        }
        this.zzm = surfaceZzb;
        this.zzg.zzc(surfaceZzb);
        this.zzo = false;
        int iZze = zze();
        zzxr zzxrVarZzay2 = zzay();
        if (zzxrVarZzay2 != null) {
            if (zzaht.zza < 23 || surfaceZzb == null || this.zzk) {
                zzam();
                zzag();
            } else {
                zzxrVarZzay2.zzo(surfaceZzb);
            }
        }
        if (surfaceZzb == null || surfaceZzb == this.zzn) {
            zzaL();
            zzaK();
            return;
        }
        zzaN();
        zzaK();
        if (iZze == 2) {
            this.zzu = C.TIME_UNSET;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzwz, com.google.android.gms.internal.ads.zzhv
    protected final void zzu(boolean z, boolean z2) throws zzid {
        super.zzu(z, z2);
        boolean z3 = zzD().zzb;
        boolean z4 = true;
        if (z3 && this.zzM == 0) {
            z4 = false;
        }
        zzafs.zzd(z4);
        if (this.zzL != z3) {
            this.zzL = z3;
            zzam();
        }
        this.zzh.zza(this.zza);
        this.zzg.zza();
        this.zzr = z2;
        this.zzs = false;
    }

    @Override // com.google.android.gms.internal.ads.zzwz, com.google.android.gms.internal.ads.zzhv
    protected final void zzw(long j, boolean z) throws zzid {
        super.zzw(j, z);
        zzaK();
        this.zzg.zzd();
        this.zzz = C.TIME_UNSET;
        this.zzt = C.TIME_UNSET;
        this.zzx = 0;
        this.zzu = C.TIME_UNSET;
    }

    @Override // com.google.android.gms.internal.ads.zzhv
    protected final void zzx() {
        this.zzw = 0;
        this.zzv = SystemClock.elapsedRealtime();
        this.zzA = SystemClock.elapsedRealtime() * 1000;
        this.zzB = 0L;
        this.zzC = 0;
        this.zzg.zzb();
    }

    @Override // com.google.android.gms.internal.ads.zzhv
    protected final void zzy() {
        this.zzu = C.TIME_UNSET;
        if (this.zzw > 0) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            this.zzh.zzd(this.zzw, jElapsedRealtime - this.zzv);
            this.zzw = 0;
            this.zzv = jElapsedRealtime;
        }
        int i = this.zzC;
        if (i != 0) {
            this.zzh.zze(this.zzB, i);
            this.zzB = 0L;
            this.zzC = 0;
        }
        this.zzg.zzh();
    }

    @Override // com.google.android.gms.internal.ads.zzwz, com.google.android.gms.internal.ads.zzhv
    protected final void zzz() {
        zzaL();
        zzaK();
        this.zzo = false;
        this.zzg.zzi();
        this.zzb = null;
        try {
            super.zzz();
        } finally {
            this.zzh.zzi(this.zza);
        }
    }
}
