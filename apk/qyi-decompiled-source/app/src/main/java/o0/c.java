package o0;

import A.H;
import java.util.Iterator;
import java.util.NoSuchElementException;
import z0.i;

/* loaded from: classes.dex */
public final class c extends H implements Iterator {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f2715e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public c(e eVar, int i2) {
        this.f2715e = i2;
        i.e(eVar, "map");
        this.f11d = eVar;
        this.f9b = -1;
        this.f10c = eVar.f2725i;
        f();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f2715e) {
            case 0:
                b();
                int i2 = this.f8a;
                e eVar = (e) this.f11d;
                if (i2 >= eVar.f2724g) {
                    throw new NoSuchElementException();
                }
                this.f8a = i2 + 1;
                this.f9b = i2;
                d dVar = new d(eVar, i2);
                f();
                return dVar;
            case 1:
                b();
                int i3 = this.f8a;
                e eVar2 = (e) this.f11d;
                if (i3 >= eVar2.f2724g) {
                    throw new NoSuchElementException();
                }
                this.f8a = i3 + 1;
                this.f9b = i3;
                Object obj = eVar2.f2719b[i3];
                f();
                return obj;
            default:
                b();
                int i4 = this.f8a;
                e eVar3 = (e) this.f11d;
                if (i4 >= eVar3.f2724g) {
                    throw new NoSuchElementException();
                }
                this.f8a = i4 + 1;
                this.f9b = i4;
                Object[] objArr = eVar3.f2720c;
                i.b(objArr);
                Object obj2 = objArr[this.f9b];
                f();
                return obj2;
        }
    }
}
