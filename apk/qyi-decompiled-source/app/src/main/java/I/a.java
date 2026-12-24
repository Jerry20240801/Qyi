package I;

import android.text.Editable;
import androidx.emoji2.text.u;

/* loaded from: classes.dex */
public final class a extends Editable.Factory {

    /* renamed from: a, reason: collision with root package name */
    public static final Object f270a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public static volatile a f271b;

    /* renamed from: c, reason: collision with root package name */
    public static Class f272c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.text.Editable.Factory
    public final Editable newEditable(CharSequence charSequence) {
        Class cls = f272c;
        return cls != null ? new u(cls, charSequence) : super.newEditable(charSequence);
    }
}
