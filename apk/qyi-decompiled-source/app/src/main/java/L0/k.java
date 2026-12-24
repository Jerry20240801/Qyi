package L0;

import G0.AbstractC0046w;

/* loaded from: classes.dex */
public final /* synthetic */ class k extends z0.c implements y0.a, D0.a {
    public final boolean h;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public k(Object obj) {
        super(obj, AbstractC0046w.class, "classSimpleName", "getClassSimpleName(Ljava/lang/Object;)Ljava/lang/String;", true);
        this.h = false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final D0.a c() {
        if (!this.h) {
            D0.a aVar = this.f2916b;
            if (aVar != null) {
                return aVar;
            }
            d();
            this.f2916b = this;
        }
        return this;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final D0.a d() {
        z0.o.f2931a.getClass();
        return this;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof k) {
            k kVar = (k) obj;
            return b().equals(kVar.b()) && this.f2919e.equals(kVar.f2919e) && this.f2920f.equals(kVar.f2920f) && z0.i.a(this.f2917c, kVar.f2917c);
        }
        if (obj instanceof k) {
            return obj.equals(c());
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return this.f2920f.hashCode() + ((this.f2919e.hashCode() + (b().hashCode() * 31)) * 31);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // y0.a
    public final Object invoke() {
        return this.f2917c.getClass().getSimpleName();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        D0.a aVarC = c();
        if (aVarC != this) {
            return aVarC.toString();
        }
        return "property " + this.f2919e + " (Kotlin reflection is not available)";
    }
}
