package N0;

import L0.x;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import z0.n;

/* loaded from: classes.dex */
public final class a extends Thread {

    /* renamed from: j, reason: collision with root package name */
    public static final AtomicIntegerFieldUpdater f563j = AtomicIntegerFieldUpdater.newUpdater(a.class, "workerCtl");

    /* renamed from: b, reason: collision with root package name */
    public final m f564b;

    /* renamed from: c, reason: collision with root package name */
    public final n f565c;

    /* renamed from: d, reason: collision with root package name */
    public int f566d;

    /* renamed from: e, reason: collision with root package name */
    public long f567e;

    /* renamed from: f, reason: collision with root package name */
    public long f568f;

    /* renamed from: g, reason: collision with root package name */
    public int f569g;
    public boolean h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ b f570i;
    private volatile int indexInArray;
    private volatile Object nextParkedWorker;
    private volatile int workerCtl;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public a(b bVar, int i2) {
        this.f570i = bVar;
        setDaemon(true);
        this.f564b = new m();
        this.f565c = new n();
        this.f566d = 4;
        this.nextParkedWorker = b.f574l;
        A0.e.f98b.getClass();
        this.f569g = A0.e.f99c.a().nextInt();
        f(i2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0043, code lost:
    
        r12 = N0.m.f600d.get(r3);
        r0 = N0.m.f599c.get(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x004f, code lost:
    
        if (r12 == r0) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0057, code lost:
    
        if (N0.m.f601e.get(r3) != 0) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x005a, code lost:
    
        r0 = r0 - 1;
        r5 = r3.c(r0, true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0060, code lost:
    
        if (r5 == null) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0062, code lost:
    
        r2 = r5;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final h a(boolean z2) {
        h hVarE;
        h hVarE2;
        b bVar;
        long j2;
        int i2 = this.f566d;
        h hVar = null;
        m mVar = this.f564b;
        b bVar2 = this.f570i;
        if (i2 != 1) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = b.f572j;
            do {
                bVar = this.f570i;
                j2 = atomicLongFieldUpdater.get(bVar);
                if (((int) ((9223367638808264704L & j2) >> 42)) == 0) {
                    mVar.getClass();
                    loop1: while (true) {
                        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = m.f598b;
                        h hVar2 = (h) atomicReferenceFieldUpdater.get(mVar);
                        if (hVar2 == null || hVar2.f587c.f588a != 1) {
                            break;
                        }
                        while (!atomicReferenceFieldUpdater.compareAndSet(mVar, hVar2, null)) {
                            if (atomicReferenceFieldUpdater.get(mVar) != hVar2) {
                                break;
                            }
                        }
                        hVar = hVar2;
                        break loop1;
                    }
                    if (hVar != null) {
                        return hVar;
                    }
                    h hVar3 = (h) bVar2.f580g.d();
                    return hVar3 == null ? i(1) : hVar3;
                }
            } while (!b.f572j.compareAndSet(bVar, j2, j2 - 4398046511104L));
            this.f566d = 1;
        }
        if (z2) {
            boolean z3 = d(bVar2.f575b * 2) == 0;
            if (z3 && (hVarE2 = e()) != null) {
                return hVarE2;
            }
            mVar.getClass();
            h hVarB = (h) m.f598b.getAndSet(mVar, null);
            if (hVarB == null) {
                hVarB = mVar.b();
            }
            if (hVarB != null) {
                return hVarB;
            }
            if (!z3 && (hVarE = e()) != null) {
                return hVarE;
            }
        } else {
            h hVarE3 = e();
            if (hVarE3 != null) {
                return hVarE3;
            }
        }
        return i(3);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int b() {
        return this.indexInArray;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object c() {
        return this.nextParkedWorker;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int d(int i2) {
        int i3 = this.f569g;
        int i4 = i3 ^ (i3 << 13);
        int i5 = i4 ^ (i4 >> 17);
        int i6 = i5 ^ (i5 << 5);
        this.f569g = i6;
        int i7 = i2 - 1;
        return (i7 & i2) == 0 ? i6 & i7 : (i6 & Integer.MAX_VALUE) % i2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final h e() {
        int iD = d(2);
        b bVar = this.f570i;
        if (iD == 0) {
            h hVar = (h) bVar.f579f.d();
            return hVar != null ? hVar : (h) bVar.f580g.d();
        }
        h hVar2 = (h) bVar.f580g.d();
        return hVar2 != null ? hVar2 : (h) bVar.f579f.d();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void f(int i2) {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f570i.f578e);
        sb.append("-worker-");
        sb.append(i2 == 0 ? "TERMINATED" : String.valueOf(i2));
        setName(sb.toString());
        this.indexInArray = i2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void g(Object obj) {
        this.nextParkedWorker = obj;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean h(int i2) {
        int i3 = this.f566d;
        boolean z2 = i3 == 1;
        if (z2) {
            b.f572j.addAndGet(this.f570i, 4398046511104L);
        }
        if (i3 != i2) {
            this.f566d = i2;
        }
        return z2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0082, code lost:
    
        r19 = r6;
        r6 = -2;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final h i(int i2) {
        int i3;
        h hVarC;
        long j2;
        AtomicLongFieldUpdater atomicLongFieldUpdater = b.f572j;
        b bVar = this.f570i;
        int i4 = (int) (atomicLongFieldUpdater.get(bVar) & 2097151);
        h hVar = null;
        if (i4 < 2) {
            return null;
        }
        int iD = d(i4);
        int i5 = 0;
        long jMin = Long.MAX_VALUE;
        while (i5 < i4) {
            int i6 = iD + 1;
            if (i6 > i4) {
                i6 = 1;
            }
            a aVar = (a) bVar.h.b(i6);
            if (aVar == null || aVar == this) {
                i3 = i6;
            } else {
                m mVar = aVar.f564b;
                if (i2 == 3) {
                    hVarC = mVar.b();
                } else {
                    mVar.getClass();
                    int i7 = m.f600d.get(mVar);
                    int i8 = m.f599c.get(mVar);
                    boolean z2 = i2 == 1;
                    while (i7 != i8 && (!z2 || m.f601e.get(mVar) != 0)) {
                        int i9 = i7 + 1;
                        hVarC = mVar.c(i7, z2);
                        if (hVarC != null) {
                            break;
                        }
                        i7 = i9;
                    }
                    hVarC = hVar;
                }
                n nVar = this.f565c;
                if (hVarC == null) {
                    while (true) {
                        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = m.f598b;
                        h hVar2 = (h) atomicReferenceFieldUpdater.get(mVar);
                        if (hVar2 == null) {
                            break;
                        }
                        if (((hVar2.f587c.f588a == 1 ? 1 : 2) & i2) == 0) {
                            break;
                        }
                        k.f595f.getClass();
                        i3 = i6;
                        long jNanoTime = System.nanoTime() - hVar2.f586b;
                        long j3 = k.f591b;
                        if (jNanoTime < j3) {
                            j2 = j3 - jNanoTime;
                            hVar = null;
                            break;
                        }
                        do {
                            hVar = null;
                            if (atomicReferenceFieldUpdater.compareAndSet(mVar, hVar2, null)) {
                                nVar.f2930b = hVar2;
                                break;
                            }
                        } while (atomicReferenceFieldUpdater.get(mVar) == hVar2);
                        i6 = i3;
                        hVar = null;
                    }
                } else {
                    nVar.f2930b = hVarC;
                    i3 = i6;
                }
                j2 = -1;
                if (j2 == -1) {
                    h hVar3 = (h) nVar.f2930b;
                    nVar.f2930b = hVar;
                    return hVar3;
                }
                if (j2 > 0) {
                    jMin = Math.min(jMin, j2);
                }
            }
            i5++;
            iD = i3;
            hVar = null;
        }
        if (jMin == Long.MAX_VALUE) {
            jMin = 0;
        }
        this.f568f = jMin;
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x0004, code lost:
    
        continue;
     */
    @Override // java.lang.Thread, java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        long j2;
        int i2;
        loop0: while (true) {
            boolean z2 = false;
            while (true) {
                b bVar = this.f570i;
                bVar.getClass();
                int i3 = 5;
                if (b.f573k.get(bVar) != 0 || this.f566d == 5) {
                    break loop0;
                }
                h hVarA = a(this.h);
                int i4 = 3;
                if (hVarA != null) {
                    this.f568f = 0L;
                    int i5 = hVarA.f587c.f588a;
                    this.f567e = 0L;
                    if (this.f566d == 3) {
                        this.f566d = 2;
                    }
                    b bVar2 = this.f570i;
                    if (i5 != 0 && h(2) && !bVar2.l() && !bVar2.k(b.f572j.get(bVar2))) {
                        bVar2.l();
                    }
                    bVar2.getClass();
                    try {
                        hVarA.run();
                    } catch (Throwable th) {
                        Thread threadCurrentThread = Thread.currentThread();
                        threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, th);
                    }
                    if (i5 != 0) {
                        b.f572j.addAndGet(bVar2, -2097152L);
                        if (this.f566d != 5) {
                            this.f566d = 4;
                        }
                    }
                } else {
                    this.h = false;
                    if (this.f568f == 0) {
                        Object obj = this.nextParkedWorker;
                        x xVar = b.f574l;
                        if (obj != xVar) {
                            f563j.set(this, -1);
                            while (this.nextParkedWorker != b.f574l) {
                                AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f563j;
                                if (atomicIntegerFieldUpdater.get(this) == -1) {
                                    b bVar3 = this.f570i;
                                    bVar3.getClass();
                                    AtomicIntegerFieldUpdater atomicIntegerFieldUpdater2 = b.f573k;
                                    if (atomicIntegerFieldUpdater2.get(bVar3) == 0 && this.f566d != i3) {
                                        h(i4);
                                        Thread.interrupted();
                                        if (this.f567e == 0) {
                                            this.f567e = System.nanoTime() + this.f570i.f577d;
                                        }
                                        LockSupport.parkNanos(this.f570i.f577d);
                                        if (System.nanoTime() - this.f567e >= 0) {
                                            this.f567e = 0L;
                                            b bVar4 = this.f570i;
                                            synchronized (bVar4.h) {
                                                try {
                                                    if (!(atomicIntegerFieldUpdater2.get(bVar4) != 0)) {
                                                        AtomicLongFieldUpdater atomicLongFieldUpdater2 = b.f572j;
                                                        if (((int) (atomicLongFieldUpdater2.get(bVar4) & 2097151)) > bVar4.f575b) {
                                                            if (atomicIntegerFieldUpdater.compareAndSet(this, -1, 1)) {
                                                                int i6 = this.indexInArray;
                                                                f(0);
                                                                bVar4.i(this, i6, 0);
                                                                int andDecrement = (int) (atomicLongFieldUpdater2.getAndDecrement(bVar4) & 2097151);
                                                                if (andDecrement != i6) {
                                                                    Object objB = bVar4.h.b(andDecrement);
                                                                    z0.i.b(objB);
                                                                    a aVar = (a) objB;
                                                                    bVar4.h.c(i6, aVar);
                                                                    aVar.f(i6);
                                                                    bVar4.i(aVar, andDecrement, i6);
                                                                }
                                                                bVar4.h.c(andDecrement, null);
                                                                this.f566d = 5;
                                                            }
                                                        }
                                                    }
                                                } catch (Throwable th2) {
                                                    throw th2;
                                                }
                                            }
                                        }
                                        i3 = 5;
                                        i4 = 3;
                                    }
                                }
                            }
                        } else {
                            b bVar5 = this.f570i;
                            bVar5.getClass();
                            if (this.nextParkedWorker == xVar) {
                                do {
                                    atomicLongFieldUpdater = b.f571i;
                                    j2 = atomicLongFieldUpdater.get(bVar5);
                                    i2 = this.indexInArray;
                                    this.nextParkedWorker = bVar5.h.b((int) (j2 & 2097151));
                                } while (!atomicLongFieldUpdater.compareAndSet(bVar5, j2, ((j2 + 2097152) & (-2097152)) | i2));
                            }
                        }
                    } else {
                        if (z2) {
                            h(3);
                            Thread.interrupted();
                            LockSupport.parkNanos(this.f568f);
                            this.f568f = 0L;
                            break;
                        }
                        z2 = true;
                    }
                }
            }
        }
        h(5);
    }
}
