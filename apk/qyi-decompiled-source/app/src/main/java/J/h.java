package j;

import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import com.qyi.app.R;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class h extends BaseAdapter {

    /* renamed from: a, reason: collision with root package name */
    public int f2167a = -1;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ i f2168b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public h(i iVar) {
        this.f2168b = iVar;
        a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a() {
        m mVar = this.f2168b.f2171c;
        o oVar = mVar.f2202v;
        if (oVar != null) {
            mVar.i();
            ArrayList arrayList = mVar.f2190j;
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                if (((o) arrayList.get(i2)) == oVar) {
                    this.f2167a = i2;
                    return;
                }
            }
        }
        this.f2167a = -1;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: getItem(I)Ljava/lang/Object; */
    @Override // android.widget.Adapter
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final o getItem(int i2) {
        i iVar = this.f2168b;
        m mVar = iVar.f2171c;
        mVar.i();
        ArrayList arrayList = mVar.f2190j;
        iVar.getClass();
        int i3 = this.f2167a;
        if (i3 >= 0 && i2 >= i3) {
            i2++;
        }
        return (o) arrayList.get(i2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.widget.Adapter
    public final int getCount() {
        i iVar = this.f2168b;
        m mVar = iVar.f2171c;
        mVar.i();
        int size = mVar.f2190j.size();
        iVar.getClass();
        return this.f2167a < 0 ? size : size - 1;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.widget.Adapter
    public final long getItemId(int i2) {
        return i2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.widget.Adapter
    public final View getView(int i2, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = this.f2168b.f2170b.inflate(R.layout.abc_list_menu_item_layout, viewGroup, false);
        }
        ((z) view).c(getItem(i2));
        return view;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.widget.BaseAdapter
    public final void notifyDataSetChanged() {
        a();
        super.notifyDataSetChanged();
    }
}
