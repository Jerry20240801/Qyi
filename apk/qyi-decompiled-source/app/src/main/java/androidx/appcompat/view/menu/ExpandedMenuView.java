package androidx.appcompat.view.menu;

import E.h;
import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import j.InterfaceC0182A;
import j.l;
import j.m;
import j.o;

/* loaded from: classes.dex */
public final class ExpandedMenuView extends ListView implements l, InterfaceC0182A, AdapterView.OnItemClickListener {

    /* renamed from: b, reason: collision with root package name */
    public static final int[] f947b = {R.attr.background, R.attr.divider};

    /* renamed from: a, reason: collision with root package name */
    public m f948a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ExpandedMenuView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setOnItemClickListener(this);
        h hVarN = h.n(context, attributeSet, f947b, R.attr.listViewStyle, 0);
        TypedArray typedArray = (TypedArray) hVarN.f128d;
        if (typedArray.hasValue(0)) {
            setBackgroundDrawable(hVarN.j(0));
        }
        if (typedArray.hasValue(1)) {
            setDivider(hVarN.j(1));
        }
        hVarN.q();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // j.InterfaceC0182A
    public final void a(m mVar) {
        this.f948a = mVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // j.l
    public final boolean b(o oVar) {
        return this.f948a.q(oVar, null, 0);
    }

    public int getWindowAnimations() {
        return 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.widget.ListView, android.widget.AbsListView, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setChildrenDrawingCacheEnabled(false);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i2, long j2) {
        b((o) getAdapter().getItem(i2));
    }
}
