package z0;

/* loaded from: classes.dex */
public abstract class h extends c implements g, D0.a, m0.a {
    public final int h;

    /* renamed from: i, reason: collision with root package name */
    public final int f2925i;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public h(int i2, Class cls, String str, String str2, int i3) {
        super(b.f2915b, cls, str, str2, (i3 & 1) == 1);
        this.h = i2;
        this.f2925i = 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final D0.a c() {
        o.f2931a.getClass();
        return this;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof h) {
            h hVar = (h) obj;
            return this.f2919e.equals(hVar.f2919e) && this.f2920f.equals(hVar.f2920f) && this.f2925i == hVar.f2925i && this.h == hVar.h && i.a(this.f2917c, hVar.f2917c) && i.a(b(), hVar.b());
        }
        if (!(obj instanceof h)) {
            return false;
        }
        D0.a aVar = this.f2916b;
        if (aVar == null) {
            c();
            this.f2916b = this;
            aVar = this;
        }
        return obj.equals(aVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // z0.g
    public final int getArity() {
        return this.h;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return this.f2920f.hashCode() + ((this.f2919e.hashCode() + (b() == null ? 0 : b().hashCode() * 31)) * 31);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        D0.a aVar = this.f2916b;
        if (aVar == null) {
            c();
            this.f2916b = this;
            aVar = this;
        }
        if (aVar != this) {
            return aVar.toString();
        }
        String str = this.f2919e;
        if ("<init>".equals(str)) {
            return "constructor (Kotlin reflection is not available)";
        }
        return "function " + str + " (Kotlin reflection is not available)";
    }
}
