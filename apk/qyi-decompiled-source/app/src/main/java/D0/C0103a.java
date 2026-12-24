package d0;

import android.os.Build;
import e0.AbstractC0111f;
import e0.C0106a;
import g0.C0153p;
import z0.i;

/* renamed from: d0.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0103a extends e {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f1603b;

    /* renamed from: c, reason: collision with root package name */
    public final int f1604c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0103a(AbstractC0111f abstractC0111f, int i2) {
        super(abstractC0111f);
        this.f1603b = i2;
        switch (i2) {
            case 2:
                i.e(abstractC0111f, "tracker");
                super(abstractC0111f);
                this.f1604c = 7;
                break;
            case 3:
                i.e(abstractC0111f, "tracker");
                super(abstractC0111f);
                this.f1604c = 7;
                break;
            case 4:
                i.e(abstractC0111f, "tracker");
                super(abstractC0111f);
                this.f1604c = 9;
                break;
            default:
                i.e(abstractC0111f, "tracker");
                this.f1604c = 6;
                break;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // d0.e
    public final int a() {
        switch (this.f1603b) {
        }
        return this.f1604c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // d0.e
    public final boolean b(C0153p c0153p) {
        switch (this.f1603b) {
            case 0:
                i.e(c0153p, "workSpec");
                return c0153p.f1913j.f1463b;
            case 1:
                i.e(c0153p, "workSpec");
                return c0153p.f1913j.f1465d;
            case 2:
                i.e(c0153p, "workSpec");
                return c0153p.f1913j.f1462a == 2;
            case 3:
                i.e(c0153p, "workSpec");
                int i2 = c0153p.f1913j.f1462a;
                return i2 == 3 || (Build.VERSION.SDK_INT >= 30 && i2 == 6);
            default:
                i.e(c0153p, "workSpec");
                return c0153p.f1913j.f1466e;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // d0.e
    public final boolean c(Object obj) {
        switch (this.f1603b) {
            case 0:
                return !((Boolean) obj).booleanValue();
            case 1:
                return !((Boolean) obj).booleanValue();
            case 2:
                c0.d dVar = (c0.d) obj;
                i.e(dVar, "value");
                int i2 = Build.VERSION.SDK_INT;
                boolean z2 = dVar.f1547a;
                if (i2 >= 26) {
                    if (!z2 || !dVar.f1548b) {
                        return true;
                    }
                } else if (!z2) {
                    return true;
                }
                return false;
            case 3:
                c0.d dVar2 = (c0.d) obj;
                i.e(dVar2, "value");
                return !dVar2.f1547a || dVar2.f1549c;
            default:
                return !((Boolean) obj).booleanValue();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0103a(C0106a c0106a) {
        super(c0106a);
        this.f1603b = 1;
        i.e(c0106a, "tracker");
        this.f1604c = 5;
    }
}
