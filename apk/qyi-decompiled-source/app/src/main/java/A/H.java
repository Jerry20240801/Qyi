package A;

import android.os.Build;
import android.view.View;
import java.nio.ByteBuffer;
import java.util.ConcurrentModificationException;

/* loaded from: classes.dex */
public abstract class H {

    /* renamed from: a, reason: collision with root package name */
    public int f8a;

    /* renamed from: b, reason: collision with root package name */
    public int f9b;

    /* renamed from: c, reason: collision with root package name */
    public int f10c;

    /* renamed from: d, reason: collision with root package name */
    public Object f11d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public H() {
        if (H.c.f264b == null) {
            H.c.f264b = new H.c(0);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public int a(int i2) {
        if (i2 < this.f10c) {
            return ((ByteBuffer) this.f11d).getShort(this.f9b + i2);
        }
        return 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void b() {
        if (((o0.e) this.f11d).f2725i != this.f10c) {
            throw new ConcurrentModificationException();
        }
    }

    public abstract Object c(View view);

    public abstract void d(View view, Object obj);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public Object e(View view) {
        if (Build.VERSION.SDK_INT >= this.f9b) {
            return c(view);
        }
        Object tag = view.getTag(this.f8a);
        if (((Class) this.f11d).isInstance(tag)) {
            return tag;
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void f() {
        while (true) {
            int i2 = this.f8a;
            o0.e eVar = (o0.e) this.f11d;
            if (i2 >= eVar.f2724g || eVar.f2721d[i2] >= 0) {
                return;
            } else {
                this.f8a = i2 + 1;
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void g(View view, Object obj) {
        if (Build.VERSION.SDK_INT >= this.f9b) {
            d(view, obj);
            return;
        }
        if (h(e(view), obj)) {
            View.AccessibilityDelegate accessibilityDelegateC = V.c(view);
            C0001b c0001b = accessibilityDelegateC == null ? null : accessibilityDelegateC instanceof C0000a ? ((C0000a) accessibilityDelegateC).f26a : new C0001b(accessibilityDelegateC);
            if (c0001b == null) {
                c0001b = new C0001b();
            }
            V.h(view, c0001b);
            view.setTag(this.f8a, obj);
            V.e(view, this.f10c);
        }
    }

    public abstract boolean h(Object obj, Object obj2);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public boolean hasNext() {
        return this.f8a < ((o0.e) this.f11d).f2724g;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void remove() {
        b();
        if (this.f9b == -1) {
            throw new IllegalStateException("Call next() before removing element from the iterator.".toString());
        }
        o0.e eVar = (o0.e) this.f11d;
        eVar.c();
        eVar.k(this.f9b);
        this.f9b = -1;
        this.f10c = eVar.f2725i;
    }
}
