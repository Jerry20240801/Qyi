package g0;

import a.AbstractC0052a;
import android.database.Cursor;
import androidx.work.impl.WorkDatabase;
import androidx.work.w;
import androidx.work.y;
import androidx.work.z;
import c0.AbstractC0097c;
import i0.C0181k;
import l.C0247a;

/* renamed from: g0.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0142e implements z, J0.f {

    /* renamed from: c, reason: collision with root package name */
    public final Object f1880c;

    /* renamed from: d, reason: collision with root package name */
    public final Object f1881d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public C0142e(c0.e eVar, C0153p c0153p) {
        this.f1880c = eVar;
        this.f1881d = c0153p;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // J0.f
    public Object a(Object obj, q0.d dVar) {
        ((c0.e) this.f1880c).a((C0153p) this.f1881d, (AbstractC0097c) obj);
        return m0.g.f2624a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public Long b(String str) {
        N.m mVarA = N.m.a("SELECT long_value FROM Preference where `key`=?", 1);
        mVarA.e(str, 1);
        WorkDatabase workDatabase = (WorkDatabase) this.f1880c;
        workDatabase.b();
        Long lValueOf = null;
        Cursor cursorN = workDatabase.n(mVarA, null);
        try {
            if (cursorN.moveToFirst() && !cursorN.isNull(0)) {
                lValueOf = Long.valueOf(cursorN.getLong(0));
            }
            return lValueOf;
        } finally {
            cursorN.close();
            mVarA.b();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void c(C0141d c0141d) {
        WorkDatabase workDatabase = (WorkDatabase) this.f1880c;
        workDatabase.b();
        workDatabase.c();
        try {
            ((C0139b) this.f1881d).s(c0141d);
            workDatabase.p();
        } finally {
            workDatabase.k();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void d(AbstractC0052a abstractC0052a) {
        boolean z2;
        androidx.lifecycle.z zVar = (androidx.lifecycle.z) this.f1880c;
        synchronized (zVar.f1415a) {
            z2 = zVar.f1418d == androidx.lifecycle.z.h;
            zVar.f1418d = abstractC0052a;
        }
        if (z2) {
            C0247a.C().D(zVar.f1421g);
        }
        if (abstractC0052a instanceof y) {
            ((C0181k) this.f1881d).j((y) abstractC0052a);
        } else if (abstractC0052a instanceof w) {
            ((C0181k) this.f1881d).k(((w) abstractC0052a).f1528m);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public C0142e(WorkDatabase workDatabase) {
        this.f1880c = workDatabase;
        this.f1881d = new C0139b(workDatabase, 1);
    }

    public C0142e() {
        this.f1880c = new androidx.lifecycle.z();
        this.f1881d = new C0181k();
        d(z.f1530b);
    }
}
