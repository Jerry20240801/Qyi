package Y;

import android.text.TextUtils;
import androidx.work.C;
import androidx.work.D;
import androidx.work.z;
import g0.C0142e;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

/* loaded from: classes.dex */
public final class o extends C {

    /* renamed from: k, reason: collision with root package name */
    public static final String f737k = androidx.work.s.f("WorkContinuationImpl");

    /* renamed from: c, reason: collision with root package name */
    public final t f738c;

    /* renamed from: d, reason: collision with root package name */
    public final String f739d;

    /* renamed from: e, reason: collision with root package name */
    public final int f740e;

    /* renamed from: f, reason: collision with root package name */
    public final List f741f;

    /* renamed from: g, reason: collision with root package name */
    public final ArrayList f742g;
    public final ArrayList h = new ArrayList();

    /* renamed from: i, reason: collision with root package name */
    public boolean f743i;

    /* renamed from: j, reason: collision with root package name */
    public C0142e f744j;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public o(t tVar, String str, int i2, List list) {
        this.f738c = tVar;
        this.f739d = str;
        this.f740e = i2;
        this.f741f = list;
        this.f742g = new ArrayList(list.size());
        for (int i3 = 0; i3 < list.size(); i3++) {
            if (i2 == 1 && ((D) list.get(i3)).f1434b.f1924u != Long.MAX_VALUE) {
                throw new IllegalArgumentException("Next Schedule Time Override must be used with ExistingPeriodicWorkPolicyUPDATE (preferably) or KEEP");
            }
            String string = ((D) list.get(i3)).f1433a.toString();
            z0.i.d(string, "id.toString()");
            this.f742g.add(string);
            this.h.add(string);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static HashSet K(o oVar) {
        HashSet hashSet = new HashSet();
        oVar.getClass();
        return hashSet;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final z J() {
        if (this.f743i) {
            androidx.work.s.d().g(f737k, "Already enqueued work ids (" + TextUtils.join(", ", this.f742g) + ")");
        } else {
            C0142e c0142e = new C0142e();
            this.f738c.f756f.a(new h0.e(this, c0142e));
            this.f744j = c0142e;
        }
        return this.f744j;
    }
}
