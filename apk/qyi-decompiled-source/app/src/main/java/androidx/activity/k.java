package androidx.activity;

import A.C0016q;
import A.InterfaceC0013n;
import A.InterfaceC0018t;
import android.annotation.SuppressLint;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.os.Trace;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.Window;
import android.window.OnBackInvokedDispatcher;
import androidx.fragment.app.t;
import androidx.lifecycle.AbstractC0075o;
import androidx.lifecycle.C0071k;
import androidx.lifecycle.C0081v;
import androidx.lifecycle.EnumC0073m;
import androidx.lifecycle.EnumC0074n;
import androidx.lifecycle.H;
import androidx.lifecycle.InterfaceC0069i;
import androidx.lifecycle.InterfaceC0079t;
import androidx.lifecycle.K;
import androidx.lifecycle.L;
import androidx.lifecycle.N;
import androidx.lifecycle.S;
import androidx.lifecycle.SavedStateHandleAttacher;
import androidx.lifecycle.U;
import androidx.lifecycle.V;
import androidx.lifecycle.W;
import androidx.work.C;
import c.C0094a;
import com.qyi.app.R;
import d.AbstractC0102a;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Random;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import q.C0284A;
import q.y;
import q.z;
import z.InterfaceC0319a;

/* loaded from: classes.dex */
public abstract class k extends q.j implements W, InterfaceC0069i, Q.g, androidx.activity.result.h, r.f, r.g, y, z, InterfaceC0013n {
    private static final String ACTIVITY_RESULT_TAG = "android:support:activity-result";
    private final androidx.activity.result.g mActivityResultRegistry;
    private int mContentLayoutId;
    private U mDefaultFactory;
    private boolean mDispatchingOnMultiWindowModeChanged;
    private boolean mDispatchingOnPictureInPictureModeChanged;
    final l mFullyDrawnReporter;
    private final A.r mMenuHostHelper;
    private final AtomicInteger mNextLocalRequestCode;
    private final r mOnBackPressedDispatcher;
    private final CopyOnWriteArrayList<InterfaceC0319a> mOnConfigurationChangedListeners;
    private final CopyOnWriteArrayList<InterfaceC0319a> mOnMultiWindowModeChangedListeners;
    private final CopyOnWriteArrayList<InterfaceC0319a> mOnNewIntentListeners;
    private final CopyOnWriteArrayList<InterfaceC0319a> mOnPictureInPictureModeChangedListeners;
    private final CopyOnWriteArrayList<InterfaceC0319a> mOnTrimMemoryListeners;
    private final i mReportFullyDrawnExecutor;
    final Q.f mSavedStateRegistryController;
    private V mViewModelStore;
    final C0094a mContextAwareHelper = new C0094a();
    private final C0081v mLifecycleRegistry = new C0081v(this);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Type inference failed for: r4v1, types: [androidx.activity.c] */
    public k() {
        final androidx.fragment.app.i iVar = (androidx.fragment.app.i) this;
        this.mMenuHostHelper = new A.r(new b(0, iVar));
        Q.f fVar = new Q.f(this);
        this.mSavedStateRegistryController = fVar;
        this.mOnBackPressedDispatcher = new r(new F.b(2, iVar));
        j jVar = new j(iVar);
        this.mReportFullyDrawnExecutor = jVar;
        this.mFullyDrawnReporter = new l(jVar, new y0.a() { // from class: androidx.activity.c
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // y0.a
            public final Object invoke() {
                iVar.reportFullyDrawn();
                return null;
            }
        });
        this.mNextLocalRequestCode = new AtomicInteger();
        this.mActivityResultRegistry = new f(iVar);
        this.mOnConfigurationChangedListeners = new CopyOnWriteArrayList<>();
        this.mOnTrimMemoryListeners = new CopyOnWriteArrayList<>();
        this.mOnNewIntentListeners = new CopyOnWriteArrayList<>();
        this.mOnMultiWindowModeChangedListeners = new CopyOnWriteArrayList<>();
        this.mOnPictureInPictureModeChangedListeners = new CopyOnWriteArrayList<>();
        this.mDispatchingOnMultiWindowModeChanged = false;
        this.mDispatchingOnPictureInPictureModeChanged = false;
        if (getLifecycle() == null) {
            throw new IllegalStateException("getLifecycle() returned null in ComponentActivity's constructor. Please make sure you are lazily constructing your Lifecycle in the first call to getLifecycle() rather than relying on field initialization.");
        }
        getLifecycle().a(new androidx.lifecycle.r() { // from class: androidx.activity.ComponentActivity$3
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // androidx.lifecycle.r
            public final void b(InterfaceC0079t interfaceC0079t, EnumC0073m enumC0073m) {
                if (enumC0073m == EnumC0073m.ON_STOP) {
                    Window window = iVar.getWindow();
                    View viewPeekDecorView = window != null ? window.peekDecorView() : null;
                    if (viewPeekDecorView != null) {
                        viewPeekDecorView.cancelPendingInputEvents();
                    }
                }
            }
        });
        getLifecycle().a(new androidx.lifecycle.r() { // from class: androidx.activity.ComponentActivity$4
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // androidx.lifecycle.r
            public final void b(InterfaceC0079t interfaceC0079t, EnumC0073m enumC0073m) {
                if (enumC0073m == EnumC0073m.ON_DESTROY) {
                    iVar.mContextAwareHelper.f1544b = null;
                    if (iVar.isChangingConfigurations()) {
                        return;
                    }
                    iVar.getViewModelStore().a();
                }
            }
        });
        getLifecycle().a(new androidx.lifecycle.r() { // from class: androidx.activity.ComponentActivity$5
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // androidx.lifecycle.r
            public final void b(InterfaceC0079t interfaceC0079t, EnumC0073m enumC0073m) {
                k kVar = iVar;
                kVar.ensureViewModelStore();
                kVar.getLifecycle().b(this);
            }
        });
        fVar.a();
        EnumC0074n enumC0074n = ((C0081v) getLifecycle()).f1407c;
        if (enumC0074n != EnumC0074n.f1397c && enumC0074n != EnumC0074n.f1398d) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        if (getSavedStateRegistry().b() == null) {
            L l2 = new L(getSavedStateRegistry(), iVar);
            getSavedStateRegistry().c("androidx.lifecycle.internal.SavedStateHandlesProvider", l2);
            getLifecycle().a(new SavedStateHandleAttacher(l2));
        }
        getSavedStateRegistry().c(ACTIVITY_RESULT_TAG, new d(0, iVar));
        addOnContextAvailableListener(new c.b() { // from class: androidx.activity.e
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // c.b
            public final void a(Context context) {
                k.a(iVar);
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void a(k kVar) {
        Bundle bundleA = kVar.getSavedStateRegistry().a(ACTIVITY_RESULT_TAG);
        if (bundleA != null) {
            androidx.activity.result.g gVar = kVar.mActivityResultRegistry;
            gVar.getClass();
            ArrayList<Integer> integerArrayList = bundleA.getIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS");
            ArrayList<String> stringArrayList = bundleA.getStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS");
            if (stringArrayList == null || integerArrayList == null) {
                return;
            }
            gVar.f928e = bundleA.getStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS");
            gVar.f924a = (Random) bundleA.getSerializable("KEY_COMPONENT_ACTIVITY_RANDOM_OBJECT");
            Bundle bundle = bundleA.getBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT");
            Bundle bundle2 = gVar.h;
            bundle2.putAll(bundle);
            for (int i2 = 0; i2 < stringArrayList.size(); i2++) {
                String str = stringArrayList.get(i2);
                HashMap map = gVar.f926c;
                boolean zContainsKey = map.containsKey(str);
                HashMap map2 = gVar.f925b;
                if (zContainsKey) {
                    Integer num = (Integer) map.remove(str);
                    if (!bundle2.containsKey(str)) {
                        map2.remove(num);
                    }
                }
                Integer num2 = integerArrayList.get(i2);
                num2.intValue();
                String str2 = stringArrayList.get(i2);
                map2.put(num2, str2);
                map.put(str2, num2);
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static Bundle b(androidx.fragment.app.i iVar) {
        Bundle bundle = new Bundle();
        androidx.activity.result.g gVar = ((k) iVar).mActivityResultRegistry;
        gVar.getClass();
        HashMap map = gVar.f926c;
        bundle.putIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS", new ArrayList<>(map.values()));
        bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS", new ArrayList<>(map.keySet()));
        bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS", new ArrayList<>(gVar.f928e));
        bundle.putBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT", (Bundle) gVar.h.clone());
        bundle.putSerializable("KEY_COMPONENT_ACTIVITY_RANDOM_OBJECT", gVar.f924a);
        return bundle;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void addMenuProvider(InterfaceC0018t interfaceC0018t) {
        A.r rVar = this.mMenuHostHelper;
        rVar.f83b.add(interfaceC0018t);
        rVar.f82a.run();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void addOnConfigurationChangedListener(InterfaceC0319a interfaceC0319a) {
        this.mOnConfigurationChangedListeners.add(interfaceC0319a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void addOnContextAvailableListener(c.b bVar) {
        C0094a c0094a = this.mContextAwareHelper;
        c0094a.getClass();
        z0.i.e(bVar, "listener");
        Context context = c0094a.f1544b;
        if (context != null) {
            bVar.a(context);
        }
        c0094a.f1543a.add(bVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void addOnMultiWindowModeChangedListener(InterfaceC0319a interfaceC0319a) {
        this.mOnMultiWindowModeChangedListeners.add(interfaceC0319a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void addOnNewIntentListener(InterfaceC0319a interfaceC0319a) {
        this.mOnNewIntentListeners.add(interfaceC0319a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void addOnPictureInPictureModeChangedListener(InterfaceC0319a interfaceC0319a) {
        this.mOnPictureInPictureModeChangedListeners.add(interfaceC0319a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void addOnTrimMemoryListener(InterfaceC0319a interfaceC0319a) {
        this.mOnTrimMemoryListeners.add(interfaceC0319a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void ensureViewModelStore() {
        if (this.mViewModelStore == null) {
            h hVar = (h) getLastNonConfigurationInstance();
            if (hVar != null) {
                this.mViewModelStore = hVar.f889b;
            }
            if (this.mViewModelStore == null) {
                this.mViewModelStore = new V();
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final androidx.activity.result.g getActivityResultRegistry() {
        return this.mActivityResultRegistry;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // androidx.lifecycle.InterfaceC0069i
    public K.b getDefaultViewModelCreationExtras() {
        K.c cVar = new K.c(K.a.f366b);
        Application application = getApplication();
        LinkedHashMap linkedHashMap = cVar.f367a;
        if (application != null) {
            linkedHashMap.put(S.f1377a, getApplication());
        }
        linkedHashMap.put(K.f1352a, this);
        linkedHashMap.put(K.f1353b, this);
        if (getIntent() != null && getIntent().getExtras() != null) {
            linkedHashMap.put(K.f1354c, getIntent().getExtras());
        }
        return cVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public U getDefaultViewModelProviderFactory() {
        if (this.mDefaultFactory == null) {
            this.mDefaultFactory = new N(getApplication(), this, getIntent() != null ? getIntent().getExtras() : null);
        }
        return this.mDefaultFactory;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public l getFullyDrawnReporter() {
        return this.mFullyDrawnReporter;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Deprecated
    public Object getLastCustomNonConfigurationInstance() {
        h hVar = (h) getLastNonConfigurationInstance();
        if (hVar != null) {
            return hVar.f888a;
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // androidx.lifecycle.InterfaceC0079t
    public AbstractC0075o getLifecycle() {
        return this.mLifecycleRegistry;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final r getOnBackPressedDispatcher() {
        return this.mOnBackPressedDispatcher;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // Q.g
    public final Q.e getSavedStateRegistry() {
        return this.mSavedStateRegistryController.f639b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // androidx.lifecycle.W
    public V getViewModelStore() {
        if (getApplication() == null) {
            throw new IllegalStateException("Your activity is not yet attached to the Application instance. You can't request ViewModel before onCreate call.");
        }
        ensureViewModelStore();
        return this.mViewModelStore;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void invalidateMenu() {
        invalidateOptionsMenu();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.app.Activity
    public void onActivityResult(int i2, int i3, Intent intent) {
        if (this.mActivityResultRegistry.a(i2, i3, intent)) {
            return;
        }
        super.onActivityResult(i2, i3, intent);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.app.Activity
    public void onBackPressed() {
        this.mOnBackPressedDispatcher.b();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        Iterator<InterfaceC0319a> it = this.mOnConfigurationChangedListeners.iterator();
        while (it.hasNext()) {
            it.next().a(configuration);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0060  */
    @Override // q.j, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onCreate(Bundle bundle) {
        this.mSavedStateRegistryController.b(bundle);
        C0094a c0094a = this.mContextAwareHelper;
        c0094a.getClass();
        c0094a.f1544b = this;
        Iterator it = c0094a.f1543a.iterator();
        while (it.hasNext()) {
            ((c.b) it.next()).a(this);
        }
        super.onCreate(bundle);
        int i2 = H.f1343b;
        K.f(this);
        int i3 = w.b.f2876a;
        int i4 = Build.VERSION.SDK_INT;
        if (i4 >= 33) {
            r rVar = this.mOnBackPressedDispatcher;
            OnBackInvokedDispatcher onBackInvokedDispatcherA = g.a(this);
            rVar.getClass();
            z0.i.e(onBackInvokedDispatcherA, "invoker");
            rVar.f908e = onBackInvokedDispatcherA;
            rVar.c();
        } else if (i4 >= 32) {
            String str = Build.VERSION.CODENAME;
            z0.i.d(str, "CODENAME");
            if (!"REL".equals(str)) {
                Locale locale = Locale.ROOT;
                String upperCase = str.toUpperCase(locale);
                z0.i.d(upperCase, "this as java.lang.String).toUpperCase(Locale.ROOT)");
                String upperCase2 = "Tiramisu".toUpperCase(locale);
                z0.i.d(upperCase2, "this as java.lang.String).toUpperCase(Locale.ROOT)");
                if (upperCase.compareTo(upperCase2) >= 0) {
                }
            }
        }
        int i5 = this.mContentLayoutId;
        if (i5 != 0) {
            setContentView(i5);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onCreatePanelMenu(int i2, Menu menu) {
        if (i2 != 0) {
            return true;
        }
        super.onCreatePanelMenu(i2, menu);
        A.r rVar = this.mMenuHostHelper;
        getMenuInflater();
        rVar.a();
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onMenuItemSelected(int i2, MenuItem menuItem) {
        if (super.onMenuItemSelected(i2, menuItem)) {
            return true;
        }
        if (i2 == 0) {
            this.mMenuHostHelper.b();
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.app.Activity
    public void onMultiWindowModeChanged(boolean z2) {
        if (this.mDispatchingOnMultiWindowModeChanged) {
            return;
        }
        Iterator<InterfaceC0319a> it = this.mOnMultiWindowModeChangedListeners.iterator();
        while (it.hasNext()) {
            it.next().a(new q.k(z2));
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.app.Activity
    public void onNewIntent(@SuppressLint({"UnknownNullness", "MissingNullability"}) Intent intent) {
        super.onNewIntent(intent);
        Iterator<InterfaceC0319a> it = this.mOnNewIntentListeners.iterator();
        while (it.hasNext()) {
            it.next().a(intent);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.app.Activity, android.view.Window.Callback
    public void onPanelClosed(int i2, Menu menu) {
        Iterator it = this.mMenuHostHelper.f83b.iterator();
        while (it.hasNext()) {
            t tVar = ((androidx.fragment.app.p) ((InterfaceC0018t) it.next())).f1261a;
            if (tVar.f1288q >= 1) {
                Iterator it2 = tVar.f1275c.c().iterator();
                while (it2.hasNext()) {
                    I0.a.d(it2.next());
                }
            }
        }
        super.onPanelClosed(i2, menu);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.app.Activity
    public void onPictureInPictureModeChanged(boolean z2) {
        if (this.mDispatchingOnPictureInPictureModeChanged) {
            return;
        }
        Iterator<InterfaceC0319a> it = this.mOnPictureInPictureModeChangedListeners.iterator();
        while (it.hasNext()) {
            it.next().a(new C0284A(z2));
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onPreparePanel(int i2, View view, Menu menu) {
        if (i2 != 0) {
            return true;
        }
        super.onPreparePanel(i2, view, menu);
        this.mMenuHostHelper.c();
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.app.Activity
    public void onRequestPermissionsResult(int i2, String[] strArr, int[] iArr) {
        if (this.mActivityResultRegistry.a(i2, -1, new Intent().putExtra("androidx.activity.result.contract.extra.PERMISSIONS", strArr).putExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS", iArr))) {
            return;
        }
        super.onRequestPermissionsResult(i2, strArr, iArr);
    }

    @Deprecated
    public Object onRetainCustomNonConfigurationInstance() {
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.app.Activity
    public final Object onRetainNonConfigurationInstance() {
        h hVar;
        Object objOnRetainCustomNonConfigurationInstance = onRetainCustomNonConfigurationInstance();
        V v2 = this.mViewModelStore;
        if (v2 == null && (hVar = (h) getLastNonConfigurationInstance()) != null) {
            v2 = hVar.f889b;
        }
        if (v2 == null && objOnRetainCustomNonConfigurationInstance == null) {
            return null;
        }
        h hVar2 = new h();
        hVar2.f888a = objOnRetainCustomNonConfigurationInstance;
        hVar2.f889b = v2;
        return hVar2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // q.j, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        AbstractC0075o lifecycle = getLifecycle();
        if (lifecycle instanceof C0081v) {
            C0081v c0081v = (C0081v) lifecycle;
            EnumC0074n enumC0074n = EnumC0074n.f1398d;
            c0081v.d("setCurrentState");
            c0081v.f(enumC0074n);
        }
        super.onSaveInstanceState(bundle);
        this.mSavedStateRegistryController.c(bundle);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.app.Activity, android.content.ComponentCallbacks2
    public void onTrimMemory(int i2) {
        super.onTrimMemory(i2);
        Iterator<InterfaceC0319a> it = this.mOnTrimMemoryListeners.iterator();
        while (it.hasNext()) {
            it.next().a(Integer.valueOf(i2));
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public Context peekAvailableContext() {
        return this.mContextAwareHelper.f1544b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final <I, O> androidx.activity.result.c registerForActivityResult(AbstractC0102a abstractC0102a, androidx.activity.result.g gVar, androidx.activity.result.b bVar) {
        return gVar.c("activity_rq#" + this.mNextLocalRequestCode.getAndIncrement(), this, abstractC0102a, bVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void removeMenuProvider(InterfaceC0018t interfaceC0018t) {
        this.mMenuHostHelper.d(interfaceC0018t);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void removeOnConfigurationChangedListener(InterfaceC0319a interfaceC0319a) {
        this.mOnConfigurationChangedListeners.remove(interfaceC0319a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void removeOnContextAvailableListener(c.b bVar) {
        C0094a c0094a = this.mContextAwareHelper;
        c0094a.getClass();
        z0.i.e(bVar, "listener");
        c0094a.f1543a.remove(bVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void removeOnMultiWindowModeChangedListener(InterfaceC0319a interfaceC0319a) {
        this.mOnMultiWindowModeChangedListeners.remove(interfaceC0319a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void removeOnNewIntentListener(InterfaceC0319a interfaceC0319a) {
        this.mOnNewIntentListeners.remove(interfaceC0319a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void removeOnPictureInPictureModeChangedListener(InterfaceC0319a interfaceC0319a) {
        this.mOnPictureInPictureModeChangedListeners.remove(interfaceC0319a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void removeOnTrimMemoryListener(InterfaceC0319a interfaceC0319a) {
        this.mOnTrimMemoryListeners.remove(interfaceC0319a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.app.Activity
    public void reportFullyDrawn() {
        try {
            if (C.u()) {
                Trace.beginSection("reportFullyDrawn() for ComponentActivity");
            }
            super.reportFullyDrawn();
            l lVar = this.mFullyDrawnReporter;
            synchronized (lVar.f894a) {
                try {
                    lVar.f895b = true;
                    Iterator it = lVar.f896c.iterator();
                    while (it.hasNext()) {
                        ((y0.a) it.next()).invoke();
                    }
                    lVar.f896c.clear();
                } finally {
                }
            }
            Trace.endSection();
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    @Override // android.app.Activity
    public abstract void setContentView(int i2);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.app.Activity
    public void setContentView(@SuppressLint({"UnknownNullness", "MissingNullability"}) View view) {
        View decorView = getWindow().getDecorView();
        z0.i.e(decorView, "<this>");
        decorView.setTag(R.id.view_tree_lifecycle_owner, this);
        View decorView2 = getWindow().getDecorView();
        z0.i.e(decorView2, "<this>");
        decorView2.setTag(R.id.view_tree_view_model_store_owner, this);
        View decorView3 = getWindow().getDecorView();
        z0.i.e(decorView3, "<this>");
        decorView3.setTag(R.id.view_tree_saved_state_registry_owner, this);
        View decorView4 = getWindow().getDecorView();
        z0.i.e(decorView4, "<this>");
        decorView4.setTag(R.id.view_tree_on_back_pressed_dispatcher_owner, this);
        View decorView5 = getWindow().getDecorView();
        z0.i.e(decorView5, "<this>");
        decorView5.setTag(R.id.report_drawn, this);
        i iVar = this.mReportFullyDrawnExecutor;
        View decorView6 = getWindow().getDecorView();
        j jVar = (j) iVar;
        if (!jVar.f892d) {
            jVar.f892d = true;
            decorView6.getViewTreeObserver().addOnDrawListener(jVar);
        }
        super.setContentView(view);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.app.Activity
    @Deprecated
    public void startActivityForResult(Intent intent, int i2) {
        super.startActivityForResult(intent, i2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.app.Activity
    @Deprecated
    public void startIntentSenderForResult(IntentSender intentSender, int i2, Intent intent, int i3, int i4, int i5) throws IntentSender.SendIntentException {
        super.startIntentSenderForResult(intentSender, i2, intent, i3, i4, i5);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // android.app.Activity
    @Deprecated
    public void startActivityForResult(Intent intent, int i2, Bundle bundle) {
        super.startActivityForResult(intent, i2, bundle);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // android.app.Activity
    @Deprecated
    public void startIntentSenderForResult(IntentSender intentSender, int i2, Intent intent, int i3, int i4, int i5, Bundle bundle) throws IntentSender.SendIntentException {
        super.startIntentSenderForResult(intentSender, i2, intent, i3, i4, i5, bundle);
    }

    @Override // android.app.Activity
    public void onMultiWindowModeChanged(boolean z2, Configuration configuration) {
        this.mDispatchingOnMultiWindowModeChanged = true;
        try {
            super.onMultiWindowModeChanged(z2, configuration);
            this.mDispatchingOnMultiWindowModeChanged = false;
            Iterator<InterfaceC0319a> it = this.mOnMultiWindowModeChangedListeners.iterator();
            while (it.hasNext()) {
                InterfaceC0319a next = it.next();
                z0.i.e(configuration, "newConfig");
                next.a(new q.k(z2));
            }
        } catch (Throwable th) {
            this.mDispatchingOnMultiWindowModeChanged = false;
            throw th;
        }
    }

    @Override // android.app.Activity
    public void onPictureInPictureModeChanged(boolean z2, Configuration configuration) {
        this.mDispatchingOnPictureInPictureModeChanged = true;
        try {
            super.onPictureInPictureModeChanged(z2, configuration);
            this.mDispatchingOnPictureInPictureModeChanged = false;
            Iterator<InterfaceC0319a> it = this.mOnPictureInPictureModeChangedListeners.iterator();
            while (it.hasNext()) {
                InterfaceC0319a next = it.next();
                z0.i.e(configuration, "newConfig");
                next.a(new C0284A(z2));
            }
        } catch (Throwable th) {
            this.mDispatchingOnPictureInPictureModeChanged = false;
            throw th;
        }
    }

    public final <I, O> androidx.activity.result.c registerForActivityResult(AbstractC0102a abstractC0102a, androidx.activity.result.b bVar) {
        return registerForActivityResult(abstractC0102a, this.mActivityResultRegistry, bVar);
    }

    public void addMenuProvider(final InterfaceC0018t interfaceC0018t, InterfaceC0079t interfaceC0079t) {
        final A.r rVar = this.mMenuHostHelper;
        rVar.f83b.add(interfaceC0018t);
        rVar.f82a.run();
        AbstractC0075o lifecycle = interfaceC0079t.getLifecycle();
        HashMap map = rVar.f84c;
        C0016q c0016q = (C0016q) map.remove(interfaceC0018t);
        if (c0016q != null) {
            c0016q.f78a.b(c0016q.f79b);
            c0016q.f79b = null;
        }
        map.put(interfaceC0018t, new C0016q(lifecycle, new androidx.lifecycle.r() { // from class: A.p
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // androidx.lifecycle.r
            public final void b(InterfaceC0079t interfaceC0079t2, EnumC0073m enumC0073m) {
                EnumC0073m enumC0073m2 = EnumC0073m.ON_DESTROY;
                r rVar2 = rVar;
                if (enumC0073m == enumC0073m2) {
                    rVar2.d(interfaceC0018t);
                } else {
                    rVar2.getClass();
                }
            }
        }));
    }

    @SuppressLint({"LambdaLast"})
    public void addMenuProvider(final InterfaceC0018t interfaceC0018t, InterfaceC0079t interfaceC0079t, final EnumC0074n enumC0074n) {
        final A.r rVar = this.mMenuHostHelper;
        rVar.getClass();
        AbstractC0075o lifecycle = interfaceC0079t.getLifecycle();
        HashMap map = rVar.f84c;
        C0016q c0016q = (C0016q) map.remove(interfaceC0018t);
        if (c0016q != null) {
            c0016q.f78a.b(c0016q.f79b);
            c0016q.f79b = null;
        }
        map.put(interfaceC0018t, new C0016q(lifecycle, new androidx.lifecycle.r() { // from class: A.o
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // androidx.lifecycle.r
            public final void b(InterfaceC0079t interfaceC0079t2, EnumC0073m enumC0073m) {
                r rVar2 = rVar;
                rVar2.getClass();
                EnumC0073m.Companion.getClass();
                EnumC0074n enumC0074n2 = enumC0074n;
                z0.i.e(enumC0074n2, "state");
                int iOrdinal = enumC0074n2.ordinal();
                EnumC0073m enumC0073m2 = iOrdinal != 2 ? iOrdinal != 3 ? iOrdinal != 4 ? null : EnumC0073m.ON_RESUME : EnumC0073m.ON_START : EnumC0073m.ON_CREATE;
                Runnable runnable = rVar2.f82a;
                CopyOnWriteArrayList copyOnWriteArrayList = rVar2.f83b;
                InterfaceC0018t interfaceC0018t2 = interfaceC0018t;
                if (enumC0073m == enumC0073m2) {
                    copyOnWriteArrayList.add(interfaceC0018t2);
                    runnable.run();
                } else if (enumC0073m == EnumC0073m.ON_DESTROY) {
                    rVar2.d(interfaceC0018t2);
                } else if (enumC0073m == C0071k.a(enumC0074n2)) {
                    copyOnWriteArrayList.remove(interfaceC0018t2);
                    runnable.run();
                }
            }
        }));
    }
}
