package I;

import a.AbstractC0052a;
import android.text.InputFilter;
import android.widget.TextView;
import androidx.emoji2.text.k;

/* loaded from: classes.dex */
public final class g extends AbstractC0052a {

    /* renamed from: m, reason: collision with root package name */
    public final f f284m;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public g(TextView textView) {
        this.f284m = new f(textView);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // a.AbstractC0052a
    public final InputFilter[] p(InputFilter[] inputFilterArr) {
        return (k.f1162k != null) ^ true ? inputFilterArr : this.f284m.p(inputFilterArr);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // a.AbstractC0052a
    public final void x(boolean z2) {
        if (!(k.f1162k != null)) {
            return;
        }
        this.f284m.x(z2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // a.AbstractC0052a
    public final void y(boolean z2) {
        boolean z3 = !(k.f1162k != null);
        f fVar = this.f284m;
        if (z3) {
            fVar.f283o = z2;
        } else {
            fVar.y(z2);
        }
    }
}
