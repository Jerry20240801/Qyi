package g0;

import android.database.Cursor;
import androidx.work.impl.WorkDatabase;
import j0.InterfaceC0188a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;

/* renamed from: g0.s, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0156s {

    /* renamed from: a, reason: collision with root package name */
    public Object f1942a;

    /* renamed from: b, reason: collision with root package name */
    public Object f1943b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public C0156s(Y.h hVar, InterfaceC0188a interfaceC0188a) {
        z0.i.e(hVar, "processor");
        z0.i.e(interfaceC0188a, "workTaskExecutor");
        this.f1942a = hVar;
        this.f1943b = interfaceC0188a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ArrayList a(String str) {
        N.m mVarA = N.m.a("SELECT DISTINCT tag FROM worktag WHERE work_spec_id=?", 1);
        if (str == null) {
            mVarA.d(1);
        } else {
            mVarA.e(str, 1);
        }
        WorkDatabase workDatabase = (WorkDatabase) this.f1942a;
        workDatabase.b();
        Cursor cursorN = workDatabase.n(mVarA, null);
        try {
            ArrayList arrayList = new ArrayList(cursorN.getCount());
            while (cursorN.moveToNext()) {
                arrayList.add(cursorN.isNull(0) ? null : cursorN.getString(0));
            }
            return arrayList;
        } finally {
            cursorN.close();
            mVarA.b();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void b(String str, Set set) {
        z0.i.e(str, "id");
        z0.i.e(set, "tags");
        Iterator it = set.iterator();
        while (it.hasNext()) {
            C0155r c0155r = new C0155r((String) it.next(), str);
            WorkDatabase workDatabase = (WorkDatabase) this.f1942a;
            workDatabase.b();
            workDatabase.c();
            try {
                ((C0139b) this.f1943b).s(c0155r);
                workDatabase.p();
            } finally {
                workDatabase.k();
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void c(Y.n nVar, int i2) {
        z0.i.e(nVar, "workSpecId");
        ((InterfaceC0188a) this.f1943b).a(new h0.o((Y.h) this.f1942a, nVar, false, i2));
    }
}
