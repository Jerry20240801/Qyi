package q;

import android.app.NotificationManager;
import android.content.Context;
import java.util.HashSet;

/* loaded from: classes.dex */
public final class x {

    /* renamed from: c, reason: collision with root package name */
    public static String f2781c;

    /* renamed from: f, reason: collision with root package name */
    public static w f2784f;

    /* renamed from: a, reason: collision with root package name */
    public final NotificationManager f2785a;

    /* renamed from: b, reason: collision with root package name */
    public static final Object f2780b = new Object();

    /* renamed from: d, reason: collision with root package name */
    public static HashSet f2782d = new HashSet();

    /* renamed from: e, reason: collision with root package name */
    public static final Object f2783e = new Object();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public x(Context context) {
        this.f2785a = (NotificationManager) context.getSystemService("notification");
    }
}
