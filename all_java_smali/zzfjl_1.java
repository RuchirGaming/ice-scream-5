package com.google.android.gms.internal.ads;

import com.ironsource.sdk.constants.Constants;
import java.lang.reflect.Field;
import java.security.AccessController;
import java.security.PrivilegedActionException;
import java.security.PrivilegedExceptionAction;
import java.util.Locale;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public abstract class zzfjl<V> extends zzfls implements zzfla<V> {
    private static final boolean zzaI;
    private static final Logger zzaL;
    private static final zza zzaM;
    private static final Object zzaN;

    @NullableDecl
    private volatile zzd listeners;

    @NullableDecl
    private volatile Object value;

    @NullableDecl
    private volatile zzk waiters;

    /* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
    /* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
    abstract class zza {
        /* synthetic */ zza(AnonymousClass1 anonymousClass1) {
        }

        abstract void zza(zzk zzkVar, Thread thread);

        abstract void zzb(zzk zzkVar, zzk zzkVar2);

        abstract boolean zzc(zzfjl<?> zzfjlVar, zzk zzkVar, zzk zzkVar2);

        abstract boolean zzd(zzfjl<?> zzfjlVar, zzd zzdVar, zzd zzdVar2);

        abstract boolean zze(zzfjl<?> zzfjlVar, Object obj, Object obj2);
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
    final class zzb {
        static final zzb zza;
        static final zzb zzb;
        final boolean zzc;

        @NullableDecl
        final Throwable zzd;

        static {
            if (zzfjl.zzaI) {
                zzb = null;
                zza = null;
            } else {
                zzb = new zzb(false, null);
                zza = new zzb(true, null);
            }
        }

        zzb(boolean z, @NullableDecl Throwable th) {
            this.zzc = z;
            this.zzd = th;
        }
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
    /* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
    final class zzc {
        static final zzc zza = new zzc(new Throwable("Failure occurred while trying to finish a future.") { // from class: com.google.android.gms.internal.ads.zzfjl.zzc.1
            {
                super("Failure occurred while trying to finish a future.");
            }

            @Override // java.lang.Throwable
            public final synchronized Throwable fillInStackTrace() {
                return this;
            }
        });
        final Throwable zzb;

        zzc(Throwable th) {
            if (th == null) {
                throw null;
            }
            this.zzb = th;
        }
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
    final class zzd {
        static final zzd zza = new zzd(null, null);

        @NullableDecl
        zzd next;
        final Runnable zzb;
        final Executor zzc;

        zzd(Runnable runnable, Executor executor) {
            this.zzb = runnable;
            this.zzc = executor;
        }
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
    /* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
    final class zze extends zza {
        final AtomicReferenceFieldUpdater<zzk, Thread> zza;
        final AtomicReferenceFieldUpdater<zzk, zzk> zzb;
        final AtomicReferenceFieldUpdater<zzfjl, zzk> zzc;
        final AtomicReferenceFieldUpdater<zzfjl, zzd> zzd;
        final AtomicReferenceFieldUpdater<zzfjl, Object> zze;

        zze(AtomicReferenceFieldUpdater<zzk, Thread> atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater<zzk, zzk> atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater<zzfjl, zzk> atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater<zzfjl, zzd> atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater<zzfjl, Object> atomicReferenceFieldUpdater5) {
            super(null);
            this.zza = atomicReferenceFieldUpdater;
            this.zzb = atomicReferenceFieldUpdater2;
            this.zzc = atomicReferenceFieldUpdater3;
            this.zzd = atomicReferenceFieldUpdater4;
            this.zze = atomicReferenceFieldUpdater5;
        }

        @Override // com.google.android.gms.internal.ads.zzfjl.zza
        final void zza(zzk zzkVar, Thread thread) {
            this.zza.lazySet(zzkVar, thread);
        }

        @Override // com.google.android.gms.internal.ads.zzfjl.zza
        final void zzb(zzk zzkVar, zzk zzkVar2) {
            this.zzb.lazySet(zzkVar, zzkVar2);
        }

        @Override // com.google.android.gms.internal.ads.zzfjl.zza
        final boolean zzc(zzfjl<?> zzfjlVar, zzk zzkVar, zzk zzkVar2) {
            return this.zzc.compareAndSet(zzfjlVar, zzkVar, zzkVar2);
        }

        @Override // com.google.android.gms.internal.ads.zzfjl.zza
        final boolean zzd(zzfjl<?> zzfjlVar, zzd zzdVar, zzd zzdVar2) {
            return this.zzd.compareAndSet(zzfjlVar, zzdVar, zzdVar2);
        }

        @Override // com.google.android.gms.internal.ads.zzfjl.zza
        final boolean zze(zzfjl<?> zzfjlVar, Object obj, Object obj2) {
            return this.zze.compareAndSet(zzfjlVar, obj, obj2);
        }
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
    /* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
    final class zzf<V> implements Runnable {
        final zzfjl<V> zza;
        final zzfla<? extends V> zzb;

        zzf(zzfjl<V> zzfjlVar, zzfla<? extends V> zzflaVar) {
            this.zza = zzfjlVar;
            this.zzb = zzflaVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (((zzfjl) this.zza).value != this) {
                return;
            }
            if (zzfjl.zzaM.zze(this.zza, this, zzfjl.zzb(this.zzb))) {
                zzfjl.zzx(this.zza);
            }
        }
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
    /* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
    final class zzg extends zza {
        private zzg() {
            super(null);
        }

        /* synthetic */ zzg(AnonymousClass1 anonymousClass1) {
            super(null);
        }

        @Override // com.google.android.gms.internal.ads.zzfjl.zza
        final void zza(zzk zzkVar, Thread thread) {
            zzkVar.thread = thread;
        }

        @Override // com.google.android.gms.internal.ads.zzfjl.zza
        final void zzb(zzk zzkVar, zzk zzkVar2) {
            zzkVar.next = zzkVar2;
        }

        @Override // com.google.android.gms.internal.ads.zzfjl.zza
        final boolean zzc(zzfjl<?> zzfjlVar, zzk zzkVar, zzk zzkVar2) {
            synchronized (zzfjlVar) {
                if (((zzfjl) zzfjlVar).waiters != zzkVar) {
                    return false;
                }
                ((zzfjl) zzfjlVar).waiters = zzkVar2;
                return true;
            }
        }

        @Override // com.google.android.gms.internal.ads.zzfjl.zza
        final boolean zzd(zzfjl<?> zzfjlVar, zzd zzdVar, zzd zzdVar2) {
            synchronized (zzfjlVar) {
                if (((zzfjl) zzfjlVar).listeners != zzdVar) {
                    return false;
                }
                ((zzfjl) zzfjlVar).listeners = zzdVar2;
                return true;
            }
        }

        @Override // com.google.android.gms.internal.ads.zzfjl.zza
        final boolean zze(zzfjl<?> zzfjlVar, Object obj, Object obj2) {
            synchronized (zzfjlVar) {
                if (((zzfjl) zzfjlVar).value != obj) {
                    return false;
                }
                ((zzfjl) zzfjlVar).value = obj2;
                return true;
            }
        }
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
    interface zzh<V> extends zzfla<V> {
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
    abstract class zzi<V> extends zzfjl<V> implements zzh<V> {
        zzi() {
        }
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
    /* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
    final class zzj extends zza {
        static final Unsafe zza;
        static final long zzb;
        static final long zzc;
        static final long zzd;
        static final long zze;
        static final long zzf;

        static {
            Unsafe unsafe;
            try {
                try {
                    unsafe = Unsafe.getUnsafe();
                } catch (PrivilegedActionException e) {
                    throw new RuntimeException("Could not initialize intrinsics", e.getCause());
                }
            } catch (SecurityException unused) {
                unsafe = (Unsafe) AccessController.doPrivileged(new PrivilegedExceptionAction<Unsafe>() { // from class: com.google.android.gms.internal.ads.zzfjl.zzj.1
                    public static final Unsafe zza() throws Exception {
                        for (Field field : Unsafe.class.getDeclaredFields()) {
                            field.setAccessible(true);
                            Object obj = field.get(null);
                            if (Unsafe.class.isInstance(obj)) {
                                return (Unsafe) Unsafe.class.cast(obj);
                            }
                        }
                        throw new NoSuchFieldError("the Unsafe");
                    }

                    @Override // java.security.PrivilegedExceptionAction
                    public final /* bridge */ /* synthetic */ Unsafe run() throws Exception {
                        return zza();
                    }
                });
            }
            try {
                zzc = unsafe.objectFieldOffset(zzfjl.class.getDeclaredField("waiters"));
                zzb = unsafe.objectFieldOffset(zzfjl.class.getDeclaredField("listeners"));
                zzd = unsafe.objectFieldOffset(zzfjl.class.getDeclaredField("value"));
                zze = unsafe.objectFieldOffset(zzk.class.getDeclaredField("thread"));
                zzf = unsafe.objectFieldOffset(zzk.class.getDeclaredField("next"));
                zza = unsafe;
            } catch (Exception e2) {
                zzffc.zza(e2);
                throw new RuntimeException(e2);
            }
        }

        private zzj() {
            super(null);
        }

        /* synthetic */ zzj(AnonymousClass1 anonymousClass1) {
            super(null);
        }

        @Override // com.google.android.gms.internal.ads.zzfjl.zza
        final void zza(zzk zzkVar, Thread thread) {
            zza.putObject(zzkVar, zze, thread);
        }

        @Override // com.google.android.gms.internal.ads.zzfjl.zza
        final void zzb(zzk zzkVar, zzk zzkVar2) {
            zza.putObject(zzkVar, zzf, zzkVar2);
        }

        @Override // com.google.android.gms.internal.ads.zzfjl.zza
        final boolean zzc(zzfjl<?> zzfjlVar, zzk zzkVar, zzk zzkVar2) {
            return zza.compareAndSwapObject(zzfjlVar, zzc, zzkVar, zzkVar2);
        }

        @Override // com.google.android.gms.internal.ads.zzfjl.zza
        final boolean zzd(zzfjl<?> zzfjlVar, zzd zzdVar, zzd zzdVar2) {
            return zza.compareAndSwapObject(zzfjlVar, zzb, zzdVar, zzdVar2);
        }

        @Override // com.google.android.gms.internal.ads.zzfjl.zza
        final boolean zze(zzfjl<?> zzfjlVar, Object obj, Object obj2) {
            return zza.compareAndSwapObject(zzfjlVar, zzd, obj, obj2);
        }
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
    final class zzk {
        static final zzk zza = new zzk(false);

        @NullableDecl
        volatile zzk next;

        @NullableDecl
        volatile Thread thread;

        zzk() {
            zzfjl.zzaM.zza(this, Thread.currentThread());
        }

        zzk(boolean z) {
        }
    }

    static {
        boolean z;
        Throwable th;
        Throwable th2;
        zza zzgVar;
        try {
            z = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
        } catch (SecurityException unused) {
            z = false;
        }
        zzaI = z;
        zzaL = Logger.getLogger(zzfjl.class.getName());
        AnonymousClass1 anonymousClass1 = null;
        try {
            zzgVar = new zzj(anonymousClass1);
            th2 = null;
            th = null;
        } catch (Throwable th3) {
            try {
                th2 = th3;
                zzgVar = new zze(AtomicReferenceFieldUpdater.newUpdater(zzk.class, Thread.class, "thread"), AtomicReferenceFieldUpdater.newUpdater(zzk.class, zzk.class, "next"), AtomicReferenceFieldUpdater.newUpdater(zzfjl.class, zzk.class, "waiters"), AtomicReferenceFieldUpdater.newUpdater(zzfjl.class, zzd.class, "listeners"), AtomicReferenceFieldUpdater.newUpdater(zzfjl.class, Object.class, "value"));
                th = null;
            } catch (Throwable th4) {
                th = th4;
                th2 = th3;
                zzgVar = new zzg(anonymousClass1);
            }
        }
        zzaM = zzgVar;
        if (th != null) {
            zzaL.logp(Level.SEVERE, "com.google.common.util.concurrent.AbstractFuture", "<clinit>", "UnsafeAtomicHelper is broken!", th2);
            zzaL.logp(Level.SEVERE, "com.google.common.util.concurrent.AbstractFuture", "<clinit>", "SafeAtomicHelper is broken!", th);
        }
        zzaN = new Object();
    }

    protected zzfjl() {
    }

    private final void zzA(StringBuilder sb, Object obj) {
        try {
            if (obj == this) {
                sb.append("this future");
            } else {
                sb.append(obj);
            }
        } catch (RuntimeException | StackOverflowError e) {
            sb.append("Exception thrown from implementation: ");
            sb.append(e.getClass());
        }
    }

    private static void zzB(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e) {
            Logger logger = zzaL;
            Level level = Level.SEVERE;
            String strValueOf = String.valueOf(runnable);
            String strValueOf2 = String.valueOf(executor);
            StringBuilder sb = new StringBuilder(String.valueOf(strValueOf).length() + 57 + String.valueOf(strValueOf2).length());
            sb.append("RuntimeException while executing runnable ");
            sb.append(strValueOf);
            sb.append(" with executor ");
            sb.append(strValueOf2);
            logger.logp(level, "com.google.common.util.concurrent.AbstractFuture", "executeListener", sb.toString(), (Throwable) e);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final V zzC(Object obj) throws ExecutionException {
        if (obj instanceof zzb) {
            Throwable th = ((zzb) obj).zzd;
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(th);
            throw cancellationException;
        }
        if (obj instanceof zzc) {
            throw new ExecutionException(((zzc) obj).zzb);
        }
        if (obj == zzaN) {
            return null;
        }
        return obj;
    }

    private final void zza(zzk zzkVar) {
        zzkVar.thread = null;
        while (true) {
            zzk zzkVar2 = this.waiters;
            if (zzkVar2 != zzk.zza) {
                zzk zzkVar3 = null;
                while (zzkVar2 != null) {
                    zzk zzkVar4 = zzkVar2.next;
                    if (zzkVar2.thread != null) {
                        zzkVar3 = zzkVar2;
                    } else if (zzkVar3 != null) {
                        zzkVar3.next = zzkVar4;
                        if (zzkVar3.thread == null) {
                        }
                    } else if (!zzaM.zzc(this, zzkVar2, zzkVar4)) {
                    }
                    zzkVar2 = zzkVar4;
                }
                return;
            }
            return;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static Object zzb(zzfla<?> zzflaVar) {
        Throwable thZzk;
        if (zzflaVar instanceof zzh) {
            Object obj = ((zzfjl) zzflaVar).value;
            if (!(obj instanceof zzb)) {
                return obj;
            }
            zzb zzbVar = (zzb) obj;
            if (!zzbVar.zzc) {
                return obj;
            }
            Throwable th = zzbVar.zzd;
            return th != null ? new zzb(false, th) : zzb.zzb;
        }
        if ((zzflaVar instanceof zzfls) && (thZzk = ((zzfls) zzflaVar).zzk()) != null) {
            return new zzc(thZzk);
        }
        boolean zIsCancelled = zzflaVar.isCancelled();
        if ((!zzaI) && zIsCancelled) {
            return zzb.zzb;
        }
        try {
            Object objZzw = zzw(zzflaVar);
            if (!zIsCancelled) {
                return objZzw == null ? zzaN : objZzw;
            }
            String strValueOf = String.valueOf(zzflaVar);
            StringBuilder sb = new StringBuilder(String.valueOf(strValueOf).length() + 84);
            sb.append("get() did not throw CancellationException, despite reporting isCancelled() == true: ");
            sb.append(strValueOf);
            return new zzb(false, new IllegalArgumentException(sb.toString()));
        } catch (CancellationException e) {
            if (zIsCancelled) {
                return new zzb(false, e);
            }
            String strValueOf2 = String.valueOf(zzflaVar);
            StringBuilder sb2 = new StringBuilder(String.valueOf(strValueOf2).length() + 77);
            sb2.append("get() threw CancellationException, despite reporting isCancelled() == false: ");
            sb2.append(strValueOf2);
            return new zzc(new IllegalArgumentException(sb2.toString(), e));
        } catch (ExecutionException e2) {
            if (!zIsCancelled) {
                return new zzc(e2.getCause());
            }
            String strValueOf3 = String.valueOf(zzflaVar);
            StringBuilder sb3 = new StringBuilder(String.valueOf(strValueOf3).length() + 84);
            sb3.append("get() did not throw CancellationException, despite reporting isCancelled() == true: ");
            sb3.append(strValueOf3);
            return new zzb(false, new IllegalArgumentException(sb3.toString(), e2));
        } catch (Throwable th2) {
            return new zzc(th2);
        }
    }

    private static <V> V zzw(Future<V> future) throws ExecutionException {
        V v;
        boolean z = false;
        while (true) {
            try {
                v = future.get();
                break;
            } catch (InterruptedException unused) {
                z = true;
            } catch (Throwable th) {
                if (z) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
        return v;
    }

    /* JADX INFO: Access modifiers changed from: private */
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
    public static void zzx(zzfjl<?> zzfjlVar) {
        zzd zzdVar;
        zzd zzdVar2;
        zzd zzdVar3 = null;
        while (true) {
            zzk zzkVar = ((zzfjl) zzfjlVar).waiters;
            if (zzaM.zzc(zzfjlVar, zzkVar, zzk.zza)) {
                while (zzkVar != null) {
                    Thread thread = zzkVar.thread;
                    if (thread != null) {
                        zzkVar.thread = null;
                        LockSupport.unpark(thread);
                    }
                    zzkVar = zzkVar.next;
                }
                zzfjlVar.zzd();
                do {
                    zzdVar = ((zzfjl) zzfjlVar).listeners;
                } while (!zzaM.zzd(zzfjlVar, zzdVar, zzd.zza));
                while (true) {
                    zzdVar2 = zzdVar3;
                    zzdVar3 = zzdVar;
                    if (zzdVar3 == null) {
                        break;
                    }
                    zzdVar = zzdVar3.next;
                    zzdVar3.next = zzdVar2;
                }
                while (zzdVar2 != null) {
                    zzdVar3 = zzdVar2.next;
                    Runnable runnable = zzdVar2.zzb;
                    if (runnable instanceof zzf) {
                        zzf zzfVar = (zzf) runnable;
                        zzfjlVar = zzfVar.zza;
                        if (((zzfjl) zzfjlVar).value == zzfVar) {
                            if (zzaM.zze(zzfjlVar, zzfVar, zzb(zzfVar.zzb))) {
                            }
                        } else {
                            continue;
                        }
                    } else {
                        zzB(runnable, zzdVar2.zzc);
                    }
                    zzdVar2 = zzdVar3;
                }
                return;
            }
        }
    }

    private final void zzy(StringBuilder sb) {
        String string;
        int length = sb.length();
        sb.append("PENDING");
        Object obj = this.value;
        if (obj instanceof zzf) {
            sb.append(", setFuture=[");
            zzA(sb, ((zzf) obj).zzb);
            sb.append(Constants.RequestParameters.RIGHT_BRACKETS);
        } else {
            try {
                string = zzffa.zzb(zzc());
            } catch (RuntimeException | StackOverflowError e) {
                String strValueOf = String.valueOf(e.getClass());
                StringBuilder sb2 = new StringBuilder(String.valueOf(strValueOf).length() + 38);
                sb2.append("Exception thrown from implementation: ");
                sb2.append(strValueOf);
                string = sb2.toString();
            }
            if (string != null) {
                sb.append(", info=[");
                sb.append(string);
                sb.append(Constants.RequestParameters.RIGHT_BRACKETS);
            }
        }
        if (isDone()) {
            sb.delete(length, sb.length());
            zzz(sb);
        }
    }

    private final void zzz(StringBuilder sb) {
        try {
            Object objZzw = zzw(this);
            sb.append("SUCCESS, result=[");
            if (objZzw == null) {
                sb.append("null");
            } else if (objZzw == this) {
                sb.append("this future");
            } else {
                sb.append(objZzw.getClass().getName());
                sb.append("@");
                sb.append(Integer.toHexString(System.identityHashCode(objZzw)));
            }
            sb.append(Constants.RequestParameters.RIGHT_BRACKETS);
        } catch (CancellationException unused) {
            sb.append("CANCELLED");
        } catch (RuntimeException e) {
            sb.append("UNKNOWN, cause=[");
            sb.append(e.getClass());
            sb.append(" thrown from get()]");
        } catch (ExecutionException e2) {
            sb.append("FAILURE, cause=[");
            sb.append(e2.getCause());
            sb.append(Constants.RequestParameters.RIGHT_BRACKETS);
        }
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z) {
        zzb zzbVar;
        Object obj = this.value;
        if (!(obj == null) && !(obj instanceof zzf)) {
            return false;
        }
        if (zzaI) {
            zzbVar = new zzb(z, new CancellationException("Future.cancel() was called."));
        } else {
            zzbVar = z ? zzb.zza : zzb.zzb;
        }
        boolean z2 = false;
        zzfjl<V> zzfjlVar = this;
        while (true) {
            if (zzaM.zze(zzfjlVar, obj, zzbVar)) {
                if (z) {
                    zzfjlVar.zzf();
                }
                zzx(zzfjlVar);
                if (obj instanceof zzf) {
                    zzfla<? extends V> zzflaVar = ((zzf) obj).zzb;
                    if (zzflaVar instanceof zzh) {
                        zzfjlVar = (zzfjl) zzflaVar;
                        obj = zzfjlVar.value;
                        if ((obj == null) | (obj instanceof zzf)) {
                            z2 = true;
                        }
                    } else {
                        zzflaVar.cancel(z);
                    }
                }
                return true;
            }
            obj = zzfjlVar.value;
            if (!(obj instanceof zzf)) {
                return z2;
            }
        }
    }

    @Override // java.util.concurrent.Future
    public V get() throws ExecutionException, InterruptedException {
        Object obj;
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj2 = this.value;
        if ((obj2 != null) && (!(obj2 instanceof zzf))) {
            return (V) zzC(obj2);
        }
        zzk zzkVar = this.waiters;
        if (zzkVar != zzk.zza) {
            zzk zzkVar2 = new zzk();
            do {
                zzaM.zzb(zzkVar2, zzkVar);
                if (zzaM.zzc(this, zzkVar, zzkVar2)) {
                    do {
                        LockSupport.park(this);
                        if (Thread.interrupted()) {
                            zza(zzkVar2);
                            throw new InterruptedException();
                        }
                        obj = this.value;
                    } while (!((obj != null) & (!(obj instanceof zzf))));
                    return (V) zzC(obj);
                }
                zzkVar = this.waiters;
            } while (zzkVar != zzk.zza);
        }
        return (V) zzC(this.value);
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return this.value instanceof zzb;
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        Object obj = this.value;
        return (!(obj instanceof zzf)) & (obj != null);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (getClass().getName().startsWith("com.google.common.util.concurrent.")) {
            sb.append(getClass().getSimpleName());
        } else {
            sb.append(getClass().getName());
        }
        sb.append('@');
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("[status=");
        if (isCancelled()) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            zzz(sb);
        } else {
            zzy(sb);
        }
        sb.append(Constants.RequestParameters.RIGHT_BRACKETS);
        return sb.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NullableDecl
    protected String zzc() {
        if (!(this instanceof ScheduledFuture)) {
            return null;
        }
        long delay = ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS);
        StringBuilder sb = new StringBuilder(41);
        sb.append("remaining delay=[");
        sb.append(delay);
        sb.append(" ms]");
        return sb.toString();
    }

    protected void zzd() {
    }

    @Override // com.google.android.gms.internal.ads.zzfla
    public void zze(Runnable runnable, Executor executor) {
        zzd zzdVar;
        zzfes.zzc(runnable, "Runnable was null.");
        zzfes.zzc(executor, "Executor was null.");
        if (!isDone() && (zzdVar = this.listeners) != zzd.zza) {
            zzd zzdVar2 = new zzd(runnable, executor);
            do {
                zzdVar2.next = zzdVar;
                if (zzaM.zzd(this, zzdVar, zzdVar2)) {
                    return;
                } else {
                    zzdVar = this.listeners;
                }
            } while (zzdVar != zzd.zza);
        }
        zzB(runnable, executor);
    }

    protected void zzf() {
    }

    protected final boolean zzg() {
        Object obj = this.value;
        return (obj instanceof zzb) && ((zzb) obj).zzc;
    }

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
    protected boolean zzh(@NullableDecl V v) {
        if (v == null) {
            v = (V) zzaN;
        }
        if (!zzaM.zze(this, null, v)) {
            return false;
        }
        zzx(this);
        return true;
    }

    protected boolean zzi(Throwable th) {
        if (th == null) {
            throw null;
        }
        if (!zzaM.zze(this, null, new zzc(th))) {
            return false;
        }
        zzx(this);
        return true;
    }

    protected final boolean zzj(zzfla<? extends V> zzflaVar) {
        zzc zzcVar;
        if (zzflaVar == null) {
            throw null;
        }
        Object obj = this.value;
        if (obj == null) {
            if (zzflaVar.isDone()) {
                if (!zzaM.zze(this, null, zzb(zzflaVar))) {
                    return false;
                }
                zzx(this);
                return true;
            }
            zzf zzfVar = new zzf(this, zzflaVar);
            if (zzaM.zze(this, null, zzfVar)) {
                try {
                    zzflaVar.zze(zzfVar, zzfkg.INSTANCE);
                } catch (Throwable th) {
                    try {
                        zzcVar = new zzc(th);
                    } catch (Throwable unused) {
                        zzcVar = zzc.zza;
                    }
                    zzaM.zze(this, zzfVar, zzcVar);
                }
                return true;
            }
            obj = this.value;
        }
        if (obj instanceof zzb) {
            zzflaVar.cancel(((zzb) obj).zzc);
        }
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzfls
    @NullableDecl
    protected final Throwable zzk() {
        if (!(this instanceof zzh)) {
            return null;
        }
        Object obj = this.value;
        if (obj instanceof zzc) {
            return ((zzc) obj).zzb;
        }
        return null;
    }

    final void zzl(@NullableDecl Future<?> future) {
        if ((future != null) && isCancelled()) {
            future.cancel(zzg());
        }
    }

    @Override // java.util.concurrent.Future
    public V get(long j, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        long nanos = timeUnit.toNanos(j);
        if (!Thread.interrupted()) {
            Object obj = this.value;
            boolean z = true;
            if ((obj != null) & (!(obj instanceof zzf))) {
                return (V) zzC(obj);
            }
            long jNanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
            if (nanos >= 1000) {
                zzk zzkVar = this.waiters;
                if (zzkVar != zzk.zza) {
                    zzk zzkVar2 = new zzk();
                    while (true) {
                        zzaM.zzb(zzkVar2, zzkVar);
                        if (zzaM.zzc(this, zzkVar, zzkVar2)) {
                            do {
                                LockSupport.parkNanos(this, Math.min(nanos, 2147483647999999999L));
                                if (Thread.interrupted()) {
                                    zza(zzkVar2);
                                    throw new InterruptedException();
                                }
                                Object obj2 = this.value;
                                if (!((obj2 != null) & (!(obj2 instanceof zzf)))) {
                                    nanos = jNanoTime - System.nanoTime();
                                } else {
                                    return (V) zzC(obj2);
                                }
                            } while (nanos >= 1000);
                            zza(zzkVar2);
                            break;
                        }
                        zzkVar = this.waiters;
                        if (zzkVar == zzk.zza) {
                        }
                    }
                }
                return (V) zzC(this.value);
            }
            while (nanos > 0) {
                Object obj3 = this.value;
                if (!((obj3 != null) & (!(obj3 instanceof zzf)))) {
                    if (!Thread.interrupted()) {
                        nanos = jNanoTime - System.nanoTime();
                    } else {
                        throw new InterruptedException();
                    }
                } else {
                    return (V) zzC(obj3);
                }
            }
            String string = toString();
            String lowerCase = timeUnit.toString().toLowerCase(Locale.ROOT);
            String lowerCase2 = timeUnit.toString().toLowerCase(Locale.ROOT);
            StringBuilder sb = new StringBuilder(String.valueOf(lowerCase2).length() + 28);
            sb.append("Waited ");
            sb.append(j);
            sb.append(" ");
            sb.append(lowerCase2);
            String string2 = sb.toString();
            if (nanos + 1000 < 0) {
                String strConcat = String.valueOf(string2).concat(" (plus ");
                long j2 = -nanos;
                long jConvert = timeUnit.convert(j2, TimeUnit.NANOSECONDS);
                long nanos2 = j2 - timeUnit.toNanos(jConvert);
                if (jConvert != 0 && nanos2 <= 1000) {
                    z = false;
                }
                if (jConvert > 0) {
                    String strValueOf = String.valueOf(strConcat);
                    StringBuilder sb2 = new StringBuilder(String.valueOf(strValueOf).length() + 21 + String.valueOf(lowerCase).length());
                    sb2.append(strValueOf);
                    sb2.append(jConvert);
                    sb2.append(" ");
                    sb2.append(lowerCase);
                    String string3 = sb2.toString();
                    if (z) {
                        string3 = String.valueOf(string3).concat(",");
                    }
                    strConcat = String.valueOf(string3).concat(" ");
                }
                if (z) {
                    String strValueOf2 = String.valueOf(strConcat);
                    StringBuilder sb3 = new StringBuilder(String.valueOf(strValueOf2).length() + 33);
                    sb3.append(strValueOf2);
                    sb3.append(nanos2);
                    sb3.append(" nanoseconds ");
                    strConcat = sb3.toString();
                }
                string2 = String.valueOf(strConcat).concat("delay)");
            }
            if (isDone()) {
                throw new TimeoutException(String.valueOf(string2).concat(" but future completed as timeout expired"));
            }
            StringBuilder sb4 = new StringBuilder(String.valueOf(string2).length() + 5 + String.valueOf(string).length());
            sb4.append(string2);
            sb4.append(" for ");
            sb4.append(string);
            throw new TimeoutException(sb4.toString());
        }
        throw new InterruptedException();
    }
}
