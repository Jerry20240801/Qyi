package androidx.emoji2.text;

import android.os.Trace;

/* loaded from: classes.dex */
public final class m implements Runnable {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Runnable
    public final void run() {
        try {
            int i2 = w.h.f2881a;
            Trace.beginSection("EmojiCompat.EmojiCompatInitializer.run");
            if (k.f1162k != null) {
                k.a().c();
            }
            Trace.endSection();
        } catch (Throwable th) {
            int i3 = w.h.f2881a;
            Trace.endSection();
            throw th;
        }
    }
}
