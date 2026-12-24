package m;

import java.util.Iterator;

/* renamed from: m.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0252b extends AbstractC0255e implements Iterator {

    /* renamed from: a, reason: collision with root package name */
    public C0253c f2603a;

    /* renamed from: b, reason: collision with root package name */
    public C0253c f2604b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f2605c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public C0252b(C0253c c0253c, C0253c c0253c2, int i2) {
        this.f2605c = i2;
        this.f2603a = c0253c2;
        this.f2604b = c0253c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // m.AbstractC0255e
    public final void a(C0253c c0253c) {
        C0253c c0253cC = null;
        if (this.f2603a == c0253c && c0253c == this.f2604b) {
            this.f2604b = null;
            this.f2603a = null;
        }
        C0253c c0253c2 = this.f2603a;
        if (c0253c2 == c0253c) {
            this.f2603a = b(c0253c2);
        }
        C0253c c0253c3 = this.f2604b;
        if (c0253c3 == c0253c) {
            C0253c c0253c4 = this.f2603a;
            if (c0253c3 != c0253c4 && c0253c4 != null) {
                c0253cC = c(c0253c3);
            }
            this.f2604b = c0253cC;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final C0253c b(C0253c c0253c) {
        switch (this.f2605c) {
            case 0:
                return c0253c.f2609d;
            default:
                return c0253c.f2608c;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final C0253c c(C0253c c0253c) {
        switch (this.f2605c) {
            case 0:
                return c0253c.f2608c;
            default:
                return c0253c.f2609d;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f2604b != null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.Iterator
    public final Object next() {
        C0253c c0253c = this.f2604b;
        C0253c c0253c2 = this.f2603a;
        this.f2604b = (c0253c == c0253c2 || c0253c2 == null) ? null : c(c0253c);
        return c0253c;
    }
}
