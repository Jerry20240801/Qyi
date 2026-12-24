package G0;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* loaded from: classes.dex */
public final class S extends X implements InterfaceC0035k {

    /* renamed from: d, reason: collision with root package name */
    public final boolean f205d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public S(O o2) {
        super(true);
        boolean z2 = true;
        I(o2);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = X.f219c;
        InterfaceC0032h interfaceC0032h = (InterfaceC0032h) atomicReferenceFieldUpdater.get(this);
        C0033i c0033i = interfaceC0032h instanceof C0033i ? (C0033i) interfaceC0032h : null;
        if (c0033i == null) {
            z2 = false;
            break;
        }
        X xK = c0033i.k();
        while (!xK.D()) {
            InterfaceC0032h interfaceC0032h2 = (InterfaceC0032h) atomicReferenceFieldUpdater.get(xK);
            C0033i c0033i2 = interfaceC0032h2 instanceof C0033i ? (C0033i) interfaceC0032h2 : null;
            if (c0033i2 == null) {
                z2 = false;
                break;
            }
            xK = c0033i2.k();
        }
        this.f205d = z2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // G0.X
    public final boolean D() {
        return this.f205d;
    }
}
