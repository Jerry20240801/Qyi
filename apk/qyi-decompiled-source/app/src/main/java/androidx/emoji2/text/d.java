package androidx.emoji2.text;

import android.text.TextPaint;

/* loaded from: classes.dex */
public final class d implements g {

    /* renamed from: b, reason: collision with root package name */
    public static final ThreadLocal f1152b = new ThreadLocal();

    /* renamed from: a, reason: collision with root package name */
    public final TextPaint f1153a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public d() {
        TextPaint textPaint = new TextPaint();
        this.f1153a = textPaint;
        textPaint.setTextSize(10.0f);
    }
}
