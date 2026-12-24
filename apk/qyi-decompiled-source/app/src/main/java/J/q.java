package j;

import android.view.CollapsibleActionView;
import android.view.View;
import android.widget.FrameLayout;
import i.InterfaceC0163c;

/* loaded from: classes.dex */
public final class q extends FrameLayout implements InterfaceC0163c {

    /* renamed from: a, reason: collision with root package name */
    public final CollapsibleActionView f2239a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: android.view.View */
    /* JADX WARN: Multi-variable type inference failed */
    public q(View view) {
        super(view.getContext());
        this.f2239a = (CollapsibleActionView) view;
        addView(view);
    }
}
