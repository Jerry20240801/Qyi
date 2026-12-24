package androidx.work.impl;

import N.b;
import N.g;
import R.e;
import S.c;
import android.database.Cursor;
import android.os.CancellationSignal;
import android.os.Looper;
import g0.C0140c;
import g0.C0142e;
import g0.C0146i;
import g0.C0149l;
import g0.C0151n;
import g0.C0154q;
import g0.C0156s;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import n0.n;
import n0.o;
import n0.p;
import z0.i;

/* loaded from: classes.dex */
public abstract class WorkDatabase {

    /* renamed from: a, reason: collision with root package name */
    public volatile c f1481a;

    /* renamed from: b, reason: collision with root package name */
    public Executor f1482b;

    /* renamed from: c, reason: collision with root package name */
    public R.c f1483c;

    /* renamed from: e, reason: collision with root package name */
    public boolean f1485e;

    /* renamed from: f, reason: collision with root package name */
    public List f1486f;

    /* renamed from: j, reason: collision with root package name */
    public final LinkedHashMap f1489j;

    /* renamed from: d, reason: collision with root package name */
    public final g f1484d = d();

    /* renamed from: g, reason: collision with root package name */
    public final LinkedHashMap f1487g = new LinkedHashMap();
    public final ReentrantReadWriteLock h = new ReentrantReadWriteLock();

    /* renamed from: i, reason: collision with root package name */
    public final ThreadLocal f1488i = new ThreadLocal();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public WorkDatabase() {
        i.d(Collections.synchronizedMap(new LinkedHashMap()), "synchronizedMap(mutableMapOf())");
        this.f1489j = new LinkedHashMap();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static Object r(Class cls, R.c cVar) {
        if (cls.isInstance(cVar)) {
            return cVar;
        }
        if (cVar instanceof N.c) {
            return r(cls, ((N.c) cVar).a());
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a() {
        if (this.f1485e) {
            return;
        }
        if (!(!(Looper.getMainLooper().getThread() == Thread.currentThread()))) {
            throw new IllegalStateException("Cannot access database on the main thread since it may potentially lock the UI for a long period of time.".toString());
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b() {
        if (!h().h().m() && this.f1488i.get() != null) {
            throw new IllegalStateException("Cannot access database on a different coroutine context inherited from a suspending transaction.".toString());
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void c() {
        a();
        a();
        c cVarH = h().h();
        this.f1484d.c(cVarH);
        if (cVarH.o()) {
            cVarH.b();
        } else {
            cVarH.a();
        }
    }

    public abstract g d();

    public abstract R.c e(b bVar);

    public abstract C0140c f();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public List g(LinkedHashMap linkedHashMap) {
        i.e(linkedHashMap, "autoMigrationSpecs");
        return n.f2678b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final R.c h() {
        R.c cVar = this.f1483c;
        if (cVar != null) {
            return cVar;
        }
        i.g("internalOpenHelper");
        throw null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public Set i() {
        return p.f2680b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public Map j() {
        return o.f2679b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void k() {
        h().h().i();
        if (h().h().m()) {
            return;
        }
        g gVar = this.f1484d;
        if (gVar.f520e.compareAndSet(false, true)) {
            Executor executor = gVar.f516a.f1482b;
            if (executor != null) {
                executor.execute(gVar.f526l);
            } else {
                i.g("internalQueryExecutor");
                throw null;
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean l() {
        c cVar = this.f1481a;
        return i.a(cVar != null ? Boolean.valueOf(cVar.n()) : null, Boolean.TRUE);
    }

    public abstract C0142e m();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Cursor n(e eVar, CancellationSignal cancellationSignal) {
        a();
        b();
        return cancellationSignal != null ? h().h().q(eVar, cancellationSignal) : h().h().p(eVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object o(Callable callable) {
        c();
        try {
            Object objCall = callable.call();
            p();
            return objCall;
        } finally {
            k();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void p() {
        h().h().s();
    }

    public abstract C0146i q();

    public abstract C0149l s();

    public abstract C0151n t();

    public abstract C0154q u();

    public abstract C0156s v();
}
