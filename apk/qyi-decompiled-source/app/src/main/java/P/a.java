package P;

import F0.l;
import androidx.work.C;
import java.util.Locale;
import z0.i;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final String f605a;

    /* renamed from: b, reason: collision with root package name */
    public final String f606b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f607c;

    /* renamed from: d, reason: collision with root package name */
    public final int f608d;

    /* renamed from: e, reason: collision with root package name */
    public final String f609e;

    /* renamed from: f, reason: collision with root package name */
    public final int f610f;

    /* renamed from: g, reason: collision with root package name */
    public final int f611g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public a(String str, String str2, boolean z2, int i2, String str3, int i3) {
        this.f605a = str;
        this.f606b = str2;
        this.f607c = z2;
        this.f608d = i2;
        this.f609e = str3;
        this.f610f = i3;
        Locale locale = Locale.US;
        i.d(locale, "US");
        String upperCase = str2.toUpperCase(locale);
        i.d(upperCase, "this as java.lang.String).toUpperCase(locale)");
        this.f611g = l.D(upperCase, "INT") ? 3 : (l.D(upperCase, "CHAR") || l.D(upperCase, "CLOB") || l.D(upperCase, "TEXT")) ? 2 : l.D(upperCase, "BLOB") ? 5 : (l.D(upperCase, "REAL") || l.D(upperCase, "FLOA") || l.D(upperCase, "DOUB")) ? 4 : 1;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        if (this.f608d != aVar.f608d) {
            return false;
        }
        if (!i.a(this.f605a, aVar.f605a) || this.f607c != aVar.f607c) {
            return false;
        }
        int i2 = aVar.f610f;
        String str = aVar.f609e;
        String str2 = this.f609e;
        int i3 = this.f610f;
        if (i3 == 1 && i2 == 2 && str2 != null && !C.o(str2, str)) {
            return false;
        }
        if (i3 != 2 || i2 != 1 || str == null || C.o(str, str2)) {
            return (i3 == 0 || i3 != i2 || (str2 == null ? str == null : C.o(str2, str))) && this.f611g == aVar.f611g;
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return (((((this.f605a.hashCode() * 31) + this.f611g) * 31) + (this.f607c ? 1231 : 1237)) * 31) + this.f608d;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        StringBuilder sb = new StringBuilder("Column{name='");
        sb.append(this.f605a);
        sb.append("', type='");
        sb.append(this.f606b);
        sb.append("', affinity='");
        sb.append(this.f611g);
        sb.append("', notNull=");
        sb.append(this.f607c);
        sb.append(", primaryKeyPosition=");
        sb.append(this.f608d);
        sb.append(", defaultValue='");
        String str = this.f609e;
        if (str == null) {
            str = "undefined";
        }
        sb.append(str);
        sb.append("'}");
        return sb.toString();
    }
}
