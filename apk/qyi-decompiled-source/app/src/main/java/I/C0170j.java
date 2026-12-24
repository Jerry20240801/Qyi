package i;

import A.d0;
import androidx.work.C;
import k.e1;

/* renamed from: i.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0170j extends C {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f2057c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f2058d;

    /* renamed from: e, reason: collision with root package name */
    public int f2059e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f2060f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public C0170j(k kVar) {
        this.f2057c = 0;
        this.f2060f = kVar;
        this.f2058d = false;
        this.f2059e = 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // A.d0
    public final void a() {
        switch (this.f2057c) {
            case 0:
                int i2 = this.f2059e + 1;
                this.f2059e = i2;
                k kVar = (k) this.f2060f;
                if (i2 == kVar.f2061a.size()) {
                    d0 d0Var = kVar.f2064d;
                    if (d0Var != null) {
                        d0Var.a();
                    }
                    this.f2059e = 0;
                    this.f2058d = false;
                    kVar.f2065e = false;
                    break;
                }
                break;
            default:
                if (!this.f2058d) {
                    ((e1) this.f2060f).f2413a.setVisibility(this.f2059e);
                    break;
                }
                break;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // androidx.work.C, A.d0
    public void b() {
        switch (this.f2057c) {
            case 1:
                this.f2058d = true;
                break;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // androidx.work.C, A.d0
    public final void c() {
        switch (this.f2057c) {
            case 0:
                if (!this.f2058d) {
                    this.f2058d = true;
                    d0 d0Var = ((k) this.f2060f).f2064d;
                    if (d0Var != null) {
                        d0Var.c();
                        break;
                    }
                }
                break;
            default:
                ((e1) this.f2060f).f2413a.setVisibility(0);
                break;
        }
    }

    public C0170j(e1 e1Var, int i2) {
        this.f2057c = 1;
        this.f2060f = e1Var;
        this.f2059e = i2;
        this.f2058d = false;
    }
}
