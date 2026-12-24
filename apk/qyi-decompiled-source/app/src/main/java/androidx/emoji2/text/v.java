package androidx.emoji2.text;

import g0.C0146i;
import java.nio.ByteBuffer;

/* loaded from: classes.dex */
public final class v {

    /* renamed from: d, reason: collision with root package name */
    public static final ThreadLocal f1197d = new ThreadLocal();

    /* renamed from: a, reason: collision with root package name */
    public final int f1198a;

    /* renamed from: b, reason: collision with root package name */
    public final C0146i f1199b;

    /* renamed from: c, reason: collision with root package name */
    public volatile int f1200c = 0;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public v(C0146i c0146i, int i2) {
        this.f1199b = c0146i;
        this.f1198a = i2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int a(int i2) {
        H.a aVarC = c();
        int iA = aVarC.a(16);
        if (iA == 0) {
            return 0;
        }
        ByteBuffer byteBuffer = (ByteBuffer) aVarC.f11d;
        int i3 = iA + aVarC.f8a;
        return byteBuffer.getInt((i2 * 4) + byteBuffer.getInt(i3) + i3 + 4);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int b() {
        H.a aVarC = c();
        int iA = aVarC.a(16);
        if (iA == 0) {
            return 0;
        }
        int i2 = iA + aVarC.f8a;
        return ((ByteBuffer) aVarC.f11d).getInt(((ByteBuffer) aVarC.f11d).getInt(i2) + i2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final H.a c() {
        ThreadLocal threadLocal = f1197d;
        H.a aVar = (H.a) threadLocal.get();
        if (aVar == null) {
            aVar = new H.a();
            threadLocal.set(aVar);
        }
        H.b bVar = (H.b) this.f1199b.f1886a;
        int iA = bVar.a(6);
        if (iA != 0) {
            int i2 = iA + bVar.f8a;
            int i3 = (this.f1198a * 4) + ((ByteBuffer) bVar.f11d).getInt(i2) + i2 + 4;
            int i4 = ((ByteBuffer) bVar.f11d).getInt(i3) + i3;
            ByteBuffer byteBuffer = (ByteBuffer) bVar.f11d;
            aVar.f11d = byteBuffer;
            if (byteBuffer != null) {
                aVar.f8a = i4;
                int i5 = i4 - byteBuffer.getInt(i4);
                aVar.f9b = i5;
                aVar.f10c = ((ByteBuffer) aVar.f11d).getShort(i5);
            } else {
                aVar.f8a = 0;
                aVar.f9b = 0;
                aVar.f10c = 0;
            }
        }
        return aVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append(", id:");
        H.a aVarC = c();
        int iA = aVarC.a(4);
        sb.append(Integer.toHexString(iA != 0 ? ((ByteBuffer) aVarC.f11d).getInt(iA + aVarC.f8a) : 0));
        sb.append(", codepoints:");
        int iB = b();
        for (int i2 = 0; i2 < iB; i2++) {
            sb.append(Integer.toHexString(a(i2)));
            sb.append(" ");
        }
        return sb.toString();
    }
}
