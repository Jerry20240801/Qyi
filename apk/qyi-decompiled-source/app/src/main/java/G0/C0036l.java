package G0;

import java.util.concurrent.CancellationException;

/* renamed from: G0.l, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0036l {

    /* renamed from: a, reason: collision with root package name */
    public final Object f236a;

    /* renamed from: b, reason: collision with root package name */
    public final y0.l f237b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f238c;

    /* renamed from: d, reason: collision with root package name */
    public final Throwable f239d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public C0036l(Object obj, y0.l lVar, Object obj2, Throwable th) {
        this.f236a = obj;
        this.f237b = lVar;
        this.f238c = obj2;
        this.f239d = th;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Throwable] */
    public static C0036l a(C0036l c0036l, CancellationException cancellationException, int i2) {
        Object obj = c0036l.f236a;
        if ((i2 & 2) != 0) {
            c0036l.getClass();
        }
        y0.l lVar = c0036l.f237b;
        Object obj2 = c0036l.f238c;
        CancellationException cancellationException2 = cancellationException;
        if ((i2 & 16) != 0) {
            cancellationException2 = c0036l.f239d;
        }
        c0036l.getClass();
        return new C0036l(obj, lVar, obj2, cancellationException2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0036l)) {
            return false;
        }
        C0036l c0036l = (C0036l) obj;
        return z0.i.a(this.f236a, c0036l.f236a) && z0.i.a(null, null) && z0.i.a(this.f237b, c0036l.f237b) && z0.i.a(this.f238c, c0036l.f238c) && z0.i.a(this.f239d, c0036l.f239d);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        Object obj = this.f236a;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 961;
        y0.l lVar = this.f237b;
        int iHashCode2 = (iHashCode + (lVar == null ? 0 : lVar.hashCode())) * 31;
        Object obj2 = this.f238c;
        int iHashCode3 = (iHashCode2 + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        Throwable th = this.f239d;
        return iHashCode3 + (th != null ? th.hashCode() : 0);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "CompletedContinuation(result=" + this.f236a + ", cancelHandler=null, onCancellation=" + this.f237b + ", idempotentResume=" + this.f238c + ", cancelCause=" + this.f239d + ')';
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x000b: CONSTRUCTOR 
      (r3v0 java.lang.Object)
      (wrap:y0.l:?: TERNARY null = ((wrap:int:0x0000: ARITH (r6v0 int) & (4 int) A[WRAPPED]) != (0 int)) ? (null y0.l) : (r4v0 y0.l))
      (wrap:java.lang.Object:?: CAST (java.lang.Object) (null java.lang.Object))
      (wrap:java.util.concurrent.CancellationException:?: TERNARY null = ((wrap:int:0x0006: ARITH (r6v0 int) & (16 int) A[WRAPPED]) != (0 int)) ? (null java.util.concurrent.CancellationException) : (r5v0 java.util.concurrent.CancellationException))
     A[MD:(java.lang.Object, y0.l, java.lang.Object, java.lang.Throwable):void (m)] (LINE:6) call: G0.l.<init>(java.lang.Object, y0.l, java.lang.Object, java.lang.Throwable):void type: THIS */
    public /* synthetic */ C0036l(Object obj, y0.l lVar, CancellationException cancellationException, int i2) {
        this(obj, (i2 & 4) != 0 ? null : lVar, (Object) null, (i2 & 16) != 0 ? null : cancellationException);
    }
}
