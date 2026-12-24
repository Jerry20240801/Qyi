package g;

import android.R;
import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.appcompat.widget.Toolbar;
import i.AbstractC0162b;
import i.C0164d;
import i.C0169i;
import i.InterfaceC0161a;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import k.C0235v;
import k.N0;
import k.j1;
import n.C0261e;
import q.AbstractC0293f;
import q.C0287D;
import q.InterfaceC0286C;
import s.AbstractC0301b;

/* renamed from: g.k, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractActivityC0133k extends androidx.fragment.app.i implements InterfaceC0134l, InterfaceC0286C {
    private static final String DELEGATE_TAG = "androidx:appcompat";
    private q mDelegate;
    private Resources mResources;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.app.Activity
    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        c();
        LayoutInflaterFactory2C0122C layoutInflaterFactory2C0122C = (LayoutInflaterFactory2C0122C) getDelegate();
        layoutInflaterFactory2C0122C.x();
        ((ViewGroup) layoutInflaterFactory2C0122C.f1690A.findViewById(R.id.content)).addView(view, layoutParams);
        layoutInflaterFactory2C0122C.f1725m.a(layoutInflaterFactory2C0122C.f1724l.getCallback());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0232 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void attachBaseContext(Context context) {
        Configuration configuration;
        Method method;
        LayoutInflaterFactory2C0122C layoutInflaterFactory2C0122C = (LayoutInflaterFactory2C0122C) getDelegate();
        layoutInflaterFactory2C0122C.f1704O = true;
        int i2 = layoutInflaterFactory2C0122C.f1708S;
        if (i2 == -100) {
            i2 = q.f1849b;
        }
        int iD = layoutInflaterFactory2C0122C.D(context, i2);
        if (q.c(context) && q.c(context)) {
            if (Build.VERSION.SDK_INT < 33) {
                synchronized (q.f1855i) {
                    try {
                        w.f fVar = q.f1850c;
                        if (fVar == null) {
                            if (q.f1851d == null) {
                                q.f1851d = w.f.a(AbstractC0293f.e(context));
                            }
                            if (!q.f1851d.f2879a.f2880a.isEmpty()) {
                                q.f1850c = q.f1851d;
                            }
                        } else if (!fVar.equals(q.f1851d)) {
                            w.f fVar2 = q.f1850c;
                            q.f1851d = fVar2;
                            AbstractC0293f.d(context, fVar2.f2879a.f2880a.toLanguageTags());
                        }
                    } finally {
                    }
                }
            } else if (!q.f1853f) {
                q.f1848a.execute(new M.h(context, 2));
            }
        }
        w.f fVarQ = LayoutInflaterFactory2C0122C.q(context);
        if (context instanceof ContextThemeWrapper) {
            try {
                ((ContextThemeWrapper) context).applyOverrideConfiguration(LayoutInflaterFactory2C0122C.u(context, iD, fVarQ, null, false));
            } catch (IllegalStateException unused) {
            }
        } else if (context instanceof C0164d) {
            try {
                ((C0164d) context).a(LayoutInflaterFactory2C0122C.u(context, iD, fVarQ, null, false));
            } catch (IllegalStateException unused2) {
            }
        } else if (LayoutInflaterFactory2C0122C.f1689j0) {
            Configuration configuration2 = new Configuration();
            configuration2.uiMode = -1;
            configuration2.fontScale = 0.0f;
            Configuration configuration3 = context.createConfigurationContext(configuration2).getResources().getConfiguration();
            Configuration configuration4 = context.getResources().getConfiguration();
            configuration3.uiMode = configuration4.uiMode;
            if (configuration3.equals(configuration4)) {
                configuration = null;
            } else {
                configuration = new Configuration();
                configuration.fontScale = 0.0f;
                if (configuration3.diff(configuration4) != 0) {
                    float f2 = configuration3.fontScale;
                    float f3 = configuration4.fontScale;
                    if (f2 != f3) {
                        configuration.fontScale = f3;
                    }
                    int i3 = configuration3.mcc;
                    int i4 = configuration4.mcc;
                    if (i3 != i4) {
                        configuration.mcc = i4;
                    }
                    int i5 = configuration3.mnc;
                    int i6 = configuration4.mnc;
                    if (i5 != i6) {
                        configuration.mnc = i6;
                    }
                    int i7 = Build.VERSION.SDK_INT;
                    v.a(configuration3, configuration4, configuration);
                    int i8 = configuration3.touchscreen;
                    int i9 = configuration4.touchscreen;
                    if (i8 != i9) {
                        configuration.touchscreen = i9;
                    }
                    int i10 = configuration3.keyboard;
                    int i11 = configuration4.keyboard;
                    if (i10 != i11) {
                        configuration.keyboard = i11;
                    }
                    int i12 = configuration3.keyboardHidden;
                    int i13 = configuration4.keyboardHidden;
                    if (i12 != i13) {
                        configuration.keyboardHidden = i13;
                    }
                    int i14 = configuration3.navigation;
                    int i15 = configuration4.navigation;
                    if (i14 != i15) {
                        configuration.navigation = i15;
                    }
                    int i16 = configuration3.navigationHidden;
                    int i17 = configuration4.navigationHidden;
                    if (i16 != i17) {
                        configuration.navigationHidden = i17;
                    }
                    int i18 = configuration3.orientation;
                    int i19 = configuration4.orientation;
                    if (i18 != i19) {
                        configuration.orientation = i19;
                    }
                    int i20 = configuration3.screenLayout & 15;
                    int i21 = configuration4.screenLayout & 15;
                    if (i20 != i21) {
                        configuration.screenLayout |= i21;
                    }
                    int i22 = configuration3.screenLayout & 192;
                    int i23 = configuration4.screenLayout & 192;
                    if (i22 != i23) {
                        configuration.screenLayout |= i23;
                    }
                    int i24 = configuration3.screenLayout & 48;
                    int i25 = configuration4.screenLayout & 48;
                    if (i24 != i25) {
                        configuration.screenLayout |= i25;
                    }
                    int i26 = configuration3.screenLayout & 768;
                    int i27 = configuration4.screenLayout & 768;
                    if (i26 != i27) {
                        configuration.screenLayout |= i27;
                    }
                    if (i7 >= 26) {
                        if ((configuration3.colorMode & 3) != (configuration4.colorMode & 3)) {
                            configuration.colorMode |= configuration4.colorMode & 3;
                        }
                        if ((configuration3.colorMode & 12) != (configuration4.colorMode & 12)) {
                            configuration.colorMode |= configuration4.colorMode & 12;
                        }
                    }
                    int i28 = configuration3.uiMode & 15;
                    int i29 = configuration4.uiMode & 15;
                    if (i28 != i29) {
                        configuration.uiMode |= i29;
                    }
                    int i30 = configuration3.uiMode & 48;
                    int i31 = configuration4.uiMode & 48;
                    if (i30 != i31) {
                        configuration.uiMode |= i31;
                    }
                    int i32 = configuration3.screenWidthDp;
                    int i33 = configuration4.screenWidthDp;
                    if (i32 != i33) {
                        configuration.screenWidthDp = i33;
                    }
                    int i34 = configuration3.screenHeightDp;
                    int i35 = configuration4.screenHeightDp;
                    if (i34 != i35) {
                        configuration.screenHeightDp = i35;
                    }
                    int i36 = configuration3.smallestScreenWidthDp;
                    int i37 = configuration4.smallestScreenWidthDp;
                    if (i36 != i37) {
                        configuration.smallestScreenWidthDp = i37;
                    }
                    int i38 = configuration3.densityDpi;
                    int i39 = configuration4.densityDpi;
                    if (i38 != i39) {
                        configuration.densityDpi = i39;
                    }
                }
            }
            Configuration configurationU = LayoutInflaterFactory2C0122C.u(context, iD, fVarQ, configuration, true);
            C0164d c0164d = new C0164d(context, com.qyi.app.R.style.Theme_AppCompat_Empty);
            c0164d.a(configurationU);
            try {
                if (context.getTheme() != null) {
                    Resources.Theme theme = c0164d.getTheme();
                    if (Build.VERSION.SDK_INT >= 29) {
                        s.l.a(theme);
                    } else {
                        synchronized (AbstractC0301b.f2808e) {
                            if (AbstractC0301b.f2810g) {
                                method = AbstractC0301b.f2809f;
                                if (method != null) {
                                }
                            } else {
                                try {
                                    Method declaredMethod = Resources.Theme.class.getDeclaredMethod("rebase", null);
                                    AbstractC0301b.f2809f = declaredMethod;
                                    declaredMethod.setAccessible(true);
                                } catch (NoSuchMethodException e2) {
                                    Log.i("ResourcesCompat", "Failed to retrieve rebase() method", e2);
                                }
                                AbstractC0301b.f2810g = true;
                                method = AbstractC0301b.f2809f;
                                if (method != null) {
                                    try {
                                        method.invoke(theme, null);
                                    } catch (IllegalAccessException | InvocationTargetException e3) {
                                        Log.i("ResourcesCompat", "Failed to invoke rebase() method via reflection", e3);
                                        AbstractC0301b.f2809f = null;
                                    }
                                }
                            }
                        }
                    }
                }
            } catch (NullPointerException unused3) {
            }
            context = c0164d;
        }
        super.attachBaseContext(context);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void c() {
        View decorView = getWindow().getDecorView();
        z0.i.e(decorView, "<this>");
        decorView.setTag(com.qyi.app.R.id.view_tree_lifecycle_owner, this);
        View decorView2 = getWindow().getDecorView();
        z0.i.e(decorView2, "<this>");
        decorView2.setTag(com.qyi.app.R.id.view_tree_view_model_store_owner, this);
        View decorView3 = getWindow().getDecorView();
        z0.i.e(decorView3, "<this>");
        decorView3.setTag(com.qyi.app.R.id.view_tree_saved_state_registry_owner, this);
        View decorView4 = getWindow().getDecorView();
        z0.i.e(decorView4, "<this>");
        decorView4.setTag(com.qyi.app.R.id.view_tree_on_back_pressed_dispatcher_owner, this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.app.Activity
    public void closeOptionsMenu() throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        AbstractC0123a supportActionBar = getSupportActionBar();
        if (getWindow().hasFeature(0)) {
            if (supportActionBar == null || !supportActionBar.a()) {
                super.closeOptionsMenu();
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // q.j, android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        int keyCode = keyEvent.getKeyCode();
        AbstractC0123a supportActionBar = getSupportActionBar();
        if (keyCode == 82 && supportActionBar != null && supportActionBar.j(keyEvent)) {
            return true;
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.app.Activity
    public <T extends View> T findViewById(int i2) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        LayoutInflaterFactory2C0122C layoutInflaterFactory2C0122C = (LayoutInflaterFactory2C0122C) getDelegate();
        layoutInflaterFactory2C0122C.x();
        return (T) layoutInflaterFactory2C0122C.f1724l.findViewById(i2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public q getDelegate() {
        if (this.mDelegate == null) {
            ExecutorC0137o executorC0137o = q.f1848a;
            this.mDelegate = new LayoutInflaterFactory2C0122C(this, null, this, this);
        }
        return this.mDelegate;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public InterfaceC0124b getDrawerToggleDelegate() {
        ((LayoutInflaterFactory2C0122C) getDelegate()).getClass();
        return new H.c(16);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.app.Activity
    public MenuInflater getMenuInflater() throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        LayoutInflaterFactory2C0122C layoutInflaterFactory2C0122C = (LayoutInflaterFactory2C0122C) getDelegate();
        if (layoutInflaterFactory2C0122C.f1728p == null) {
            layoutInflaterFactory2C0122C.B();
            AbstractC0123a abstractC0123a = layoutInflaterFactory2C0122C.f1727o;
            layoutInflaterFactory2C0122C.f1728p = new C0169i(abstractC0123a != null ? abstractC0123a.e() : layoutInflaterFactory2C0122C.f1723k);
        }
        return layoutInflaterFactory2C0122C.f1728p;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        Resources resources = this.mResources;
        if (resources == null) {
            int i2 = j1.f2468a;
        }
        return resources == null ? super.getResources() : resources;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public AbstractC0123a getSupportActionBar() throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        LayoutInflaterFactory2C0122C layoutInflaterFactory2C0122C = (LayoutInflaterFactory2C0122C) getDelegate();
        layoutInflaterFactory2C0122C.B();
        return layoutInflaterFactory2C0122C.f1727o;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // q.InterfaceC0286C
    public Intent getSupportParentActivityIntent() {
        return AbstractC0293f.a(this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.app.Activity
    public void invalidateOptionsMenu() {
        getDelegate().b();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // androidx.activity.k, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) throws IllegalAccessException, NoSuchFieldException, NoSuchMethodException, PackageManager.NameNotFoundException, SecurityException, IllegalArgumentException, InvocationTargetException {
        super.onConfigurationChanged(configuration);
        LayoutInflaterFactory2C0122C layoutInflaterFactory2C0122C = (LayoutInflaterFactory2C0122C) getDelegate();
        if (layoutInflaterFactory2C0122C.f1695F && layoutInflaterFactory2C0122C.f1738z) {
            layoutInflaterFactory2C0122C.B();
            AbstractC0123a abstractC0123a = layoutInflaterFactory2C0122C.f1727o;
            if (abstractC0123a != null) {
                abstractC0123a.g();
            }
        }
        C0235v c0235vA = C0235v.a();
        Context context = layoutInflaterFactory2C0122C.f1723k;
        synchronized (c0235vA) {
            N0 n02 = c0235vA.f2555a;
            synchronized (n02) {
                C0261e c0261e = (C0261e) n02.f2331b.get(context);
                if (c0261e != null) {
                    int i2 = c0261e.f2643d;
                    Object[] objArr = c0261e.f2642c;
                    for (int i3 = 0; i3 < i2; i3++) {
                        objArr[i3] = null;
                    }
                    c0261e.f2643d = 0;
                    c0261e.f2640a = false;
                }
            }
        }
        layoutInflaterFactory2C0122C.f1707R = new Configuration(layoutInflaterFactory2C0122C.f1723k.getResources().getConfiguration());
        layoutInflaterFactory2C0122C.o(false, false);
        if (this.mResources != null) {
            this.mResources.updateConfiguration(super.getResources().getConfiguration(), super.getResources().getDisplayMetrics());
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.app.Activity, android.view.Window.Callback
    public void onContentChanged() {
        onSupportContentChanged();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void onCreateSupportNavigateUpTaskStack(C0287D c0287d) {
        c0287d.getClass();
        Intent supportParentActivityIntent = getSupportParentActivityIntent();
        if (supportParentActivityIntent == null) {
            supportParentActivityIntent = AbstractC0293f.a(this);
        }
        if (supportParentActivityIntent != null) {
            ComponentName component = supportParentActivityIntent.getComponent();
            Context context = c0287d.f2742c;
            if (component == null) {
                component = supportParentActivityIntent.resolveActivity(context.getPackageManager());
            }
            ArrayList arrayList = c0287d.f2741b;
            int size = arrayList.size();
            try {
                for (Intent intentB = AbstractC0293f.b(context, component); intentB != null; intentB = AbstractC0293f.b(context, intentB.getComponent())) {
                    arrayList.add(size, intentB);
                }
                arrayList.add(supportParentActivityIntent);
            } catch (PackageManager.NameNotFoundException e2) {
                Log.e("TaskStackBuilder", "Bad ComponentName while traversing activity parent metadata");
                throw new IllegalArgumentException(e2);
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // androidx.fragment.app.i, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        getDelegate().e();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i2, KeyEvent keyEvent) {
        Window window;
        if (Build.VERSION.SDK_INT >= 26 || keyEvent.isCtrlPressed() || KeyEvent.metaStateHasNoModifiers(keyEvent.getMetaState()) || keyEvent.getRepeatCount() != 0 || KeyEvent.isModifierKey(keyEvent.getKeyCode()) || (window = getWindow()) == null || window.getDecorView() == null || !window.getDecorView().dispatchKeyShortcutEvent(keyEvent)) {
            return super.onKeyDown(i2, keyEvent);
        }
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // androidx.fragment.app.i, androidx.activity.k, android.app.Activity, android.view.Window.Callback
    public final boolean onMenuItemSelected(int i2, MenuItem menuItem) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        if (super.onMenuItemSelected(i2, menuItem)) {
            return true;
        }
        AbstractC0123a supportActionBar = getSupportActionBar();
        if (menuItem.getItemId() != 16908332 || supportActionBar == null || (supportActionBar.d() & 4) == 0) {
            return false;
        }
        return onSupportNavigateUp();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onMenuOpened(int i2, Menu menu) {
        return super.onMenuOpened(i2, menu);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // androidx.activity.k, android.app.Activity, android.view.Window.Callback
    public void onPanelClosed(int i2, Menu menu) {
        super.onPanelClosed(i2, menu);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.app.Activity
    public void onPostCreate(Bundle bundle) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        super.onPostCreate(bundle);
        ((LayoutInflaterFactory2C0122C) getDelegate()).x();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // androidx.fragment.app.i, android.app.Activity
    public void onPostResume() throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        super.onPostResume();
        LayoutInflaterFactory2C0122C layoutInflaterFactory2C0122C = (LayoutInflaterFactory2C0122C) getDelegate();
        layoutInflaterFactory2C0122C.B();
        AbstractC0123a abstractC0123a = layoutInflaterFactory2C0122C.f1727o;
        if (abstractC0123a != null) {
            abstractC0123a.m(true);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // androidx.fragment.app.i, android.app.Activity
    public void onStart() throws IllegalAccessException, NoSuchFieldException, PackageManager.NameNotFoundException, SecurityException, IllegalArgumentException {
        super.onStart();
        ((LayoutInflaterFactory2C0122C) getDelegate()).o(true, false);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // androidx.fragment.app.i, android.app.Activity
    public void onStop() throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        super.onStop();
        LayoutInflaterFactory2C0122C layoutInflaterFactory2C0122C = (LayoutInflaterFactory2C0122C) getDelegate();
        layoutInflaterFactory2C0122C.B();
        AbstractC0123a abstractC0123a = layoutInflaterFactory2C0122C.f1727o;
        if (abstractC0123a != null) {
            abstractC0123a.m(false);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public boolean onSupportNavigateUp() {
        Intent supportParentActivityIntent = getSupportParentActivityIntent();
        if (supportParentActivityIntent == null) {
            return false;
        }
        if (!supportShouldUpRecreateTask(supportParentActivityIntent)) {
            supportNavigateUpTo(supportParentActivityIntent);
            return true;
        }
        C0287D c0287d = new C0287D(this);
        onCreateSupportNavigateUpTaskStack(c0287d);
        onPrepareSupportNavigateUpTaskStack(c0287d);
        ArrayList arrayList = c0287d.f2741b;
        if (arrayList.isEmpty()) {
            throw new IllegalStateException("No intents added to TaskStackBuilder; cannot startActivities");
        }
        Intent[] intentArr = (Intent[]) arrayList.toArray(new Intent[0]);
        intentArr[0] = new Intent(intentArr[0]).addFlags(268484608);
        c0287d.f2742c.startActivities(intentArr, null);
        try {
            finishAffinity();
            return true;
        } catch (IllegalStateException unused) {
            finish();
            return true;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.app.Activity
    public void onTitleChanged(CharSequence charSequence, int i2) {
        super.onTitleChanged(charSequence, i2);
        getDelegate().m(charSequence);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // g.InterfaceC0134l
    public AbstractC0162b onWindowStartingSupportActionMode(InterfaceC0161a interfaceC0161a) {
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.app.Activity
    public void openOptionsMenu() throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        AbstractC0123a supportActionBar = getSupportActionBar();
        if (getWindow().hasFeature(0)) {
            if (supportActionBar == null || !supportActionBar.k()) {
                super.openOptionsMenu();
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // androidx.activity.k, android.app.Activity
    public void setContentView(int i2) {
        c();
        getDelegate().h(i2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void setSupportActionBar(Toolbar toolbar) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        LayoutInflaterFactory2C0122C layoutInflaterFactory2C0122C = (LayoutInflaterFactory2C0122C) getDelegate();
        if (layoutInflaterFactory2C0122C.f1722j instanceof Activity) {
            layoutInflaterFactory2C0122C.B();
            AbstractC0123a abstractC0123a = layoutInflaterFactory2C0122C.f1727o;
            if (abstractC0123a instanceof O) {
                throw new IllegalStateException("This Activity already has an action bar supplied by the window decor. Do not request Window.FEATURE_SUPPORT_ACTION_BAR and set windowActionBar to false in your theme to use a Toolbar instead.");
            }
            layoutInflaterFactory2C0122C.f1728p = null;
            if (abstractC0123a != null) {
                abstractC0123a.h();
            }
            layoutInflaterFactory2C0122C.f1727o = null;
            if (toolbar != null) {
                Object obj = layoutInflaterFactory2C0122C.f1722j;
                J j2 = new J(toolbar, obj instanceof Activity ? ((Activity) obj).getTitle() : layoutInflaterFactory2C0122C.f1729q, layoutInflaterFactory2C0122C.f1725m);
                layoutInflaterFactory2C0122C.f1727o = j2;
                layoutInflaterFactory2C0122C.f1725m.f1863b = j2.f1755c;
                toolbar.setBackInvokedCallbackEnabled(true);
            } else {
                layoutInflaterFactory2C0122C.f1725m.f1863b = null;
            }
            layoutInflaterFactory2C0122C.b();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public void setTheme(int i2) {
        super.setTheme(i2);
        ((LayoutInflaterFactory2C0122C) getDelegate()).f1709T = i2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public AbstractC0162b startSupportActionMode(InterfaceC0161a interfaceC0161a) {
        return getDelegate().n(interfaceC0161a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void supportInvalidateOptionsMenu() {
        getDelegate().b();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void supportNavigateUpTo(Intent intent) {
        navigateUpTo(intent);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public boolean supportRequestWindowFeature(int i2) {
        return getDelegate().g(i2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public boolean supportShouldUpRecreateTask(Intent intent) {
        return shouldUpRecreateTask(intent);
    }

    @Override // androidx.activity.k, android.app.Activity
    public void setContentView(View view) {
        c();
        getDelegate().i(view);
    }

    @Override // android.app.Activity
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        c();
        getDelegate().k(view, layoutParams);
    }

    @Deprecated
    public void onSupportContentChanged() {
    }

    public void onLocalesChanged(w.f fVar) {
    }

    public void onNightModeChanged(int i2) {
    }

    public void onPrepareSupportNavigateUpTaskStack(C0287D c0287d) {
    }

    @Override // g.InterfaceC0134l
    public void onSupportActionModeFinished(AbstractC0162b abstractC0162b) {
    }

    @Override // g.InterfaceC0134l
    public void onSupportActionModeStarted(AbstractC0162b abstractC0162b) {
    }

    @Deprecated
    public void setSupportProgress(int i2) {
    }

    @Deprecated
    public void setSupportProgressBarIndeterminate(boolean z2) {
    }

    @Deprecated
    public void setSupportProgressBarIndeterminateVisibility(boolean z2) {
    }

    @Deprecated
    public void setSupportProgressBarVisibility(boolean z2) {
    }
}
