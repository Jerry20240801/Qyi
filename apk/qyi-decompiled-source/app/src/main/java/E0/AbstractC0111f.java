package e0;

import android.content.Context;
import g0.C0151n;
import j0.ExecutorC0189b;
import j0.InterfaceC0188a;
import java.util.LinkedHashSet;
import n0.AbstractC0274f;

/* renamed from: e0.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0111f {

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC0188a f1622a;

    /* renamed from: b, reason: collision with root package name */
    public final Context f1623b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f1624c;

    /* renamed from: d, reason: collision with root package name */
    public final LinkedHashSet f1625d;

    /* renamed from: e, reason: collision with root package name */
    public Object f1626e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public AbstractC0111f(Context context, InterfaceC0188a interfaceC0188a) {
        z0.i.e(interfaceC0188a, "taskExecutor");
        this.f1622a = interfaceC0188a;
        Context applicationContext = context.getApplicationContext();
        z0.i.d(applicationContext, "context.applicationContext");
        this.f1623b = applicationContext;
        this.f1624c = new Object();
        this.f1625d = new LinkedHashSet();
    }

    public abstract Object a();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b(Object obj) {
        synchronized (this.f1624c) {
            Object obj2 = this.f1626e;
            if (obj2 == null || !obj2.equals(obj)) {
                this.f1626e = obj;
                ((ExecutorC0189b) ((C0151n) this.f1622a).f1901d).execute(new M.g(AbstractC0274f.O(this.f1625d), 3, this));
            }
        }
    }

    public abstract void c();

    public abstract void d();
}
