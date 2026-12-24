package g;

import android.view.ActionMode;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.SearchEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityEvent;
import g0.C0146i;
import i.AbstractC0162b;
import java.lang.reflect.InvocationTargetException;
import java.util.List;

/* loaded from: classes.dex */
public final class x implements Window.Callback {

    /* renamed from: a, reason: collision with root package name */
    public final Window.Callback f1862a;

    /* renamed from: b, reason: collision with root package name */
    public I f1863b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f1864c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f1865d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f1866e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ LayoutInflaterFactory2C0122C f1867f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public x(LayoutInflaterFactory2C0122C layoutInflaterFactory2C0122C, Window.Callback callback) {
        this.f1867f = layoutInflaterFactory2C0122C;
        if (callback == null) {
            throw new IllegalArgumentException("Window callback may not be null");
        }
        this.f1862a = callback;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a(Window.Callback callback) {
        try {
            this.f1864c = true;
            callback.onContentChanged();
        } finally {
            this.f1864c = false;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean b(int i2, Menu menu) {
        return this.f1862a.onMenuOpened(i2, menu);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void c(int i2, Menu menu) {
        this.f1862a.onPanelClosed(i2, menu);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void d(List list, Menu menu, int i2) {
        i.m.a(this.f1862a, list, menu, i2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.Window.Callback
    public final boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        return this.f1862a.dispatchGenericMotionEvent(motionEvent);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.Window.Callback
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        boolean z2 = this.f1865d;
        Window.Callback callback = this.f1862a;
        return z2 ? callback.dispatchKeyEvent(keyEvent) : this.f1867f.v(keyEvent) || callback.dispatchKeyEvent(keyEvent);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.Window.Callback
    public final boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        if (this.f1862a.dispatchKeyShortcutEvent(keyEvent)) {
            return true;
        }
        int keyCode = keyEvent.getKeyCode();
        LayoutInflaterFactory2C0122C layoutInflaterFactory2C0122C = this.f1867f;
        layoutInflaterFactory2C0122C.B();
        AbstractC0123a abstractC0123a = layoutInflaterFactory2C0122C.f1727o;
        if (abstractC0123a != null && abstractC0123a.i(keyCode, keyEvent)) {
            return true;
        }
        C0121B c0121b = layoutInflaterFactory2C0122C.f1702M;
        if (c0121b != null && layoutInflaterFactory2C0122C.G(c0121b, keyEvent.getKeyCode(), keyEvent)) {
            C0121B c0121b2 = layoutInflaterFactory2C0122C.f1702M;
            if (c0121b2 == null) {
                return true;
            }
            c0121b2.f1682l = true;
            return true;
        }
        if (layoutInflaterFactory2C0122C.f1702M == null) {
            C0121B c0121bA = layoutInflaterFactory2C0122C.A(0);
            layoutInflaterFactory2C0122C.H(c0121bA, keyEvent);
            boolean zG = layoutInflaterFactory2C0122C.G(c0121bA, keyEvent.getKeyCode(), keyEvent);
            c0121bA.f1681k = false;
            if (zG) {
                return true;
            }
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.Window.Callback
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        return this.f1862a.dispatchPopulateAccessibilityEvent(accessibilityEvent);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.Window.Callback
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return this.f1862a.dispatchTouchEvent(motionEvent);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.Window.Callback
    public final boolean dispatchTrackballEvent(MotionEvent motionEvent) {
        return this.f1862a.dispatchTrackballEvent(motionEvent);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.Window.Callback
    public final void onActionModeFinished(ActionMode actionMode) {
        this.f1862a.onActionModeFinished(actionMode);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.Window.Callback
    public final void onActionModeStarted(ActionMode actionMode) {
        this.f1862a.onActionModeStarted(actionMode);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.Window.Callback
    public final void onAttachedToWindow() {
        this.f1862a.onAttachedToWindow();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.Window.Callback
    public final void onContentChanged() {
        if (this.f1864c) {
            this.f1862a.onContentChanged();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.Window.Callback
    public final boolean onCreatePanelMenu(int i2, Menu menu) {
        if (i2 != 0 || (menu instanceof j.m)) {
            return this.f1862a.onCreatePanelMenu(i2, menu);
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.Window.Callback
    public final View onCreatePanelView(int i2) {
        I i3 = this.f1863b;
        if (i3 != null) {
            View view = i2 == 0 ? new View(i3.f1752a.f1753a.f2413a.getContext()) : null;
            if (view != null) {
                return view;
            }
        }
        return this.f1862a.onCreatePanelView(i2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.Window.Callback
    public final void onDetachedFromWindow() {
        this.f1862a.onDetachedFromWindow();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.Window.Callback
    public final boolean onMenuItemSelected(int i2, MenuItem menuItem) {
        return this.f1862a.onMenuItemSelected(i2, menuItem);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.Window.Callback
    public final boolean onMenuOpened(int i2, Menu menu) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        b(i2, menu);
        LayoutInflaterFactory2C0122C layoutInflaterFactory2C0122C = this.f1867f;
        if (i2 == 108) {
            layoutInflaterFactory2C0122C.B();
            AbstractC0123a abstractC0123a = layoutInflaterFactory2C0122C.f1727o;
            if (abstractC0123a != null) {
                abstractC0123a.c(true);
            }
        } else {
            layoutInflaterFactory2C0122C.getClass();
        }
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.Window.Callback
    public final void onPanelClosed(int i2, Menu menu) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        if (this.f1866e) {
            this.f1862a.onPanelClosed(i2, menu);
            return;
        }
        c(i2, menu);
        LayoutInflaterFactory2C0122C layoutInflaterFactory2C0122C = this.f1867f;
        if (i2 == 108) {
            layoutInflaterFactory2C0122C.B();
            AbstractC0123a abstractC0123a = layoutInflaterFactory2C0122C.f1727o;
            if (abstractC0123a != null) {
                abstractC0123a.c(false);
                return;
            }
            return;
        }
        if (i2 != 0) {
            layoutInflaterFactory2C0122C.getClass();
            return;
        }
        C0121B c0121bA = layoutInflaterFactory2C0122C.A(i2);
        if (c0121bA.f1683m) {
            layoutInflaterFactory2C0122C.t(c0121bA, false);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.Window.Callback
    public final void onPointerCaptureChanged(boolean z2) {
        i.n.a(this.f1862a, z2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.Window.Callback
    public final boolean onPreparePanel(int i2, View view, Menu menu) {
        j.m mVar = menu instanceof j.m ? (j.m) menu : null;
        if (i2 == 0 && mVar == null) {
            return false;
        }
        if (mVar != null) {
            mVar.f2204x = true;
        }
        I i3 = this.f1863b;
        if (i3 != null && i2 == 0) {
            J j2 = i3.f1752a;
            if (!j2.f1756d) {
                j2.f1753a.f2423l = true;
                j2.f1756d = true;
            }
        }
        boolean zOnPreparePanel = this.f1862a.onPreparePanel(i2, view, menu);
        if (mVar != null) {
            mVar.f2204x = false;
        }
        return zOnPreparePanel;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.Window.Callback
    public final void onProvideKeyboardShortcuts(List list, Menu menu, int i2) {
        j.m mVar = this.f1867f.A(0).h;
        if (mVar != null) {
            d(list, mVar, i2);
        } else {
            d(list, menu, i2);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.Window.Callback
    public final boolean onSearchRequested(SearchEvent searchEvent) {
        return i.l.a(this.f1862a, searchEvent);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.Window.Callback
    public final void onWindowAttributesChanged(WindowManager.LayoutParams layoutParams) {
        this.f1862a.onWindowAttributesChanged(layoutParams);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.Window.Callback
    public final void onWindowFocusChanged(boolean z2) {
        this.f1862a.onWindowFocusChanged(z2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.Window.Callback
    public final ActionMode onWindowStartingActionMode(ActionMode.Callback callback, int i2) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        LayoutInflaterFactory2C0122C layoutInflaterFactory2C0122C = this.f1867f;
        layoutInflaterFactory2C0122C.getClass();
        if (i2 != 0) {
            return i.l.b(this.f1862a, callback, i2);
        }
        C0146i c0146i = new C0146i(layoutInflaterFactory2C0122C.f1723k, callback);
        AbstractC0162b abstractC0162bN = layoutInflaterFactory2C0122C.n(c0146i);
        if (abstractC0162bN != null) {
            return c0146i.e(abstractC0162bN);
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // android.view.Window.Callback
    public final boolean onSearchRequested() {
        return this.f1862a.onSearchRequested();
    }

    @Override // android.view.Window.Callback
    public final ActionMode onWindowStartingActionMode(ActionMode.Callback callback) {
        return null;
    }
}
