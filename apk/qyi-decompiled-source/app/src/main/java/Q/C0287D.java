package q;

import android.content.Context;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: q.D, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0287D implements Iterable {

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f2741b = new ArrayList();

    /* renamed from: c, reason: collision with root package name */
    public final Context f2742c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public C0287D(Context context) {
        this.f2742c = context;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return this.f2741b.iterator();
    }
}
