package i0;

import g0.AbstractC0143f;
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
import l0.InterfaceFutureC0250a;

/* renamed from: i0.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0179i implements InterfaceFutureC0250a {

    /* renamed from: d, reason: collision with root package name */
    public static final boolean f2087d = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));

    /* renamed from: e, reason: collision with root package name */
    public static final Logger f2088e = Logger.getLogger(AbstractC0179i.class.getName());

    /* renamed from: f, reason: collision with root package name */
    public static final AbstractC0143f f2089f;

    /* renamed from: g, reason: collision with root package name */
    public static final Object f2090g;

    /* renamed from: a, reason: collision with root package name */
    public volatile Object f2091a;

    /* renamed from: b, reason: collision with root package name */
    public volatile C0174d f2092b;

    /* renamed from: c, reason: collision with root package name */
    public volatile C0178h f2093c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        AbstractC0143f c0177g;
        try {
            c0177g = new C0175e(AtomicReferenceFieldUpdater.newUpdater(C0178h.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(C0178h.class, C0178h.class, "b"), AtomicReferenceFieldUpdater.newUpdater(AbstractC0179i.class, C0178h.class, "c"), AtomicReferenceFieldUpdater.newUpdater(AbstractC0179i.class, C0174d.class, "b"), AtomicReferenceFieldUpdater.newUpdater(AbstractC0179i.class, Object.class, "a"));
            th = null;
        } catch (Throwable th) {
            th = th;
            c0177g = new C0177g();
        }
        f2089f = c0177g;
        if (th != null) {
            f2088e.log(Level.SEVERE, "SafeAtomicHelper is broken!", th);
        }
        f2090g = new Object();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void c(AbstractC0179i abstractC0179i) {
        C0174d c0174d;
        C0174d c0174d2;
        C0174d c0174d3 = null;
        while (true) {
            C0178h c0178h = abstractC0179i.f2093c;
            if (f2089f.g(abstractC0179i, c0178h, C0178h.f2084c)) {
                while (c0178h != null) {
                    Thread thread = c0178h.f2085a;
                    if (thread != null) {
                        c0178h.f2085a = null;
                        LockSupport.unpark(thread);
                    }
                    c0178h = c0178h.f2086b;
                }
                do {
                    c0174d = abstractC0179i.f2092b;
                } while (!f2089f.e(abstractC0179i, c0174d, C0174d.f2073d));
                while (true) {
                    c0174d2 = c0174d3;
                    c0174d3 = c0174d;
                    if (c0174d3 == null) {
                        break;
                    }
                    c0174d = c0174d3.f2076c;
                    c0174d3.f2076c = c0174d2;
                }
                while (c0174d2 != null) {
                    c0174d3 = c0174d2.f2076c;
                    Runnable runnable = c0174d2.f2074a;
                    if (runnable instanceof RunnableC0176f) {
                        RunnableC0176f runnableC0176f = (RunnableC0176f) runnable;
                        abstractC0179i = runnableC0176f.f2082b;
                        if (abstractC0179i.f2091a == runnableC0176f) {
                            if (f2089f.f(abstractC0179i, runnableC0176f, f(runnableC0176f.f2083c))) {
                                break;
                            }
                        } else {
                            continue;
                        }
                    } else {
                        d(runnable, c0174d2.f2075b);
                    }
                    c0174d2 = c0174d3;
                }
                return;
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void d(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e2) {
            f2088e.log(Level.SEVERE, "RuntimeException while executing runnable " + runnable + " with executor " + executor, (Throwable) e2);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static Object e(Object obj) throws ExecutionException {
        if (obj instanceof C0171a) {
            Throwable th = ((C0171a) obj).f2070b;
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(th);
            throw cancellationException;
        }
        if (obj instanceof C0173c) {
            throw new ExecutionException(((C0173c) obj).f2072a);
        }
        if (obj == f2090g) {
            return null;
        }
        return obj;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static Object f(InterfaceFutureC0250a interfaceFutureC0250a) {
        if (interfaceFutureC0250a instanceof AbstractC0179i) {
            Object obj = ((AbstractC0179i) interfaceFutureC0250a).f2091a;
            if (!(obj instanceof C0171a)) {
                return obj;
            }
            C0171a c0171a = (C0171a) obj;
            return c0171a.f2069a ? c0171a.f2070b != null ? new C0171a(false, (CancellationException) c0171a.f2070b) : C0171a.f2068d : obj;
        }
        boolean zIsCancelled = interfaceFutureC0250a.isCancelled();
        if ((!f2087d) && zIsCancelled) {
            return C0171a.f2068d;
        }
        try {
            Object objG = g(interfaceFutureC0250a);
            return objG == null ? f2090g : objG;
        } catch (CancellationException e2) {
            if (zIsCancelled) {
                return new C0171a(false, e2);
            }
            return new C0173c(new IllegalArgumentException("get() threw CancellationException, despite reporting isCancelled() == false: " + interfaceFutureC0250a, e2));
        } catch (ExecutionException e3) {
            return new C0173c(e3.getCause());
        } catch (Throwable th) {
            return new C0173c(th);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static Object g(Future future) {
        Object obj;
        boolean z2 = false;
        while (true) {
            try {
                obj = future.get();
                break;
            } catch (InterruptedException unused) {
                z2 = true;
            } catch (Throwable th) {
                if (z2) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z2) {
            Thread.currentThread().interrupt();
        }
        return obj;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // l0.InterfaceFutureC0250a
    public final void a(Runnable runnable, Executor executor) {
        executor.getClass();
        C0174d c0174d = this.f2092b;
        C0174d c0174d2 = C0174d.f2073d;
        if (c0174d != c0174d2) {
            C0174d c0174d3 = new C0174d(runnable, executor);
            do {
                c0174d3.f2076c = c0174d;
                if (f2089f.e(this, c0174d, c0174d3)) {
                    return;
                } else {
                    c0174d = this.f2092b;
                }
            } while (c0174d != c0174d2);
        }
        d(runnable, executor);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b(StringBuilder sb) {
        try {
            Object objG = g(this);
            sb.append("SUCCESS, result=[");
            sb.append(objG == this ? "this future" : String.valueOf(objG));
            sb.append("]");
        } catch (CancellationException unused) {
            sb.append("CANCELLED");
        } catch (RuntimeException e2) {
            sb.append("UNKNOWN, cause=[");
            sb.append(e2.getClass());
            sb.append(" thrown from get()]");
        } catch (ExecutionException e3) {
            sb.append("FAILURE, cause=[");
            sb.append(e3.getCause());
            sb.append("]");
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z2) {
        Object obj = this.f2091a;
        if (!(obj == null) && !(obj instanceof RunnableC0176f)) {
            return false;
        }
        C0171a c0171a = f2087d ? new C0171a(z2, new CancellationException("Future.cancel() was called.")) : z2 ? C0171a.f2067c : C0171a.f2068d;
        AbstractC0179i abstractC0179i = this;
        boolean z3 = false;
        while (true) {
            if (f2089f.f(abstractC0179i, obj, c0171a)) {
                c(abstractC0179i);
                if (!(obj instanceof RunnableC0176f)) {
                    return true;
                }
                InterfaceFutureC0250a interfaceFutureC0250a = ((RunnableC0176f) obj).f2083c;
                if (!(interfaceFutureC0250a instanceof AbstractC0179i)) {
                    interfaceFutureC0250a.cancel(z2);
                    return true;
                }
                abstractC0179i = (AbstractC0179i) interfaceFutureC0250a;
                obj = abstractC0179i.f2091a;
                if (!(obj == null) && !(obj instanceof RunnableC0176f)) {
                    return true;
                }
                z3 = true;
            } else {
                obj = abstractC0179i.f2091a;
                if (!(obj instanceof RunnableC0176f)) {
                    return z3;
                }
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00b5  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:56:0x00a8 -> B:36:0x0074). Please report as a decompilation issue!!! */
    @Override // java.util.concurrent.Future
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object get(long j2, TimeUnit timeUnit) throws InterruptedException, TimeoutException {
        long j3;
        long nanos = timeUnit.toNanos(j2);
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj = this.f2091a;
        if ((obj != null) && (!(obj instanceof RunnableC0176f))) {
            return e(obj);
        }
        long jNanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            C0178h c0178h = this.f2093c;
            C0178h c0178h2 = C0178h.f2084c;
            if (c0178h != c0178h2) {
                C0178h c0178h3 = new C0178h();
                do {
                    AbstractC0143f abstractC0143f = f2089f;
                    abstractC0143f.w(c0178h3, c0178h);
                    if (abstractC0143f.g(this, c0178h, c0178h3)) {
                        do {
                            LockSupport.parkNanos(this, nanos);
                            if (Thread.interrupted()) {
                                i(c0178h3);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.f2091a;
                            if ((obj2 != null) && (!(obj2 instanceof RunnableC0176f))) {
                                return e(obj2);
                            }
                            nanos = jNanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        i(c0178h3);
                        j3 = 0;
                        if (nanos <= j3) {
                            String string = toString();
                            String string2 = timeUnit.toString();
                            Locale locale = Locale.ROOT;
                            String lowerCase = string2.toLowerCase(locale);
                            String str = "Waited " + j2 + " " + timeUnit.toString().toLowerCase(locale);
                            if (nanos + 1000 < 0) {
                                String str2 = str + " (plus ";
                                long j4 = -nanos;
                                long jConvert = timeUnit.convert(j4, TimeUnit.NANOSECONDS);
                                long nanos2 = j4 - timeUnit.toNanos(jConvert);
                                boolean z2 = jConvert == 0 || nanos2 > 1000;
                                if (jConvert > 0) {
                                    String str3 = str2 + jConvert + " " + lowerCase;
                                    if (z2) {
                                        str3 = str3 + ",";
                                    }
                                    str2 = str3 + " ";
                                }
                                if (z2) {
                                    str2 = str2 + nanos2 + " nanoseconds ";
                                }
                                str = str2 + "delay)";
                            }
                            if (isDone()) {
                                throw new TimeoutException(str + " but future completed as timeout expired");
                            }
                            throw new TimeoutException(str + " for " + string);
                        }
                        Object obj3 = this.f2091a;
                        if ((obj3 != null) && (!(obj3 instanceof RunnableC0176f))) {
                            return e(obj3);
                        }
                        if (Thread.interrupted()) {
                            throw new InterruptedException();
                        }
                        nanos = jNanoTime - System.nanoTime();
                        j3 = 0;
                        if (nanos <= j3) {
                        }
                    } else {
                        c0178h = this.f2093c;
                    }
                } while (c0178h != c0178h2);
            }
            return e(this.f2091a);
        }
        j3 = 0;
        if (nanos <= j3) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: i0.i */
    /* JADX WARN: Multi-variable type inference failed */
    public final String h() {
        Object obj = this.f2091a;
        if (obj instanceof RunnableC0176f) {
            StringBuilder sb = new StringBuilder("setFuture=[");
            InterfaceFutureC0250a interfaceFutureC0250a = ((RunnableC0176f) obj).f2083c;
            sb.append(interfaceFutureC0250a == this ? "this future" : String.valueOf(interfaceFutureC0250a));
            sb.append("]");
            return sb.toString();
        }
        if (!(this instanceof ScheduledFuture)) {
            return null;
        }
        return "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void i(C0178h c0178h) {
        c0178h.f2085a = null;
        while (true) {
            C0178h c0178h2 = this.f2093c;
            if (c0178h2 == C0178h.f2084c) {
                return;
            }
            C0178h c0178h3 = null;
            while (c0178h2 != null) {
                C0178h c0178h4 = c0178h2.f2086b;
                if (c0178h2.f2085a != null) {
                    c0178h3 = c0178h2;
                } else if (c0178h3 != null) {
                    c0178h3.f2086b = c0178h4;
                    if (c0178h3.f2085a == null) {
                        break;
                    }
                } else if (!f2089f.g(this, c0178h2, c0178h4)) {
                    break;
                }
                c0178h2 = c0178h4;
            }
            return;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f2091a instanceof C0171a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return (!(r0 instanceof RunnableC0176f)) & (this.f2091a != null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        String strH;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("[status=");
        if (this.f2091a instanceof C0171a) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            b(sb);
        } else {
            try {
                strH = h();
            } catch (RuntimeException e2) {
                strH = "Exception thrown from implementation: " + e2.getClass();
            }
            if (strH != null && !strH.isEmpty()) {
                sb.append("PENDING, info=[");
                sb.append(strH);
                sb.append("]");
            } else if (isDone()) {
                b(sb);
            } else {
                sb.append("PENDING");
            }
        }
        sb.append("]");
        return sb.toString();
    }

    @Override // java.util.concurrent.Future
    public final Object get() throws InterruptedException {
        Object obj;
        if (!Thread.interrupted()) {
            Object obj2 = this.f2091a;
            if ((obj2 != null) & (!(obj2 instanceof RunnableC0176f))) {
                return e(obj2);
            }
            C0178h c0178h = this.f2093c;
            C0178h c0178h2 = C0178h.f2084c;
            if (c0178h != c0178h2) {
                C0178h c0178h3 = new C0178h();
                do {
                    AbstractC0143f abstractC0143f = f2089f;
                    abstractC0143f.w(c0178h3, c0178h);
                    if (abstractC0143f.g(this, c0178h, c0178h3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.f2091a;
                            } else {
                                i(c0178h3);
                                throw new InterruptedException();
                            }
                        } while (!((obj != null) & (!(obj instanceof RunnableC0176f))));
                        return e(obj);
                    }
                    c0178h = this.f2093c;
                } while (c0178h != c0178h2);
            }
            return e(this.f2091a);
        }
        throw new InterruptedException();
    }
}
