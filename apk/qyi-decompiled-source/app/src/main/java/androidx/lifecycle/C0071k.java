package androidx.lifecycle;

/* renamed from: androidx.lifecycle.k, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0071k {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static EnumC0073m a(EnumC0074n enumC0074n) {
        z0.i.e(enumC0074n, "state");
        int iOrdinal = enumC0074n.ordinal();
        if (iOrdinal == 2) {
            return EnumC0073m.ON_DESTROY;
        }
        if (iOrdinal == 3) {
            return EnumC0073m.ON_STOP;
        }
        if (iOrdinal != 4) {
            return null;
        }
        return EnumC0073m.ON_PAUSE;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static EnumC0073m b(EnumC0074n enumC0074n) {
        z0.i.e(enumC0074n, "state");
        int iOrdinal = enumC0074n.ordinal();
        if (iOrdinal == 1) {
            return EnumC0073m.ON_CREATE;
        }
        if (iOrdinal == 2) {
            return EnumC0073m.ON_START;
        }
        if (iOrdinal != 3) {
            return null;
        }
        return EnumC0073m.ON_RESUME;
    }
}
