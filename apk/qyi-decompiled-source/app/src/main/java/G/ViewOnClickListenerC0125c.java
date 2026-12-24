package g;

import android.view.View;
import android.widget.Button;
import androidx.appcompat.widget.Toolbar;
import i.AbstractC0162b;
import k.Z0;

/* renamed from: g.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class ViewOnClickListenerC0125c implements View.OnClickListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1798a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1799b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ ViewOnClickListenerC0125c(int i2, Object obj) {
        this.f1798a = i2;
        this.f1799b = obj;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f1798a) {
            case 0:
                C0130h c0130h = (C0130h) this.f1799b;
                Button button = c0130h.f1817f;
                c0130h.f1833w.obtainMessage(1, c0130h.f1813b).sendToTarget();
                break;
            case 1:
                ((AbstractC0162b) this.f1799b).a();
                break;
            default:
                Z0 z02 = ((Toolbar) this.f1799b).f1060M;
                j.o oVar = z02 == null ? null : z02.f2390b;
                if (oVar != null) {
                    oVar.collapseActionView();
                    break;
                }
                break;
        }
    }
}
