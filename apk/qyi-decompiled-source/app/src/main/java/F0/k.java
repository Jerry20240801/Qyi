package F0;

import G0.C0029e;
import G0.InterfaceC0028d;
import androidx.work.m;
import i0.C0181k;
import java.util.concurrent.CancellationException;

/* loaded from: classes.dex */
public final class k extends z0.j implements y0.l {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f184b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f185c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ k(int i2, Object obj) {
        super(1);
        this.f184b = i2;
        this.f185c = obj;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // y0.l
    public final Object invoke(Object obj) {
        switch (this.f184b) {
            case 0:
                C0.c cVar = (C0.c) obj;
                z0.i.e(cVar, "it");
                CharSequence charSequence = (CharSequence) this.f185c;
                z0.i.e(charSequence, "<this>");
                return charSequence.subSequence(cVar.f113b, cVar.f114c + 1).toString();
            case 1:
                m0.g gVar = m0.g.f2624a;
                ((C0029e) ((InterfaceC0028d) this.f185c)).c(gVar);
                return gVar;
            default:
                Throwable th = (Throwable) obj;
                m mVar = (m) this.f185c;
                if (th == null) {
                    if (!mVar.f1520a.isDone()) {
                        throw new IllegalArgumentException("Failed requirement.".toString());
                    }
                } else if (th instanceof CancellationException) {
                    mVar.f1520a.cancel(true);
                } else {
                    C0181k c0181k = mVar.f1520a;
                    Throwable cause = th.getCause();
                    if (cause != null) {
                        th = cause;
                    }
                    c0181k.k(th);
                }
                return m0.g.f2624a;
        }
    }
}
