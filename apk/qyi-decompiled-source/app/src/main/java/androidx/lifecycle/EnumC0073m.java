package androidx.lifecycle;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: androidx.lifecycle.m, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC0073m {
    private static final /* synthetic */ EnumC0073m[] $VALUES;
    public static final C0071k Companion;
    public static final EnumC0073m ON_ANY;
    public static final EnumC0073m ON_CREATE;
    public static final EnumC0073m ON_DESTROY;
    public static final EnumC0073m ON_PAUSE;
    public static final EnumC0073m ON_RESUME;
    public static final EnumC0073m ON_START;
    public static final EnumC0073m ON_STOP;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        EnumC0073m enumC0073m = new EnumC0073m("ON_CREATE", 0);
        ON_CREATE = enumC0073m;
        EnumC0073m enumC0073m2 = new EnumC0073m("ON_START", 1);
        ON_START = enumC0073m2;
        EnumC0073m enumC0073m3 = new EnumC0073m("ON_RESUME", 2);
        ON_RESUME = enumC0073m3;
        EnumC0073m enumC0073m4 = new EnumC0073m("ON_PAUSE", 3);
        ON_PAUSE = enumC0073m4;
        EnumC0073m enumC0073m5 = new EnumC0073m("ON_STOP", 4);
        ON_STOP = enumC0073m5;
        EnumC0073m enumC0073m6 = new EnumC0073m("ON_DESTROY", 5);
        ON_DESTROY = enumC0073m6;
        EnumC0073m enumC0073m7 = new EnumC0073m("ON_ANY", 6);
        ON_ANY = enumC0073m7;
        $VALUES = new EnumC0073m[]{enumC0073m, enumC0073m2, enumC0073m3, enumC0073m4, enumC0073m5, enumC0073m6, enumC0073m7};
        Companion = new C0071k();
    }

    public static EnumC0073m valueOf(String str) {
        return (EnumC0073m) Enum.valueOf(EnumC0073m.class, str);
    }

    public static EnumC0073m[] values() {
        return (EnumC0073m[]) $VALUES.clone();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final EnumC0074n a() {
        switch (AbstractC0072l.f1395a[ordinal()]) {
            case 1:
            case 2:
                return EnumC0074n.f1398d;
            case 3:
            case 4:
                return EnumC0074n.f1399e;
            case 5:
                return EnumC0074n.f1400f;
            case 6:
                return EnumC0074n.f1396b;
            default:
                throw new IllegalArgumentException(this + " has no target state");
        }
    }
}
