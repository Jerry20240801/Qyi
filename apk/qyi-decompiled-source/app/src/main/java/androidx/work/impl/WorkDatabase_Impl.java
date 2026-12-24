package androidx.work.impl;

import A.C0003d;
import N.b;
import N.g;
import N.l;
import R.a;
import R.c;
import Y.d;
import Y.r;
import android.content.Context;
import g0.AbstractC0143f;
import g0.C0139b;
import g0.C0140c;
import g0.C0142e;
import g0.C0145h;
import g0.C0146i;
import g0.C0149l;
import g0.C0151n;
import g0.C0154q;
import g0.C0156s;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import z0.i;

/* loaded from: classes.dex */
public final class WorkDatabase_Impl extends WorkDatabase {

    /* renamed from: k, reason: collision with root package name */
    public volatile C0154q f1490k;

    /* renamed from: l, reason: collision with root package name */
    public volatile C0140c f1491l;

    /* renamed from: m, reason: collision with root package name */
    public volatile C0156s f1492m;

    /* renamed from: n, reason: collision with root package name */
    public volatile C0146i f1493n;

    /* renamed from: o, reason: collision with root package name */
    public volatile C0149l f1494o;

    /* renamed from: p, reason: collision with root package name */
    public volatile C0151n f1495p;

    /* renamed from: q, reason: collision with root package name */
    public volatile C0142e f1496q;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // androidx.work.impl.WorkDatabase
    public final g d() {
        return new g(this, new HashMap(0), new HashMap(0), "Dependency", "WorkSpec", "WorkTag", "SystemIdInfo", "WorkName", "WorkProgress", "Preference");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // androidx.work.impl.WorkDatabase
    public final c e(b bVar) {
        C0003d c0003d = new C0003d(11, this);
        l lVar = new l();
        lVar.f547a = 20;
        lVar.f548b = bVar;
        lVar.f549c = c0003d;
        Context context = bVar.f497a;
        i.e(context, "context");
        return bVar.f499c.b(new a(context, bVar.f498b, lVar, false, false));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // androidx.work.impl.WorkDatabase
    public final C0140c f() {
        C0140c c0140c;
        if (this.f1491l != null) {
            return this.f1491l;
        }
        synchronized (this) {
            try {
                if (this.f1491l == null) {
                    this.f1491l = new C0140c(this);
                }
                c0140c = this.f1491l;
            } catch (Throwable th) {
                throw th;
            }
        }
        return c0140c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // androidx.work.impl.WorkDatabase
    public final List g(LinkedHashMap linkedHashMap) {
        return Arrays.asList(new d(13, 14, 10), new r(0), new d(16, 17, 11), new d(17, 18, 12), new d(18, 19, 13), new r(1));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // androidx.work.impl.WorkDatabase
    public final Set i() {
        return new HashSet();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // androidx.work.impl.WorkDatabase
    public final Map j() {
        HashMap map = new HashMap();
        map.put(C0154q.class, Collections.emptyList());
        map.put(C0140c.class, Collections.emptyList());
        map.put(C0156s.class, Collections.emptyList());
        map.put(C0146i.class, Collections.emptyList());
        map.put(C0149l.class, Collections.emptyList());
        map.put(C0151n.class, Collections.emptyList());
        map.put(C0142e.class, Collections.emptyList());
        map.put(AbstractC0143f.class, Collections.emptyList());
        return map;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // androidx.work.impl.WorkDatabase
    public final C0142e m() {
        C0142e c0142e;
        if (this.f1496q != null) {
            return this.f1496q;
        }
        synchronized (this) {
            try {
                if (this.f1496q == null) {
                    this.f1496q = new C0142e(this);
                }
                c0142e = this.f1496q;
            } catch (Throwable th) {
                throw th;
            }
        }
        return c0142e;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // androidx.work.impl.WorkDatabase
    public final C0146i q() {
        C0146i c0146i;
        if (this.f1493n != null) {
            return this.f1493n;
        }
        synchronized (this) {
            try {
                if (this.f1493n == null) {
                    this.f1493n = new C0146i(this);
                }
                c0146i = this.f1493n;
            } catch (Throwable th) {
                throw th;
            }
        }
        return c0146i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // androidx.work.impl.WorkDatabase
    public final C0149l s() {
        C0149l c0149l;
        if (this.f1494o != null) {
            return this.f1494o;
        }
        synchronized (this) {
            try {
                if (this.f1494o == null) {
                    this.f1494o = new C0149l(this);
                }
                c0149l = this.f1494o;
            } catch (Throwable th) {
                throw th;
            }
        }
        return c0149l;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // androidx.work.impl.WorkDatabase
    public final C0151n t() {
        C0151n c0151n;
        if (this.f1495p != null) {
            return this.f1495p;
        }
        synchronized (this) {
            try {
                if (this.f1495p == null) {
                    this.f1495p = new C0151n(this);
                }
                c0151n = this.f1495p;
            } catch (Throwable th) {
                throw th;
            }
        }
        return c0151n;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // androidx.work.impl.WorkDatabase
    public final C0154q u() {
        C0154q c0154q;
        if (this.f1490k != null) {
            return this.f1490k;
        }
        synchronized (this) {
            try {
                if (this.f1490k == null) {
                    this.f1490k = new C0154q(this);
                }
                c0154q = this.f1490k;
            } catch (Throwable th) {
                throw th;
            }
        }
        return c0154q;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // androidx.work.impl.WorkDatabase
    public final C0156s v() {
        C0156s c0156s;
        if (this.f1492m != null) {
            return this.f1492m;
        }
        synchronized (this) {
            try {
                if (this.f1492m == null) {
                    C0156s c0156s2 = new C0156s();
                    c0156s2.f1942a = this;
                    c0156s2.f1943b = new C0139b(this, 6);
                    new C0145h(this, 20);
                    this.f1492m = c0156s2;
                }
                c0156s = this.f1492m;
            } catch (Throwable th) {
                throw th;
            }
        }
        return c0156s;
    }
}
