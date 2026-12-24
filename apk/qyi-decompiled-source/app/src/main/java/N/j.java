package N;

import A.C0003d;
import android.content.Context;
import androidx.work.impl.WorkDatabase;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    public final Context f529a;

    /* renamed from: c, reason: collision with root package name */
    public final String f531c;

    /* renamed from: g, reason: collision with root package name */
    public Executor f535g;
    public Executor h;

    /* renamed from: i, reason: collision with root package name */
    public R.b f536i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f537j;

    /* renamed from: m, reason: collision with root package name */
    public boolean f540m;

    /* renamed from: q, reason: collision with root package name */
    public HashSet f544q;

    /* renamed from: b, reason: collision with root package name */
    public final Class f530b = WorkDatabase.class;

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f532d = new ArrayList();

    /* renamed from: e, reason: collision with root package name */
    public final ArrayList f533e = new ArrayList();

    /* renamed from: f, reason: collision with root package name */
    public final ArrayList f534f = new ArrayList();

    /* renamed from: k, reason: collision with root package name */
    public final int f538k = 1;

    /* renamed from: l, reason: collision with root package name */
    public boolean f539l = true;

    /* renamed from: n, reason: collision with root package name */
    public final long f541n = -1;

    /* renamed from: o, reason: collision with root package name */
    public final C0003d f542o = new C0003d(8);

    /* renamed from: p, reason: collision with root package name */
    public final LinkedHashSet f543p = new LinkedHashSet();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public j(Context context, String str) {
        this.f529a = context;
        this.f531c = str;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a(O.a... aVarArr) {
        if (this.f544q == null) {
            this.f544q = new HashSet();
        }
        for (O.a aVar : aVarArr) {
            HashSet hashSet = this.f544q;
            z0.i.b(hashSet);
            hashSet.add(Integer.valueOf(aVar.f603a));
            HashSet hashSet2 = this.f544q;
            z0.i.b(hashSet2);
            hashSet2.add(Integer.valueOf(aVar.f604b));
        }
        this.f542o.w((O.a[]) Arrays.copyOf(aVarArr, aVarArr.length));
    }
}
