package androidx.emoji2.text;

import android.util.SparseArray;

/* loaded from: classes.dex */
public final class s {

    /* renamed from: a, reason: collision with root package name */
    public final SparseArray f1191a;

    /* renamed from: b, reason: collision with root package name */
    public v f1192b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public s(int i2) {
        this.f1191a = new SparseArray(i2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a(v vVar, int i2, int i3) {
        int iA = vVar.a(i2);
        SparseArray sparseArray = this.f1191a;
        s sVar = sparseArray == null ? null : (s) sparseArray.get(iA);
        if (sVar == null) {
            sVar = new s(1);
            sparseArray.put(vVar.a(i2), sVar);
        }
        if (i3 > i2) {
            sVar.a(vVar, i2 + 1, i3);
        } else {
            sVar.f1192b = vVar;
        }
    }
}
