package androidx.fragment.app;

import android.util.Log;
import java.util.ArrayList;
import java.util.Map;

/* loaded from: classes.dex */
public final class n implements androidx.activity.result.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1258a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ t f1259b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ n(u uVar, int i2) {
        this.f1258a = i2;
        this.f1259b = uVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // androidx.activity.result.b
    public final void a(Object obj) {
        switch (this.f1258a) {
            case 0:
                Map map = (Map) obj;
                ArrayList arrayList = new ArrayList(map.values());
                int[] iArr = new int[arrayList.size()];
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    iArr[i2] = ((Boolean) arrayList.get(i2)).booleanValue() ? 0 : -1;
                }
                t tVar = this.f1259b;
                s sVar = (s) tVar.f1295x.pollFirst();
                if (sVar == null) {
                    Log.w("FragmentManager", "No permissions were requested for " + this);
                    break;
                } else {
                    String str = sVar.f1265a;
                    tVar.f1275c.a();
                    Log.w("FragmentManager", "Permission request result delivered for unknown Fragment " + str);
                    break;
                }
            case 1:
                t tVar2 = this.f1259b;
                s sVar2 = (s) tVar2.f1295x.pollFirst();
                if (sVar2 == null) {
                    Log.w("FragmentManager", "No Activities were started for result for " + this);
                    break;
                } else {
                    String str2 = sVar2.f1265a;
                    tVar2.f1275c.a();
                    Log.w("FragmentManager", "Activity result delivered for unknown Fragment " + str2);
                    break;
                }
            default:
                t tVar3 = this.f1259b;
                s sVar3 = (s) tVar3.f1295x.pollFirst();
                if (sVar3 == null) {
                    Log.w("FragmentManager", "No IntentSenders were started for " + this);
                    break;
                } else {
                    String str3 = sVar3.f1265a;
                    tVar3.f1275c.a();
                    Log.w("FragmentManager", "Intent Sender result delivered for unknown Fragment " + str3);
                    break;
                }
        }
    }
}
