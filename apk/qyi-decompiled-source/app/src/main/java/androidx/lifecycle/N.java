package androidx.lifecycle;

import android.app.Application;
import android.os.Bundle;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.util.LinkedHashMap;

/* loaded from: classes.dex */
public final class N implements U {

    /* renamed from: a, reason: collision with root package name */
    public final Application f1362a;

    /* renamed from: b, reason: collision with root package name */
    public final T f1363b;

    /* renamed from: c, reason: collision with root package name */
    public final Bundle f1364c;

    /* renamed from: d, reason: collision with root package name */
    public final AbstractC0075o f1365d;

    /* renamed from: e, reason: collision with root package name */
    public final Q.e f1366e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public N(Application application, Q.g gVar, Bundle bundle) {
        T t2;
        z0.i.e(gVar, "owner");
        this.f1366e = gVar.getSavedStateRegistry();
        this.f1365d = gVar.getLifecycle();
        this.f1364c = bundle;
        this.f1362a = application;
        if (application != null) {
            if (T.f1384e == null) {
                T.f1384e = new T(application);
            }
            t2 = T.f1384e;
            z0.i.b(t2);
        } else {
            t2 = new T(null);
        }
        this.f1363b = t2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r1v3, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    public final Q a(String str, Class cls) throws NoSuchMethodException, IOException, SecurityException {
        Object obj;
        Application application;
        AbstractC0075o abstractC0075o = this.f1365d;
        if (abstractC0075o == null) {
            throw new UnsupportedOperationException("SavedStateViewModelFactory constructed with empty constructor supports only calls to create(modelClass: Class<T>, extras: CreationExtras).");
        }
        boolean zIsAssignableFrom = AbstractC0061a.class.isAssignableFrom(cls);
        Constructor constructorA = (!zIsAssignableFrom || this.f1362a == null) ? O.a(cls, O.f1368b) : O.a(cls, O.f1367a);
        if (constructorA == null) {
            if (this.f1362a != null) {
                return this.f1363b.h(cls);
            }
            if (S.f1379c == null) {
                S.f1379c = new S();
            }
            S s2 = S.f1379c;
            z0.i.b(s2);
            return s2.h(cls);
        }
        Q.e eVar = this.f1366e;
        z0.i.b(eVar);
        Bundle bundle = this.f1364c;
        Bundle bundleA = eVar.a(str);
        Class[] clsArr = I.f1345f;
        I iB = K.b(bundleA, bundle);
        SavedStateHandleController savedStateHandleController = new SavedStateHandleController(str, iB);
        savedStateHandleController.c(eVar, abstractC0075o);
        EnumC0074n enumC0074n = ((C0081v) abstractC0075o).f1407c;
        if (enumC0074n == EnumC0074n.f1397c || enumC0074n.compareTo(EnumC0074n.f1399e) >= 0) {
            eVar.d();
        } else {
            abstractC0075o.a(new LegacySavedStateHandleController$tryToAddRecreator$1(eVar, abstractC0075o));
        }
        Q qB = (!zIsAssignableFrom || (application = this.f1362a) == null) ? O.b(cls, constructorA, iB) : O.b(cls, constructorA, application, iB);
        synchronized (qB.f1372a) {
            try {
                obj = qB.f1372a.get("androidx.lifecycle.savedstate.vm.tag");
                if (obj == 0) {
                    qB.f1372a.put("androidx.lifecycle.savedstate.vm.tag", savedStateHandleController);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (obj != 0) {
            savedStateHandleController = obj;
        }
        if (qB.f1374c) {
            Q.a(savedStateHandleController);
        }
        return qB;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // androidx.lifecycle.U
    public final Q h(Class cls) {
        String canonicalName = cls.getCanonicalName();
        if (canonicalName != null) {
            return a(canonicalName, cls);
        }
        throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // androidx.lifecycle.U
    public final Q o(Class cls, K.c cVar) {
        S s2 = S.f1378b;
        LinkedHashMap linkedHashMap = cVar.f367a;
        String str = (String) linkedHashMap.get(s2);
        if (str == null) {
            throw new IllegalStateException("VIEW_MODEL_KEY must always be provided by ViewModelProvider");
        }
        if (linkedHashMap.get(K.f1352a) == null || linkedHashMap.get(K.f1353b) == null) {
            if (this.f1365d != null) {
                return a(str, cls);
            }
            throw new IllegalStateException("SAVED_STATE_REGISTRY_OWNER_KEY andVIEW_MODEL_STORE_OWNER_KEY must be provided in the creation extras tosuccessfully create a ViewModel.");
        }
        Application application = (Application) linkedHashMap.get(S.f1377a);
        boolean zIsAssignableFrom = AbstractC0061a.class.isAssignableFrom(cls);
        Constructor constructorA = (!zIsAssignableFrom || application == null) ? O.a(cls, O.f1368b) : O.a(cls, O.f1367a);
        return constructorA == null ? this.f1363b.o(cls, cVar) : (!zIsAssignableFrom || application == null) ? O.b(cls, constructorA, K.c(cVar)) : O.b(cls, constructorA, application, K.c(cVar));
    }
}
