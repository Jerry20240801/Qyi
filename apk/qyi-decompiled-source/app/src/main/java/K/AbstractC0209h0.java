package k;

import android.text.StaticLayout;
import android.widget.TextView;

/* renamed from: k.h0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0209h0 {
    public abstract void a(StaticLayout.Builder builder, TextView textView);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public boolean b(TextView textView) {
        return ((Boolean) C0211i0.e(textView, "getHorizontallyScrolling", Boolean.FALSE)).booleanValue();
    }
}
