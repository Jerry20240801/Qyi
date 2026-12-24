package F0;

import androidx.work.C;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* loaded from: classes.dex */
public final class b implements Iterator {

    /* renamed from: a, reason: collision with root package name */
    public int f172a = -1;

    /* renamed from: b, reason: collision with root package name */
    public int f173b;

    /* renamed from: c, reason: collision with root package name */
    public int f174c;

    /* renamed from: d, reason: collision with root package name */
    public C0.c f175d;

    /* renamed from: e, reason: collision with root package name */
    public int f176e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ c f177f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public b(c cVar) {
        this.f177f = cVar;
        int iK = C.k(cVar.f179b, cVar.f178a.length());
        this.f173b = iK;
        this.f174c = iK;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a() {
        m0.b bVar;
        int i2 = this.f174c;
        if (i2 < 0) {
            this.f172a = 0;
            this.f175d = null;
            return;
        }
        c cVar = this.f177f;
        int i3 = cVar.f180c;
        if (i3 > 0) {
            int i4 = this.f176e + 1;
            this.f176e = i4;
            if (i4 >= i3) {
                this.f175d = new C0.c(this.f173b, l.F(cVar.f178a), 1);
                this.f174c = -1;
            } else if (i2 <= cVar.f178a.length() && (bVar = (m0.b) cVar.f181d.a(cVar.f178a, Integer.valueOf(this.f174c))) != null) {
                int iIntValue = ((Number) bVar.f2617b).intValue();
                int iIntValue2 = ((Number) bVar.f2618c).intValue();
                this.f175d = iIntValue <= Integer.MIN_VALUE ? C0.c.f120e : new C0.c(this.f173b, iIntValue - 1, 1);
                int i5 = iIntValue + iIntValue2;
                this.f173b = i5;
                this.f174c = i5 + (iIntValue2 == 0 ? 1 : 0);
            } else {
                this.f175d = new C0.c(this.f173b, l.F(cVar.f178a), 1);
                this.f174c = -1;
            }
        }
        this.f172a = 1;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.f172a == -1) {
            a();
        }
        return this.f172a == 1;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.Iterator
    public final Object next() {
        if (this.f172a == -1) {
            a();
        }
        if (this.f172a == 0) {
            throw new NoSuchElementException();
        }
        C0.c cVar = this.f175d;
        z0.i.c(cVar, "null cannot be cast to non-null type kotlin.ranges.IntRange");
        this.f175d = null;
        this.f172a = -1;
        return cVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
