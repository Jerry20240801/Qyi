package s;

import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;

/* loaded from: classes.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    public final ColorStateList f2823a;

    /* renamed from: b, reason: collision with root package name */
    public final Configuration f2824b;

    /* renamed from: c, reason: collision with root package name */
    public final int f2825c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public j(ColorStateList colorStateList, Configuration configuration, Resources.Theme theme) {
        this.f2823a = colorStateList;
        this.f2824b = configuration;
        this.f2825c = theme == null ? 0 : theme.hashCode();
    }
}
