package androidx.activity.result;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import androidx.lifecycle.AbstractC0075o;
import androidx.lifecycle.C0081v;
import androidx.lifecycle.EnumC0073m;
import androidx.lifecycle.EnumC0074n;
import androidx.lifecycle.InterfaceC0079t;
import androidx.lifecycle.r;
import d.AbstractC0102a;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Random;

/* loaded from: classes.dex */
public abstract class g {

    /* renamed from: a, reason: collision with root package name */
    public Random f924a = new Random();

    /* renamed from: b, reason: collision with root package name */
    public final HashMap f925b = new HashMap();

    /* renamed from: c, reason: collision with root package name */
    public final HashMap f926c = new HashMap();

    /* renamed from: d, reason: collision with root package name */
    public final HashMap f927d = new HashMap();

    /* renamed from: e, reason: collision with root package name */
    public ArrayList f928e = new ArrayList();

    /* renamed from: f, reason: collision with root package name */
    public final transient HashMap f929f = new HashMap();

    /* renamed from: g, reason: collision with root package name */
    public final HashMap f930g = new HashMap();
    public final Bundle h = new Bundle();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean a(int i2, int i3, Intent intent) {
        b bVar;
        String str = (String) this.f925b.get(Integer.valueOf(i2));
        if (str == null) {
            return false;
        }
        e eVar = (e) this.f929f.get(str);
        if (eVar == null || (bVar = eVar.f920a) == null || !this.f928e.contains(str)) {
            this.f930g.remove(str);
            this.h.putParcelable(str, new a(intent, i3));
            return true;
        }
        bVar.a(eVar.f921b.c(intent, i3));
        this.f928e.remove(str);
        return true;
    }

    public abstract void b(int i2, AbstractC0102a abstractC0102a, Object obj);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final d c(final String str, InterfaceC0079t interfaceC0079t, final AbstractC0102a abstractC0102a, final b bVar) {
        AbstractC0075o lifecycle = interfaceC0079t.getLifecycle();
        C0081v c0081v = (C0081v) lifecycle;
        if (c0081v.f1407c.compareTo(EnumC0074n.f1399e) >= 0) {
            throw new IllegalStateException("LifecycleOwner " + interfaceC0079t + " is attempting to register while current state is " + c0081v.f1407c + ". LifecycleOwners must call register before they are STARTED.");
        }
        e(str);
        HashMap map = this.f927d;
        f fVar = (f) map.get(str);
        if (fVar == null) {
            fVar = new f(lifecycle);
        }
        r rVar = new r() { // from class: androidx.activity.result.ActivityResultRegistry$1
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // androidx.lifecycle.r
            public final void b(InterfaceC0079t interfaceC0079t2, EnumC0073m enumC0073m) {
                boolean zEquals = EnumC0073m.ON_START.equals(enumC0073m);
                String str2 = str;
                g gVar = this.f913e;
                if (!zEquals) {
                    if (EnumC0073m.ON_STOP.equals(enumC0073m)) {
                        gVar.f929f.remove(str2);
                        return;
                    } else {
                        if (EnumC0073m.ON_DESTROY.equals(enumC0073m)) {
                            gVar.f(str2);
                            return;
                        }
                        return;
                    }
                }
                HashMap map2 = gVar.f929f;
                b bVar2 = bVar;
                AbstractC0102a abstractC0102a2 = abstractC0102a;
                map2.put(str2, new e(abstractC0102a2, bVar2));
                HashMap map3 = gVar.f930g;
                if (map3.containsKey(str2)) {
                    Object obj = map3.get(str2);
                    map3.remove(str2);
                    bVar2.a(obj);
                }
                Bundle bundle = gVar.h;
                a aVar = (a) bundle.getParcelable(str2);
                if (aVar != null) {
                    bundle.remove(str2);
                    bVar2.a(abstractC0102a2.c(aVar.f915b, aVar.f914a));
                }
            }
        };
        fVar.f922a.a(rVar);
        fVar.f923b.add(rVar);
        map.put(str, fVar);
        return new d(this, str, abstractC0102a, 0);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final d d(String str, AbstractC0102a abstractC0102a, b bVar) {
        e(str);
        this.f929f.put(str, new e(abstractC0102a, bVar));
        HashMap map = this.f930g;
        if (map.containsKey(str)) {
            Object obj = map.get(str);
            map.remove(str);
            bVar.a(obj);
        }
        Bundle bundle = this.h;
        a aVar = (a) bundle.getParcelable(str);
        if (aVar != null) {
            bundle.remove(str);
            bVar.a(abstractC0102a.c(aVar.f915b, aVar.f914a));
        }
        return new d(this, str, abstractC0102a, 1);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void e(String str) {
        HashMap map = this.f926c;
        if (((Integer) map.get(str)) != null) {
            return;
        }
        int iNextInt = this.f924a.nextInt(2147418112);
        while (true) {
            int i2 = iNextInt + 65536;
            HashMap map2 = this.f925b;
            if (!map2.containsKey(Integer.valueOf(i2))) {
                map2.put(Integer.valueOf(i2), str);
                map.put(str, Integer.valueOf(i2));
                return;
            }
            iNextInt = this.f924a.nextInt(2147418112);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void f(String str) {
        Integer num;
        if (!this.f928e.contains(str) && (num = (Integer) this.f926c.remove(str)) != null) {
            this.f925b.remove(num);
        }
        this.f929f.remove(str);
        HashMap map = this.f930g;
        if (map.containsKey(str)) {
            Log.w("ActivityResultRegistry", "Dropping pending result for request " + str + ": " + map.get(str));
            map.remove(str);
        }
        Bundle bundle = this.h;
        if (bundle.containsKey(str)) {
            Log.w("ActivityResultRegistry", "Dropping pending result for request " + str + ": " + bundle.getParcelable(str));
            bundle.remove(str);
        }
        HashMap map2 = this.f927d;
        f fVar = (f) map2.get(str);
        if (fVar != null) {
            ArrayList arrayList = fVar.f923b;
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                fVar.f922a.b((r) it.next());
            }
            arrayList.clear();
            map2.remove(str);
        }
    }
}
