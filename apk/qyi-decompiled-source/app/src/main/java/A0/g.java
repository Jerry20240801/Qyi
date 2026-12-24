package a0;

/* loaded from: classes.dex */
public final /* synthetic */ class g implements Runnable {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f841b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ h f842c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ g(h hVar, int i2) {
        this.f841b = i2;
        this.f842c = hVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f841b) {
            case 0:
                h.b(this.f842c);
                break;
            default:
                h.c(this.f842c);
                break;
        }
    }
}
