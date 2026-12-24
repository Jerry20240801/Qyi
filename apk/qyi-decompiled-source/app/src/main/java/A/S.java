package A;

import android.view.ContentInfo;
import android.view.OnReceiveContentListener;
import android.view.View;
import java.util.Objects;

/* loaded from: classes.dex */
public final class S implements OnReceiveContentListener {

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC0024z f15a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public S(InterfaceC0024z interfaceC0024z) {
        this.f15a = interfaceC0024z;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final ContentInfo onReceiveContent(View view, ContentInfo contentInfo) {
        C0007h c0007h = new C0007h(new C0003d(contentInfo));
        C0007h c0007hA = ((F.t) this.f15a).a(view, c0007h);
        if (c0007hA == null) {
            return null;
        }
        if (c0007hA == c0007h) {
            return contentInfo;
        }
        ContentInfo contentInfoS = c0007hA.f52a.s();
        Objects.requireNonNull(contentInfoS);
        return AbstractC0002c.e(contentInfoS);
    }
}
