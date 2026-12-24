package x;

import android.util.Base64;
import java.util.List;

/* renamed from: x.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0315c {

    /* renamed from: a, reason: collision with root package name */
    public final String f2883a;

    /* renamed from: b, reason: collision with root package name */
    public final String f2884b;

    /* renamed from: c, reason: collision with root package name */
    public final String f2885c;

    /* renamed from: d, reason: collision with root package name */
    public final List f2886d;

    /* renamed from: e, reason: collision with root package name */
    public final String f2887e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public C0315c(String str, String str2, String str3, List list) {
        str.getClass();
        this.f2883a = str;
        str2.getClass();
        this.f2884b = str2;
        this.f2885c = str3;
        list.getClass();
        this.f2886d = list;
        this.f2887e = str + "-" + str2 + "-" + str3;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("FontRequest {mProviderAuthority: " + this.f2883a + ", mProviderPackage: " + this.f2884b + ", mQuery: " + this.f2885c + ", mCertificates:");
        int i2 = 0;
        while (true) {
            List list = this.f2886d;
            if (i2 >= list.size()) {
                sb.append("}mCertificatesArray: 0");
                return sb.toString();
            }
            sb.append(" [");
            List list2 = (List) list.get(i2);
            for (int i3 = 0; i3 < list2.size(); i3++) {
                sb.append(" \"");
                sb.append(Base64.encodeToString((byte[]) list2.get(i3), 0));
                sb.append("\"");
            }
            sb.append(" ]");
            i2++;
        }
    }
}
