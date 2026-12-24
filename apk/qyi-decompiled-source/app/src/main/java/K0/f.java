package K0;

import G0.AbstractC0046w;
import G0.InterfaceC0044u;
import I0.i;
import I0.k;
import I0.l;
import L0.x;
import androidx.work.C;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicInteger;
import n0.q;
import y0.p;

/* loaded from: classes.dex */
public final class f extends s0.f implements p {

    /* renamed from: f, reason: collision with root package name */
    public i f384f;

    /* renamed from: g, reason: collision with root package name */
    public byte[] f385g;
    public int h;

    /* renamed from: i, reason: collision with root package name */
    public int f386i;

    /* renamed from: j, reason: collision with root package name */
    public int f387j;

    /* renamed from: k, reason: collision with root package name */
    public /* synthetic */ Object f388k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ J0.e[] f389l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ y0.a f390m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ c0.g f391n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ J0.f f392o;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(J0.e[] eVarArr, y0.a aVar, c0.g gVar, J0.f fVar, q0.d dVar) {
        super(2, dVar);
        this.f389l = eVarArr;
        this.f390m = aVar;
        this.f391n = gVar;
        this.f392o = fVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // y0.p
    public final Object a(Object obj, Object obj2) {
        return ((f) b((InterfaceC0044u) obj, (q0.d) obj2)).e(m0.g.f2624a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // s0.b
    public final q0.d b(Object obj, q0.d dVar) {
        f fVar = new f(this.f389l, this.f390m, this.f391n, this.f392o, dVar);
        fVar.f388k = obj;
        return fVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Duplicate block (B:40:0x00e0) to fix multi-entry loop: BACK_EDGE: B:40:0x00e0 -> B:19:0x009d */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00e0, code lost:
    
        if (r9 != 0) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00e2, code lost:
    
        r12 = (java.lang.Object[]) r20.f390m.invoke();
        r13 = r20.f392o;
        r14 = r20.f391n;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00ee, code lost:
    
        if (r12 != null) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00f0, code lost:
    
        r20.f388k = r10;
        r20.f384f = r11;
        r20.f385g = r2;
        r20.h = r9;
        r20.f386i = r7;
        r20.f387j = 2;
        r14.getClass();
        r12 = new c0.g(3, r20);
        r12.f1553g = r13;
        r12.h = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x010c, code lost:
    
        if (r12.e(r4) != r1) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x010e, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x010f, code lost:
    
        n0.AbstractC0273e.z(r10, r12, 0, 0, r10.length);
        r20.f388k = r10;
        r20.f384f = r11;
        r20.f385g = r2;
        r20.h = r9;
        r20.f386i = r7;
        r20.f387j = 3;
        r14.getClass();
        r14 = new c0.g(3, r20);
        r14.f1553g = r13;
        r14.h = r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0130, code lost:
    
        if (r14.e(r4) != r1) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0132, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x009d, code lost:
    
        if (r9 != 0) goto L19;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Path cross not found for [B:40:0x00e0, B:34:0x00ce], limit reached: 52 */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00bd A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00be A[LOOP:0: B:29:0x00be->B:52:?, LOOP_START, PHI: r9 r13
      0x00be: PHI (r9v3 int) = (r9v2 int), (r9v4 int) binds: [B:27:0x00bb, B:52:?] A[DONT_GENERATE, DONT_INLINE]
      0x00be: PHI (r13v5 n0.q) = (r13v4 n0.q), (r13v11 n0.q) binds: [B:27:0x00bb, B:52:?] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r2v12, types: [int] */
    /* JADX WARN: Type inference failed for: r2v7, types: [int] */
    /* JADX WARN: Type inference failed for: r2v9, types: [int] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:44:0x010c -> B:19:0x009d). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:47:0x0130 -> B:49:0x0133). Please report as a decompilation issue!!! */
    @Override // s0.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(Object obj) {
        int length;
        Object[] objArr;
        i iVarD;
        byte[] bArr;
        byte b2;
        Object objL;
        q qVar;
        r0.a aVar = r0.a.f2796b;
        int i2 = this.f387j;
        x xVar = h.f394b;
        m0.g gVar = m0.g.f2624a;
        byte b3 = 1;
        if (i2 == 0) {
            C.G(obj);
            InterfaceC0044u interfaceC0044u = (InterfaceC0044u) this.f388k;
            length = this.f389l.length;
            if (length == 0) {
                return gVar;
            }
            objArr = new Object[length];
            Arrays.fill(objArr, 0, length, xVar);
            iVarD = C.d(length, 0, 6);
            AtomicInteger atomicInteger = new AtomicInteger(length);
            for (int i3 = 0; i3 < length; i3++) {
                AbstractC0046w.h(interfaceC0044u, new e(this.f389l, i3, atomicInteger, iVarD, null));
            }
            bArr = new byte[length];
            b2 = 0;
        } else if (i2 == 1) {
            ?? r2 = this.f386i;
            length = this.h;
            byte[] bArr2 = this.f385g;
            iVarD = this.f384f;
            Object[] objArr2 = (Object[]) this.f388k;
            C.G(obj);
            objL = ((l) obj).f334a;
            b2 = r2;
            bArr = bArr2;
            objArr = objArr2;
            if (objL instanceof k) {
                objL = null;
            }
            qVar = (q) objL;
            if (qVar != null) {
                return gVar;
            }
            while (true) {
                int i4 = qVar.f2681a;
                Object obj2 = objArr[i4];
                objArr[i4] = qVar.f2682b;
                if (obj2 == xVar) {
                    length--;
                }
                if (bArr[i4] != b2) {
                    bArr[i4] = b2;
                    Object objJ = iVarD.j();
                    if (objJ instanceof k) {
                        objJ = null;
                    }
                    qVar = (q) objJ;
                    if (qVar == null) {
                        break;
                    }
                }
            }
        } else if (i2 == 2) {
            ?? r22 = this.f386i;
            length = this.h;
            byte[] bArr3 = this.f385g;
            iVarD = this.f384f;
            Object[] objArr3 = (Object[]) this.f388k;
            C.G(obj);
            b2 = r22;
            bArr = bArr3;
            objArr = objArr3;
        } else {
            if (i2 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ?? r23 = this.f386i;
            length = this.h;
            byte[] bArr4 = this.f385g;
            iVarD = this.f384f;
            Object[] objArr4 = (Object[]) this.f388k;
            C.G(obj);
            b2 = r23;
            bArr = bArr4;
            objArr = objArr4;
            b3 = 1;
        }
        b2 = (byte) (b2 + b3);
        this.f388k = objArr;
        this.f384f = iVarD;
        this.f385g = bArr;
        this.h = length;
        this.f386i = b2;
        this.f387j = b3;
        objL = iVarD.l(this);
        if (objL == aVar) {
            return aVar;
        }
        if (objL instanceof k) {
        }
        qVar = (q) objL;
        if (qVar != null) {
        }
    }
}
