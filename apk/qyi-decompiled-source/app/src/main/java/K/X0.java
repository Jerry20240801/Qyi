package k;

import android.view.MenuItem;
import androidx.appcompat.widget.Toolbar;

/* loaded from: classes.dex */
public final class X0 implements InterfaceC0220n, j.k {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Toolbar f2376a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [androidx.appcompat.widget.Toolbar.<init>(android.content.Context, android.util.AttributeSet):void, androidx.appcompat.widget.Toolbar.f():void] */
    public /* synthetic */ X0(Toolbar toolbar) {
        this.f2376a = toolbar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // j.k
    public void j(j.m mVar) {
        Toolbar toolbar = this.f2376a;
        C0214k c0214k = toolbar.f1068a.f1027t;
        if (c0214k == null || !c0214k.i()) {
            toolbar.f1054G.c();
        }
        j.k kVar = toolbar.f1062O;
        if (kVar != null) {
            kVar.j(mVar);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // j.k
    public boolean l(j.m mVar, MenuItem menuItem) {
        j.k kVar = this.f2376a.f1062O;
        return kVar != null && kVar.l(mVar, menuItem);
    }
}
