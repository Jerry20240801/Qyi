package i0;

import java.util.concurrent.Executor;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: i0.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC0180j implements Executor {

    /* renamed from: b, reason: collision with root package name */
    public static final EnumC0180j f2094b;

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ EnumC0180j[] f2095c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        EnumC0180j enumC0180j = new EnumC0180j("INSTANCE", 0);
        f2094b = enumC0180j;
        f2095c = new EnumC0180j[]{enumC0180j};
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static EnumC0180j valueOf(String str) {
        return (EnumC0180j) Enum.valueOf(EnumC0180j.class, str);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static EnumC0180j[] values() {
        return (EnumC0180j[]) f2095c.clone();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        runnable.run();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Enum
    public final String toString() {
        return "DirectExecutor";
    }
}
