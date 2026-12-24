package E;

import A.C0003d;
import A.C0005f;
import A.InterfaceC0004e;
import A.V;
import N.l;
import android.content.ClipData;
import android.content.ClipDescription;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import android.view.View;

/* loaded from: classes.dex */
public final /* synthetic */ class d implements R.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f122a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [a.a.g(android.content.Context, androidx.work.a):Y.t, k.x.onCreateInputConnection(android.view.inputmethod.EditorInfo):android.view.inputmethod.InputConnection] */
    public /* synthetic */ d(Object obj) {
        this.f122a = obj;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public boolean a(C0003d c0003d, int i2, Bundle bundle) {
        InterfaceC0004e c0003d2;
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 25 && (i2 & 1) != 0) {
            try {
                ((i) c0003d.f35b).c();
                Parcelable parcelable = (Parcelable) ((i) c0003d.f35b).e();
                bundle = bundle == null ? new Bundle() : new Bundle(bundle);
                bundle.putParcelable("androidx.core.view.extra.INPUT_CONTENT_INFO", parcelable);
            } catch (Exception e2) {
                Log.w("InputConnectionCompat", "Can't insert content from IME; requestPermission() failed", e2);
                return false;
            }
        }
        ClipDescription clipDescriptionB = ((i) c0003d.f35b).b();
        i iVar = (i) c0003d.f35b;
        ClipData clipData = new ClipData(clipDescriptionB, new ClipData.Item(iVar.f()));
        if (i3 >= 31) {
            c0003d2 = new C0003d(clipData, 2);
        } else {
            C0005f c0005f = new C0005f();
            c0005f.f41b = clipData;
            c0005f.f42c = 2;
            c0003d2 = c0005f;
        }
        c0003d2.e(iVar.d());
        c0003d2.b(bundle);
        return V.f((View) this.f122a, c0003d2.m()) == null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // R.b
    public R.c b(R.a aVar) {
        Context context = (Context) this.f122a;
        z0.i.e(context, "$context");
        l lVar = aVar.f643c;
        z0.i.e(lVar, "callback");
        String str = aVar.f642b;
        if (str == null || str.length() == 0) {
            throw new IllegalArgumentException("Must set a non-null database name to a configuration that uses the no backup directory.".toString());
        }
        return new S.g(context, str, lVar, true, true);
    }
}
