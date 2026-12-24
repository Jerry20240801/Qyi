package J0;

import I0.r;
import I0.s;
import L0.u;
import androidx.work.C;
import java.util.ArrayList;
import n0.AbstractC0274f;
import q0.j;
import y0.p;

/* loaded from: classes.dex */
public final class b implements e {

    /* renamed from: a, reason: collision with root package name */
    public final q0.i f349a;

    /* renamed from: b, reason: collision with root package name */
    public final int f350b;

    /* renamed from: c, reason: collision with root package name */
    public final int f351c;

    /* renamed from: d, reason: collision with root package name */
    public final p f352d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public b(d0.d dVar, q0.i iVar, int i2, int i3) {
        this.f349a = iVar;
        this.f350b = i2;
        this.f351c = i3;
        this.f352d = dVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // J0.e
    public final Object a(f fVar, q0.d dVar) throws Throwable {
        K0.a aVar = new K0.a(fVar, this, null);
        u uVar = new u(dVar, dVar.n());
        Object objF = C.F(uVar, uVar, aVar);
        return objF == r0.a.f2796b ? objF : m0.g.f2624a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(s sVar, q0.d dVar) {
        a aVar;
        if (dVar instanceof a) {
            aVar = (a) dVar;
            int i2 = aVar.h;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                aVar.h = i2 - Integer.MIN_VALUE;
            } else {
                aVar = new a(this, dVar);
            }
        }
        Object obj = aVar.f347f;
        r0.a aVar2 = r0.a.f2796b;
        int i3 = aVar.h;
        m0.g gVar = m0.g.f2624a;
        if (i3 == 0) {
            C.G(obj);
            aVar.f346e = sVar;
            aVar.h = 1;
            Object objA = this.f352d.a(sVar, aVar);
            if (objA != aVar2) {
                objA = gVar;
            }
            if (objA == aVar2) {
                return aVar2;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            sVar = aVar.f346e;
            C.G(obj);
        }
        if (((r) sVar).f341e.d()) {
            return gVar;
        }
        throw new IllegalStateException("'awaitClose { yourCallbackOrListener.cancel() }' should be used in the end of callbackFlow block.\nOtherwise, a callback/listener may leak in case of external cancellation.\nSee callbackFlow API documentation for the details.");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String c() {
        ArrayList arrayList = new ArrayList(4);
        j jVar = j.f2793b;
        q0.i iVar = this.f349a;
        if (iVar != jVar) {
            arrayList.add("context=" + iVar);
        }
        int i2 = this.f350b;
        if (i2 != -3) {
            arrayList.add("capacity=" + i2);
        }
        int i3 = this.f351c;
        if (i3 != 1) {
            arrayList.add("onBufferOverflow=".concat(i3 != 1 ? i3 != 2 ? i3 != 3 ? "null" : "DROP_LATEST" : "DROP_OLDEST" : "SUSPEND"));
        }
        return getClass().getSimpleName() + '[' + AbstractC0274f.M(arrayList, ", ", null, null, null, 62) + ']';
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "block[" + this.f352d + "] -> " + c();
    }
}
