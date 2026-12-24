package q;

import android.app.PendingIntent;
import android.os.Bundle;
import g0.C0156s;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class l {

    /* renamed from: a, reason: collision with root package name */
    public ArrayList f2758a;

    /* renamed from: b, reason: collision with root package name */
    public CharSequence f2759b;

    /* renamed from: c, reason: collision with root package name */
    public CharSequence f2760c;

    /* renamed from: d, reason: collision with root package name */
    public PendingIntent f2761d;

    /* renamed from: e, reason: collision with root package name */
    public C0156s f2762e;

    /* renamed from: f, reason: collision with root package name */
    public Bundle f2763f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f2764g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a(C0156s c0156s) {
        if (this.f2762e != c0156s) {
            this.f2762e = c0156s;
            if (((l) c0156s.f1942a) != this) {
                c0156s.f1942a = this;
                a(c0156s);
            }
        }
    }
}
