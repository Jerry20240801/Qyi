package androidx.emoji2.text;

import java.nio.ByteBuffer;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class p {

    /* renamed from: a, reason: collision with root package name */
    public int f1173a = 1;

    /* renamed from: b, reason: collision with root package name */
    public final s f1174b;

    /* renamed from: c, reason: collision with root package name */
    public s f1175c;

    /* renamed from: d, reason: collision with root package name */
    public s f1176d;

    /* renamed from: e, reason: collision with root package name */
    public int f1177e;

    /* renamed from: f, reason: collision with root package name */
    public int f1178f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f1179g;
    public final int[] h;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public p(s sVar, boolean z2, int[] iArr) {
        this.f1174b = sVar;
        this.f1175c = sVar;
        this.f1179g = z2;
        this.h = iArr;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a() {
        this.f1173a = 1;
        this.f1175c = this.f1174b;
        this.f1178f = 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean b() {
        int[] iArr;
        H.a aVarC = this.f1175c.f1192b.c();
        int iA = aVarC.a(6);
        if ((iA == 0 || ((ByteBuffer) aVarC.f11d).get(iA + aVarC.f8a) == 0) && this.f1177e != 65039) {
            return this.f1179g && ((iArr = this.h) == null || Arrays.binarySearch(iArr, this.f1175c.f1192b.a(0)) < 0);
        }
        return true;
    }
}
