package k;

import android.text.StaticLayout;
import android.widget.TextView;

/* renamed from: k.g0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0207g0 extends C0205f0 {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // k.C0205f0, k.AbstractC0209h0
    public void a(StaticLayout.Builder builder, TextView textView) {
        builder.setTextDirection(textView.getTextDirectionHeuristic());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // k.AbstractC0209h0
    public boolean b(TextView textView) {
        return textView.isHorizontallyScrollable();
    }
}
