package k;

import androidx.appcompat.widget.ActionBarContextView;

/* renamed from: k.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0194a implements A.d0 {

    /* renamed from: a, reason: collision with root package name */
    public boolean f2392a = false;

    /* renamed from: b, reason: collision with root package name */
    public int f2393b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ActionBarContextView f2394c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public C0194a(ActionBarContextView actionBarContextView) {
        this.f2394c = actionBarContextView;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // A.d0
    public final void a() {
        if (this.f2392a) {
            return;
        }
        ActionBarContextView actionBarContextView = this.f2394c;
        actionBarContextView.f978f = null;
        super/*android.view.View*/.setVisibility(this.f2393b);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // A.d0
    public final void b() {
        this.f2392a = true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // A.d0
    public final void c() {
        super/*android.view.View*/.setVisibility(0);
        this.f2392a = false;
    }
}
