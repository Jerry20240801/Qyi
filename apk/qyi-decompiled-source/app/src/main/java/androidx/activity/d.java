package androidx.activity;

import android.os.Bundle;
import androidx.lifecycle.I;

/* loaded from: classes.dex */
public final /* synthetic */ class d implements Q.d {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f884a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f885b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ d(int i2, Object obj) {
        this.f884a = i2;
        this.f885b = obj;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // Q.d
    public final Bundle a() {
        switch (this.f884a) {
            case 0:
                return k.b((androidx.fragment.app.i) ((k) this.f885b));
            default:
                return I.a((I) this.f885b);
        }
    }
}
