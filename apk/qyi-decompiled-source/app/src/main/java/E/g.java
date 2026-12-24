package E;

import android.content.ClipDescription;
import android.net.Uri;
import android.view.inputmethod.InputContentInfo;

/* loaded from: classes.dex */
public final class g implements i {

    /* renamed from: c, reason: collision with root package name */
    public final InputContentInfo f125c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public g(Object obj) {
        this.f125c = (InputContentInfo) obj;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // E.i
    public final ClipDescription b() {
        return this.f125c.getDescription();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // E.i
    public final void c() {
        this.f125c.requestPermission();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // E.i
    public final Uri d() {
        return this.f125c.getLinkUri();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // E.i
    public final Object e() {
        return this.f125c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // E.i
    public final Uri f() {
        return this.f125c.getContentUri();
    }

    public g(Uri uri, ClipDescription clipDescription, Uri uri2) {
        this.f125c = new InputContentInfo(uri, clipDescription, uri2);
    }
}
