package g;

import android.content.DialogInterface;
import android.view.View;
import android.widget.AdapterView;

/* renamed from: g.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0126d implements AdapterView.OnItemClickListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C0130h f1800a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C0127e f1801b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public C0126d(C0127e c0127e, C0130h c0130h) {
        this.f1801b = c0127e;
        this.f1800a = c0130h;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i2, long j2) {
        C0127e c0127e = this.f1801b;
        DialogInterface.OnClickListener onClickListener = c0127e.h;
        C0130h c0130h = this.f1800a;
        onClickListener.onClick(c0130h.f1813b, i2);
        if (c0127e.f1809i) {
            return;
        }
        c0130h.f1813b.dismiss();
    }
}
