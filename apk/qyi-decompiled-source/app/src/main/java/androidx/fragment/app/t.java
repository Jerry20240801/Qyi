package androidx.fragment.app;

import android.os.Looper;
import androidx.lifecycle.EnumC0074n;
import java.io.PrintWriter;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import q.C0284A;
import z.InterfaceC0319a;

/* loaded from: classes.dex */
public abstract class t {

    /* renamed from: A, reason: collision with root package name */
    public boolean f1267A;

    /* renamed from: B, reason: collision with root package name */
    public ArrayList f1268B;

    /* renamed from: C, reason: collision with root package name */
    public ArrayList f1269C;

    /* renamed from: D, reason: collision with root package name */
    public ArrayList f1270D;

    /* renamed from: E, reason: collision with root package name */
    public w f1271E;

    /* renamed from: F, reason: collision with root package name */
    public final F.b f1272F;

    /* renamed from: b, reason: collision with root package name */
    public boolean f1274b;

    /* renamed from: d, reason: collision with root package name */
    public ArrayList f1276d;

    /* renamed from: f, reason: collision with root package name */
    public androidx.activity.r f1278f;

    /* renamed from: k, reason: collision with root package name */
    public final CopyOnWriteArrayList f1282k;

    /* renamed from: l, reason: collision with root package name */
    public final m f1283l;

    /* renamed from: m, reason: collision with root package name */
    public final m f1284m;

    /* renamed from: n, reason: collision with root package name */
    public final m f1285n;

    /* renamed from: o, reason: collision with root package name */
    public final m f1286o;

    /* renamed from: p, reason: collision with root package name */
    public final p f1287p;

    /* renamed from: q, reason: collision with root package name */
    public int f1288q;

    /* renamed from: r, reason: collision with root package name */
    public h f1289r;

    /* renamed from: s, reason: collision with root package name */
    public h f1290s;

    /* renamed from: t, reason: collision with root package name */
    public final q f1291t;

    /* renamed from: u, reason: collision with root package name */
    public androidx.activity.result.d f1292u;

    /* renamed from: v, reason: collision with root package name */
    public androidx.activity.result.d f1293v;

    /* renamed from: w, reason: collision with root package name */
    public androidx.activity.result.d f1294w;

    /* renamed from: x, reason: collision with root package name */
    public ArrayDeque f1295x;

    /* renamed from: y, reason: collision with root package name */
    public boolean f1296y;

    /* renamed from: z, reason: collision with root package name */
    public boolean f1297z;

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f1273a = new ArrayList();

    /* renamed from: c, reason: collision with root package name */
    public final y f1275c = new y();

    /* renamed from: e, reason: collision with root package name */
    public final l f1277e = new l(this);

    /* renamed from: g, reason: collision with root package name */
    public final o f1279g = new o(this);
    public final AtomicInteger h = new AtomicInteger();

    /* renamed from: i, reason: collision with root package name */
    public final Map f1280i = Collections.synchronizedMap(new HashMap());

    /* renamed from: j, reason: collision with root package name */
    public final Map f1281j = Collections.synchronizedMap(new HashMap());

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Type inference failed for: r0v12, types: [androidx.fragment.app.m] */
    /* JADX WARN: Type inference failed for: r0v13, types: [androidx.fragment.app.m] */
    /* JADX WARN: Type inference failed for: r0v14, types: [androidx.fragment.app.m] */
    /* JADX WARN: Type inference failed for: r0v15, types: [androidx.fragment.app.m] */
    public t() {
        Collections.synchronizedMap(new HashMap());
        new CopyOnWriteArrayList();
        this.f1282k = new CopyOnWriteArrayList();
        final int i2 = 0;
        this.f1283l = new InterfaceC0319a(this) { // from class: androidx.fragment.app.m

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ t f1257b;

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            {
                this.f1257b = this;
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // z.InterfaceC0319a
            public final void a(Object obj) {
                switch (i2) {
                    case 0:
                        Iterator it = this.f1257b.f1275c.c().iterator();
                        while (it.hasNext()) {
                            I0.a.d(it.next());
                        }
                        break;
                    case 1:
                        t tVar = this.f1257b;
                        tVar.getClass();
                        if (((Integer) obj).intValue() == 80) {
                            Iterator it2 = tVar.f1275c.c().iterator();
                            while (it2.hasNext()) {
                                I0.a.d(it2.next());
                            }
                            break;
                        }
                        break;
                    case 2:
                        t tVar2 = this.f1257b;
                        tVar2.getClass();
                        boolean z2 = ((q.k) obj).f2757a;
                        Iterator it3 = tVar2.f1275c.c().iterator();
                        while (it3.hasNext()) {
                            I0.a.d(it3.next());
                        }
                        break;
                    default:
                        t tVar3 = this.f1257b;
                        tVar3.getClass();
                        boolean z3 = ((C0284A) obj).f2740a;
                        Iterator it4 = tVar3.f1275c.c().iterator();
                        while (it4.hasNext()) {
                            I0.a.d(it4.next());
                        }
                        break;
                }
            }
        };
        final int i3 = 1;
        this.f1284m = new InterfaceC0319a(this) { // from class: androidx.fragment.app.m

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ t f1257b;

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            {
                this.f1257b = this;
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // z.InterfaceC0319a
            public final void a(Object obj) {
                switch (i3) {
                    case 0:
                        Iterator it = this.f1257b.f1275c.c().iterator();
                        while (it.hasNext()) {
                            I0.a.d(it.next());
                        }
                        break;
                    case 1:
                        t tVar = this.f1257b;
                        tVar.getClass();
                        if (((Integer) obj).intValue() == 80) {
                            Iterator it2 = tVar.f1275c.c().iterator();
                            while (it2.hasNext()) {
                                I0.a.d(it2.next());
                            }
                            break;
                        }
                        break;
                    case 2:
                        t tVar2 = this.f1257b;
                        tVar2.getClass();
                        boolean z2 = ((q.k) obj).f2757a;
                        Iterator it3 = tVar2.f1275c.c().iterator();
                        while (it3.hasNext()) {
                            I0.a.d(it3.next());
                        }
                        break;
                    default:
                        t tVar3 = this.f1257b;
                        tVar3.getClass();
                        boolean z3 = ((C0284A) obj).f2740a;
                        Iterator it4 = tVar3.f1275c.c().iterator();
                        while (it4.hasNext()) {
                            I0.a.d(it4.next());
                        }
                        break;
                }
            }
        };
        final int i4 = 2;
        this.f1285n = new InterfaceC0319a(this) { // from class: androidx.fragment.app.m

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ t f1257b;

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            {
                this.f1257b = this;
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // z.InterfaceC0319a
            public final void a(Object obj) {
                switch (i4) {
                    case 0:
                        Iterator it = this.f1257b.f1275c.c().iterator();
                        while (it.hasNext()) {
                            I0.a.d(it.next());
                        }
                        break;
                    case 1:
                        t tVar = this.f1257b;
                        tVar.getClass();
                        if (((Integer) obj).intValue() == 80) {
                            Iterator it2 = tVar.f1275c.c().iterator();
                            while (it2.hasNext()) {
                                I0.a.d(it2.next());
                            }
                            break;
                        }
                        break;
                    case 2:
                        t tVar2 = this.f1257b;
                        tVar2.getClass();
                        boolean z2 = ((q.k) obj).f2757a;
                        Iterator it3 = tVar2.f1275c.c().iterator();
                        while (it3.hasNext()) {
                            I0.a.d(it3.next());
                        }
                        break;
                    default:
                        t tVar3 = this.f1257b;
                        tVar3.getClass();
                        boolean z3 = ((C0284A) obj).f2740a;
                        Iterator it4 = tVar3.f1275c.c().iterator();
                        while (it4.hasNext()) {
                            I0.a.d(it4.next());
                        }
                        break;
                }
            }
        };
        final int i5 = 3;
        this.f1286o = new InterfaceC0319a(this) { // from class: androidx.fragment.app.m

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ t f1257b;

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            {
                this.f1257b = this;
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // z.InterfaceC0319a
            public final void a(Object obj) {
                switch (i5) {
                    case 0:
                        Iterator it = this.f1257b.f1275c.c().iterator();
                        while (it.hasNext()) {
                            I0.a.d(it.next());
                        }
                        break;
                    case 1:
                        t tVar = this.f1257b;
                        tVar.getClass();
                        if (((Integer) obj).intValue() == 80) {
                            Iterator it2 = tVar.f1275c.c().iterator();
                            while (it2.hasNext()) {
                                I0.a.d(it2.next());
                            }
                            break;
                        }
                        break;
                    case 2:
                        t tVar2 = this.f1257b;
                        tVar2.getClass();
                        boolean z2 = ((q.k) obj).f2757a;
                        Iterator it3 = tVar2.f1275c.c().iterator();
                        while (it3.hasNext()) {
                            I0.a.d(it3.next());
                        }
                        break;
                    default:
                        t tVar3 = this.f1257b;
                        tVar3.getClass();
                        boolean z3 = ((C0284A) obj).f2740a;
                        Iterator it4 = tVar3.f1275c.c().iterator();
                        while (it4.hasNext()) {
                            I0.a.d(it4.next());
                        }
                        break;
                }
            }
        };
        this.f1287p = new p(this);
        this.f1288q = -1;
        this.f1291t = new q(this);
        this.f1295x = new ArrayDeque();
        this.f1272F = new F.b(3, this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a() {
        this.f1274b = false;
        this.f1269C.clear();
        this.f1268B.clear();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final HashSet b() {
        HashSet hashSet = new HashSet();
        Iterator it = this.f1275c.b().iterator();
        if (!it.hasNext()) {
            return hashSet;
        }
        I0.a.d(it.next());
        throw null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void c(int i2) {
        try {
            this.f1274b = true;
            Iterator it = this.f1275c.f1322b.values().iterator();
            while (it.hasNext()) {
                I0.a.d(it.next());
            }
            i(i2, false);
            Iterator it2 = b().iterator();
            if (it2.hasNext()) {
                ((C) it2.next()).a();
                throw null;
            }
            this.f1274b = false;
            f(true);
        } catch (Throwable th) {
            this.f1274b = false;
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void d(String str, PrintWriter printWriter) {
        int size;
        String str2 = str + "    ";
        y yVar = this.f1275c;
        yVar.getClass();
        HashMap map = yVar.f1322b;
        if (!map.isEmpty()) {
            printWriter.print(str);
            printWriter.println("Active Fragments:");
            Iterator it = map.values().iterator();
            while (it.hasNext()) {
                I0.a.d(it.next());
                printWriter.print(str);
                printWriter.println("null");
            }
        }
        ArrayList arrayList = yVar.f1321a;
        int size2 = arrayList.size();
        if (size2 > 0) {
            printWriter.print(str);
            printWriter.println("Added Fragments:");
            if (size2 > 0) {
                I0.a.d(arrayList.get(0));
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(0);
                printWriter.print(": ");
                throw null;
            }
        }
        ArrayList arrayList2 = this.f1276d;
        if (arrayList2 != null && (size = arrayList2.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Back Stack:");
            for (int i2 = 0; i2 < size; i2++) {
                C0058a c0058a = (C0058a) this.f1276d.get(i2);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i2);
                printWriter.print(": ");
                printWriter.println(c0058a.toString());
                c0058a.b(str2, printWriter, true);
            }
        }
        printWriter.print(str);
        printWriter.println("Back Stack Index: " + this.h.get());
        synchronized (this.f1273a) {
            try {
                int size3 = this.f1273a.size();
                if (size3 > 0) {
                    printWriter.print(str);
                    printWriter.println("Pending Actions:");
                    for (int i3 = 0; i3 < size3; i3++) {
                        C0058a c0058a2 = (C0058a) this.f1273a.get(i3);
                        printWriter.print(str);
                        printWriter.print("  #");
                        printWriter.print(i3);
                        printWriter.print(": ");
                        printWriter.println(c0058a2);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        printWriter.print(str);
        printWriter.println("FragmentManager misc state:");
        printWriter.print(str);
        printWriter.print("  mHost=");
        printWriter.println(this.f1289r);
        printWriter.print(str);
        printWriter.print("  mContainer=");
        printWriter.println(this.f1290s);
        printWriter.print(str);
        printWriter.print("  mCurState=");
        printWriter.print(this.f1288q);
        printWriter.print(" mStateSaved=");
        printWriter.print(this.f1296y);
        printWriter.print(" mStopped=");
        printWriter.print(this.f1297z);
        printWriter.print(" mDestroyed=");
        printWriter.println(this.f1267A);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void e(boolean z2) {
        if (this.f1274b) {
            throw new IllegalStateException("FragmentManager is already executing transactions");
        }
        if (this.f1289r == null) {
            if (!this.f1267A) {
                throw new IllegalStateException("FragmentManager has not been attached to a host.");
            }
            throw new IllegalStateException("FragmentManager has been destroyed");
        }
        if (Looper.myLooper() != this.f1289r.f1247b.getLooper()) {
            throw new IllegalStateException("Must be called from main thread of fragment host");
        }
        if (!z2 && (this.f1296y || this.f1297z)) {
            throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
        }
        if (this.f1268B == null) {
            this.f1268B = new ArrayList();
            this.f1269C = new ArrayList();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean f(boolean z2) {
        boolean z3;
        e(z2);
        boolean z4 = false;
        while (true) {
            ArrayList arrayList = this.f1268B;
            ArrayList arrayList2 = this.f1269C;
            synchronized (this.f1273a) {
                if (this.f1273a.isEmpty()) {
                    z3 = false;
                } else {
                    try {
                        int size = this.f1273a.size();
                        int i2 = 0;
                        z3 = false;
                        while (i2 < size) {
                            ((C0058a) this.f1273a.get(i2)).c(arrayList, arrayList2);
                            i2++;
                            z3 = true;
                        }
                    } finally {
                    }
                }
            }
            if (!z3) {
                k();
                this.f1275c.f1322b.values().removeAll(Collections.singleton(null));
                return z4;
            }
            this.f1274b = true;
            try {
                j(this.f1268B, this.f1269C);
                a();
                z4 = true;
            } catch (Throwable th) {
                a();
                throw th;
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00cd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g(ArrayList arrayList, ArrayList arrayList2, int i2, int i3) {
        int i4 = i2;
        boolean z2 = ((C0058a) arrayList.get(i4)).f1223o;
        ArrayList arrayList3 = this.f1270D;
        if (arrayList3 == null) {
            this.f1270D = new ArrayList();
        } else {
            arrayList3.clear();
        }
        this.f1270D.addAll(this.f1275c.c());
        int i5 = i4;
        boolean z3 = false;
        while (true) {
            int i6 = 1;
            if (i5 >= i3) {
                this.f1270D.clear();
                if (!z2 && this.f1288q >= 1) {
                    for (int i7 = i4; i7 < i3; i7++) {
                        Iterator it = ((C0058a) arrayList.get(i7)).f1210a.iterator();
                        while (it.hasNext()) {
                            ((z) it.next()).getClass();
                        }
                    }
                }
                for (int i8 = i4; i8 < i3; i8++) {
                    C0058a c0058a = (C0058a) arrayList.get(i8);
                    if (((Boolean) arrayList2.get(i8)).booleanValue()) {
                        c0058a.a(-1);
                        ArrayList arrayList4 = c0058a.f1210a;
                        for (int size = arrayList4.size() - 1; size >= 0; size--) {
                            z zVar = (z) arrayList4.get(size);
                            zVar.getClass();
                            int i9 = zVar.f1325a;
                            t tVar = c0058a.f1224p;
                            switch (i9) {
                                case 1:
                                    throw null;
                                case 2:
                                default:
                                    throw new IllegalArgumentException("Unknown cmd: " + zVar.f1325a);
                                case 3:
                                    throw null;
                                case 4:
                                    throw null;
                                case 5:
                                    throw null;
                                case 6:
                                    throw null;
                                case 7:
                                    throw null;
                                case 8:
                                    tVar.getClass();
                                    break;
                                case 9:
                                    tVar.getClass();
                                    break;
                                case 10:
                                    tVar.getClass();
                                    throw null;
                            }
                        }
                    } else {
                        c0058a.a(1);
                        ArrayList arrayList5 = c0058a.f1210a;
                        int size2 = arrayList5.size();
                        for (int i10 = 0; i10 < size2; i10++) {
                            z zVar2 = (z) arrayList5.get(i10);
                            zVar2.getClass();
                            int i11 = zVar2.f1325a;
                            t tVar2 = c0058a.f1224p;
                            switch (i11) {
                                case 1:
                                    throw null;
                                case 2:
                                default:
                                    throw new IllegalArgumentException("Unknown cmd: " + zVar2.f1325a);
                                case 3:
                                    throw null;
                                case 4:
                                    throw null;
                                case 5:
                                    throw null;
                                case 6:
                                    throw null;
                                case 7:
                                    throw null;
                                case 8:
                                    tVar2.getClass();
                                    break;
                                case 9:
                                    tVar2.getClass();
                                    break;
                                case 10:
                                    tVar2.getClass();
                                    throw null;
                            }
                        }
                    }
                }
                boolean zBooleanValue = ((Boolean) arrayList2.get(i3 - 1)).booleanValue();
                for (int i12 = i4; i12 < i3; i12++) {
                    C0058a c0058a2 = (C0058a) arrayList.get(i12);
                    if (zBooleanValue) {
                        for (int size3 = c0058a2.f1210a.size() - 1; size3 >= 0; size3--) {
                            ((z) c0058a2.f1210a.get(size3)).getClass();
                        }
                    } else {
                        Iterator it2 = c0058a2.f1210a.iterator();
                        while (it2.hasNext()) {
                            ((z) it2.next()).getClass();
                        }
                    }
                }
                i(this.f1288q, true);
                HashSet hashSet = new HashSet();
                for (int i13 = i4; i13 < i3; i13++) {
                    Iterator it3 = ((C0058a) arrayList.get(i13)).f1210a.iterator();
                    while (it3.hasNext()) {
                        ((z) it3.next()).getClass();
                    }
                }
                Iterator it4 = hashSet.iterator();
                if (it4.hasNext()) {
                    ((C) it4.next()).getClass();
                    throw null;
                }
                while (i4 < i3) {
                    C0058a c0058a3 = (C0058a) arrayList.get(i4);
                    if (((Boolean) arrayList2.get(i4)).booleanValue() && c0058a3.f1225q >= 0) {
                        c0058a3.f1225q = -1;
                    }
                    c0058a3.getClass();
                    i4++;
                }
                return;
            }
            C0058a c0058a4 = (C0058a) arrayList.get(i5);
            if (((Boolean) arrayList2.get(i5)).booleanValue()) {
                int i14 = 1;
                ArrayList arrayList6 = this.f1270D;
                ArrayList arrayList7 = c0058a4.f1210a;
                int size4 = arrayList7.size() - 1;
                while (size4 >= 0) {
                    z zVar3 = (z) arrayList7.get(size4);
                    int i15 = zVar3.f1325a;
                    if (i15 == i14) {
                        arrayList6.remove((Object) null);
                    } else if (i15 != 3) {
                        switch (i15) {
                            case 6:
                                arrayList6.add(null);
                                break;
                            case 10:
                                zVar3.h = zVar3.f1331g;
                                break;
                        }
                    }
                    size4--;
                    i14 = 1;
                }
            } else {
                ArrayList arrayList8 = this.f1270D;
                int i16 = 0;
                while (true) {
                    ArrayList arrayList9 = c0058a4.f1210a;
                    if (i16 < arrayList9.size()) {
                        z zVar4 = (z) arrayList9.get(i16);
                        int i17 = zVar4.f1325a;
                        if (i17 == i6) {
                            arrayList8.add(null);
                        } else {
                            if (i17 == 2) {
                                throw null;
                            }
                            if (i17 == 3 || i17 == 6) {
                                arrayList8.remove((Object) null);
                                z zVar5 = new z();
                                zVar5.f1325a = 9;
                                zVar5.f1326b = false;
                                EnumC0074n enumC0074n = EnumC0074n.f1400f;
                                zVar5.f1331g = enumC0074n;
                                zVar5.h = enumC0074n;
                                arrayList9.add(i16, zVar5);
                            } else if (i17 != 7) {
                                if (i17 == 8) {
                                    z zVar6 = new z();
                                    zVar6.f1325a = 9;
                                    zVar6.f1326b = true;
                                    EnumC0074n enumC0074n2 = EnumC0074n.f1400f;
                                    zVar6.f1331g = enumC0074n2;
                                    zVar6.h = enumC0074n2;
                                    arrayList9.add(i16, zVar6);
                                    zVar4.f1326b = true;
                                }
                            }
                            i16++;
                        }
                        i16++;
                        i6 = 1;
                    }
                }
            }
            z3 = z3 || c0058a4.f1216g;
            i5++;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void h() {
        y yVar = this.f1275c;
        ArrayList arrayList = yVar.f1321a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            I0.a.d(arrayList.get(size));
        }
        Iterator it = yVar.f1322b.values().iterator();
        while (it.hasNext()) {
            I0.a.d(it.next());
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void i(int i2, boolean z2) {
        if (this.f1289r == null && i2 != -1) {
            throw new IllegalStateException("No activity");
        }
        if (z2 || i2 != this.f1288q) {
            this.f1288q = i2;
            y yVar = this.f1275c;
            Iterator it = yVar.f1321a.iterator();
            if (it.hasNext()) {
                I0.a.d(it.next());
                throw null;
            }
            Iterator it2 = yVar.f1322b.values().iterator();
            while (it2.hasNext()) {
                I0.a.d(it2.next());
            }
            Iterator it3 = yVar.b().iterator();
            if (it3.hasNext()) {
                I0.a.d(it3.next());
                throw null;
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void j(ArrayList arrayList, ArrayList arrayList2) {
        if (arrayList.isEmpty()) {
            return;
        }
        if (arrayList.size() != arrayList2.size()) {
            throw new IllegalStateException("Internal error with the back stack records");
        }
        int size = arrayList.size();
        int i2 = 0;
        int i3 = 0;
        while (i2 < size) {
            if (!((C0058a) arrayList.get(i2)).f1223o) {
                if (i3 != i2) {
                    g(arrayList, arrayList2, i3, i2);
                }
                i3 = i2 + 1;
                if (((Boolean) arrayList2.get(i2)).booleanValue()) {
                    while (i3 < size && ((Boolean) arrayList2.get(i3)).booleanValue() && !((C0058a) arrayList.get(i3)).f1223o) {
                        i3++;
                    }
                }
                g(arrayList, arrayList2, i2, i3);
                i2 = i3 - 1;
            }
            i2++;
        }
        if (i3 != size) {
            g(arrayList, arrayList2, i3, size);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void k() {
        synchronized (this.f1273a) {
            try {
                if (!this.f1273a.isEmpty()) {
                    this.f1279g.setEnabled(true);
                    return;
                }
                o oVar = this.f1279g;
                ArrayList arrayList = this.f1276d;
                oVar.setEnabled((arrayList != null ? arrayList.size() : 0) > 0);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("FragmentManager{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" in ");
        h hVar = this.f1289r;
        if (hVar != null) {
            sb.append(hVar.getClass().getSimpleName());
            sb.append("{");
            sb.append(Integer.toHexString(System.identityHashCode(this.f1289r)));
            sb.append("}");
        } else {
            sb.append("null");
        }
        sb.append("}}");
        return sb.toString();
    }
}
