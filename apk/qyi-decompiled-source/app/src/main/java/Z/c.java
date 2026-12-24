package Z;

import A.C0003d;
import G0.I;
import G0.O;
import L0.i;
import Y.h;
import Y.j;
import Y.n;
import a0.RunnableC0057e;
import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import androidx.work.C;
import androidx.work.C0083a;
import androidx.work.s;
import androidx.work.t;
import c0.AbstractC0097c;
import c0.C0095a;
import c0.C0096b;
import c0.e;
import g0.C0147j;
import g0.C0149l;
import g0.C0151n;
import g0.C0153p;
import g0.C0156s;
import j0.InterfaceC0188a;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class c implements j, e, Y.c {

    /* renamed from: o, reason: collision with root package name */
    public static final String f794o = s.f("GreedyScheduler");

    /* renamed from: a, reason: collision with root package name */
    public final Context f795a;

    /* renamed from: c, reason: collision with root package name */
    public final a f797c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f798d;

    /* renamed from: g, reason: collision with root package name */
    public final h f801g;
    public final C0156s h;

    /* renamed from: i, reason: collision with root package name */
    public final C0083a f802i;

    /* renamed from: k, reason: collision with root package name */
    public Boolean f804k;

    /* renamed from: l, reason: collision with root package name */
    public final C0003d f805l;

    /* renamed from: m, reason: collision with root package name */
    public final InterfaceC0188a f806m;

    /* renamed from: n, reason: collision with root package name */
    public final d f807n;

    /* renamed from: b, reason: collision with root package name */
    public final HashMap f796b = new HashMap();

    /* renamed from: e, reason: collision with root package name */
    public final Object f799e = new Object();

    /* renamed from: f, reason: collision with root package name */
    public final C0149l f800f = new C0149l();

    /* renamed from: j, reason: collision with root package name */
    public final HashMap f803j = new HashMap();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public c(Context context, C0083a c0083a, C0151n c0151n, h hVar, C0156s c0156s, InterfaceC0188a interfaceC0188a) {
        this.f795a = context;
        t tVar = c0083a.f1450c;
        C0003d c0003d = c0083a.f1453f;
        this.f797c = new a(this, c0003d, tVar);
        this.f807n = new d(c0003d, c0156s);
        this.f806m = interfaceC0188a;
        this.f805l = new C0003d(c0151n);
        this.f802i = c0083a;
        this.f801g = hVar;
        this.h = c0156s;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // c0.e
    public final void a(C0153p c0153p, AbstractC0097c abstractC0097c) {
        C0147j c0147jP = C.p(c0153p);
        boolean z2 = abstractC0097c instanceof C0095a;
        C0156s c0156s = this.h;
        d dVar = this.f807n;
        String str = f794o;
        C0149l c0149l = this.f800f;
        if (z2) {
            if (c0149l.e(c0147jP)) {
                return;
            }
            s.d().a(str, "Constraints met: Scheduling work ID " + c0147jP);
            n nVarH = c0149l.h(c0147jP);
            dVar.b(nVarH);
            ((InterfaceC0188a) c0156s.f1943b).a(new RunnableC0057e((h) c0156s.f1942a, nVarH, (E.h) null));
            return;
        }
        s.d().a(str, "Constraints not met: Cancelling work ID " + c0147jP);
        n nVarF = c0149l.f(c0147jP);
        if (nVarF != null) {
            dVar.a(nVarF);
            int i2 = ((C0096b) abstractC0097c).f1546a;
            c0156s.getClass();
            c0156s.c(nVarF, i2);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // Y.j
    public final void b(String str) {
        Runnable runnable;
        if (this.f804k == null) {
            this.f804k = Boolean.valueOf(h0.n.a(this.f795a, this.f802i));
        }
        boolean zBooleanValue = this.f804k.booleanValue();
        String str2 = f794o;
        if (!zBooleanValue) {
            s.d().e(str2, "Ignoring schedule request in non-main process");
            return;
        }
        if (!this.f798d) {
            this.f801g.a(this);
            this.f798d = true;
        }
        s.d().a(str2, "Cancelling work ID " + str);
        a aVar = this.f797c;
        if (aVar != null && (runnable = (Runnable) aVar.f791d.remove(str)) != null) {
            ((Handler) aVar.f789b.f35b).removeCallbacks(runnable);
        }
        for (n nVar : this.f800f.g(str)) {
            this.f807n.a(nVar);
            C0156s c0156s = this.h;
            c0156s.getClass();
            c0156s.c(nVar, -512);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // Y.c
    public final void c(C0147j c0147j, boolean z2) {
        O o2;
        n nVarF = this.f800f.f(c0147j);
        if (nVarF != null) {
            this.f807n.a(nVarF);
        }
        synchronized (this.f799e) {
            o2 = (O) this.f796b.remove(c0147j);
        }
        if (o2 != null) {
            s.d().a(f794o, "Stopping tracking for " + c0147j);
            o2.a(null);
        }
        if (z2) {
            return;
        }
        synchronized (this.f799e) {
            this.f803j.remove(c0147j);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // Y.j
    public final boolean d() {
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // Y.j
    public final void e(C0153p... c0153pArr) {
        long jMax;
        if (this.f804k == null) {
            this.f804k = Boolean.valueOf(h0.n.a(this.f795a, this.f802i));
        }
        if (!this.f804k.booleanValue()) {
            s.d().e(f794o, "Ignoring schedule request in a secondary process");
            return;
        }
        if (!this.f798d) {
            this.f801g.a(this);
            this.f798d = true;
        }
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        for (C0153p c0153p : c0153pArr) {
            if (!this.f800f.e(C.p(c0153p))) {
                synchronized (this.f799e) {
                    try {
                        C0147j c0147jP = C.p(c0153p);
                        b bVar = (b) this.f803j.get(c0147jP);
                        if (bVar == null) {
                            int i2 = c0153p.f1914k;
                            this.f802i.f1450c.getClass();
                            bVar = new b(i2, System.currentTimeMillis());
                            this.f803j.put(c0147jP, bVar);
                        }
                        jMax = (Math.max((c0153p.f1914k - bVar.f792a) - 5, 0) * 30000) + bVar.f793b;
                    } finally {
                    }
                }
                long jMax2 = Math.max(c0153p.a(), jMax);
                this.f802i.f1450c.getClass();
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (c0153p.f1906b == 1) {
                    if (jCurrentTimeMillis < jMax2) {
                        a aVar = this.f797c;
                        if (aVar != null) {
                            HashMap map = aVar.f791d;
                            Runnable runnable = (Runnable) map.remove(c0153p.f1905a);
                            C0003d c0003d = aVar.f789b;
                            if (runnable != null) {
                                ((Handler) c0003d.f35b).removeCallbacks(runnable);
                            }
                            i iVar = new i(aVar, 3, c0153p);
                            map.put(c0153p.f1905a, iVar);
                            aVar.f790c.getClass();
                            ((Handler) c0003d.f35b).postDelayed(iVar, jMax2 - System.currentTimeMillis());
                        }
                    } else if (c0153p.b()) {
                        if (c0153p.f1913j.f1464c) {
                            s.d().a(f794o, "Ignoring " + c0153p + ". Requires device idle.");
                        } else if (!r7.h.isEmpty()) {
                            s.d().a(f794o, "Ignoring " + c0153p + ". Requires ContentUri triggers.");
                        } else {
                            hashSet.add(c0153p);
                            hashSet2.add(c0153p.f1905a);
                        }
                    } else if (!this.f800f.e(C.p(c0153p))) {
                        s.d().a(f794o, "Starting work for " + c0153p.f1905a);
                        C0149l c0149l = this.f800f;
                        c0149l.getClass();
                        n nVarH = c0149l.h(C.p(c0153p));
                        this.f807n.b(nVarH);
                        C0156s c0156s = this.h;
                        ((InterfaceC0188a) c0156s.f1943b).a(new RunnableC0057e((h) c0156s.f1942a, nVarH, (E.h) null));
                    }
                }
            }
        }
        synchronized (this.f799e) {
            try {
                if (!hashSet.isEmpty()) {
                    s.d().a(f794o, "Starting tracking for " + TextUtils.join(",", hashSet2));
                    Iterator it = hashSet.iterator();
                    while (it.hasNext()) {
                        C0153p c0153p2 = (C0153p) it.next();
                        C0147j c0147jP2 = C.p(c0153p2);
                        if (!this.f796b.containsKey(c0147jP2)) {
                            this.f796b.put(c0147jP2, c0.j.a(this.f805l, c0153p2, (I) ((C0151n) this.f806m).f1899b, this));
                        }
                    }
                }
            } finally {
            }
        }
    }
}
