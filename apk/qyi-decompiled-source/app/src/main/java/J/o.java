package j;

import A.C0003d;
import a.AbstractC0052a;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.ActionProvider;
import android.view.ContextMenu;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import java.util.ArrayList;
import u.AbstractC0310a;

/* loaded from: classes.dex */
public final class o implements v.a {

    /* renamed from: A, reason: collision with root package name */
    public p f2208A;

    /* renamed from: B, reason: collision with root package name */
    public MenuItem.OnActionExpandListener f2209B;

    /* renamed from: a, reason: collision with root package name */
    public final int f2211a;

    /* renamed from: b, reason: collision with root package name */
    public final int f2212b;

    /* renamed from: c, reason: collision with root package name */
    public final int f2213c;

    /* renamed from: d, reason: collision with root package name */
    public final int f2214d;

    /* renamed from: e, reason: collision with root package name */
    public CharSequence f2215e;

    /* renamed from: f, reason: collision with root package name */
    public CharSequence f2216f;

    /* renamed from: g, reason: collision with root package name */
    public Intent f2217g;
    public char h;

    /* renamed from: j, reason: collision with root package name */
    public char f2219j;

    /* renamed from: l, reason: collision with root package name */
    public Drawable f2221l;

    /* renamed from: n, reason: collision with root package name */
    public final m f2223n;

    /* renamed from: o, reason: collision with root package name */
    public E f2224o;

    /* renamed from: p, reason: collision with root package name */
    public MenuItem.OnMenuItemClickListener f2225p;

    /* renamed from: q, reason: collision with root package name */
    public CharSequence f2226q;

    /* renamed from: r, reason: collision with root package name */
    public CharSequence f2227r;

    /* renamed from: y, reason: collision with root package name */
    public int f2234y;

    /* renamed from: z, reason: collision with root package name */
    public View f2235z;

    /* renamed from: i, reason: collision with root package name */
    public int f2218i = 4096;

    /* renamed from: k, reason: collision with root package name */
    public int f2220k = 4096;

    /* renamed from: m, reason: collision with root package name */
    public int f2222m = 0;

    /* renamed from: s, reason: collision with root package name */
    public ColorStateList f2228s = null;

    /* renamed from: t, reason: collision with root package name */
    public PorterDuff.Mode f2229t = null;

    /* renamed from: u, reason: collision with root package name */
    public boolean f2230u = false;

    /* renamed from: v, reason: collision with root package name */
    public boolean f2231v = false;

    /* renamed from: w, reason: collision with root package name */
    public boolean f2232w = false;

    /* renamed from: x, reason: collision with root package name */
    public int f2233x = 16;

    /* renamed from: C, reason: collision with root package name */
    public boolean f2210C = false;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public o(m mVar, int i2, int i3, int i4, int i5, CharSequence charSequence, int i6) {
        this.f2223n = mVar;
        this.f2211a = i3;
        this.f2212b = i2;
        this.f2213c = i4;
        this.f2214d = i5;
        this.f2215e = charSequence;
        this.f2234y = i6;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void c(StringBuilder sb, int i2, int i3, String str) {
        if ((i2 & i3) == i3) {
            sb.append(str);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // v.a
    public final v.a a(p pVar) {
        p pVar2 = this.f2208A;
        if (pVar2 != null) {
            pVar2.getClass();
        }
        this.f2235z = null;
        this.f2208A = pVar;
        this.f2223n.p(true);
        p pVar3 = this.f2208A;
        if (pVar3 != null) {
            pVar3.f2236a = new C0003d(17, this);
            pVar3.f2237b.setVisibilityListener(pVar3);
        }
        return this;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // v.a
    public final p b() {
        return this.f2208A;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.MenuItem
    public final boolean collapseActionView() {
        if ((this.f2234y & 8) == 0) {
            return false;
        }
        if (this.f2235z == null) {
            return true;
        }
        MenuItem.OnActionExpandListener onActionExpandListener = this.f2209B;
        if (onActionExpandListener == null || onActionExpandListener.onMenuItemActionCollapse(this)) {
            return this.f2223n.d(this);
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Drawable d(Drawable drawable) {
        if (drawable != null && this.f2232w && (this.f2230u || this.f2231v)) {
            drawable = drawable.mutate();
            if (this.f2230u) {
                AbstractC0310a.h(drawable, this.f2228s);
            }
            if (this.f2231v) {
                AbstractC0310a.i(drawable, this.f2229t);
            }
            this.f2232w = false;
        }
        return drawable;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean e() {
        p pVar;
        if ((this.f2234y & 8) == 0) {
            return false;
        }
        if (this.f2235z == null && (pVar = this.f2208A) != null) {
            this.f2235z = pVar.f2237b.onCreateActionView(this);
        }
        return this.f2235z != null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.MenuItem
    public final boolean expandActionView() {
        if (!e()) {
            return false;
        }
        MenuItem.OnActionExpandListener onActionExpandListener = this.f2209B;
        if (onActionExpandListener == null || onActionExpandListener.onMenuItemActionExpand(this)) {
            return this.f2223n.f(this);
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean f() {
        return (this.f2233x & 32) == 32;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void g(boolean z2) {
        if (z2) {
            this.f2233x |= 32;
        } else {
            this.f2233x &= -33;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.MenuItem
    public final ActionProvider getActionProvider() {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.getActionProvider()");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.MenuItem
    public final View getActionView() {
        View view = this.f2235z;
        if (view != null) {
            return view;
        }
        p pVar = this.f2208A;
        if (pVar == null) {
            return null;
        }
        View viewOnCreateActionView = pVar.f2237b.onCreateActionView(this);
        this.f2235z = viewOnCreateActionView;
        return viewOnCreateActionView;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // v.a, android.view.MenuItem
    public final int getAlphabeticModifiers() {
        return this.f2220k;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.MenuItem
    public final char getAlphabeticShortcut() {
        return this.f2219j;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // v.a, android.view.MenuItem
    public final CharSequence getContentDescription() {
        return this.f2226q;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.MenuItem
    public final int getGroupId() {
        return this.f2212b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.MenuItem
    public final Drawable getIcon() {
        Drawable drawable = this.f2221l;
        if (drawable != null) {
            return d(drawable);
        }
        int i2 = this.f2222m;
        if (i2 == 0) {
            return null;
        }
        Drawable drawableN = AbstractC0052a.n(this.f2223n.f2182a, i2);
        this.f2222m = 0;
        this.f2221l = drawableN;
        return d(drawableN);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // v.a, android.view.MenuItem
    public final ColorStateList getIconTintList() {
        return this.f2228s;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // v.a, android.view.MenuItem
    public final PorterDuff.Mode getIconTintMode() {
        return this.f2229t;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.MenuItem
    public final Intent getIntent() {
        return this.f2217g;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.MenuItem
    public final int getItemId() {
        return this.f2211a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.MenuItem
    public final ContextMenu.ContextMenuInfo getMenuInfo() {
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // v.a, android.view.MenuItem
    public final int getNumericModifiers() {
        return this.f2218i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.MenuItem
    public final char getNumericShortcut() {
        return this.h;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.MenuItem
    public final int getOrder() {
        return this.f2213c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.MenuItem
    public final SubMenu getSubMenu() {
        return this.f2224o;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.MenuItem
    public final CharSequence getTitle() {
        return this.f2215e;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.MenuItem
    public final CharSequence getTitleCondensed() {
        CharSequence charSequence = this.f2216f;
        return charSequence != null ? charSequence : this.f2215e;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // v.a, android.view.MenuItem
    public final CharSequence getTooltipText() {
        return this.f2227r;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.MenuItem
    public final boolean hasSubMenu() {
        return this.f2224o != null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.MenuItem
    public final boolean isActionViewExpanded() {
        return this.f2210C;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.MenuItem
    public final boolean isCheckable() {
        return (this.f2233x & 1) == 1;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.MenuItem
    public final boolean isChecked() {
        return (this.f2233x & 2) == 2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.MenuItem
    public final boolean isEnabled() {
        return (this.f2233x & 16) != 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.MenuItem
    public final boolean isVisible() {
        p pVar = this.f2208A;
        return (pVar == null || !pVar.f2237b.overridesItemVisibility()) ? (this.f2233x & 8) == 0 : (this.f2233x & 8) == 0 && this.f2208A.f2237b.isVisible();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.MenuItem
    public final MenuItem setActionProvider(ActionProvider actionProvider) {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.setActionProvider()");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.MenuItem
    public final MenuItem setActionView(View view) {
        int i2;
        this.f2235z = view;
        this.f2208A = null;
        if (view != null && view.getId() == -1 && (i2 = this.f2211a) > 0) {
            view.setId(i2);
        }
        m mVar = this.f2223n;
        mVar.f2191k = true;
        mVar.p(true);
        return this;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.MenuItem
    public final MenuItem setAlphabeticShortcut(char c2) {
        if (this.f2219j == c2) {
            return this;
        }
        this.f2219j = Character.toLowerCase(c2);
        this.f2223n.p(false);
        return this;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.MenuItem
    public final MenuItem setCheckable(boolean z2) {
        int i2 = this.f2233x;
        int i3 = (z2 ? 1 : 0) | (i2 & (-2));
        this.f2233x = i3;
        if (i2 != i3) {
            this.f2223n.p(false);
        }
        return this;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.MenuItem
    public final MenuItem setChecked(boolean z2) {
        int i2 = this.f2233x;
        if ((i2 & 4) != 0) {
            m mVar = this.f2223n;
            mVar.getClass();
            ArrayList arrayList = mVar.f2187f;
            int size = arrayList.size();
            mVar.w();
            for (int i3 = 0; i3 < size; i3++) {
                o oVar = (o) arrayList.get(i3);
                if (oVar.f2212b == this.f2212b && (oVar.f2233x & 4) != 0 && oVar.isCheckable()) {
                    boolean z3 = oVar == this;
                    int i4 = oVar.f2233x;
                    int i5 = (z3 ? 2 : 0) | (i4 & (-3));
                    oVar.f2233x = i5;
                    if (i4 != i5) {
                        oVar.f2223n.p(false);
                    }
                }
            }
            mVar.v();
        } else {
            int i6 = (i2 & (-3)) | (z2 ? 2 : 0);
            this.f2233x = i6;
            if (i2 != i6) {
                this.f2223n.p(false);
            }
        }
        return this;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.MenuItem
    public final /* bridge */ /* synthetic */ MenuItem setContentDescription(CharSequence charSequence) {
        setContentDescription(charSequence);
        return this;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.MenuItem
    public final MenuItem setEnabled(boolean z2) {
        if (z2) {
            this.f2233x |= 16;
        } else {
            this.f2233x &= -17;
        }
        this.f2223n.p(false);
        return this;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.MenuItem
    public final MenuItem setIcon(Drawable drawable) {
        this.f2222m = 0;
        this.f2221l = drawable;
        this.f2232w = true;
        this.f2223n.p(false);
        return this;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // v.a, android.view.MenuItem
    public final MenuItem setIconTintList(ColorStateList colorStateList) {
        this.f2228s = colorStateList;
        this.f2230u = true;
        this.f2232w = true;
        this.f2223n.p(false);
        return this;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // v.a, android.view.MenuItem
    public final MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.f2229t = mode;
        this.f2231v = true;
        this.f2232w = true;
        this.f2223n.p(false);
        return this;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.MenuItem
    public final MenuItem setIntent(Intent intent) {
        this.f2217g = intent;
        return this;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.MenuItem
    public final MenuItem setNumericShortcut(char c2) {
        if (this.h == c2) {
            return this;
        }
        this.h = c2;
        this.f2223n.p(false);
        return this;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.MenuItem
    public final MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        this.f2209B = onActionExpandListener;
        return this;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.MenuItem
    public final MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.f2225p = onMenuItemClickListener;
        return this;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.MenuItem
    public final MenuItem setShortcut(char c2, char c3) {
        this.h = c2;
        this.f2219j = Character.toLowerCase(c3);
        this.f2223n.p(false);
        return this;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.MenuItem
    public final void setShowAsAction(int i2) {
        int i3 = i2 & 3;
        if (i3 != 0 && i3 != 1 && i3 != 2) {
            throw new IllegalArgumentException("SHOW_AS_ACTION_ALWAYS, SHOW_AS_ACTION_IF_ROOM, and SHOW_AS_ACTION_NEVER are mutually exclusive.");
        }
        this.f2234y = i2;
        m mVar = this.f2223n;
        mVar.f2191k = true;
        mVar.p(true);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.MenuItem
    public final MenuItem setShowAsActionFlags(int i2) {
        setShowAsAction(i2);
        return this;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.MenuItem
    public final MenuItem setTitle(CharSequence charSequence) {
        this.f2215e = charSequence;
        this.f2223n.p(false);
        E e2 = this.f2224o;
        if (e2 != null) {
            e2.setHeaderTitle(charSequence);
        }
        return this;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.MenuItem
    public final MenuItem setTitleCondensed(CharSequence charSequence) {
        this.f2216f = charSequence;
        this.f2223n.p(false);
        return this;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.MenuItem
    public final /* bridge */ /* synthetic */ MenuItem setTooltipText(CharSequence charSequence) {
        setTooltipText(charSequence);
        return this;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.MenuItem
    public final MenuItem setVisible(boolean z2) {
        int i2 = this.f2233x;
        int i3 = (z2 ? 0 : 8) | (i2 & (-9));
        this.f2233x = i3;
        if (i2 != i3) {
            m mVar = this.f2223n;
            mVar.h = true;
            mVar.p(true);
        }
        return this;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        CharSequence charSequence = this.f2215e;
        if (charSequence != null) {
            return charSequence.toString();
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // v.a, android.view.MenuItem
    public final v.a setContentDescription(CharSequence charSequence) {
        this.f2226q = charSequence;
        this.f2223n.p(false);
        return this;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // v.a, android.view.MenuItem
    public final v.a setTooltipText(CharSequence charSequence) {
        this.f2227r = charSequence;
        this.f2223n.p(false);
        return this;
    }

    @Override // v.a, android.view.MenuItem
    public final MenuItem setAlphabeticShortcut(char c2, int i2) {
        if (this.f2219j == c2 && this.f2220k == i2) {
            return this;
        }
        this.f2219j = Character.toLowerCase(c2);
        this.f2220k = KeyEvent.normalizeMetaState(i2);
        this.f2223n.p(false);
        return this;
    }

    @Override // v.a, android.view.MenuItem
    public final MenuItem setNumericShortcut(char c2, int i2) {
        if (this.h == c2 && this.f2218i == i2) {
            return this;
        }
        this.h = c2;
        this.f2218i = KeyEvent.normalizeMetaState(i2);
        this.f2223n.p(false);
        return this;
    }

    @Override // v.a, android.view.MenuItem
    public final MenuItem setShortcut(char c2, char c3, int i2, int i3) {
        this.h = c2;
        this.f2218i = KeyEvent.normalizeMetaState(i2);
        this.f2219j = Character.toLowerCase(c3);
        this.f2220k = KeyEvent.normalizeMetaState(i3);
        this.f2223n.p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIcon(int i2) {
        this.f2221l = null;
        this.f2222m = i2;
        this.f2232w = true;
        this.f2223n.p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitle(int i2) {
        setTitle(this.f2223n.f2182a.getString(i2));
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionView(int i2) {
        int i3;
        Context context = this.f2223n.f2182a;
        View viewInflate = LayoutInflater.from(context).inflate(i2, (ViewGroup) new LinearLayout(context), false);
        this.f2235z = viewInflate;
        this.f2208A = null;
        if (viewInflate != null && viewInflate.getId() == -1 && (i3 = this.f2211a) > 0) {
            viewInflate.setId(i3);
        }
        m mVar = this.f2223n;
        mVar.f2191k = true;
        mVar.p(true);
        return this;
    }
}
