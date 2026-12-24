package H0;

import G0.AbstractC0042s;
import G0.B;
import G0.C0043t;
import G0.InterfaceC0049z;
import G0.O;
import L0.p;
import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.CancellationException;
import q0.i;

/* loaded from: classes.dex */
public final class c extends AbstractC0042s implements InterfaceC0049z {
    private volatile c _immediate;

    /* renamed from: d, reason: collision with root package name */
    public final Handler f266d;

    /* renamed from: e, reason: collision with root package name */
    public final String f267e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f268f;

    /* renamed from: g, reason: collision with root package name */
    public final c f269g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public c(Handler handler, String str, boolean z2) {
        this.f266d = handler;
        this.f267e = str;
        this.f268f = z2;
        this._immediate = z2 ? this : null;
        c cVar = this._immediate;
        if (cVar == null) {
            cVar = new c(handler, str, true);
            this._immediate = cVar;
        }
        this.f269g = cVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        return (obj instanceof c) && ((c) obj).f266d == this.f266d;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return System.identityHashCode(this.f266d);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // G0.AbstractC0042s
    public final void l(i iVar, Runnable runnable) {
        if (this.f266d.post(runnable)) {
            return;
        }
        CancellationException cancellationException = new CancellationException("The task was rejected, the handler underlying the dispatcher '" + this + "' was closed");
        O o2 = (O) iVar.i(C0043t.f252c);
        if (o2 != null) {
            o2.a(cancellationException);
        }
        B.f191b.l(iVar, runnable);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // G0.AbstractC0042s
    public final boolean o() {
        return (this.f268f && z0.i.a(Looper.myLooper(), this.f266d.getLooper())) ? false : true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // G0.AbstractC0042s
    public final String toString() {
        c cVar;
        String str;
        N0.d dVar = B.f190a;
        c cVar2 = p.f437a;
        if (this == cVar2) {
            str = "Dispatchers.Main";
        } else {
            try {
                cVar = cVar2.f269g;
            } catch (UnsupportedOperationException unused) {
                cVar = null;
            }
            str = this == cVar ? "Dispatchers.Main.immediate" : null;
        }
        if (str != null) {
            return str;
        }
        String string = this.f267e;
        if (string == null) {
            string = this.f266d.toString();
        }
        if (!this.f268f) {
            return string;
        }
        return string + ".immediate";
    }

    public c(Handler handler) {
        this(handler, null, false);
    }
}
