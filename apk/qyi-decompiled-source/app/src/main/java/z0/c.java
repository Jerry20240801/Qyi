package z0;

import java.io.Serializable;

/* loaded from: classes.dex */
public abstract class c implements D0.a, Serializable {

    /* renamed from: b, reason: collision with root package name */
    public transient D0.a f2916b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f2917c;

    /* renamed from: d, reason: collision with root package name */
    public final Class f2918d;

    /* renamed from: e, reason: collision with root package name */
    public final String f2919e;

    /* renamed from: f, reason: collision with root package name */
    public final String f2920f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f2921g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public c(Object obj, Class cls, String str, String str2, boolean z2) {
        this.f2917c = obj;
        this.f2918d = cls;
        this.f2919e = str;
        this.f2920f = str2;
        this.f2921g = z2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final d b() {
        d eVar;
        Class cls = this.f2918d;
        if (cls == null) {
            return null;
        }
        if (this.f2921g) {
            o.f2931a.getClass();
            eVar = new k(cls);
        } else {
            o.f2931a.getClass();
            eVar = new e(cls);
        }
        return eVar;
    }
}
