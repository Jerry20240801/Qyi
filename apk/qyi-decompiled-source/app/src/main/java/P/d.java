package P;

import F0.l;
import java.util.ArrayList;
import java.util.List;
import z0.i;

/* loaded from: classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final String f621a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f622b;

    /* renamed from: c, reason: collision with root package name */
    public final List f623c;

    /* renamed from: d, reason: collision with root package name */
    public final List f624d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:9:0x002f */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.lang.Object, java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.util.ArrayList] */
    public d(String str, boolean z2, List list, List list2) {
        i.e(list, "columns");
        i.e(list2, "orders");
        this.f621a = str;
        this.f622b = z2;
        this.f623c = list;
        this.f624d = list2;
        if (list2.isEmpty()) {
            int size = list.size();
            list2 = new ArrayList(size);
            for (int i2 = 0; i2 < size; i2++) {
                list2.add("ASC");
            }
        }
        this.f624d = list2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        if (this.f622b != dVar.f622b || !i.a(this.f623c, dVar.f623c) || !i.a(this.f624d, dVar.f624d)) {
            return false;
        }
        String str = this.f621a;
        boolean zM = l.M(str, "index_", false);
        String str2 = dVar.f621a;
        return zM ? l.M(str2, "index_", false) : str.equals(str2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        String str = this.f621a;
        return this.f624d.hashCode() + ((this.f623c.hashCode() + ((((l.M(str, "index_", false) ? -1184239155 : str.hashCode()) * 31) + (this.f622b ? 1 : 0)) * 31)) * 31);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "Index{name='" + this.f621a + "', unique=" + this.f622b + ", columns=" + this.f623c + ", orders=" + this.f624d + "'}";
    }
}
