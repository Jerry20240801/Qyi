package j;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import androidx.appcompat.view.menu.ListMenuItemView;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class j extends BaseAdapter {

    /* renamed from: a, reason: collision with root package name */
    public final m f2175a;

    /* renamed from: b, reason: collision with root package name */
    public int f2176b = -1;

    /* renamed from: c, reason: collision with root package name */
    public boolean f2177c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f2178d;

    /* renamed from: e, reason: collision with root package name */
    public final LayoutInflater f2179e;

    /* renamed from: f, reason: collision with root package name */
    public final int f2180f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public j(m mVar, LayoutInflater layoutInflater, boolean z2, int i2) {
        this.f2178d = z2;
        this.f2179e = layoutInflater;
        this.f2175a = mVar;
        this.f2180f = i2;
        a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a() {
        m mVar = this.f2175a;
        o oVar = mVar.f2202v;
        if (oVar != null) {
            mVar.i();
            ArrayList arrayList = mVar.f2190j;
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                if (((o) arrayList.get(i2)) == oVar) {
                    this.f2176b = i2;
                    return;
                }
            }
        }
        this.f2176b = -1;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: getItem(I)Ljava/lang/Object; */
    @Override // android.widget.Adapter
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final o getItem(int i2) {
        ArrayList arrayListL;
        boolean z2 = this.f2178d;
        m mVar = this.f2175a;
        if (z2) {
            mVar.i();
            arrayListL = mVar.f2190j;
        } else {
            arrayListL = mVar.l();
        }
        int i3 = this.f2176b;
        if (i3 >= 0 && i2 >= i3) {
            i2++;
        }
        return (o) arrayListL.get(i2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.widget.Adapter
    public final int getCount() {
        ArrayList arrayListL;
        boolean z2 = this.f2178d;
        m mVar = this.f2175a;
        if (z2) {
            mVar.i();
            arrayListL = mVar.f2190j;
        } else {
            arrayListL = mVar.l();
        }
        return this.f2176b < 0 ? arrayListL.size() : arrayListL.size() - 1;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.widget.Adapter
    public final long getItemId(int i2) {
        return i2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.widget.Adapter
    public final View getView(int i2, View view, ViewGroup viewGroup) {
        boolean z2 = false;
        if (view == null) {
            view = this.f2179e.inflate(this.f2180f, viewGroup, false);
        }
        int i3 = getItem(i2).f2212b;
        int i4 = i2 - 1;
        int i5 = i4 >= 0 ? getItem(i4).f2212b : i3;
        ListMenuItemView listMenuItemView = (ListMenuItemView) view;
        if (this.f2175a.m() && i3 != i5) {
            z2 = true;
        }
        listMenuItemView.setGroupDividerEnabled(z2);
        z zVar = (z) view;
        if (this.f2177c) {
            listMenuItemView.setForceShowIcon(true);
        }
        zVar.c(getItem(i2));
        return view;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.widget.BaseAdapter
    public final void notifyDataSetChanged() {
        a();
        super.notifyDataSetChanged();
    }
}
