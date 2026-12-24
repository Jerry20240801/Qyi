package m;

import java.util.Iterator;

/* renamed from: m.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0254d extends AbstractC0255e implements Iterator {

    /* renamed from: a, reason: collision with root package name */
    public C0253c f2610a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f2611b = true;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C0256f f2612c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public C0254d(C0256f c0256f) {
        this.f2612c = c0256f;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // m.AbstractC0255e
    public final void a(C0253c c0253c) {
        C0253c c0253c2 = this.f2610a;
        if (c0253c == c0253c2) {
            C0253c c0253c3 = c0253c2.f2609d;
            this.f2610a = c0253c3;
            this.f2611b = c0253c3 == null;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.f2611b) {
            return this.f2612c.f2613b != null;
        }
        C0253c c0253c = this.f2610a;
        return (c0253c == null || c0253c.f2608c == null) ? false : true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.Iterator
    public final Object next() {
        if (this.f2611b) {
            this.f2611b = false;
            this.f2610a = this.f2612c.f2613b;
        } else {
            C0253c c0253c = this.f2610a;
            this.f2610a = c0253c != null ? c0253c.f2608c : null;
        }
        return this.f2610a;
    }
}
