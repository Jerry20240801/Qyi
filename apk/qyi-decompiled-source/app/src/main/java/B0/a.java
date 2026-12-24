package B0;

import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;
import z0.i;

/* loaded from: classes.dex */
public final class a extends A0.a {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // A0.a
    public final Random a() {
        ThreadLocalRandom threadLocalRandomCurrent = ThreadLocalRandom.current();
        i.d(threadLocalRandomCurrent, "current(...)");
        return threadLocalRandomCurrent;
    }
}
