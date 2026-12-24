package h0;

import android.content.ComponentName;
import android.content.Context;
import android.util.Log;

/* loaded from: classes.dex */
public abstract class m {

    /* renamed from: a, reason: collision with root package name */
    public static final String f1965a = androidx.work.s.f("PackageManagerHelper");

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void a(Context context, Class cls, boolean z2) {
        String str = f1965a;
        try {
            int componentEnabledSetting = context.getPackageManager().getComponentEnabledSetting(new ComponentName(context, cls.getName()));
            boolean z3 = false;
            if (componentEnabledSetting != 0 && componentEnabledSetting == 1) {
                z3 = true;
            }
            if (z2 == z3) {
                androidx.work.s.d().a(str, "Skipping component enablement for ".concat(cls.getName()));
                return;
            }
            context.getPackageManager().setComponentEnabledSetting(new ComponentName(context, cls.getName()), z2 ? 1 : 2, 1);
            androidx.work.s sVarD = androidx.work.s.d();
            StringBuilder sb = new StringBuilder();
            sb.append(cls.getName());
            sb.append(" ");
            sb.append(z2 ? "enabled" : "disabled");
            sVarD.a(str, sb.toString());
        } catch (Exception e2) {
            androidx.work.s sVarD2 = androidx.work.s.d();
            StringBuilder sb2 = new StringBuilder();
            sb2.append(cls.getName());
            sb2.append("could not be ");
            sb2.append(z2 ? "enabled" : "disabled");
            String string = sb2.toString();
            if (sVarD2.f1525a <= 3) {
                Log.d(str, string, e2);
            }
        }
    }
}
