package A0;

import java.util.Random;

/* loaded from: classes.dex */
public final class b extends ThreadLocal {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.ThreadLocal
    public final Object initialValue() {
        return new Random();
    }
}
