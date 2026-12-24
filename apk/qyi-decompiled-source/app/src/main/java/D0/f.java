package d0;

import android.os.Build;
import androidx.work.s;
import e0.AbstractC0111f;
import g0.C0153p;
import z0.i;

/* loaded from: classes.dex */
public final class f extends e {

    /* renamed from: c, reason: collision with root package name */
    public static final String f1612c;

    /* renamed from: b, reason: collision with root package name */
    public final int f1613b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        String strF = s.f("NetworkMeteredCtrlr");
        i.d(strF, "tagWithPrefix(\"NetworkMeteredCtrlr\")");
        f1612c = strF;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(AbstractC0111f abstractC0111f) {
        super(abstractC0111f);
        i.e(abstractC0111f, "tracker");
        this.f1613b = 7;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // d0.e
    public final int a() {
        return this.f1613b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // d0.e
    public final boolean b(C0153p c0153p) {
        i.e(c0153p, "workSpec");
        return c0153p.f1913j.f1462a == 5;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // d0.e
    public final boolean c(Object obj) {
        c0.d dVar = (c0.d) obj;
        i.e(dVar, "value");
        int i2 = Build.VERSION.SDK_INT;
        boolean z2 = dVar.f1547a;
        if (i2 < 26) {
            s.d().a(f1612c, "Metered network constraint is not supported before API 26, only checking for connected state.");
            if (z2) {
                return false;
            }
        } else if (z2 && dVar.f1549c) {
            return false;
        }
        return true;
    }
}
