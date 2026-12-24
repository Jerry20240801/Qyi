package n;

import N.p;
import java.util.Map;

/* renamed from: n.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0257a extends p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f2625d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f2626e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ C0257a(int i2, Object obj) {
        this.f2625d = i2;
        this.f2626e = obj;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // N.p
    public final void d() {
        switch (this.f2625d) {
            case 0:
                ((C0258b) this.f2626e).clear();
                break;
            default:
                ((C0259c) this.f2626e).clear();
                break;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // N.p
    public final Object e(int i2, int i3) {
        switch (this.f2625d) {
            case 0:
                return ((C0258b) this.f2626e).f2665c[(i2 << 1) + i3];
            default:
                return ((C0259c) this.f2626e).f2634c[i2];
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // N.p
    public final Map f() {
        switch (this.f2625d) {
            case 0:
                return (C0258b) this.f2626e;
            default:
                throw new UnsupportedOperationException("not a map");
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // N.p
    public final int g() {
        switch (this.f2625d) {
            case 0:
                return ((C0258b) this.f2626e).f2666d;
            default:
                return ((C0259c) this.f2626e).f2635d;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // N.p
    public final int h(Object obj) {
        switch (this.f2625d) {
            case 0:
                return ((C0258b) this.f2626e).d(obj);
            default:
                return ((C0259c) this.f2626e).indexOf(obj);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // N.p
    public final int i(Object obj) {
        switch (this.f2625d) {
            case 0:
                return ((C0258b) this.f2626e).f(obj);
            default:
                return ((C0259c) this.f2626e).indexOf(obj);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // N.p
    public final void j(Object obj, Object obj2) {
        switch (this.f2625d) {
            case 0:
                ((C0258b) this.f2626e).put(obj, obj2);
                break;
            default:
                ((C0259c) this.f2626e).add(obj);
                break;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // N.p
    public final void k(int i2) {
        switch (this.f2625d) {
            case 0:
                ((C0258b) this.f2626e).h(i2);
                break;
            default:
                ((C0259c) this.f2626e).e(i2);
                break;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // N.p
    public final Object l(int i2, Object obj) {
        switch (this.f2625d) {
            case 0:
                int i3 = (i2 << 1) + 1;
                Object[] objArr = ((C0258b) this.f2626e).f2665c;
                Object obj2 = objArr[i3];
                objArr[i3] = obj;
                return obj2;
            default:
                throw new UnsupportedOperationException("not a map");
        }
    }
}
