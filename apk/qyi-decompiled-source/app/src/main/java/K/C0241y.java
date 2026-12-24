package k;

import A.C0003d;
import a.AbstractC0052a;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.widget.TextView;
import f.AbstractC0113a;

/* renamed from: k.y, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0241y {

    /* renamed from: a, reason: collision with root package name */
    public final TextView f2573a;

    /* renamed from: b, reason: collision with root package name */
    public final C0003d f2574b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public C0241y(TextView textView) {
        this.f2573a = textView;
        this.f2574b = new C0003d(textView);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a(AttributeSet attributeSet, int i2) {
        TypedArray typedArrayObtainStyledAttributes = this.f2573a.getContext().obtainStyledAttributes(attributeSet, AbstractC0113a.f1640i, i2, 0);
        try {
            boolean z2 = typedArrayObtainStyledAttributes.hasValue(14) ? typedArrayObtainStyledAttributes.getBoolean(14, true) : true;
            typedArrayObtainStyledAttributes.recycle();
            c(z2);
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b(boolean z2) {
        ((AbstractC0052a) this.f2574b.f35b).x(z2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void c(boolean z2) {
        ((AbstractC0052a) this.f2574b.f35b).y(z2);
    }
}
