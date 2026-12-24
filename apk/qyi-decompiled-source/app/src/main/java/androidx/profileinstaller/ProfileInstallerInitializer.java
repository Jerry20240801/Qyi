package androidx.profileinstaller;

import H.c;
import M.g;
import M.j;
import U.b;
import android.content.Context;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public class ProfileInstallerInitializer implements b {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // U.b
    public final List a() {
        return Collections.emptyList();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // U.b
    public final Object b(Context context) {
        j.a(new g(this, 0, context.getApplicationContext()));
        return new c(6);
    }
}
