package androidx.lifecycle;

import android.os.Looper;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import l.C0247a;
import m.C0251a;
import m.C0252b;
import m.C0253c;
import m.C0254d;

/* renamed from: androidx.lifecycle.v, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0081v extends AbstractC0075o {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f1405a;

    /* renamed from: b, reason: collision with root package name */
    public C0251a f1406b;

    /* renamed from: c, reason: collision with root package name */
    public EnumC0074n f1407c;

    /* renamed from: d, reason: collision with root package name */
    public final WeakReference f1408d;

    /* renamed from: e, reason: collision with root package name */
    public int f1409e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f1410f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f1411g;
    public final ArrayList h;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public C0081v(InterfaceC0079t interfaceC0079t) {
        z0.i.e(interfaceC0079t, "provider");
        new AtomicReference();
        this.f1405a = true;
        this.f1406b = new C0251a();
        this.f1407c = EnumC0074n.f1397c;
        this.h = new ArrayList();
        this.f1408d = new WeakReference(interfaceC0079t);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // androidx.lifecycle.AbstractC0075o
    public final void a(InterfaceC0078s interfaceC0078s) {
        r reflectiveGenericLifecycleObserver;
        InterfaceC0079t interfaceC0079t;
        ArrayList arrayList = this.h;
        z0.i.e(interfaceC0078s, "observer");
        d("addObserver");
        EnumC0074n enumC0074n = this.f1407c;
        EnumC0074n enumC0074n2 = EnumC0074n.f1396b;
        if (enumC0074n != enumC0074n2) {
            enumC0074n2 = EnumC0074n.f1397c;
        }
        C0080u c0080u = new C0080u();
        HashMap map = x.f1413a;
        boolean z2 = interfaceC0078s instanceof r;
        boolean z3 = interfaceC0078s instanceof InterfaceC0065e;
        if (z2 && z3) {
            reflectiveGenericLifecycleObserver = new DefaultLifecycleObserverAdapter((InterfaceC0065e) interfaceC0078s, (r) interfaceC0078s);
        } else if (z3) {
            reflectiveGenericLifecycleObserver = new DefaultLifecycleObserverAdapter((InterfaceC0065e) interfaceC0078s, null);
        } else if (z2) {
            reflectiveGenericLifecycleObserver = (r) interfaceC0078s;
        } else {
            Class<?> cls = interfaceC0078s.getClass();
            if (x.b(cls) == 2) {
                Object obj = x.f1414b.get(cls);
                z0.i.b(obj);
                List list = (List) obj;
                if (list.size() == 1) {
                    x.a((Constructor) list.get(0), interfaceC0078s);
                    throw null;
                }
                int size = list.size();
                InterfaceC0068h[] interfaceC0068hArr = new InterfaceC0068h[size];
                if (size > 0) {
                    x.a((Constructor) list.get(0), interfaceC0078s);
                    throw null;
                }
                reflectiveGenericLifecycleObserver = new CompositeGeneratedAdaptersObserver(interfaceC0068hArr);
            } else {
                reflectiveGenericLifecycleObserver = new ReflectiveGenericLifecycleObserver(interfaceC0078s);
            }
        }
        c0080u.f1404b = reflectiveGenericLifecycleObserver;
        c0080u.f1403a = enumC0074n2;
        if (((C0080u) this.f1406b.c(interfaceC0078s, c0080u)) == null && (interfaceC0079t = (InterfaceC0079t) this.f1408d.get()) != null) {
            boolean z4 = this.f1409e != 0 || this.f1410f;
            EnumC0074n enumC0074nC = c(interfaceC0078s);
            this.f1409e++;
            while (c0080u.f1403a.compareTo(enumC0074nC) < 0 && this.f1406b.f2602f.containsKey(interfaceC0078s)) {
                arrayList.add(c0080u.f1403a);
                C0071k c0071k = EnumC0073m.Companion;
                EnumC0074n enumC0074n3 = c0080u.f1403a;
                c0071k.getClass();
                EnumC0073m enumC0073mB = C0071k.b(enumC0074n3);
                if (enumC0073mB == null) {
                    throw new IllegalStateException("no event up from " + c0080u.f1403a);
                }
                c0080u.a(interfaceC0079t, enumC0073mB);
                arrayList.remove(arrayList.size() - 1);
                enumC0074nC = c(interfaceC0078s);
            }
            if (!z4) {
                g();
            }
            this.f1409e--;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // androidx.lifecycle.AbstractC0075o
    public final void b(InterfaceC0078s interfaceC0078s) {
        z0.i.e(interfaceC0078s, "observer");
        d("removeObserver");
        this.f1406b.b(interfaceC0078s);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final EnumC0074n c(InterfaceC0078s interfaceC0078s) {
        C0080u c0080u;
        HashMap map = this.f1406b.f2602f;
        C0253c c0253c = map.containsKey(interfaceC0078s) ? ((C0253c) map.get(interfaceC0078s)).f2609d : null;
        EnumC0074n enumC0074n = (c0253c == null || (c0080u = (C0080u) c0253c.f2607b) == null) ? null : c0080u.f1403a;
        ArrayList arrayList = this.h;
        EnumC0074n enumC0074n2 = arrayList.isEmpty() ^ true ? (EnumC0074n) arrayList.get(arrayList.size() - 1) : null;
        EnumC0074n enumC0074n3 = this.f1407c;
        z0.i.e(enumC0074n3, "state1");
        if (enumC0074n == null || enumC0074n.compareTo(enumC0074n3) >= 0) {
            enumC0074n = enumC0074n3;
        }
        return (enumC0074n2 == null || enumC0074n2.compareTo(enumC0074n) >= 0) ? enumC0074n : enumC0074n2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void d(String str) {
        if (this.f1405a) {
            C0247a.C().f2597a.getClass();
            if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
                return;
            }
            throw new IllegalStateException(("Method " + str + " must be called on the main thread").toString());
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void e(EnumC0073m enumC0073m) {
        z0.i.e(enumC0073m, "event");
        d("handleLifecycleEvent");
        f(enumC0073m.a());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void f(EnumC0074n enumC0074n) {
        EnumC0074n enumC0074n2 = this.f1407c;
        if (enumC0074n2 == enumC0074n) {
            return;
        }
        EnumC0074n enumC0074n3 = EnumC0074n.f1397c;
        EnumC0074n enumC0074n4 = EnumC0074n.f1396b;
        if (enumC0074n2 == enumC0074n3 && enumC0074n == enumC0074n4) {
            throw new IllegalStateException(("no event down from " + this.f1407c + " in component " + this.f1408d.get()).toString());
        }
        this.f1407c = enumC0074n;
        if (this.f1410f || this.f1409e != 0) {
            this.f1411g = true;
            return;
        }
        this.f1410f = true;
        g();
        this.f1410f = false;
        if (this.f1407c == enumC0074n4) {
            this.f1406b = new C0251a();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0030, code lost:
    
        r7.f1411g = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0032, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g() {
        InterfaceC0079t interfaceC0079t = (InterfaceC0079t) this.f1408d.get();
        if (interfaceC0079t == null) {
            throw new IllegalStateException("LifecycleOwner of this LifecycleRegistry is already garbage collected. It is too late to change lifecycle state.");
        }
        while (true) {
            C0251a c0251a = this.f1406b;
            if (c0251a.f2616e != 0) {
                C0253c c0253c = c0251a.f2613b;
                z0.i.b(c0253c);
                EnumC0074n enumC0074n = ((C0080u) c0253c.f2607b).f1403a;
                C0253c c0253c2 = this.f1406b.f2614c;
                z0.i.b(c0253c2);
                EnumC0074n enumC0074n2 = ((C0080u) c0253c2.f2607b).f1403a;
                if (enumC0074n == enumC0074n2 && this.f1407c == enumC0074n2) {
                    break;
                }
                this.f1411g = false;
                EnumC0074n enumC0074n3 = this.f1407c;
                C0253c c0253c3 = this.f1406b.f2613b;
                z0.i.b(c0253c3);
                if (enumC0074n3.compareTo(((C0080u) c0253c3.f2607b).f1403a) < 0) {
                    C0251a c0251a2 = this.f1406b;
                    C0252b c0252b = new C0252b(c0251a2.f2614c, c0251a2.f2613b, 1);
                    c0251a2.f2615d.put(c0252b, Boolean.FALSE);
                    while (c0252b.hasNext() && !this.f1411g) {
                        Map.Entry entry = (Map.Entry) c0252b.next();
                        z0.i.d(entry, "next()");
                        InterfaceC0078s interfaceC0078s = (InterfaceC0078s) entry.getKey();
                        C0080u c0080u = (C0080u) entry.getValue();
                        while (c0080u.f1403a.compareTo(this.f1407c) > 0 && !this.f1411g && this.f1406b.f2602f.containsKey(interfaceC0078s)) {
                            C0071k c0071k = EnumC0073m.Companion;
                            EnumC0074n enumC0074n4 = c0080u.f1403a;
                            c0071k.getClass();
                            EnumC0073m enumC0073mA = C0071k.a(enumC0074n4);
                            if (enumC0073mA == null) {
                                throw new IllegalStateException("no event down from " + c0080u.f1403a);
                            }
                            this.h.add(enumC0073mA.a());
                            c0080u.a(interfaceC0079t, enumC0073mA);
                            this.h.remove(r4.size() - 1);
                        }
                    }
                }
                C0253c c0253c4 = this.f1406b.f2614c;
                if (!this.f1411g && c0253c4 != null && this.f1407c.compareTo(((C0080u) c0253c4.f2607b).f1403a) > 0) {
                    C0251a c0251a3 = this.f1406b;
                    c0251a3.getClass();
                    C0254d c0254d = new C0254d(c0251a3);
                    c0251a3.f2615d.put(c0254d, Boolean.FALSE);
                    while (c0254d.hasNext() && !this.f1411g) {
                        Map.Entry entry2 = (Map.Entry) c0254d.next();
                        InterfaceC0078s interfaceC0078s2 = (InterfaceC0078s) entry2.getKey();
                        C0080u c0080u2 = (C0080u) entry2.getValue();
                        while (c0080u2.f1403a.compareTo(this.f1407c) < 0 && !this.f1411g && this.f1406b.f2602f.containsKey(interfaceC0078s2)) {
                            this.h.add(c0080u2.f1403a);
                            C0071k c0071k2 = EnumC0073m.Companion;
                            EnumC0074n enumC0074n5 = c0080u2.f1403a;
                            c0071k2.getClass();
                            EnumC0073m enumC0073mB = C0071k.b(enumC0074n5);
                            if (enumC0073mB == null) {
                                throw new IllegalStateException("no event up from " + c0080u2.f1403a);
                            }
                            c0080u2.a(interfaceC0079t, enumC0073mB);
                            this.h.remove(r4.size() - 1);
                        }
                    }
                }
            } else {
                break;
            }
        }
    }
}
