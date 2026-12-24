package K0;

import G0.AbstractC0042s;
import G0.C0043t;
import G0.G;
import G0.O;
import G0.X;
import G0.e0;
import G0.i0;
import I0.i;
import android.R;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.appcompat.app.AlertController$RecycleListView;
import androidx.work.C;
import g.C0126d;
import g.C0127e;
import g.C0129g;
import g.C0130h;
import g.DialogC0131i;
import n0.C0272d;
import n0.q;

/* loaded from: classes.dex */
public final class d implements J0.f {

    /* renamed from: c, reason: collision with root package name */
    public final int f378c;

    /* renamed from: d, reason: collision with root package name */
    public final Object f379d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public d(i iVar, int i2) {
        this.f379d = iVar;
        this.f378c = i2;
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[INVOKE, MOVE_EXCEPTION, INVOKE, MOVE_EXCEPTION] complete} */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00e6 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // J0.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object a(Object obj, q0.d dVar) {
        c cVar;
        Object obj2;
        if (dVar instanceof c) {
            cVar = (c) dVar;
            int i2 = cVar.f377g;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                cVar.f377g = i2 - Integer.MIN_VALUE;
            } else {
                cVar = new c(this, dVar);
            }
        }
        Object obj3 = cVar.f375e;
        Object obj4 = r0.a.f2796b;
        int i3 = cVar.f377g;
        Object obj5 = m0.g.f2624a;
        if (i3 == 0) {
            C.G(obj3);
            q qVar = new q(this.f378c, obj);
            cVar.f377g = 1;
            if (((i) this.f379d).e(qVar, cVar) == obj4) {
                return obj4;
            }
        } else {
            if (i3 != 1) {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C.G(obj3);
                return obj5;
            }
            C.G(obj3);
        }
        cVar.f377g = 2;
        q0.i iVar = cVar.f2843c;
        z0.i.b(iVar);
        O o2 = (O) iVar.i(C0043t.f252c);
        if (o2 != null && !o2.b()) {
            throw ((X) o2).C();
        }
        q0.d dVarT = C.t(cVar);
        L0.h hVar = dVarT instanceof L0.h ? (L0.h) dVarT : null;
        if (hVar == null) {
            obj2 = obj5;
            if (obj2 != obj4) {
                obj2 = obj5;
            }
            if (obj2 == obj4) {
                return obj4;
            }
        } else {
            AbstractC0042s abstractC0042s = hVar.f415e;
            if (abstractC0042s.o()) {
                hVar.f417g = obj5;
                hVar.f189d = 1;
                abstractC0042s.n(iVar, hVar);
            } else {
                i0 i0Var = new i0(i0.f234d);
                q0.i iVarM = iVar.m(i0Var);
                hVar.f417g = obj5;
                hVar.f189d = 1;
                abstractC0042s.n(iVarM, hVar);
                if (i0Var.f235c) {
                    G gA = e0.a();
                    C0272d c0272d = gA.f197f;
                    if (!(c0272d != null ? c0272d.isEmpty() : true)) {
                        if (gA.t()) {
                            hVar.f417g = obj5;
                            hVar.f189d = 1;
                            gA.q(hVar);
                        } else {
                            gA.s(true);
                            try {
                                hVar.run();
                                do {
                                } while (gA.u());
                            } finally {
                                try {
                                } finally {
                                }
                            }
                        }
                    }
                    obj2 = obj5;
                    if (obj2 != obj4) {
                    }
                    if (obj2 == obj4) {
                    }
                }
            }
            obj2 = obj4;
            if (obj2 != obj4) {
            }
            if (obj2 == obj4) {
            }
        }
        return obj5;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public DialogC0131i b() {
        C0127e c0127e = (C0127e) this.f379d;
        DialogC0131i dialogC0131i = new DialogC0131i((ContextThemeWrapper) c0127e.f1802a, this.f378c);
        View view = c0127e.f1806e;
        C0130h c0130h = dialogC0131i.f1840f;
        if (view != null) {
            c0130h.f1825o = view;
        } else {
            CharSequence charSequence = c0127e.f1805d;
            if (charSequence != null) {
                c0130h.f1815d = charSequence;
                TextView textView = c0130h.f1823m;
                if (textView != null) {
                    textView.setText(charSequence);
                }
            }
            Drawable drawable = c0127e.f1804c;
            if (drawable != null) {
                c0130h.f1821k = drawable;
                c0130h.f1820j = 0;
                ImageView imageView = c0130h.f1822l;
                if (imageView != null) {
                    imageView.setVisibility(0);
                    c0130h.f1822l.setImageDrawable(drawable);
                }
            }
        }
        if (c0127e.f1808g != null) {
            AlertController$RecycleListView alertController$RecycleListView = (AlertController$RecycleListView) c0127e.f1803b.inflate(c0130h.f1829s, (ViewGroup) null);
            int i2 = c0127e.f1809i ? c0130h.f1830t : c0130h.f1831u;
            ListAdapter c0129g = c0127e.f1808g;
            if (c0129g == null) {
                c0129g = new C0129g(c0127e.f1802a, i2, R.id.text1, null);
            }
            c0130h.f1826p = c0129g;
            c0130h.f1827q = c0127e.f1810j;
            if (c0127e.h != null) {
                alertController$RecycleListView.setOnItemClickListener(new C0126d(c0127e, c0130h));
            }
            if (c0127e.f1809i) {
                alertController$RecycleListView.setChoiceMode(1);
            }
            c0130h.f1816e = alertController$RecycleListView;
        }
        dialogC0131i.setCancelable(true);
        dialogC0131i.setCanceledOnTouchOutside(true);
        dialogC0131i.setOnCancelListener(null);
        dialogC0131i.setOnDismissListener(null);
        DialogInterface.OnKeyListener onKeyListener = c0127e.f1807f;
        if (onKeyListener != null) {
            dialogC0131i.setOnKeyListener(onKeyListener);
        }
        return dialogC0131i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public d(Context context) {
        int iH = DialogC0131i.h(context, 0);
        this.f379d = new C0127e(new ContextThemeWrapper(context, DialogC0131i.h(context, iH)));
        this.f378c = iH;
    }

    public d(int i2, x.h[] hVarArr) {
        this.f378c = i2;
        this.f379d = hVarArr;
    }
}
