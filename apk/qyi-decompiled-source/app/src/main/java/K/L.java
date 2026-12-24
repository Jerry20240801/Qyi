package k;

import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.widget.ListAdapter;
import androidx.appcompat.app.AlertController$RecycleListView;
import g.C0127e;
import g.DialogC0131i;

/* loaded from: classes.dex */
public final class L implements S, DialogInterface.OnClickListener {

    /* renamed from: a, reason: collision with root package name */
    public DialogC0131i f2319a;

    /* renamed from: b, reason: collision with root package name */
    public ListAdapter f2320b;

    /* renamed from: c, reason: collision with root package name */
    public CharSequence f2321c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ T f2322d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public L(T t2) {
        this.f2322d = t2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // k.S
    public final CharSequence a() {
        return this.f2321c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // k.S
    public final boolean b() {
        DialogC0131i dialogC0131i = this.f2319a;
        if (dialogC0131i != null) {
            return dialogC0131i.isShowing();
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // k.S
    public final void c(int i2) {
        Log.e("AppCompatSpinner", "Cannot set horizontal offset for MODE_DIALOG, ignoring");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // k.S
    public final int d() {
        return 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // k.S
    public final void dismiss() {
        DialogC0131i dialogC0131i = this.f2319a;
        if (dialogC0131i != null) {
            dialogC0131i.dismiss();
            this.f2319a = null;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // k.S
    public final void g(int i2, int i3) {
        if (this.f2320b == null) {
            return;
        }
        T t2 = this.f2322d;
        K0.d dVar = new K0.d(t2.getPopupContext());
        CharSequence charSequence = this.f2321c;
        C0127e c0127e = (C0127e) dVar.f379d;
        if (charSequence != null) {
            c0127e.f1805d = charSequence;
        }
        ListAdapter listAdapter = this.f2320b;
        int selectedItemPosition = t2.getSelectedItemPosition();
        c0127e.f1808g = listAdapter;
        c0127e.h = this;
        c0127e.f1810j = selectedItemPosition;
        c0127e.f1809i = true;
        DialogC0131i dialogC0131iB = dVar.b();
        this.f2319a = dialogC0131iB;
        AlertController$RecycleListView alertController$RecycleListView = dialogC0131iB.f1840f.f1816e;
        alertController$RecycleListView.setTextDirection(i2);
        alertController$RecycleListView.setTextAlignment(i3);
        this.f2319a.show();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // k.S
    public final void h(CharSequence charSequence) {
        this.f2321c = charSequence;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // k.S
    public final int j() {
        return 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // k.S
    public final void l(Drawable drawable) {
        Log.e("AppCompatSpinner", "Cannot set popup background for MODE_DIALOG, ignoring");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // k.S
    public final void m(int i2) {
        Log.e("AppCompatSpinner", "Cannot set vertical offset for MODE_DIALOG, ignoring");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // k.S
    public final Drawable n() {
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // k.S
    public final void o(ListAdapter listAdapter) {
        this.f2320b = listAdapter;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i2) {
        T t2 = this.f2322d;
        t2.setSelection(i2);
        if (t2.getOnItemClickListener() != null) {
            t2.performItemClick(null, i2, this.f2320b.getItemId(i2));
        }
        dismiss();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // k.S
    public final void p(int i2) {
        Log.e("AppCompatSpinner", "Cannot set horizontal (original) offset for MODE_DIALOG, ignoring");
    }
}
