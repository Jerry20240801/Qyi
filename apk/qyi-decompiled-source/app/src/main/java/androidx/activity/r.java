package androidx.activity;

import android.os.Build;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.lifecycle.AbstractC0075o;
import androidx.lifecycle.C0081v;
import androidx.lifecycle.EnumC0074n;
import androidx.lifecycle.InterfaceC0079t;
import java.util.Collection;
import java.util.Iterator;
import java.util.ListIterator;
import n0.C0272d;

/* loaded from: classes.dex */
public final class r {

    /* renamed from: a, reason: collision with root package name */
    public final Runnable f904a;

    /* renamed from: b, reason: collision with root package name */
    public final C0272d f905b = new C0272d();

    /* renamed from: c, reason: collision with root package name */
    public final n f906c;

    /* renamed from: d, reason: collision with root package name */
    public final OnBackInvokedCallback f907d;

    /* renamed from: e, reason: collision with root package name */
    public OnBackInvokedDispatcher f908e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f909f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public r(Runnable runnable) {
        this.f904a = runnable;
        if (Build.VERSION.SDK_INT >= 33) {
            this.f906c = new n(this, 0);
            this.f907d = p.f901a.a(new n(this, 1));
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a(InterfaceC0079t interfaceC0079t, m mVar) {
        z0.i.e(interfaceC0079t, "owner");
        z0.i.e(mVar, "onBackPressedCallback");
        AbstractC0075o lifecycle = interfaceC0079t.getLifecycle();
        if (((C0081v) lifecycle).f1407c == EnumC0074n.f1396b) {
            return;
        }
        mVar.addCancellable(new OnBackPressedDispatcher$LifecycleOnBackPressedCancellable(this, lifecycle, mVar));
        if (Build.VERSION.SDK_INT >= 33) {
            c();
            mVar.setEnabledChangedCallback$activity_release(this.f906c);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b() {
        Object objPrevious;
        C0272d c0272d = this.f905b;
        ListIterator<E> listIterator = c0272d.listIterator(c0272d.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                objPrevious = null;
                break;
            } else {
                objPrevious = listIterator.previous();
                if (((m) objPrevious).isEnabled()) {
                    break;
                }
            }
        }
        m mVar = (m) objPrevious;
        if (mVar != null) {
            mVar.handleOnBackPressed();
            return;
        }
        Runnable runnable = this.f904a;
        if (runnable != null) {
            runnable.run();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void c() {
        boolean z2;
        C0272d c0272d = this.f905b;
        if ((c0272d instanceof Collection) && c0272d.isEmpty()) {
            z2 = false;
        } else {
            Iterator it = c0272d.iterator();
            while (it.hasNext()) {
                if (((m) it.next()).isEnabled()) {
                    z2 = true;
                    break;
                }
            }
            z2 = false;
        }
        OnBackInvokedDispatcher onBackInvokedDispatcher = this.f908e;
        OnBackInvokedCallback onBackInvokedCallback = this.f907d;
        if (onBackInvokedDispatcher == null || onBackInvokedCallback == null) {
            return;
        }
        p pVar = p.f901a;
        if (z2 && !this.f909f) {
            pVar.b(onBackInvokedDispatcher, 0, onBackInvokedCallback);
            this.f909f = true;
        } else {
            if (z2 || !this.f909f) {
                return;
            }
            pVar.c(onBackInvokedDispatcher, onBackInvokedCallback);
            this.f909f = false;
        }
    }
}
