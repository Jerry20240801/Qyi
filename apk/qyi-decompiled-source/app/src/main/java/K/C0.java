package k;

/* loaded from: classes.dex */
public final class C0 implements Runnable {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f2267b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ G0 f2268c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ C0(G0 g02, int i2) {
        this.f2267b = i2;
        this.f2268c = g02;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f2267b) {
            case 0:
                C0232t0 c0232t0 = this.f2268c.f2285c;
                if (c0232t0 != null) {
                    c0232t0.setListSelectionHidden(true);
                    c0232t0.requestLayout();
                    break;
                }
                break;
            default:
                G0 g02 = this.f2268c;
                C0232t0 c0232t02 = g02.f2285c;
                if (c0232t02 != null && c0232t02.isAttachedToWindow() && g02.f2285c.getCount() > g02.f2285c.getChildCount() && g02.f2285c.getChildCount() <= g02.f2294m) {
                    g02.f2306y.setInputMethodMode(2);
                    g02.i();
                    break;
                }
                break;
        }
    }
}
