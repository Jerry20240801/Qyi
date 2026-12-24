package b0;

import android.content.ComponentName;
import android.content.Context;
import androidx.work.impl.background.systemjob.SystemJobService;
import androidx.work.s;
import androidx.work.t;

/* renamed from: b0.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0093a {

    /* renamed from: c, reason: collision with root package name */
    public static final String f1534c = s.f("SystemJobInfoConverter");

    /* renamed from: a, reason: collision with root package name */
    public final ComponentName f1535a;

    /* renamed from: b, reason: collision with root package name */
    public final t f1536b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public C0093a(Context context, t tVar) {
        this.f1536b = tVar;
        this.f1535a = new ComponentName(context.getApplicationContext(), (Class<?>) SystemJobService.class);
    }
}
