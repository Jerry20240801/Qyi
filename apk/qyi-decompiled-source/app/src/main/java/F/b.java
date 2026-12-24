package F;

import A.C0003d;
import A.V;
import L0.x;
import a.AbstractC0052a;
import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.view.Menu;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import android.view.animation.AnimationUtils;
import android.view.inputmethod.InputMethodManager;
import androidx.appcompat.widget.SearchView$SearchAutoComplete;
import androidx.appcompat.widget.Toolbar;
import androidx.lifecycle.y;
import androidx.lifecycle.z;
import androidx.work.C;
import g.J;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import k.C0232t0;
import m.C0252b;
import m.C0254d;
import m.C0256f;

/* loaded from: classes.dex */
public final class b implements Runnable {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f144b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f145c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ b(int i2, Object obj) {
        this.f144b = i2;
        this.f145c = obj;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    public o0.h a() {
        N.g gVar = (N.g) this.f145c;
        o0.h hVar = new o0.h();
        Cursor cursorN = gVar.f516a.n(new x("SELECT * FROM room_table_modification_log WHERE invalidated = 1;"), null);
        while (cursorN.moveToNext()) {
            try {
                hVar.add(Integer.valueOf(cursorN.getInt(0)));
            } finally {
            }
        }
        C.j(cursorN, null);
        o0.h hVarB = AbstractC0052a.b(hVar);
        if (!hVarB.f2735b.isEmpty()) {
            if (((N.g) this.f145c).f522g == null) {
                throw new IllegalStateException("Required value was null.".toString());
            }
            S.i iVar = ((N.g) this.f145c).f522g;
            if (iVar == null) {
                throw new IllegalArgumentException("Required value was null.".toString());
            }
            iVar.b();
        }
        return hVarB;
    }

    /* JADX DEBUG: Class process forced to load method for inline: androidx.activity.k.access$001(androidx.activity.k):void */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Runnable
    public final void run() {
        Set setA;
        Object obj;
        switch (this.f144b) {
            case 0:
                h hVar = (h) this.f145c;
                if (hVar.f160o) {
                    boolean z2 = hVar.f158m;
                    a aVar = hVar.f147a;
                    if (z2) {
                        hVar.f158m = false;
                        aVar.getClass();
                        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
                        aVar.f140e = jCurrentAnimationTimeMillis;
                        aVar.f142g = -1L;
                        aVar.f141f = jCurrentAnimationTimeMillis;
                        aVar.h = 0.5f;
                    }
                    if ((aVar.f142g > 0 && AnimationUtils.currentAnimationTimeMillis() > aVar.f142g + aVar.f143i) || !hVar.e()) {
                        hVar.f160o = false;
                        return;
                    }
                    boolean z3 = hVar.f159n;
                    View view = hVar.f149c;
                    if (z3) {
                        hVar.f159n = false;
                        long jUptimeMillis = SystemClock.uptimeMillis();
                        MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                        view.onTouchEvent(motionEventObtain);
                        motionEventObtain.recycle();
                    }
                    if (aVar.f141f == 0) {
                        throw new RuntimeException("Cannot compute scroll delta before calling start()");
                    }
                    long jCurrentAnimationTimeMillis2 = AnimationUtils.currentAnimationTimeMillis();
                    float fA = aVar.a(jCurrentAnimationTimeMillis2);
                    long j2 = jCurrentAnimationTimeMillis2 - aVar.f141f;
                    aVar.f141f = jCurrentAnimationTimeMillis2;
                    hVar.f162q.scrollListBy((int) (j2 * ((fA * 4.0f) + ((-4.0f) * fA * fA)) * aVar.f139d));
                    WeakHashMap weakHashMap = V.f20a;
                    view.postOnAnimation(this);
                    return;
                }
                return;
            case 1:
                ReentrantReadWriteLock.ReadLock lock = ((N.g) this.f145c).f516a.h.readLock();
                z0.i.d(lock, "readWriteLock.readLock()");
                lock.lock();
                try {
                    try {
                    } finally {
                        lock.unlock();
                        ((N.g) this.f145c).getClass();
                    }
                } catch (SQLiteException e2) {
                    Log.e("ROOM", "Cannot run invalidation tracker. Is the db closed?", e2);
                    setA = n0.p.f2680b;
                } catch (IllegalStateException e3) {
                    Log.e("ROOM", "Cannot run invalidation tracker. Is the db closed?", e3);
                    setA = n0.p.f2680b;
                }
                if (((N.g) this.f145c).a() && ((N.g) this.f145c).f520e.compareAndSet(true, false) && !((N.g) this.f145c).f516a.h().h().m()) {
                    S.c cVarH = ((N.g) this.f145c).f516a.h().h();
                    cVarH.b();
                    try {
                        setA = a();
                        cVarH.s();
                        if (true ^ setA.isEmpty()) {
                            N.g gVar = (N.g) this.f145c;
                            synchronized (gVar.f523i) {
                                Iterator it = gVar.f523i.iterator();
                                while (true) {
                                    C0252b c0252b = (C0252b) it;
                                    if (c0252b.hasNext()) {
                                        ((N.f) ((Map.Entry) c0252b.next()).getValue()).a(setA);
                                    }
                                }
                            }
                            return;
                        }
                        return;
                    } finally {
                        cVarH.i();
                    }
                }
                return;
            case 2:
                try {
                    super/*android.app.Activity*/.onBackPressed();
                    return;
                } catch (IllegalStateException e4) {
                    if (!TextUtils.equals(e4.getMessage(), "Can not perform this action after onSaveInstanceState")) {
                        throw e4;
                    }
                    return;
                }
            case 3:
                ((androidx.fragment.app.t) this.f145c).f(true);
                return;
            case 4:
                synchronized (((z) this.f145c).f1415a) {
                    obj = ((z) this.f145c).f1418d;
                    ((z) this.f145c).f1418d = z.h;
                }
                z zVar = (z) this.f145c;
                zVar.getClass();
                z.a("setValue");
                zVar.f1417c = obj;
                if (zVar.f1419e) {
                    zVar.f1420f = true;
                    return;
                }
                zVar.f1419e = true;
                do {
                    zVar.f1420f = false;
                    C0256f c0256f = zVar.f1416b;
                    c0256f.getClass();
                    C0254d c0254d = new C0254d(c0256f);
                    c0256f.f2615d.put(c0254d, Boolean.FALSE);
                    while (c0254d.hasNext()) {
                        ((y) ((Map.Entry) c0254d.next()).getValue()).getClass();
                        if (zVar.f1420f) {
                        }
                    }
                } while (zVar.f1420f);
                zVar.f1419e = false;
                return;
            case 5:
                J j3 = (J) this.f145c;
                Window.Callback callback = j3.f1754b;
                Menu menuP = j3.p();
                j.m mVar = menuP instanceof j.m ? (j.m) menuP : null;
                if (mVar != null) {
                    mVar.w();
                }
                try {
                    menuP.clear();
                    if (!callback.onCreatePanelMenu(0, menuP) || !callback.onPreparePanel(0, null, menuP)) {
                        menuP.clear();
                    }
                    if (mVar != null) {
                        mVar.v();
                        return;
                    }
                    return;
                } catch (Throwable th) {
                    if (mVar != null) {
                        mVar.v();
                    }
                    throw th;
                }
            case 6:
                C0232t0 c0232t0 = (C0232t0) this.f145c;
                c0232t0.f2546l = null;
                c0232t0.drawableStateChanged();
                return;
            case 7:
                SearchView$SearchAutoComplete searchView$SearchAutoComplete = (SearchView$SearchAutoComplete) this.f145c;
                if (searchView$SearchAutoComplete.f1046f) {
                    ((InputMethodManager) searchView$SearchAutoComplete.getContext().getSystemService("input_method")).showSoftInput(searchView$SearchAutoComplete, 0);
                    searchView$SearchAutoComplete.f1046f = false;
                    return;
                }
                return;
            case 8:
                ((Toolbar) this.f145c).u();
                return;
            default:
                Object obj2 = ((C0003d) this.f145c).f35b;
                return;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public b(C0003d c0003d, int i2) {
        this.f144b = 9;
        this.f145c = c0003d;
    }
}
