package i0;

import l0.InterfaceFutureC0250a;

/* renamed from: i0.k, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0181k extends AbstractC0179i {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean j(Object obj) {
        if (obj == null) {
            obj = AbstractC0179i.f2090g;
        }
        if (!AbstractC0179i.f2089f.f(this, null, obj)) {
            return false;
        }
        AbstractC0179i.c(this);
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean k(Throwable th) {
        if (!AbstractC0179i.f2089f.f(this, null, new C0173c(th))) {
            return false;
        }
        AbstractC0179i.c(this);
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean l(InterfaceFutureC0250a interfaceFutureC0250a) {
        C0173c c0173c;
        interfaceFutureC0250a.getClass();
        Object obj = this.f2091a;
        if (obj == null) {
            if (interfaceFutureC0250a.isDone()) {
                if (!AbstractC0179i.f2089f.f(this, null, AbstractC0179i.f(interfaceFutureC0250a))) {
                    return false;
                }
                AbstractC0179i.c(this);
            } else {
                RunnableC0176f runnableC0176f = new RunnableC0176f(this, interfaceFutureC0250a);
                if (AbstractC0179i.f2089f.f(this, null, runnableC0176f)) {
                    try {
                        interfaceFutureC0250a.a(runnableC0176f, EnumC0180j.f2094b);
                    } catch (Throwable th) {
                        try {
                            c0173c = new C0173c(th);
                        } catch (Throwable unused) {
                            c0173c = C0173c.f2071b;
                        }
                        AbstractC0179i.f2089f.f(this, runnableC0176f, c0173c);
                    }
                } else {
                    obj = this.f2091a;
                }
            }
            return true;
        }
        if (!(obj instanceof C0171a)) {
            return false;
        }
        interfaceFutureC0250a.cancel(((C0171a) obj).f2069a);
        return false;
    }
}
