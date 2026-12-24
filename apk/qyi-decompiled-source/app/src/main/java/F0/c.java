package F0;

import java.util.Iterator;
import y0.p;

/* loaded from: classes.dex */
public final class c implements E0.b {

    /* renamed from: a, reason: collision with root package name */
    public final CharSequence f178a;

    /* renamed from: b, reason: collision with root package name */
    public final int f179b;

    /* renamed from: c, reason: collision with root package name */
    public final int f180c;

    /* renamed from: d, reason: collision with root package name */
    public final p f181d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public c(CharSequence charSequence, int i2, int i3, j jVar) {
        z0.i.e(charSequence, "input");
        this.f178a = charSequence;
        this.f179b = i2;
        this.f180c = i3;
        this.f181d = jVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // E0.b
    public final Iterator iterator() {
        return new b(this);
    }
}
