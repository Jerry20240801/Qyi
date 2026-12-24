package g0;

import A.C0003d;
import android.database.Cursor;
import android.os.Handler;
import android.text.Spannable;
import android.text.SpannableString;
import android.widget.EditText;
import androidx.emoji2.text.v;
import androidx.emoji2.text.w;
import androidx.emoji2.text.y;
import androidx.work.impl.WorkDatabase;
import java.util.ArrayList;

/* renamed from: g0.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0140c implements androidx.emoji2.text.o {

    /* renamed from: b, reason: collision with root package name */
    public Object f1876b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f1877c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public C0140c(EditText editText) {
        this.f1876b = editText;
        I.i iVar = new I.i(editText);
        this.f1877c = iVar;
        editText.addTextChangedListener(iVar);
        if (I.a.f271b == null) {
            synchronized (I.a.f270a) {
                try {
                    if (I.a.f271b == null) {
                        I.a aVar = new I.a();
                        try {
                            I.a.f272c = Class.forName("android.text.DynamicLayout$ChangeWatcher", false, I.a.class.getClassLoader());
                        } catch (Throwable unused) {
                        }
                        I.a.f271b = aVar;
                    }
                } finally {
                }
            }
        }
        editText.setEditableFactory(I.a.f271b);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // androidx.emoji2.text.o
    public boolean a(CharSequence charSequence, int i2, int i3, v vVar) {
        if ((vVar.f1200c & 4) > 0) {
            return true;
        }
        if (((y) this.f1876b) == null) {
            this.f1876b = new y(charSequence instanceof Spannable ? (Spannable) charSequence : new SpannableString(charSequence));
        }
        ((H.c) this.f1877c).getClass();
        ((y) this.f1876b).setSpan(new w(vVar), i2, i3, 33);
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // androidx.emoji2.text.o
    public Object b() {
        return (y) this.f1876b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ArrayList c(String str) {
        N.m mVarA = N.m.a("SELECT work_spec_id FROM dependency WHERE prerequisite_id=?", 1);
        if (str == null) {
            mVarA.d(1);
        } else {
            mVarA.e(str, 1);
        }
        WorkDatabase workDatabase = (WorkDatabase) this.f1876b;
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
    public boolean d(String str) {
        N.m mVarA = N.m.a("SELECT COUNT(*)=0 FROM dependency WHERE work_spec_id=? AND prerequisite_id IN (SELECT id FROM workspec WHERE state!=2)", 1);
        if (str == null) {
            mVarA.d(1);
        } else {
            mVarA.e(str, 1);
        }
        WorkDatabase workDatabase = (WorkDatabase) this.f1876b;
        workDatabase.b();
        Cursor cursorN = workDatabase.n(mVarA, null);
        try {
            boolean z2 = false;
            if (cursorN.moveToFirst()) {
                z2 = cursorN.getInt(0) != 0;
            }
            return z2;
        } finally {
            cursorN.close();
            mVarA.b();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void e(x.f fVar) {
        int i2 = fVar.f2896b;
        Handler handler = (Handler) this.f1877c;
        C0003d c0003d = (C0003d) this.f1876b;
        if (i2 == 0) {
            handler.post(new L0.i(c0003d, fVar.f2895a, 11, false));
        } else {
            handler.post(new F.b(c0003d, i2));
        }
    }

    public /* synthetic */ C0140c(Object obj, Object obj2) {
        this.f1876b = obj;
        this.f1877c = obj2;
    }

    public C0140c(WorkDatabase workDatabase) {
        this.f1876b = workDatabase;
        this.f1877c = new C0139b(workDatabase, 0);
    }
}
