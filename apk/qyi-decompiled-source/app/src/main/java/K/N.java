package k;

import android.view.View;
import android.widget.AdapterView;

/* loaded from: classes.dex */
public final class N implements AdapterView.OnItemClickListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ P f2327a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public N(P p2) {
        this.f2327a = p2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i2, long j2) {
        P p2 = this.f2327a;
        p2.f2341F.setSelection(i2);
        if (p2.f2341F.getOnItemClickListener() != null) {
            p2.f2341F.performItemClick(view, i2, p2.f2338C.getItemId(i2));
        }
        p2.dismiss();
    }
}
