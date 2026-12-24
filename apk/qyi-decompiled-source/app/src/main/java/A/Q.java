package A;

import android.view.ContentInfo;
import android.view.View;
import java.util.Objects;

/* loaded from: classes.dex */
public abstract class Q {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static String[] a(View view) {
        return view.getReceiveContentMimeTypes();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static C0007h b(View view, C0007h c0007h) {
        ContentInfo contentInfoS = c0007h.f52a.s();
        Objects.requireNonNull(contentInfoS);
        ContentInfo contentInfoE = AbstractC0002c.e(contentInfoS);
        ContentInfo contentInfoPerformReceiveContent = view.performReceiveContent(contentInfoE);
        if (contentInfoPerformReceiveContent == null) {
            return null;
        }
        return contentInfoPerformReceiveContent == contentInfoE ? c0007h : new C0007h(new C0003d(contentInfoPerformReceiveContent));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void c(View view, String[] strArr, InterfaceC0024z interfaceC0024z) {
        if (interfaceC0024z == null) {
            view.setOnReceiveContentListener(strArr, null);
        } else {
            view.setOnReceiveContentListener(strArr, new S(interfaceC0024z));
        }
    }
}
