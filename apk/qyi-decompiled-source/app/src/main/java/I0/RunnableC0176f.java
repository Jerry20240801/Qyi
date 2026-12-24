package i0;

import l0.InterfaceFutureC0250a;

/* renamed from: i0.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class RunnableC0176f implements Runnable {

    /* renamed from: b, reason: collision with root package name */
    public final AbstractC0179i f2082b;

    /* renamed from: c, reason: collision with root package name */
    public final InterfaceFutureC0250a f2083c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public RunnableC0176f(AbstractC0179i abstractC0179i, InterfaceFutureC0250a interfaceFutureC0250a) {
        this.f2082b = abstractC0179i;
        this.f2083c = interfaceFutureC0250a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Runnable
    public final void run() {
        if (this.f2082b.f2091a != this) {
            return;
        }
        if (AbstractC0179i.f2089f.f(this.f2082b, this, AbstractC0179i.f(this.f2083c))) {
            AbstractC0179i.c(this.f2082b);
        }
    }
}
