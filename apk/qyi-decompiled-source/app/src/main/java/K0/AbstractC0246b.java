package k0;

import N.m;
import android.database.Cursor;
import androidx.work.C;
import androidx.work.impl.WorkDatabase;
import androidx.work.s;
import g0.C0144g;
import g0.C0146i;
import g0.C0149l;
import g0.C0153p;
import g0.C0156s;
import java.util.ArrayList;
import java.util.Iterator;
import n0.AbstractC0274f;
import z0.i;

/* renamed from: k0.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0246b {

    /* renamed from: a, reason: collision with root package name */
    public static final String f2594a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        String strF = s.f("DiagnosticsWrkr");
        i.d(strF, "tagWithPrefix(\"DiagnosticsWrkr\")");
        f2594a = strF;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final String a(C0149l c0149l, C0156s c0156s, C0146i c0146i, ArrayList arrayList) {
        String str;
        StringBuilder sb = new StringBuilder("\n Id \t Class Name\t Job Id\t State\t Unique Name\t Tags\t");
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            C0153p c0153p = (C0153p) it.next();
            C0144g c0144gF = c0146i.f(C.p(c0153p));
            Integer numValueOf = c0144gF != null ? Integer.valueOf(c0144gF.f1884c) : null;
            c0149l.getClass();
            m mVarA = m.a("SELECT name FROM workname WHERE work_spec_id=?", 1);
            String str2 = c0153p.f1905a;
            if (str2 == null) {
                mVarA.d(1);
            } else {
                mVarA.e(str2, 1);
            }
            WorkDatabase workDatabase = (WorkDatabase) c0149l.f1894a;
            workDatabase.b();
            Cursor cursorN = workDatabase.n(mVarA, null);
            try {
                ArrayList arrayList2 = new ArrayList(cursorN.getCount());
                while (cursorN.moveToNext()) {
                    arrayList2.add(cursorN.isNull(0) ? null : cursorN.getString(0));
                }
                cursorN.close();
                mVarA.b();
                String strM = AbstractC0274f.M(arrayList2, ",", null, null, null, 62);
                String strM2 = AbstractC0274f.M(c0156s.a(str2), ",", null, null, null, 62);
                StringBuilder sb2 = new StringBuilder("\n");
                sb2.append(str2);
                sb2.append("\t ");
                sb2.append(c0153p.f1907c);
                sb2.append("\t ");
                sb2.append(numValueOf);
                sb2.append("\t ");
                switch (c0153p.f1906b) {
                    case 1:
                        str = "ENQUEUED";
                        break;
                    case 2:
                        str = "RUNNING";
                        break;
                    case 3:
                        str = "SUCCEEDED";
                        break;
                    case 4:
                        str = "FAILED";
                        break;
                    case 5:
                        str = "BLOCKED";
                        break;
                    case 6:
                        str = "CANCELLED";
                        break;
                    default:
                        throw null;
                }
                sb2.append(str);
                sb2.append("\t ");
                sb2.append(strM);
                sb2.append("\t ");
                sb2.append(strM2);
                sb2.append('\t');
                sb.append(sb2.toString());
            } catch (Throwable th) {
                cursorN.close();
                mVarA.b();
                throw th;
            }
        }
        String string = sb.toString();
        i.d(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }
}
