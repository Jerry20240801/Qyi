package g0;

import a.AbstractC0052a;
import android.content.Context;
import android.database.Cursor;
import android.graphics.Typeface;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import androidx.emoji2.text.v;
import androidx.work.impl.WorkDatabase;
import i.AbstractC0162b;
import i.C0166f;
import i.InterfaceC0161a;
import j.B;
import j.t;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import n.C0267k;

/* renamed from: g0.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0146i implements InterfaceC0161a {

    /* renamed from: a, reason: collision with root package name */
    public final Object f1886a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f1887b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f1888c;

    /* renamed from: d, reason: collision with root package name */
    public final Object f1889d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public C0146i(WorkDatabase workDatabase) {
        this.f1886a = workDatabase;
        this.f1887b = new C0139b(workDatabase, 2);
        this.f1888c = new C0145h(workDatabase, 0);
        this.f1889d = new C0145h(workDatabase, 1);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // i.InterfaceC0161a
    public boolean a(AbstractC0162b abstractC0162b, Menu menu) {
        C0166f c0166fE = e(abstractC0162b);
        C0267k c0267k = (C0267k) this.f1889d;
        Menu b2 = (Menu) c0267k.getOrDefault(menu, null);
        if (b2 == null) {
            b2 = new B((Context) this.f1887b, (j.m) menu);
            c0267k.put(menu, b2);
        }
        return ((ActionMode.Callback) this.f1886a).onPrepareActionMode(c0166fE, b2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // i.InterfaceC0161a
    public boolean b(AbstractC0162b abstractC0162b, MenuItem menuItem) {
        return ((ActionMode.Callback) this.f1886a).onActionItemClicked(e(abstractC0162b), new t((Context) this.f1887b, (v.a) menuItem));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // i.InterfaceC0161a
    public boolean c(AbstractC0162b abstractC0162b, j.m mVar) {
        C0166f c0166fE = e(abstractC0162b);
        C0267k c0267k = (C0267k) this.f1889d;
        Menu b2 = (Menu) c0267k.getOrDefault(mVar, null);
        if (b2 == null) {
            b2 = new B((Context) this.f1887b, mVar);
            c0267k.put(mVar, b2);
        }
        return ((ActionMode.Callback) this.f1886a).onCreateActionMode(c0166fE, b2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // i.InterfaceC0161a
    public void d(AbstractC0162b abstractC0162b) {
        ((ActionMode.Callback) this.f1886a).onDestroyActionMode(e(abstractC0162b));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public C0166f e(AbstractC0162b abstractC0162b) {
        ArrayList arrayList = (ArrayList) this.f1888c;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            C0166f c0166f = (C0166f) arrayList.get(i2);
            if (c0166f != null && c0166f.f2017b == abstractC0162b) {
                return c0166f;
            }
        }
        C0166f c0166f2 = new C0166f((Context) this.f1887b, abstractC0162b);
        arrayList.add(c0166f2);
        return c0166f2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public C0144g f(C0147j c0147j) {
        N.m mVarA = N.m.a("SELECT * FROM SystemIdInfo WHERE work_spec_id=? AND generation=?", 2);
        String str = c0147j.f1890a;
        if (str == null) {
            mVarA.d(1);
        } else {
            mVarA.e(str, 1);
        }
        mVarA.j(2, c0147j.f1891b);
        WorkDatabase workDatabase = (WorkDatabase) this.f1886a;
        workDatabase.b();
        C0144g c0144g = null;
        String string = null;
        Cursor cursorN = workDatabase.n(mVarA, null);
        try {
            int iL = AbstractC0052a.l(cursorN, "work_spec_id");
            int iL2 = AbstractC0052a.l(cursorN, "generation");
            int iL3 = AbstractC0052a.l(cursorN, "system_id");
            if (cursorN.moveToFirst()) {
                if (!cursorN.isNull(iL)) {
                    string = cursorN.getString(iL);
                }
                c0144g = new C0144g(string, cursorN.getInt(iL2), cursorN.getInt(iL3));
            }
            return c0144g;
        } finally {
            cursorN.close();
            mVarA.b();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void g(C0144g c0144g) {
        WorkDatabase workDatabase = (WorkDatabase) this.f1886a;
        workDatabase.b();
        workDatabase.c();
        try {
            ((C0139b) this.f1887b).s(c0144g);
            workDatabase.p();
        } finally {
            workDatabase.k();
        }
    }

    public C0146i(Typeface typeface, H.b bVar) {
        int i2;
        int i3;
        this.f1889d = typeface;
        this.f1886a = bVar;
        this.f1888c = new androidx.emoji2.text.s(1024);
        int iA = bVar.a(6);
        if (iA != 0) {
            int i4 = iA + bVar.f8a;
            i2 = ((ByteBuffer) bVar.f11d).getInt(((ByteBuffer) bVar.f11d).getInt(i4) + i4);
        } else {
            i2 = 0;
        }
        this.f1887b = new char[i2 * 2];
        int iA2 = bVar.a(6);
        if (iA2 != 0) {
            int i5 = iA2 + bVar.f8a;
            i3 = ((ByteBuffer) bVar.f11d).getInt(((ByteBuffer) bVar.f11d).getInt(i5) + i5);
        } else {
            i3 = 0;
        }
        for (int i6 = 0; i6 < i3; i6++) {
            v vVar = new v(this, i6);
            H.a aVarC = vVar.c();
            int iA3 = aVarC.a(4);
            Character.toChars(iA3 != 0 ? ((ByteBuffer) aVarC.f11d).getInt(iA3 + aVarC.f8a) : 0, (char[]) this.f1887b, i6 * 2);
            if (vVar.b() > 0) {
                ((androidx.emoji2.text.s) this.f1888c).a(vVar, 0, vVar.b() - 1);
            } else {
                throw new IllegalArgumentException("invalid metadata codepoint length");
            }
        }
    }

    public C0146i(Context context, ActionMode.Callback callback) {
        this.f1887b = context;
        this.f1886a = callback;
        this.f1888c = new ArrayList();
        this.f1889d = new C0267k();
    }
}
