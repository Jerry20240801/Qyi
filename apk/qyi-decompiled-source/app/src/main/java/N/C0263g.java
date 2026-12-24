package n;

import N.p;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* renamed from: n.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0263g implements Iterator {

    /* renamed from: a, reason: collision with root package name */
    public final int f2649a;

    /* renamed from: b, reason: collision with root package name */
    public int f2650b;

    /* renamed from: c, reason: collision with root package name */
    public int f2651c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f2652d = false;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p f2653e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public C0263g(p pVar, int i2) {
        this.f2653e = pVar;
        this.f2649a = i2;
        this.f2650b = pVar.g();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f2651c < this.f2650b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        Object objE = this.f2653e.e(this.f2651c, this.f2649a);
        this.f2651c++;
        this.f2652d = true;
        return objE;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.Iterator
    public final void remove() {
        if (!this.f2652d) {
            throw new IllegalStateException();
        }
        int i2 = this.f2651c - 1;
        this.f2651c = i2;
        this.f2650b--;
        this.f2652d = false;
        this.f2653e.k(i2);
    }
}
