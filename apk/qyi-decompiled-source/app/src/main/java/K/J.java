package k;

import android.view.View;

/* loaded from: classes.dex */
public final class J extends AbstractViewOnTouchListenerC0238w0 {

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ P f2313j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ T f2314k;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public J(T t2, View view, P p2) {
        super(view);
        this.f2314k = t2;
        this.f2313j = p2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // k.AbstractViewOnTouchListenerC0238w0
    public final j.C b() {
        return this.f2313j;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // k.AbstractViewOnTouchListenerC0238w0
    public final boolean c() {
        T t2 = this.f2314k;
        if (t2.getInternalPopup().b()) {
            return true;
        }
        t2.f2363f.g(t2.getTextDirection(), t2.getTextAlignment());
        return true;
    }
}
