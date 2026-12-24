package androidx.lifecycle;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: androidx.lifecycle.n, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC0074n {

    /* renamed from: b, reason: collision with root package name */
    public static final EnumC0074n f1396b;

    /* renamed from: c, reason: collision with root package name */
    public static final EnumC0074n f1397c;

    /* renamed from: d, reason: collision with root package name */
    public static final EnumC0074n f1398d;

    /* renamed from: e, reason: collision with root package name */
    public static final EnumC0074n f1399e;

    /* renamed from: f, reason: collision with root package name */
    public static final EnumC0074n f1400f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ EnumC0074n[] f1401g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        EnumC0074n enumC0074n = new EnumC0074n("DESTROYED", 0);
        f1396b = enumC0074n;
        EnumC0074n enumC0074n2 = new EnumC0074n("INITIALIZED", 1);
        f1397c = enumC0074n2;
        EnumC0074n enumC0074n3 = new EnumC0074n("CREATED", 2);
        f1398d = enumC0074n3;
        EnumC0074n enumC0074n4 = new EnumC0074n("STARTED", 3);
        f1399e = enumC0074n4;
        EnumC0074n enumC0074n5 = new EnumC0074n("RESUMED", 4);
        f1400f = enumC0074n5;
        f1401g = new EnumC0074n[]{enumC0074n, enumC0074n2, enumC0074n3, enumC0074n4, enumC0074n5};
    }

    public static EnumC0074n valueOf(String str) {
        return (EnumC0074n) Enum.valueOf(EnumC0074n.class, str);
    }

    public static EnumC0074n[] values() {
        return (EnumC0074n[]) f1401g.clone();
    }
}
