package androidx.fragment.app;

import android.os.Bundle;
import android.util.Log;
import androidx.lifecycle.EnumC0073m;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* loaded from: classes.dex */
public final /* synthetic */ class e implements Q.d {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1241a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1242b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ e(int i2, Object obj) {
        this.f1241a = i2;
        this.f1242b = obj;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // Q.d
    public final Bundle a() {
        ArrayList arrayList;
        C0059b[] c0059bArr;
        int size;
        switch (this.f1241a) {
            case 0:
                i iVar = (i) this.f1242b;
                iVar.markFragmentsCreated();
                iVar.mFragmentLifecycleRegistry.e(EnumC0073m.ON_STOP);
                return new Bundle();
            default:
                t tVar = (t) this.f1242b;
                tVar.getClass();
                Bundle bundle = new Bundle();
                Iterator it = tVar.b().iterator();
                while (it.hasNext()) {
                    ((C) it.next()).getClass();
                }
                Iterator it2 = tVar.b().iterator();
                if (it2.hasNext()) {
                    ((C) it2.next()).a();
                    throw null;
                }
                tVar.f(true);
                tVar.f1296y = true;
                tVar.f1271E.getClass();
                y yVar = tVar.f1275c;
                yVar.getClass();
                HashMap map = yVar.f1322b;
                ArrayList arrayList2 = new ArrayList(map.size());
                Iterator it3 = map.values().iterator();
                while (it3.hasNext()) {
                    I0.a.d(it3.next());
                }
                y yVar2 = tVar.f1275c;
                yVar2.getClass();
                ArrayList arrayList3 = new ArrayList(yVar2.f1323c.values());
                if (!arrayList3.isEmpty()) {
                    y yVar3 = tVar.f1275c;
                    synchronized (yVar3.f1321a) {
                        try {
                            if (yVar3.f1321a.isEmpty()) {
                                arrayList = null;
                            } else {
                                arrayList = new ArrayList(yVar3.f1321a.size());
                                Iterator it4 = yVar3.f1321a.iterator();
                                if (it4.hasNext()) {
                                    I0.a.d(it4.next());
                                    throw null;
                                }
                            }
                        } finally {
                        }
                    }
                    ArrayList arrayList4 = tVar.f1276d;
                    if (arrayList4 == null || (size = arrayList4.size()) <= 0) {
                        c0059bArr = null;
                    } else {
                        c0059bArr = new C0059b[size];
                        for (int i2 = 0; i2 < size; i2++) {
                            c0059bArr[i2] = new C0059b((C0058a) tVar.f1276d.get(i2));
                            if (Log.isLoggable("FragmentManager", 2)) {
                                Log.v("FragmentManager", "saveAllState: adding back stack #" + i2 + ": " + tVar.f1276d.get(i2));
                            }
                        }
                    }
                    v vVar = new v();
                    vVar.f1302e = null;
                    ArrayList arrayList5 = new ArrayList();
                    vVar.f1303f = arrayList5;
                    ArrayList arrayList6 = new ArrayList();
                    vVar.f1304g = arrayList6;
                    vVar.f1298a = arrayList2;
                    vVar.f1299b = arrayList;
                    vVar.f1300c = c0059bArr;
                    vVar.f1301d = tVar.h.get();
                    arrayList5.addAll(tVar.f1280i.keySet());
                    arrayList6.addAll(tVar.f1280i.values());
                    vVar.h = new ArrayList(tVar.f1295x);
                    bundle.putParcelable("state", vVar);
                    for (String str : tVar.f1281j.keySet()) {
                        bundle.putBundle("result_" + str, (Bundle) tVar.f1281j.get(str));
                    }
                    Iterator it5 = arrayList3.iterator();
                    while (it5.hasNext()) {
                        x xVar = (x) it5.next();
                        Bundle bundle2 = new Bundle();
                        bundle2.putParcelable("state", xVar);
                        bundle.putBundle("fragment_" + xVar.f1310b, bundle2);
                    }
                } else if (Log.isLoggable("FragmentManager", 2)) {
                    Log.v("FragmentManager", "saveAllState: no fragments!");
                }
                return bundle;
        }
    }
}
