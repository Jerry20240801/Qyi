package A;

import android.text.TextUtils;
import android.view.View;

/* loaded from: classes.dex */
public final class F extends H {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f6e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public F(int i2, Class cls, int i3, int i4, int i5) {
        this.f6e = i5;
        this.f8a = i2;
        this.f11d = cls;
        this.f10c = i3;
        this.f9b = i4;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // A.H
    public final Object c(View view) {
        switch (this.f6e) {
            case 0:
                return Boolean.valueOf(N.d(view));
            case 1:
                return N.b(view);
            default:
                return Boolean.valueOf(N.c(view));
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // A.H
    public final void d(View view, Object obj) {
        switch (this.f6e) {
            case 0:
                N.j(view, ((Boolean) obj).booleanValue());
                break;
            case 1:
                N.h(view, (CharSequence) obj);
                break;
            default:
                N.g(view, ((Boolean) obj).booleanValue());
                break;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // A.H
    public final boolean h(Object obj, Object obj2) {
        switch (this.f6e) {
            case 0:
                Boolean bool = (Boolean) obj;
                Boolean bool2 = (Boolean) obj2;
                return !((bool != null && bool.booleanValue()) == (bool2 != null && bool2.booleanValue()));
            case 1:
                return !TextUtils.equals((CharSequence) obj, (CharSequence) obj2);
            default:
                Boolean bool3 = (Boolean) obj;
                Boolean bool4 = (Boolean) obj2;
                return !((bool3 != null && bool3.booleanValue()) == (bool4 != null && bool4.booleanValue()));
        }
    }
}
