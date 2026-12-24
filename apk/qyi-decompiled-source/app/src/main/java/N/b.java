package N;

import A.C0003d;
import android.content.Context;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final Context f497a;

    /* renamed from: b, reason: collision with root package name */
    public final String f498b;

    /* renamed from: c, reason: collision with root package name */
    public final R.b f499c;

    /* renamed from: d, reason: collision with root package name */
    public final C0003d f500d;

    /* renamed from: e, reason: collision with root package name */
    public final List f501e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f502f;

    /* renamed from: g, reason: collision with root package name */
    public final int f503g;
    public final Executor h;

    /* renamed from: i, reason: collision with root package name */
    public final Executor f504i;

    /* renamed from: j, reason: collision with root package name */
    public final boolean f505j;

    /* renamed from: k, reason: collision with root package name */
    public final boolean f506k;

    /* renamed from: l, reason: collision with root package name */
    public final Set f507l;

    /* renamed from: m, reason: collision with root package name */
    public final List f508m;

    /* renamed from: n, reason: collision with root package name */
    public final List f509n;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public b(Context context, String str, R.b bVar, C0003d c0003d, ArrayList arrayList, boolean z2, int i2, Executor executor, Executor executor2, boolean z3, boolean z4, LinkedHashSet linkedHashSet, ArrayList arrayList2, ArrayList arrayList3) {
        z0.i.e(c0003d, "migrationContainer");
        I0.a.c("journalMode", i2);
        z0.i.e(executor, "queryExecutor");
        z0.i.e(executor2, "transactionExecutor");
        z0.i.e(arrayList2, "typeConverters");
        z0.i.e(arrayList3, "autoMigrationSpecs");
        this.f497a = context;
        this.f498b = str;
        this.f499c = bVar;
        this.f500d = c0003d;
        this.f501e = arrayList;
        this.f502f = z2;
        this.f503g = i2;
        this.h = executor;
        this.f504i = executor2;
        this.f505j = z3;
        this.f506k = z4;
        this.f507l = linkedHashSet;
        this.f508m = arrayList2;
        this.f509n = arrayList3;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean a(int i2, int i3) {
        if ((i2 > i3 && this.f506k) || !this.f505j) {
            return false;
        }
        Set set = this.f507l;
        return set == null || !set.contains(Integer.valueOf(i2));
    }
}
