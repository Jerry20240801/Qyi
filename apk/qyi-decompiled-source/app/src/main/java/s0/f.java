package s0;

import z0.g;
import z0.i;
import z0.o;

/* loaded from: classes.dex */
public abstract class f extends b implements g {

    /* renamed from: e, reason: collision with root package name */
    public final int f2847e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public f(int i2, q0.d dVar) {
        super(dVar);
        this.f2847e = i2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // z0.g
    public final int getArity() {
        return this.f2847e;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // s0.b
    public final String toString() {
        if (this.f2842b != null) {
            return super.toString();
        }
        o.f2931a.getClass();
        String string = getClass().getGenericInterfaces()[0].toString();
        if (string.startsWith("kotlin.jvm.functions.")) {
            string = string.substring(21);
        }
        i.d(string, "renderLambdaToString(...)");
        return string;
    }
}
