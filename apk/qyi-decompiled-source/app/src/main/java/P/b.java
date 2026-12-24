package P;

import java.util.List;
import z0.i;

/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final String f612a;

    /* renamed from: b, reason: collision with root package name */
    public final String f613b;

    /* renamed from: c, reason: collision with root package name */
    public final String f614c;

    /* renamed from: d, reason: collision with root package name */
    public final List f615d;

    /* renamed from: e, reason: collision with root package name */
    public final List f616e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public b(String str, String str2, String str3, List list, List list2) {
        i.e(list, "columnNames");
        i.e(list2, "referenceColumnNames");
        this.f612a = str;
        this.f613b = str2;
        this.f614c = str3;
        this.f615d = list;
        this.f616e = list2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        if (i.a(this.f612a, bVar.f612a) && i.a(this.f613b, bVar.f613b) && i.a(this.f614c, bVar.f614c) && i.a(this.f615d, bVar.f615d)) {
            return i.a(this.f616e, bVar.f616e);
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return this.f616e.hashCode() + ((this.f615d.hashCode() + ((this.f614c.hashCode() + ((this.f613b.hashCode() + (this.f612a.hashCode() * 31)) * 31)) * 31)) * 31);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "ForeignKey{referenceTable='" + this.f612a + "', onDelete='" + this.f613b + " +', onUpdate='" + this.f614c + "', columnNames=" + this.f615d + ", referenceColumnNames=" + this.f616e + '}';
    }
}
