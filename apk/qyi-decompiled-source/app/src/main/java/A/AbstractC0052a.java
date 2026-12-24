package a;

import A.C0003d;
import A.InterfaceC0012m;
import A.U;
import A.V;
import E.d;
import F0.l;
import H.c;
import I0.n;
import I0.r;
import J0.f;
import J0.g;
import L0.w;
import L0.x;
import N.j;
import Y.b;
import Y.m;
import Y.t;
import android.app.ActionBar;
import android.app.Activity;
import android.app.ActivityManager;
import android.app.AppOpsManager;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Binder;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.os.Process;
import android.os.StrictMode;
import android.text.InputFilter;
import android.util.Log;
import android.util.SparseArray;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.Window;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.EdgeEffect;
import androidx.work.C;
import androidx.work.C0083a;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemjob.SystemJobService;
import androidx.work.s;
import com.qyi.app.R;
import g.ExecutorC0137o;
import g0.AbstractC0143f;
import g0.C0151n;
import g0.C0156s;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.StringWriter;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import k.N0;
import l.C0247a;
import n0.AbstractC0275g;
import n0.o;
import o0.e;
import o0.h;
import q.AbstractC0294g;
import s.AbstractC0302c;
import s.AbstractC0308i;
import s.k;
import z0.i;

/* renamed from: a.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0052a {

    /* renamed from: a, reason: collision with root package name */
    public static boolean f813a = false;

    /* renamed from: b, reason: collision with root package name */
    public static Method f814b = null;

    /* renamed from: c, reason: collision with root package name */
    public static boolean f815c = false;

    /* renamed from: d, reason: collision with root package name */
    public static Field f816d;

    /* renamed from: e, reason: collision with root package name */
    public static Field f817e;

    /* renamed from: f, reason: collision with root package name */
    public static boolean f818f;

    /* renamed from: g, reason: collision with root package name */
    public static Class f819g;
    public static boolean h;

    /* renamed from: i, reason: collision with root package name */
    public static Field f820i;

    /* renamed from: j, reason: collision with root package name */
    public static boolean f821j;

    /* renamed from: k, reason: collision with root package name */
    public static Field f822k;

    /* renamed from: l, reason: collision with root package name */
    public static boolean f823l;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void a(Throwable th, Throwable th2) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        i.e(th, "<this>");
        i.e(th2, "exception");
        if (th != th2) {
            Integer num = u0.a.f2873a;
            if (num == null || num.intValue() >= 19) {
                th.addSuppressed(th2);
                return;
            }
            Method method = t0.a.f2872a;
            if (method != null) {
                method.invoke(th, th2);
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static h b(h hVar) {
        e eVar = hVar.f2735b;
        eVar.b();
        return eVar.f2726j > 0 ? hVar : h.f2734c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static int c(Context context, String str) {
        int iC;
        int iMyPid = Process.myPid();
        int iMyUid = Process.myUid();
        String packageName = context.getPackageName();
        if (context.checkPermission(str, iMyPid, iMyUid) == -1) {
            return -1;
        }
        String strD = AbstractC0294g.d(str);
        if (strD != null) {
            if (packageName == null) {
                String[] packagesForUid = context.getPackageManager().getPackagesForUid(iMyUid);
                if (packagesForUid == null || packagesForUid.length <= 0) {
                    return -1;
                }
                packageName = packagesForUid[0];
            }
            int iMyUid2 = Process.myUid();
            String packageName2 = context.getPackageName();
            if (iMyUid2 == iMyUid && Objects.equals(packageName2, packageName) && Build.VERSION.SDK_INT >= 29) {
                AppOpsManager appOpsManagerC = q.h.c(context);
                iC = q.h.a(appOpsManagerC, strD, Binder.getCallingUid(), packageName);
                if (iC == 0) {
                    iC = q.h.a(appOpsManagerC, strD, iMyUid, q.h.b(context));
                }
            } else {
                iC = AbstractC0294g.c((AppOpsManager) AbstractC0294g.a(context, AppOpsManager.class), strD, packageName);
            }
            if (iC != 0) {
                return -2;
            }
        }
        return 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void d(Closeable closeable) throws IOException {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static boolean e(File file, Resources resources, int i2) throws Throwable {
        InputStream inputStreamOpenRawResource;
        try {
            inputStreamOpenRawResource = resources.openRawResource(i2);
            try {
                boolean zF = f(file, inputStreamOpenRawResource);
                d(inputStreamOpenRawResource);
                return zF;
            } catch (Throwable th) {
                th = th;
                d(inputStreamOpenRawResource);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            inputStreamOpenRawResource = null;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static boolean f(File file, InputStream inputStream) throws Throwable {
        FileOutputStream fileOutputStream;
        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskWrites = StrictMode.allowThreadDiskWrites();
        FileOutputStream fileOutputStream2 = null;
        try {
            try {
                fileOutputStream = new FileOutputStream(file, false);
            } catch (IOException e2) {
                e = e2;
            }
        } catch (Throwable th) {
            th = th;
        }
        try {
            byte[] bArr = new byte[1024];
            while (true) {
                int i2 = inputStream.read(bArr);
                if (i2 == -1) {
                    d(fileOutputStream);
                    StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskWrites);
                    return true;
                }
                fileOutputStream.write(bArr, 0, i2);
            }
        } catch (IOException e3) {
            e = e3;
            fileOutputStream2 = fileOutputStream;
            Log.e("TypefaceCompatUtil", "Error copying resource contents to temp file: " + e.getMessage());
            d(fileOutputStream2);
            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskWrites);
            return false;
        } catch (Throwable th2) {
            th = th2;
            fileOutputStream2 = fileOutputStream;
            d(fileOutputStream2);
            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskWrites);
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final t g(Context context, C0083a c0083a) throws Resources.NotFoundException, ClassNotFoundException {
        j jVar;
        int i2;
        boolean zContainsKey;
        i.e(context, "context");
        C0151n c0151n = new C0151n(c0083a.f1449b);
        Context applicationContext = context.getApplicationContext();
        i.d(applicationContext, "context.applicationContext");
        ExecutorC0137o executorC0137o = (ExecutorC0137o) c0151n.f1898a;
        i.d(executorC0137o, "workTaskExecutor.serialTaskExecutor");
        boolean z2 = context.getResources().getBoolean(R.bool.workmanager_test_configuration);
        androidx.work.t tVar = c0083a.f1450c;
        i.e(tVar, "clock");
        if (z2) {
            jVar = new j(applicationContext, null);
            jVar.f537j = true;
        } else {
            if (!(!l.I("androidx.work.workdb"))) {
                throw new IllegalArgumentException("Cannot build a database with null or empty name. If you are trying to create an in memory database, use Room.inMemoryDatabaseBuilder".toString());
            }
            j jVar2 = new j(applicationContext, "androidx.work.workdb");
            jVar2.f536i = new d(applicationContext);
            jVar = jVar2;
        }
        jVar.f535g = executorC0137o;
        b bVar = new b(tVar);
        ArrayList arrayList = jVar.f532d;
        arrayList.add(bVar);
        jVar.a(Y.d.h);
        jVar.a(new Y.i(applicationContext, 2, 3));
        jVar.a(Y.d.f698i);
        jVar.a(Y.d.f699j);
        jVar.a(new Y.i(applicationContext, 5, 6));
        jVar.a(Y.d.f700k);
        jVar.a(Y.d.f701l);
        jVar.a(Y.d.f702m);
        jVar.a(new Y.i(applicationContext));
        jVar.a(new Y.i(applicationContext, 10, 11));
        jVar.a(Y.d.f694d);
        jVar.a(Y.d.f695e);
        jVar.a(Y.d.f696f);
        jVar.a(Y.d.f697g);
        jVar.f539l = false;
        jVar.f540m = true;
        Executor executor = jVar.f535g;
        if (executor == null && jVar.h == null) {
            M.d dVar = C0247a.f2596c;
            jVar.h = dVar;
            jVar.f535g = dVar;
        } else if (executor != null && jVar.h == null) {
            jVar.h = executor;
        } else if (executor == null) {
            jVar.f535g = jVar.h;
        }
        HashSet hashSet = jVar.f544q;
        LinkedHashSet linkedHashSet = jVar.f543p;
        if (hashSet != null) {
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                int iIntValue = ((Number) it.next()).intValue();
                if (!(!linkedHashSet.contains(Integer.valueOf(iIntValue)))) {
                    throw new IllegalArgumentException(("Inconsistency detected. A Migration was supplied to addMigration(Migration... migrations) that has a start or end version equal to a start version supplied to fallbackToDestructiveMigrationFrom(int... startVersions). Start version: " + iIntValue).toString());
                }
            }
        }
        R.b cVar = jVar.f536i;
        if (cVar == null) {
            cVar = new c(8);
        }
        R.b bVar2 = cVar;
        if (jVar.f541n > 0) {
            if (jVar.f531c != null) {
                throw new IllegalArgumentException("Required value was null.".toString());
            }
            throw new IllegalArgumentException("Cannot create auto-closing database for an in-memory database.".toString());
        }
        boolean z3 = jVar.f537j;
        int i3 = jVar.f538k;
        if (i3 == 0) {
            throw null;
        }
        Context context2 = jVar.f529a;
        i.e(context2, "context");
        if (i3 != 1) {
            i2 = i3;
        } else {
            Object systemService = context2.getSystemService("activity");
            i.c(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
            i2 = !((ActivityManager) systemService).isLowRamDevice() ? 3 : 2;
        }
        Executor executor2 = jVar.f535g;
        if (executor2 == null) {
            throw new IllegalArgumentException("Required value was null.".toString());
        }
        Executor executor3 = jVar.h;
        if (executor3 == null) {
            throw new IllegalArgumentException("Required value was null.".toString());
        }
        N.b bVar3 = new N.b(context2, jVar.f531c, bVar2, jVar.f542o, arrayList, z3, i2, executor2, executor3, jVar.f539l, jVar.f540m, linkedHashSet, jVar.f533e, jVar.f534f);
        Class cls = jVar.f530b;
        i.e(cls, "klass");
        Package r1 = cls.getPackage();
        i.b(r1);
        String name = r1.getName();
        String canonicalName = cls.getCanonicalName();
        i.b(canonicalName);
        i.d(name, "fullPackage");
        if (name.length() != 0) {
            canonicalName = canonicalName.substring(name.length() + 1);
            i.d(canonicalName, "this as java.lang.String).substring(startIndex)");
        }
        String strReplace = canonicalName.replace('.', '_');
        i.d(strReplace, "replace(...)");
        String strConcat = strReplace.concat("_Impl");
        try {
            Class<?> cls2 = Class.forName(name.length() == 0 ? strConcat : name + '.' + strConcat, true, cls.getClassLoader());
            i.c(cls2, "null cannot be cast to non-null type java.lang.Class<T of androidx.room.Room.getGeneratedImplementation>");
            WorkDatabase workDatabase = (WorkDatabase) cls2.newInstance();
            workDatabase.getClass();
            workDatabase.f1483c = workDatabase.e(bVar3);
            Set setI = workDatabase.i();
            BitSet bitSet = new BitSet();
            Iterator it2 = setI.iterator();
            while (true) {
                boolean zHasNext = it2.hasNext();
                LinkedHashMap linkedHashMap = workDatabase.f1487g;
                List list = bVar3.f509n;
                if (zHasNext) {
                    Class cls3 = (Class) it2.next();
                    int size = list.size() - 1;
                    if (size >= 0) {
                        while (true) {
                            int i4 = size - 1;
                            if (cls3.isAssignableFrom(list.get(size).getClass())) {
                                bitSet.set(size);
                                break;
                            }
                            if (i4 < 0) {
                                break;
                            }
                            size = i4;
                        }
                        size = -1;
                    } else {
                        size = -1;
                    }
                    if (size < 0) {
                        throw new IllegalArgumentException(("A required auto migration spec (" + cls3.getCanonicalName() + ") is missing in the database configuration.").toString());
                    }
                    linkedHashMap.put(cls3, list.get(size));
                } else {
                    int size2 = list.size() - 1;
                    if (size2 >= 0) {
                        while (true) {
                            int i5 = size2 - 1;
                            if (!bitSet.get(size2)) {
                                throw new IllegalArgumentException("Unexpected auto migration specs found. Annotate AutoMigrationSpec implementation with @ProvidedAutoMigrationSpec annotation or remove this spec from the builder.".toString());
                            }
                            if (i5 < 0) {
                                break;
                            }
                            size2 = i5;
                        }
                    }
                    for (O.a aVar : workDatabase.g(linkedHashMap)) {
                        int i6 = aVar.f603a;
                        C0003d c0003d = bVar3.f500d;
                        LinkedHashMap linkedHashMap2 = (LinkedHashMap) c0003d.f35b;
                        if (linkedHashMap2.containsKey(Integer.valueOf(i6))) {
                            Map map = (Map) linkedHashMap2.get(Integer.valueOf(i6));
                            if (map == null) {
                                map = o.f2679b;
                            }
                            zContainsKey = map.containsKey(Integer.valueOf(aVar.f604b));
                        } else {
                            zContainsKey = false;
                        }
                        if (!zContainsKey) {
                            c0003d.w(aVar);
                        }
                    }
                    workDatabase.h().setWriteAheadLoggingEnabled(bVar3.f503g == 3);
                    workDatabase.f1486f = bVar3.f501e;
                    workDatabase.f1482b = bVar3.h;
                    i.e(bVar3.f504i, "executor");
                    new ArrayDeque();
                    workDatabase.f1485e = bVar3.f502f;
                    Map mapJ = workDatabase.j();
                    BitSet bitSet2 = new BitSet();
                    Iterator it3 = mapJ.entrySet().iterator();
                    while (true) {
                        boolean zHasNext2 = it3.hasNext();
                        List list2 = bVar3.f508m;
                        if (!zHasNext2) {
                            int size3 = list2.size() - 1;
                            if (size3 >= 0) {
                                while (true) {
                                    int i7 = size3 - 1;
                                    if (!bitSet2.get(size3)) {
                                        throw new IllegalArgumentException("Unexpected type converter " + list2.get(size3) + ". Annotate TypeConverter class with @ProvidedTypeConverter annotation or remove this converter from the builder.");
                                    }
                                    if (i7 < 0) {
                                        break;
                                    }
                                    size3 = i7;
                                }
                            }
                            Context applicationContext2 = context.getApplicationContext();
                            i.d(applicationContext2, "context.applicationContext");
                            C0151n c0151n2 = new C0151n(applicationContext2, c0151n);
                            Y.h hVar = new Y.h(context.getApplicationContext(), c0083a, c0151n, workDatabase);
                            String str = m.f735a;
                            b0.b bVar4 = new b0.b(context, workDatabase, c0083a);
                            h0.m.a(context, SystemJobService.class, true);
                            s.d().a(m.f735a, "Created SystemJobScheduler and enabled SystemJobService");
                            return new t(context.getApplicationContext(), c0083a, c0151n, workDatabase, AbstractC0275g.K(bVar4, new Z.c(context, c0083a, c0151n2, hVar, new C0156s(hVar, c0151n), c0151n)), hVar, c0151n2);
                        }
                        Map.Entry entry = (Map.Entry) it3.next();
                        Class cls4 = (Class) entry.getKey();
                        for (Class cls5 : (List) entry.getValue()) {
                            int size4 = list2.size() - 1;
                            if (size4 >= 0) {
                                while (true) {
                                    int i8 = size4 - 1;
                                    if (cls5.isAssignableFrom(list2.get(size4).getClass())) {
                                        bitSet2.set(size4);
                                        break;
                                    }
                                    if (i8 < 0) {
                                        break;
                                    }
                                    size4 = i8;
                                }
                                size4 = -1;
                            } else {
                                size4 = -1;
                            }
                            if (!(size4 >= 0)) {
                                throw new IllegalArgumentException(("A required type converter (" + cls5 + ") for " + cls4.getCanonicalName() + " is missing in the database configuration.").toString());
                            }
                            workDatabase.f1489j.put(cls5, list2.get(size4));
                        }
                    }
                }
            }
        } catch (ClassNotFoundException unused) {
            throw new RuntimeException("Cannot find implementation for " + cls.getCanonicalName() + ". " + strConcat + " does not exist");
        } catch (IllegalAccessException unused2) {
            throw new RuntimeException("Cannot access the constructor " + cls + ".canonicalName");
        } catch (InstantiationException unused3) {
            throw new RuntimeException("Failed to create an instance of " + cls + ".canonicalName");
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static boolean h(View view, KeyEvent keyEvent) {
        WeakReference weakReference;
        ArrayList arrayList;
        int size;
        int iIndexOfKey;
        WeakHashMap weakHashMap = V.f20a;
        if (Build.VERSION.SDK_INT >= 28) {
            return false;
        }
        ArrayList arrayList2 = U.f16d;
        U u2 = (U) view.getTag(R.id.tag_unhandled_key_event_manager);
        if (u2 == null) {
            u2 = new U();
            u2.f17a = null;
            u2.f18b = null;
            u2.f19c = null;
            view.setTag(R.id.tag_unhandled_key_event_manager, u2);
        }
        WeakReference weakReference2 = u2.f19c;
        if (weakReference2 != null && weakReference2.get() == keyEvent) {
            return false;
        }
        u2.f19c = new WeakReference(keyEvent);
        if (u2.f18b == null) {
            u2.f18b = new SparseArray();
        }
        SparseArray sparseArray = u2.f18b;
        if (keyEvent.getAction() != 1 || (iIndexOfKey = sparseArray.indexOfKey(keyEvent.getKeyCode())) < 0) {
            weakReference = null;
        } else {
            weakReference = (WeakReference) sparseArray.valueAt(iIndexOfKey);
            sparseArray.removeAt(iIndexOfKey);
        }
        if (weakReference == null) {
            weakReference = (WeakReference) sparseArray.get(keyEvent.getKeyCode());
        }
        if (weakReference == null) {
            return false;
        }
        View view2 = (View) weakReference.get();
        if (view2 == null || !view2.isAttachedToWindow() || (arrayList = (ArrayList) view2.getTag(R.id.tag_unhandled_key_listeners)) == null || (size = arrayList.size() - 1) < 0) {
            return true;
        }
        I0.a.d(arrayList.get(size));
        throw null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static boolean i(InterfaceC0012m interfaceC0012m, View view, Window.Callback callback, KeyEvent keyEvent) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException, InvocationTargetException {
        DialogInterface.OnKeyListener onKeyListener;
        boolean zBooleanValue = false;
        if (interfaceC0012m == null) {
            return false;
        }
        if (Build.VERSION.SDK_INT >= 28) {
            return interfaceC0012m.superDispatchKeyEvent(keyEvent);
        }
        if (!(callback instanceof Activity)) {
            if (!(callback instanceof Dialog)) {
                return (view != null && V.b(view, keyEvent)) || interfaceC0012m.superDispatchKeyEvent(keyEvent);
            }
            Dialog dialog = (Dialog) callback;
            if (!f815c) {
                try {
                    Field declaredField = Dialog.class.getDeclaredField("mOnKeyListener");
                    f816d = declaredField;
                    declaredField.setAccessible(true);
                } catch (NoSuchFieldException unused) {
                }
                f815c = true;
            }
            Field field = f816d;
            if (field != null) {
                try {
                    onKeyListener = (DialogInterface.OnKeyListener) field.get(dialog);
                } catch (IllegalAccessException unused2) {
                }
            } else {
                onKeyListener = null;
            }
            if (onKeyListener != null && onKeyListener.onKey(dialog, keyEvent.getKeyCode(), keyEvent)) {
                return true;
            }
            Window window = dialog.getWindow();
            if (window.superDispatchKeyEvent(keyEvent)) {
                return true;
            }
            View decorView = window.getDecorView();
            if (V.b(decorView, keyEvent)) {
                return true;
            }
            return keyEvent.dispatch(dialog, decorView != null ? decorView.getKeyDispatcherState() : null, dialog);
        }
        Activity activity = (Activity) callback;
        activity.onUserInteraction();
        Window window2 = activity.getWindow();
        if (window2.hasFeature(8)) {
            ActionBar actionBar = activity.getActionBar();
            if (keyEvent.getKeyCode() == 82 && actionBar != null) {
                if (!f813a) {
                    try {
                        f814b = actionBar.getClass().getMethod("onMenuKeyEvent", KeyEvent.class);
                    } catch (NoSuchMethodException unused3) {
                    }
                    f813a = true;
                }
                Method method = f814b;
                if (method != null) {
                    try {
                        Object objInvoke = method.invoke(actionBar, keyEvent);
                        if (objInvoke != null) {
                            zBooleanValue = ((Boolean) objInvoke).booleanValue();
                        }
                    } catch (IllegalAccessException | InvocationTargetException unused4) {
                    }
                }
                if (zBooleanValue) {
                    return true;
                }
            }
        }
        if (window2.superDispatchKeyEvent(keyEvent)) {
            return true;
        }
        View decorView2 = window2.getDecorView();
        if (V.b(decorView2, keyEvent)) {
            return true;
        }
        return keyEvent.dispatch(activity, decorView2 != null ? decorView2.getKeyDispatcherState() : null, activity);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0065 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0072 A[Catch: all -> 0x0035, TryCatch #0 {all -> 0x0035, blocks: (B:13:0x002f, B:24:0x0055, B:28:0x006a, B:30:0x0072, B:32:0x0078, B:34:0x007e, B:37:0x008f, B:39:0x0097, B:40:0x009e, B:41:0x00a0, B:42:0x00a1, B:43:0x00ac, B:20:0x0048, B:23:0x004f), top: B:58:0x0021 }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r9v4, types: [I0.u] */
    /* JADX WARN: Type inference failed for: r9v6, types: [I0.u] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:35:0x008c -> B:14:0x0032). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object j(f fVar, r rVar, boolean z2, q0.d dVar) {
        g gVar;
        I0.b it;
        r rVar2;
        I0.b bVar;
        f fVar2;
        r rVar3;
        Object objB;
        if (dVar instanceof g) {
            gVar = (g) dVar;
            int i2 = gVar.f363j;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                gVar.f363j = i2 - Integer.MIN_VALUE;
            } else {
                gVar = new g(dVar);
            }
        }
        Object obj = gVar.f362i;
        r0.a aVar = r0.a.f2796b;
        int i3 = gVar.f363j;
        try {
            if (i3 == 0) {
                C.G(obj);
                it = rVar.f341e.iterator();
                rVar3 = rVar;
                gVar.f359e = fVar;
                gVar.f360f = rVar3;
                gVar.f361g = it;
                gVar.h = z2;
                gVar.f363j = 1;
                objB = it.b(gVar);
                if (objB == aVar) {
                }
            } else if (i3 == 1) {
                z2 = gVar.h;
                bVar = gVar.f361g;
                ?? r9 = gVar.f360f;
                fVar2 = gVar.f359e;
                C.G(obj);
                rVar2 = r9;
                if (!((Boolean) obj).booleanValue()) {
                }
            } else {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                z2 = gVar.h;
                bVar = gVar.f361g;
                ?? r92 = gVar.f360f;
                fVar2 = gVar.f359e;
                C.G(obj);
                r rVar4 = r92;
                it = bVar;
                fVar = fVar2;
                rVar3 = rVar4;
                gVar.f359e = fVar;
                gVar.f360f = rVar3;
                gVar.f361g = it;
                gVar.h = z2;
                gVar.f363j = 1;
                objB = it.b(gVar);
                if (objB == aVar) {
                    return aVar;
                }
                fVar2 = fVar;
                bVar = it;
                obj = objB;
                rVar2 = rVar3;
                if (!((Boolean) obj).booleanValue()) {
                    if (z2) {
                        rVar2.a(null);
                    }
                    return m0.g.f2624a;
                }
                Object obj2 = bVar.f291b;
                x xVar = I0.g.f325p;
                if (obj2 == xVar) {
                    throw new IllegalStateException("`hasNext()` has not been invoked".toString());
                }
                bVar.f291b = xVar;
                if (obj2 == I0.g.f321l) {
                    Throwable thR = bVar.f293d.r();
                    if (thR == null) {
                        thR = new n("Channel was closed");
                    }
                    int i4 = w.f445a;
                    throw thR;
                }
                gVar.f359e = fVar2;
                gVar.f360f = rVar2;
                gVar.f361g = bVar;
                gVar.h = z2;
                gVar.f363j = 2;
                rVar4 = rVar2;
                if (fVar2.a(obj2, gVar) == aVar) {
                    return aVar;
                }
                it = bVar;
                fVar = fVar2;
                rVar3 = rVar4;
                gVar.f359e = fVar;
                gVar.f360f = rVar3;
                gVar.f361g = it;
                gVar.h = z2;
                gVar.f363j = 1;
                objB = it.b(gVar);
                if (objB == aVar) {
                }
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                if (z2) {
                    CancellationException cancellationException = th instanceof CancellationException ? th : null;
                    if (cancellationException == null) {
                        cancellationException = new CancellationException("Channel was consumed, consumer had failed");
                        cancellationException.initCause(th);
                    }
                    rVar.a(cancellationException);
                }
                throw th2;
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0047, code lost:
    
        if (r5.f2825c == r8.hashCode()) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ColorStateList k(Context context, int i2) throws Resources.NotFoundException {
        ColorStateList colorStateListA;
        ColorStateList colorStateList;
        s.j jVar;
        Resources resources = context.getResources();
        Resources.Theme theme = context.getTheme();
        k kVar = new k(resources, theme);
        synchronized (s.m.f2830c) {
            try {
                SparseArray sparseArray = (SparseArray) s.m.f2829b.get(kVar);
                colorStateListA = null;
                if (sparseArray == null || sparseArray.size() <= 0 || (jVar = (s.j) sparseArray.get(i2)) == null) {
                    colorStateList = null;
                } else {
                    if (jVar.f2824b.equals(resources.getConfiguration())) {
                        if (theme != null || jVar.f2825c != 0) {
                            if (theme != null) {
                            }
                        }
                        colorStateList = jVar.f2823a;
                    }
                    sparseArray.remove(i2);
                    colorStateList = null;
                }
            } finally {
            }
        }
        if (colorStateList != null) {
            return colorStateList;
        }
        ThreadLocal threadLocal = s.m.f2828a;
        TypedValue typedValue = (TypedValue) threadLocal.get();
        if (typedValue == null) {
            typedValue = new TypedValue();
            threadLocal.set(typedValue);
        }
        resources.getValue(i2, typedValue, true);
        int i3 = typedValue.type;
        if (i3 < 28 || i3 > 31) {
            try {
                colorStateListA = AbstractC0302c.a(resources, resources.getXml(i2), theme);
            } catch (Exception e2) {
                Log.w("ResourcesCompat", "Failed to inflate ColorStateList, leaving it to the framework", e2);
            }
        }
        if (colorStateListA == null) {
            return AbstractC0308i.b(resources, i2, theme);
        }
        synchronized (s.m.f2830c) {
            try {
                WeakHashMap weakHashMap = s.m.f2829b;
                SparseArray sparseArray2 = (SparseArray) weakHashMap.get(kVar);
                if (sparseArray2 == null) {
                    sparseArray2 = new SparseArray();
                    weakHashMap.put(kVar, sparseArray2);
                }
                sparseArray2.append(i2, new s.j(colorStateListA, kVar.f2826a.getConfiguration(), theme));
            } finally {
            }
        }
        return colorStateListA;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final int l(Cursor cursor, String str) {
        String string;
        i.e(cursor, "c");
        int columnIndex = cursor.getColumnIndex(str);
        if (columnIndex < 0) {
            columnIndex = cursor.getColumnIndex("`" + str + '`');
            if (columnIndex < 0) {
                int i2 = -1;
                if (Build.VERSION.SDK_INT <= 25 && str.length() != 0) {
                    String[] columnNames = cursor.getColumnNames();
                    i.d(columnNames, "columnNames");
                    String strConcat = ".".concat(str);
                    String str2 = "." + str + '`';
                    int length = columnNames.length;
                    int i3 = 0;
                    int i4 = 0;
                    while (i3 < length) {
                        String str3 = columnNames[i3];
                        int i5 = i4 + 1;
                        if (str3.length() >= str.length() + 2) {
                            i.e(strConcat, "suffix");
                            if (!str3.endsWith(strConcat)) {
                                if (str3.charAt(0) == '`') {
                                    i.e(str2, "suffix");
                                    if (str3.endsWith(str2)) {
                                    }
                                } else {
                                    continue;
                                }
                            }
                            i2 = i4;
                            break;
                        }
                        i3++;
                        i4 = i5;
                    }
                }
                columnIndex = i2;
            }
        }
        if (columnIndex >= 0) {
            return columnIndex;
        }
        try {
            String[] columnNames2 = cursor.getColumnNames();
            i.d(columnNames2, "c.columnNames");
            StringBuilder sb = new StringBuilder();
            sb.append((CharSequence) "");
            int i6 = 0;
            for (String str4 : columnNames2) {
                i6++;
                if (i6 > 1) {
                    sb.append((CharSequence) ", ");
                }
                AbstractC0143f.b(sb, str4, null);
            }
            sb.append((CharSequence) "");
            string = sb.toString();
            i.d(string, "toString(...)");
        } catch (Exception e2) {
            Log.d("RoomCursorUtil", "Cannot collect column names for debug purposes", e2);
            string = "unknown";
        }
        throw new IllegalArgumentException("column '" + str + "' does not exist. Available columns: " + string);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static float m(EdgeEffect edgeEffect) {
        if (Build.VERSION.SDK_INT >= 31) {
            return F.f.b(edgeEffect);
        }
        return 0.0f;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static Drawable n(Context context, int i2) {
        return N0.c().e(context, i2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static Set o() {
        try {
            Object objInvoke = Class.forName("android.text.EmojiConsistency").getMethod("getEmojiConsistencySet", null).invoke(null, null);
            if (objInvoke == null) {
                return Collections.emptySet();
            }
            Set set = (Set) objInvoke;
            Iterator it = set.iterator();
            while (it.hasNext()) {
                if (!(it.next() instanceof int[])) {
                    return Collections.emptySet();
                }
            }
            return set;
        } catch (Throwable unused) {
            return Collections.emptySet();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static File q(Context context) {
        File cacheDir = context.getCacheDir();
        if (cacheDir == null) {
            return null;
        }
        String str = ".font" + Process.myPid() + "-" + Process.myTid() + "-";
        for (int i2 = 0; i2 < 100; i2++) {
            File file = new File(cacheDir, str + i2);
            if (file.createNewFile()) {
                return file;
            }
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static S.c r(C0003d c0003d, SQLiteDatabase sQLiteDatabase) {
        i.e(c0003d, "refHolder");
        i.e(sQLiteDatabase, "sqLiteDatabase");
        S.c cVar = (S.c) c0003d.f35b;
        if (cVar != null && i.a(cVar.f651b, sQLiteDatabase)) {
            return cVar;
        }
        S.c cVar2 = new S.c(sQLiteDatabase);
        c0003d.f35b = cVar2;
        return cVar2;
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[INVOKE, MOVE_EXCEPTION, INVOKE, MOVE_EXCEPTION] complete} */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static MappedByteBuffer s(Context context, Uri uri) throws IOException {
        try {
            ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(uri, "r", null);
            if (parcelFileDescriptorOpenFileDescriptor == null) {
                if (parcelFileDescriptorOpenFileDescriptor != null) {
                    parcelFileDescriptorOpenFileDescriptor.close();
                }
                return null;
            }
            try {
                FileInputStream fileInputStream = new FileInputStream(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor());
                try {
                    FileChannel channel = fileInputStream.getChannel();
                    MappedByteBuffer map = channel.map(FileChannel.MapMode.READ_ONLY, 0L, channel.size());
                    fileInputStream.close();
                    parcelFileDescriptorOpenFileDescriptor.close();
                    return map;
                } finally {
                }
            } finally {
            }
        } catch (IOException unused) {
            return null;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void t(InputConnection inputConnection, EditorInfo editorInfo, View view) {
        if (inputConnection == null || editorInfo.hintText != null) {
            return;
        }
        for (ViewParent parent = view.getParent(); parent instanceof View; parent = parent.getParent()) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static float u(EdgeEffect edgeEffect, float f2, float f3) {
        if (Build.VERSION.SDK_INT >= 31) {
            return F.f.c(edgeEffect, f2, f3);
        }
        F.e.a(edgeEffect, f2, f3);
        return f2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static q0.i v(q0.i iVar, q0.i iVar2) {
        i.e(iVar2, "context");
        return iVar2 == q0.j.f2793b ? iVar : (q0.i) iVar2.k(iVar, q0.b.f2788d);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final String w(BufferedReader bufferedReader) throws IOException {
        StringWriter stringWriter = new StringWriter();
        char[] cArr = new char[8192];
        int i2 = bufferedReader.read(cArr);
        while (i2 >= 0) {
            stringWriter.write(cArr, 0, i2);
            i2 = bufferedReader.read(cArr);
        }
        String string = stringWriter.toString();
        i.d(string, "toString(...)");
        return string;
    }

    public abstract InputFilter[] p(InputFilter[] inputFilterArr);

    public abstract void x(boolean z2);

    public abstract void y(boolean z2);
}
