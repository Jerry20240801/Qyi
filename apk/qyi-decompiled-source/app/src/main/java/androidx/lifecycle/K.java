package androidx.lifecycle;

import A.C0003d;
import android.app.Activity;
import android.app.FragmentManager;
import android.os.Build;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;

/* loaded from: classes.dex */
public abstract class K {

    /* renamed from: a, reason: collision with root package name */
    public static final S f1352a = new S();

    /* renamed from: b, reason: collision with root package name */
    public static final S f1353b = new S();

    /* renamed from: c, reason: collision with root package name */
    public static final S f1354c = new S();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void a(Q q2, Q.e eVar, AbstractC0075o abstractC0075o) {
        Object obj;
        z0.i.e(eVar, "registry");
        z0.i.e(abstractC0075o, "lifecycle");
        HashMap map = q2.f1372a;
        if (map == null) {
            obj = null;
        } else {
            synchronized (map) {
                obj = q2.f1372a.get("androidx.lifecycle.savedstate.vm.tag");
            }
        }
        SavedStateHandleController savedStateHandleController = (SavedStateHandleController) obj;
        if (savedStateHandleController == null || savedStateHandleController.f1383d) {
            return;
        }
        savedStateHandleController.c(eVar, abstractC0075o);
        EnumC0074n enumC0074n = ((C0081v) abstractC0075o).f1407c;
        if (enumC0074n == EnumC0074n.f1397c || enumC0074n.compareTo(EnumC0074n.f1399e) >= 0) {
            eVar.d();
        } else {
            abstractC0075o.a(new LegacySavedStateHandleController$tryToAddRecreator$1(eVar, abstractC0075o));
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static I b(Bundle bundle, Bundle bundle2) {
        if (bundle == null) {
            if (bundle2 == null) {
                return new I();
            }
            HashMap map = new HashMap();
            for (String str : bundle2.keySet()) {
                z0.i.d(str, "key");
                map.put(str, bundle2.get(str));
            }
            return new I(map);
        }
        ArrayList parcelableArrayList = bundle.getParcelableArrayList("keys");
        ArrayList parcelableArrayList2 = bundle.getParcelableArrayList("values");
        if (parcelableArrayList == null || parcelableArrayList2 == null || parcelableArrayList.size() != parcelableArrayList2.size()) {
            throw new IllegalStateException("Invalid bundle passed as restored state".toString());
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int size = parcelableArrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            Object obj = parcelableArrayList.get(i2);
            z0.i.c(obj, "null cannot be cast to non-null type kotlin.String");
            linkedHashMap.put((String) obj, parcelableArrayList2.get(i2));
        }
        return new I(linkedHashMap);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final I c(K.c cVar) {
        S s2 = f1352a;
        LinkedHashMap linkedHashMap = cVar.f367a;
        Q.g gVar = (Q.g) linkedHashMap.get(s2);
        if (gVar == null) {
            throw new IllegalArgumentException("CreationExtras must have a value by `SAVED_STATE_REGISTRY_OWNER_KEY`");
        }
        W w2 = (W) linkedHashMap.get(f1353b);
        if (w2 == null) {
            throw new IllegalArgumentException("CreationExtras must have a value by `VIEW_MODEL_STORE_OWNER_KEY`");
        }
        Bundle bundle = (Bundle) linkedHashMap.get(f1354c);
        String str = (String) linkedHashMap.get(S.f1378b);
        if (str == null) {
            throw new IllegalArgumentException("CreationExtras must have a value by `VIEW_MODEL_KEY`");
        }
        Q.d dVarB = gVar.getSavedStateRegistry().b();
        L l2 = dVarB instanceof L ? (L) dVarB : null;
        if (l2 == null) {
            throw new IllegalStateException("enableSavedStateHandles() wasn't called prior to createSavedStateHandle() call");
        }
        LinkedHashMap linkedHashMap2 = e(w2).f1361d;
        I i2 = (I) linkedHashMap2.get(str);
        if (i2 != null) {
            return i2;
        }
        Class[] clsArr = I.f1345f;
        l2.b();
        Bundle bundle2 = l2.f1357c;
        Bundle bundle3 = bundle2 != null ? bundle2.getBundle(str) : null;
        Bundle bundle4 = l2.f1357c;
        if (bundle4 != null) {
            bundle4.remove(str);
        }
        Bundle bundle5 = l2.f1357c;
        if (bundle5 != null && bundle5.isEmpty()) {
            l2.f1357c = null;
        }
        I iB = b(bundle3, bundle);
        linkedHashMap2.put(str, iB);
        return iB;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: android.app.Activity */
    /* JADX WARN: Multi-variable type inference failed */
    public static void d(Activity activity, EnumC0073m enumC0073m) {
        z0.i.e(activity, "activity");
        z0.i.e(enumC0073m, "event");
        if (activity instanceof InterfaceC0079t) {
            AbstractC0075o lifecycle = ((InterfaceC0079t) activity).getLifecycle();
            if (lifecycle instanceof C0081v) {
                ((C0081v) lifecycle).e(enumC0073m);
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final M e(W w2) {
        z0.i.e(w2, "<this>");
        ArrayList arrayList = new ArrayList();
        z0.o.f2931a.getClass();
        Class clsA = new z0.e(M.class).a();
        z0.i.c(clsA, "null cannot be cast to non-null type java.lang.Class<T of kotlin.jvm.JvmClassMappingKt.<get-java>>");
        arrayList.add(new K.d(clsA));
        K.d[] dVarArr = (K.d[]) arrayList.toArray(new K.d[0]);
        return (M) new E.h(w2.getViewModelStore(), (U) new C0003d((K.d[]) Arrays.copyOf(dVarArr, dVarArr.length)), w2 instanceof InterfaceC0069i ? ((InterfaceC0069i) w2).getDefaultViewModelCreationExtras() : K.a.f366b).h("androidx.lifecycle.internal.SavedStateHandlesVM", M.class);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void f(Activity activity) {
        z0.i.e(activity, "activity");
        if (Build.VERSION.SDK_INT >= 29) {
            G.Companion.getClass();
            activity.registerActivityLifecycleCallbacks(new G());
        }
        FragmentManager fragmentManager = activity.getFragmentManager();
        if (fragmentManager.findFragmentByTag("androidx.lifecycle.LifecycleDispatcher.report_fragment_tag") == null) {
            fragmentManager.beginTransaction().add(new H(), "androidx.lifecycle.LifecycleDispatcher.report_fragment_tag").commit();
            fragmentManager.executePendingTransactions();
        }
    }
}
