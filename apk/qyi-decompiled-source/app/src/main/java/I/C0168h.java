package i;

import A.AbstractC0017s;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.os.Build;
import android.util.Log;
import android.view.InflateException;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import j.o;
import j.p;
import j.t;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* renamed from: i.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0168h {

    /* renamed from: A, reason: collision with root package name */
    public CharSequence f2021A;

    /* renamed from: B, reason: collision with root package name */
    public CharSequence f2022B;

    /* renamed from: E, reason: collision with root package name */
    public final /* synthetic */ C0169i f2025E;

    /* renamed from: a, reason: collision with root package name */
    public final Menu f2026a;
    public boolean h;

    /* renamed from: i, reason: collision with root package name */
    public int f2033i;

    /* renamed from: j, reason: collision with root package name */
    public int f2034j;

    /* renamed from: k, reason: collision with root package name */
    public CharSequence f2035k;

    /* renamed from: l, reason: collision with root package name */
    public CharSequence f2036l;

    /* renamed from: m, reason: collision with root package name */
    public int f2037m;

    /* renamed from: n, reason: collision with root package name */
    public char f2038n;

    /* renamed from: o, reason: collision with root package name */
    public int f2039o;

    /* renamed from: p, reason: collision with root package name */
    public char f2040p;

    /* renamed from: q, reason: collision with root package name */
    public int f2041q;

    /* renamed from: r, reason: collision with root package name */
    public int f2042r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f2043s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f2044t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f2045u;

    /* renamed from: v, reason: collision with root package name */
    public int f2046v;

    /* renamed from: w, reason: collision with root package name */
    public int f2047w;

    /* renamed from: x, reason: collision with root package name */
    public String f2048x;

    /* renamed from: y, reason: collision with root package name */
    public String f2049y;

    /* renamed from: z, reason: collision with root package name */
    public p f2050z;

    /* renamed from: C, reason: collision with root package name */
    public ColorStateList f2023C = null;

    /* renamed from: D, reason: collision with root package name */
    public PorterDuff.Mode f2024D = null;

    /* renamed from: b, reason: collision with root package name */
    public int f2027b = 0;

    /* renamed from: c, reason: collision with root package name */
    public int f2028c = 0;

    /* renamed from: d, reason: collision with root package name */
    public int f2029d = 0;

    /* renamed from: e, reason: collision with root package name */
    public int f2030e = 0;

    /* renamed from: f, reason: collision with root package name */
    public boolean f2031f = true;

    /* renamed from: g, reason: collision with root package name */
    public boolean f2032g = true;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public C0168h(C0169i c0169i, Menu menu) {
        this.f2025E = c0169i;
        this.f2026a = menu;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object a(String str, Class[] clsArr, Object[] objArr) throws NoSuchMethodException, SecurityException {
        try {
            Constructor<?> constructor = Class.forName(str, false, this.f2025E.f2055c.getClassLoader()).getConstructor(clsArr);
            constructor.setAccessible(true);
            return constructor.newInstance(objArr);
        } catch (Exception e2) {
            Log.w("SupportMenuInflater", "Cannot instantiate class: " + str, e2);
            return null;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b(MenuItem menuItem) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        boolean z2 = false;
        menuItem.setChecked(this.f2043s).setVisible(this.f2044t).setEnabled(this.f2045u).setCheckable(this.f2042r >= 1).setTitleCondensed(this.f2036l).setIcon(this.f2037m);
        int i2 = this.f2046v;
        if (i2 >= 0) {
            menuItem.setShowAsAction(i2);
        }
        String str = this.f2049y;
        C0169i c0169i = this.f2025E;
        if (str != null) {
            if (c0169i.f2055c.isRestricted()) {
                throw new IllegalStateException("The android:onClick attribute cannot be used within a restricted context");
            }
            if (c0169i.f2056d == null) {
                c0169i.f2056d = C0169i.a(c0169i.f2055c);
            }
            Object obj = c0169i.f2056d;
            String str2 = this.f2049y;
            MenuItemOnMenuItemClickListenerC0167g menuItemOnMenuItemClickListenerC0167g = new MenuItemOnMenuItemClickListenerC0167g();
            menuItemOnMenuItemClickListenerC0167g.f2019a = obj;
            Class<?> cls = obj.getClass();
            try {
                menuItemOnMenuItemClickListenerC0167g.f2020b = cls.getMethod(str2, MenuItemOnMenuItemClickListenerC0167g.f2018c);
                menuItem.setOnMenuItemClickListener(menuItemOnMenuItemClickListenerC0167g);
            } catch (Exception e2) {
                InflateException inflateException = new InflateException("Couldn't resolve menu item onClick handler " + str2 + " in class " + cls.getName());
                inflateException.initCause(e2);
                throw inflateException;
            }
        }
        if (this.f2042r >= 2) {
            if (menuItem instanceof o) {
                o oVar = (o) menuItem;
                oVar.f2233x = (oVar.f2233x & (-5)) | 4;
            } else if (menuItem instanceof t) {
                t tVar = (t) menuItem;
                try {
                    Method method = tVar.f2245d;
                    v.a aVar = tVar.f2244c;
                    if (method == null) {
                        tVar.f2245d = aVar.getClass().getDeclaredMethod("setExclusiveCheckable", Boolean.TYPE);
                    }
                    tVar.f2245d.invoke(aVar, Boolean.TRUE);
                } catch (Exception e3) {
                    Log.w("MenuItemWrapper", "Error while calling setExclusiveCheckable", e3);
                }
            }
        }
        String str3 = this.f2048x;
        if (str3 != null) {
            menuItem.setActionView((View) a(str3, C0169i.f2051e, c0169i.f2053a));
            z2 = true;
        }
        int i3 = this.f2047w;
        if (i3 > 0) {
            if (z2) {
                Log.w("SupportMenuInflater", "Ignoring attribute 'itemActionViewLayout'. Action view already specified.");
            } else {
                menuItem.setActionView(i3);
            }
        }
        p pVar = this.f2050z;
        if (pVar != null) {
            if (menuItem instanceof v.a) {
                ((v.a) menuItem).a(pVar);
            } else {
                Log.w("MenuItemCompat", "setActionProvider: item does not implement SupportMenuItem; ignoring");
            }
        }
        CharSequence charSequence = this.f2021A;
        boolean z3 = menuItem instanceof v.a;
        if (z3) {
            ((v.a) menuItem).setContentDescription(charSequence);
        } else if (Build.VERSION.SDK_INT >= 26) {
            AbstractC0017s.h(menuItem, charSequence);
        }
        CharSequence charSequence2 = this.f2022B;
        if (z3) {
            ((v.a) menuItem).setTooltipText(charSequence2);
        } else if (Build.VERSION.SDK_INT >= 26) {
            AbstractC0017s.m(menuItem, charSequence2);
        }
        char c2 = this.f2038n;
        int i4 = this.f2039o;
        if (z3) {
            ((v.a) menuItem).setAlphabeticShortcut(c2, i4);
        } else if (Build.VERSION.SDK_INT >= 26) {
            AbstractC0017s.g(menuItem, c2, i4);
        }
        char c3 = this.f2040p;
        int i5 = this.f2041q;
        if (z3) {
            ((v.a) menuItem).setNumericShortcut(c3, i5);
        } else if (Build.VERSION.SDK_INT >= 26) {
            AbstractC0017s.k(menuItem, c3, i5);
        }
        PorterDuff.Mode mode = this.f2024D;
        if (mode != null) {
            if (z3) {
                ((v.a) menuItem).setIconTintMode(mode);
            } else if (Build.VERSION.SDK_INT >= 26) {
                AbstractC0017s.j(menuItem, mode);
            }
        }
        ColorStateList colorStateList = this.f2023C;
        if (colorStateList != null) {
            if (z3) {
                ((v.a) menuItem).setIconTintList(colorStateList);
            } else if (Build.VERSION.SDK_INT >= 26) {
                AbstractC0017s.i(menuItem, colorStateList);
            }
        }
    }
}
