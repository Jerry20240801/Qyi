package androidx.fragment.app;

import A.InterfaceC0013n;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Bundle;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MenuItem;
import android.view.View;
import androidx.lifecycle.C0081v;
import androidx.lifecycle.EnumC0073m;
import androidx.lifecycle.EnumC0074n;
import androidx.lifecycle.V;
import androidx.lifecycle.W;
import g.AbstractActivityC0133k;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import n.C0268l;
import q.AbstractC0285B;
import q.AbstractC0288a;
import q.InterfaceC0290c;
import z.InterfaceC0319a;

/* loaded from: classes.dex */
public abstract class i extends androidx.activity.k implements InterfaceC0290c {
    static final String LIFECYCLE_TAG = "android:support:lifecycle";
    boolean mCreated;
    final k mFragments;
    boolean mResumed;
    final C0081v mFragmentLifecycleRegistry = new C0081v(this);
    boolean mStopped = true;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public i() {
        final AbstractActivityC0133k abstractActivityC0133k = (AbstractActivityC0133k) this;
        this.mFragments = new k(new h(abstractActivityC0133k));
        getSavedStateRegistry().c(LIFECYCLE_TAG, new e(0, abstractActivityC0133k));
        final int i2 = 0;
        addOnConfigurationChangedListener(new InterfaceC0319a() { // from class: androidx.fragment.app.f
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // z.InterfaceC0319a
            public final void a(Object obj) {
                switch (i2) {
                    case 0:
                        abstractActivityC0133k.mFragments.a();
                        break;
                    default:
                        abstractActivityC0133k.mFragments.a();
                        break;
                }
            }
        });
        final int i3 = 1;
        addOnNewIntentListener(new InterfaceC0319a() { // from class: androidx.fragment.app.f
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // z.InterfaceC0319a
            public final void a(Object obj) {
                switch (i3) {
                    case 0:
                        abstractActivityC0133k.mFragments.a();
                        break;
                    default:
                        abstractActivityC0133k.mFragments.a();
                        break;
                }
            }
        });
        addOnContextAvailableListener(new c.b() { // from class: androidx.fragment.app.g
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // c.b
            public final void a(Context context) {
                int i4;
                Bundle bundle;
                Bundle bundle2;
                h hVar = abstractActivityC0133k.mFragments.f1254a;
                u uVar = hVar.f1248c;
                if (uVar.f1289r != null) {
                    throw new IllegalStateException("Already attached");
                }
                uVar.f1289r = hVar;
                uVar.f1290s = hVar;
                uVar.f1282k.add(hVar);
                i iVar = hVar.f1249d;
                androidx.activity.r onBackPressedDispatcher = iVar.getOnBackPressedDispatcher();
                uVar.f1278f = onBackPressedDispatcher;
                onBackPressedDispatcher.a(hVar, uVar.f1279g);
                E.h hVar2 = new E.h(iVar.getViewModelStore(), w.h);
                String canonicalName = w.class.getCanonicalName();
                if (canonicalName == null) {
                    throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
                }
                w wVar = (w) hVar2.h("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(canonicalName), w.class);
                uVar.f1271E = wVar;
                y yVar = uVar.f1275c;
                yVar.f1324d = wVar;
                h hVar3 = uVar.f1289r;
                if (hVar3 instanceof Q.g) {
                    Q.e savedStateRegistry = hVar3.f1249d.getSavedStateRegistry();
                    savedStateRegistry.c("android:support:fragments", new e(1, uVar));
                    Bundle bundleA = savedStateRegistry.a("android:support:fragments");
                    if (bundleA != null) {
                        for (String str : bundleA.keySet()) {
                            if (str.startsWith("result_") && (bundle2 = bundleA.getBundle(str)) != null) {
                                bundle2.setClassLoader(uVar.f1289r.f1246a.getClassLoader());
                                uVar.f1281j.put(str.substring(7), bundle2);
                            }
                        }
                        ArrayList arrayList = new ArrayList();
                        for (String str2 : bundleA.keySet()) {
                            if (str2.startsWith("fragment_") && (bundle = bundleA.getBundle(str2)) != null) {
                                bundle.setClassLoader(uVar.f1289r.f1246a.getClassLoader());
                                arrayList.add((x) bundle.getParcelable("state"));
                            }
                        }
                        HashMap map = yVar.f1323c;
                        map.clear();
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            x xVar = (x) it.next();
                            map.put(xVar.f1310b, xVar);
                        }
                        v vVar = (v) bundleA.getParcelable("state");
                        if (vVar != null) {
                            HashMap map2 = yVar.f1322b;
                            map2.clear();
                            Iterator it2 = vVar.f1298a.iterator();
                            while (it2.hasNext()) {
                                x xVar2 = (x) map.remove((String) it2.next());
                                if (xVar2 != null) {
                                    I0.a.d(uVar.f1271E.f1305d.get(xVar2.f1310b));
                                    ClassLoader classLoader = uVar.f1289r.f1246a.getClassLoader();
                                    uVar.f1291t.a(xVar2.f1309a);
                                    Bundle bundle3 = xVar2.f1317j;
                                    if (bundle3 == null) {
                                        throw null;
                                    }
                                    bundle3.setClassLoader(classLoader);
                                    throw null;
                                }
                            }
                            w wVar2 = uVar.f1271E;
                            wVar2.getClass();
                            Iterator it3 = new ArrayList(wVar2.f1305d.values()).iterator();
                            if (it3.hasNext()) {
                                I0.a.d(it3.next());
                                throw null;
                            }
                            ArrayList arrayList2 = vVar.f1299b;
                            yVar.f1321a.clear();
                            if (arrayList2 != null) {
                                Iterator it4 = arrayList2.iterator();
                                if (it4.hasNext()) {
                                    String str3 = (String) it4.next();
                                    I0.a.d(map2.get(str3));
                                    throw new IllegalStateException("No instantiated fragment for (" + str3 + ")");
                                }
                            }
                            if (vVar.f1300c != null) {
                                uVar.f1276d = new ArrayList(vVar.f1300c.length);
                                int i5 = 0;
                                while (true) {
                                    C0059b[] c0059bArr = vVar.f1300c;
                                    if (i5 >= c0059bArr.length) {
                                        break;
                                    }
                                    C0059b c0059b = c0059bArr[i5];
                                    c0059b.getClass();
                                    C0058a c0058a = new C0058a(uVar);
                                    int i6 = 0;
                                    int i7 = 0;
                                    while (true) {
                                        int[] iArr = c0059b.f1226a;
                                        boolean z2 = true;
                                        if (i6 >= iArr.length) {
                                            break;
                                        }
                                        z zVar = new z();
                                        int i8 = i6 + 1;
                                        zVar.f1325a = iArr[i6];
                                        if (Log.isLoggable("FragmentManager", 2)) {
                                            Log.v("FragmentManager", "Instantiate " + c0058a + " op #" + i7 + " base fragment #" + iArr[i8]);
                                        }
                                        zVar.f1331g = EnumC0074n.values()[c0059b.f1228c[i7]];
                                        zVar.h = EnumC0074n.values()[c0059b.f1229d[i7]];
                                        int i9 = i6 + 2;
                                        if (iArr[i8] == 0) {
                                            z2 = false;
                                        }
                                        zVar.f1326b = z2;
                                        int i10 = iArr[i9];
                                        zVar.f1327c = i10;
                                        int i11 = iArr[i6 + 3];
                                        zVar.f1328d = i11;
                                        int i12 = i6 + 5;
                                        int i13 = iArr[i6 + 4];
                                        zVar.f1329e = i13;
                                        i6 += 6;
                                        int i14 = iArr[i12];
                                        zVar.f1330f = i14;
                                        c0058a.f1211b = i10;
                                        c0058a.f1212c = i11;
                                        c0058a.f1213d = i13;
                                        c0058a.f1214e = i14;
                                        c0058a.f1210a.add(zVar);
                                        zVar.f1327c = c0058a.f1211b;
                                        zVar.f1328d = c0058a.f1212c;
                                        zVar.f1329e = c0058a.f1213d;
                                        zVar.f1330f = c0058a.f1214e;
                                        i7++;
                                    }
                                    c0058a.f1215f = c0059b.f1230e;
                                    c0058a.h = c0059b.f1231f;
                                    c0058a.f1216g = true;
                                    c0058a.f1217i = c0059b.h;
                                    c0058a.f1218j = c0059b.f1233i;
                                    c0058a.f1219k = c0059b.f1234j;
                                    c0058a.f1220l = c0059b.f1235k;
                                    c0058a.f1221m = c0059b.f1236l;
                                    c0058a.f1222n = c0059b.f1237m;
                                    c0058a.f1223o = c0059b.f1238n;
                                    c0058a.f1225q = c0059b.f1232g;
                                    int i15 = 0;
                                    while (true) {
                                        ArrayList arrayList3 = c0059b.f1227b;
                                        if (i15 >= arrayList3.size()) {
                                            break;
                                        }
                                        String str4 = (String) arrayList3.get(i15);
                                        if (str4 != null) {
                                            z zVar2 = (z) c0058a.f1210a.get(i15);
                                            I0.a.d(yVar.f1322b.get(str4));
                                            zVar2.getClass();
                                        }
                                        i15++;
                                    }
                                    c0058a.a(1);
                                    if (Log.isLoggable("FragmentManager", 2)) {
                                        Log.v("FragmentManager", "restoreAllState: back stack #" + i5 + " (index " + c0058a.f1225q + "): " + c0058a);
                                        PrintWriter printWriter = new PrintWriter(new A());
                                        c0058a.b("  ", printWriter, false);
                                        printWriter.close();
                                    }
                                    uVar.f1276d.add(c0058a);
                                    i5++;
                                }
                                i4 = 0;
                            } else {
                                i4 = 0;
                                uVar.f1276d = null;
                            }
                            uVar.h.set(vVar.f1301d);
                            String str5 = vVar.f1302e;
                            if (str5 != null) {
                                I0.a.d(yVar.f1322b.get(str5));
                            }
                            ArrayList arrayList4 = vVar.f1303f;
                            if (arrayList4 != null) {
                                for (int i16 = i4; i16 < arrayList4.size(); i16++) {
                                    uVar.f1280i.put((String) arrayList4.get(i16), (C0060c) vVar.f1304g.get(i16));
                                }
                            }
                            uVar.f1295x = new ArrayDeque(vVar.h);
                        }
                    }
                }
                h hVar4 = uVar.f1289r;
                if (hVar4 instanceof androidx.activity.result.h) {
                    androidx.activity.result.g activityResultRegistry = hVar4.f1249d.getActivityResultRegistry();
                    uVar.f1292u = activityResultRegistry.d("FragmentManager:StartActivityForResult", new r(4), new n(uVar, 1));
                    uVar.f1293v = activityResultRegistry.d("FragmentManager:StartIntentSenderForResult", new r(0), new n(uVar, 2));
                    uVar.f1294w = activityResultRegistry.d("FragmentManager:RequestPermissions", new r(2), new n(uVar, 0));
                }
                h hVar5 = uVar.f1289r;
                if (hVar5 instanceof r.f) {
                    hVar5.b(uVar.f1283l);
                }
                h hVar6 = uVar.f1289r;
                if (hVar6 instanceof r.g) {
                    hVar6.e(uVar.f1284m);
                }
                h hVar7 = uVar.f1289r;
                if (hVar7 instanceof q.y) {
                    hVar7.c(uVar.f1285n);
                }
                h hVar8 = uVar.f1289r;
                if (hVar8 instanceof q.z) {
                    hVar8.d(uVar.f1286o);
                }
                h hVar9 = uVar.f1289r;
                if (hVar9 instanceof InterfaceC0013n) {
                    hVar9.a(uVar.f1287p);
                }
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final View dispatchFragmentsOnCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        return this.mFragments.f1254a.f1248c.f1277e.onCreateView(view, str, context, attributeSet);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.app.Activity
    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        if (shouldDumpInternalState(strArr)) {
            printWriter.print(str);
            printWriter.print("Local FragmentActivity ");
            printWriter.print(Integer.toHexString(System.identityHashCode(this)));
            printWriter.println(" State:");
            String str2 = str + "  ";
            printWriter.print(str2);
            printWriter.print("mCreated=");
            printWriter.print(this.mCreated);
            printWriter.print(" mResumed=");
            printWriter.print(this.mResumed);
            printWriter.print(" mStopped=");
            printWriter.print(this.mStopped);
            if (getApplication() != null) {
                E.h hVar = new E.h(getViewModelStore(), L.b.f395e);
                String canonicalName = L.b.class.getCanonicalName();
                if (canonicalName == null) {
                    throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
                }
                C0268l c0268l = ((L.b) hVar.h("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(canonicalName), L.b.class)).f396d;
                if (c0268l.f2670c > 0) {
                    printWriter.print(str2);
                    printWriter.println("Loaders:");
                    if (c0268l.f2670c > 0) {
                        I0.a.d(c0268l.f2669b[0]);
                        printWriter.print(str2);
                        printWriter.print("  #");
                        printWriter.print(c0268l.f2668a[0]);
                        printWriter.print(": ");
                        throw null;
                    }
                }
            }
            this.mFragments.f1254a.f1248c.d(str, printWriter);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public t getSupportFragmentManager() {
        return this.mFragments.f1254a.f1248c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Deprecated
    public L.a getSupportLoaderManager() {
        return new L.c(this, getViewModelStore());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void markFragmentsCreated() {
        Iterator it = getSupportFragmentManager().f1275c.c().iterator();
        while (it.hasNext()) {
            I0.a.d(it.next());
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // androidx.activity.k, android.app.Activity
    public void onActivityResult(int i2, int i3, Intent intent) {
        this.mFragments.a();
        super.onActivityResult(i2, i3, intent);
    }

    @Deprecated
    public void onAttachFragment(d dVar) {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // androidx.activity.k, q.j, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.mFragmentLifecycleRegistry.e(EnumC0073m.ON_CREATE);
        u uVar = this.mFragments.f1254a.f1248c;
        uVar.f1296y = false;
        uVar.f1297z = false;
        uVar.f1271E.getClass();
        uVar.c(1);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.app.Activity, android.view.LayoutInflater.Factory2
    public View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        View viewDispatchFragmentsOnCreateView = dispatchFragmentsOnCreateView(view, str, context, attributeSet);
        return viewDispatchFragmentsOnCreateView == null ? super.onCreateView(view, str, context, attributeSet) : viewDispatchFragmentsOnCreateView;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        u uVar = this.mFragments.f1254a.f1248c;
        boolean zIsChangingConfigurations = true;
        uVar.f1267A = true;
        uVar.f(true);
        Iterator it = uVar.b().iterator();
        if (it.hasNext()) {
            ((C) it.next()).a();
            throw null;
        }
        h hVar = uVar.f1289r;
        boolean z2 = hVar instanceof W;
        y yVar = uVar.f1275c;
        if (z2) {
            zIsChangingConfigurations = yVar.f1324d.f1308g;
        } else {
            Context context = hVar.f1246a;
            if (context instanceof Activity) {
                zIsChangingConfigurations = true ^ ((Activity) context).isChangingConfigurations();
            }
        }
        if (zIsChangingConfigurations) {
            Iterator it2 = uVar.f1280i.values().iterator();
            while (it2.hasNext()) {
                for (String str : ((C0060c) it2.next()).f1239a) {
                    w wVar = yVar.f1324d;
                    wVar.getClass();
                    if (Log.isLoggable("FragmentManager", 3)) {
                        Log.d("FragmentManager", "Clearing non-config state for saved state of Fragment " + str);
                    }
                    HashMap map = wVar.f1306e;
                    w wVar2 = (w) map.get(str);
                    if (wVar2 != null) {
                        wVar2.b();
                        map.remove(str);
                    }
                    HashMap map2 = wVar.f1307f;
                    V v2 = (V) map2.get(str);
                    if (v2 != null) {
                        v2.a();
                        map2.remove(str);
                    }
                }
            }
        }
        uVar.c(-1);
        h hVar2 = uVar.f1289r;
        if (hVar2 instanceof r.g) {
            hVar2.j(uVar.f1284m);
        }
        h hVar3 = uVar.f1289r;
        if (hVar3 instanceof r.f) {
            hVar3.g(uVar.f1283l);
        }
        h hVar4 = uVar.f1289r;
        if (hVar4 instanceof q.y) {
            hVar4.h(uVar.f1285n);
        }
        h hVar5 = uVar.f1289r;
        if (hVar5 instanceof q.z) {
            hVar5.i(uVar.f1286o);
        }
        h hVar6 = uVar.f1289r;
        if (hVar6 instanceof InterfaceC0013n) {
            hVar6.f(uVar.f1287p);
        }
        uVar.f1289r = null;
        uVar.f1290s = null;
        if (uVar.f1278f != null) {
            uVar.f1279g.remove();
            uVar.f1278f = null;
        }
        androidx.activity.result.d dVar = uVar.f1292u;
        if (dVar != null) {
            dVar.b();
            uVar.f1293v.b();
            uVar.f1294w.b();
        }
        this.mFragmentLifecycleRegistry.e(EnumC0073m.ON_DESTROY);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // androidx.activity.k, android.app.Activity, android.view.Window.Callback
    public boolean onMenuItemSelected(int i2, MenuItem menuItem) {
        if (super.onMenuItemSelected(i2, menuItem)) {
            return true;
        }
        if (i2 == 6) {
            u uVar = this.mFragments.f1254a.f1248c;
            if (uVar.f1288q >= 1) {
                Iterator it = uVar.f1275c.c().iterator();
                while (it.hasNext()) {
                    I0.a.d(it.next());
                }
            }
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.app.Activity
    public void onPause() {
        super.onPause();
        this.mResumed = false;
        this.mFragments.f1254a.f1248c.c(5);
        this.mFragmentLifecycleRegistry.e(EnumC0073m.ON_PAUSE);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.app.Activity
    public void onPostResume() {
        super.onPostResume();
        onResumeFragments();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // androidx.activity.k, android.app.Activity
    public void onRequestPermissionsResult(int i2, String[] strArr, int[] iArr) {
        this.mFragments.a();
        super.onRequestPermissionsResult(i2, strArr, iArr);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.app.Activity
    public void onResume() {
        this.mFragments.a();
        super.onResume();
        this.mResumed = true;
        this.mFragments.f1254a.f1248c.f(true);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void onResumeFragments() {
        this.mFragmentLifecycleRegistry.e(EnumC0073m.ON_RESUME);
        u uVar = this.mFragments.f1254a.f1248c;
        uVar.f1296y = false;
        uVar.f1297z = false;
        uVar.f1271E.getClass();
        uVar.c(7);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.app.Activity
    public void onStart() {
        this.mFragments.a();
        super.onStart();
        this.mStopped = false;
        if (!this.mCreated) {
            this.mCreated = true;
            u uVar = this.mFragments.f1254a.f1248c;
            uVar.f1296y = false;
            uVar.f1297z = false;
            uVar.f1271E.getClass();
            uVar.c(4);
        }
        this.mFragments.f1254a.f1248c.f(true);
        this.mFragmentLifecycleRegistry.e(EnumC0073m.ON_START);
        u uVar2 = this.mFragments.f1254a.f1248c;
        uVar2.f1296y = false;
        uVar2.f1297z = false;
        uVar2.f1271E.getClass();
        uVar2.c(5);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.app.Activity
    public void onStateNotSaved() {
        this.mFragments.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.app.Activity
    public void onStop() {
        super.onStop();
        this.mStopped = true;
        markFragmentsCreated();
        u uVar = this.mFragments.f1254a.f1248c;
        uVar.f1297z = true;
        uVar.f1271E.getClass();
        uVar.c(4);
        this.mFragmentLifecycleRegistry.e(EnumC0073m.ON_STOP);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void setEnterSharedElementCallback(AbstractC0285B abstractC0285B) {
        AbstractC0288a.c(this, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void setExitSharedElementCallback(AbstractC0285B abstractC0285B) {
        AbstractC0288a.d(this, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void startActivityFromFragment(d dVar, @SuppressLint({"UnknownNullness"}) Intent intent, int i2, Bundle bundle) {
        if (i2 != -1) {
            throw null;
        }
        startActivityForResult(intent, -1, bundle);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Deprecated
    public void startIntentSenderFromFragment(d dVar, @SuppressLint({"UnknownNullness"}) IntentSender intentSender, int i2, Intent intent, int i3, int i4, int i5, Bundle bundle) throws IntentSender.SendIntentException {
        if (i2 != -1) {
            throw null;
        }
        startIntentSenderForResult(intentSender, i2, intent, i3, i4, i5, bundle);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void supportFinishAfterTransition() {
        AbstractC0288a.a(this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void supportPostponeEnterTransition() {
        AbstractC0288a.b(this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void supportStartPostponedEnterTransition() {
        AbstractC0288a.e(this);
    }

    @Override // q.InterfaceC0290c
    @Deprecated
    public final void validateRequestPermissionsRequestCode(int i2) {
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory
    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        View viewDispatchFragmentsOnCreateView = dispatchFragmentsOnCreateView(null, str, context, attributeSet);
        return viewDispatchFragmentsOnCreateView == null ? super.onCreateView(str, context, attributeSet) : viewDispatchFragmentsOnCreateView;
    }

    public void startActivityFromFragment(d dVar, @SuppressLint({"UnknownNullness"}) Intent intent, int i2) {
        startActivityFromFragment(dVar, intent, i2, (Bundle) null);
    }
}
