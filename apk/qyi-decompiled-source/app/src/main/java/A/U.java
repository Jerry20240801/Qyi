package A;

import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import com.qyi.app.R;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final class U {

    /* renamed from: d, reason: collision with root package name */
    public static final ArrayList f16d = new ArrayList();

    /* renamed from: a, reason: collision with root package name */
    public WeakHashMap f17a;

    /* renamed from: b, reason: collision with root package name */
    public SparseArray f18b;

    /* renamed from: c, reason: collision with root package name */
    public WeakReference f19c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final View a(View view) {
        int size;
        WeakHashMap weakHashMap = this.f17a;
        if (weakHashMap != null && weakHashMap.containsKey(view)) {
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                    View viewA = a(viewGroup.getChildAt(childCount));
                    if (viewA != null) {
                        return viewA;
                    }
                }
            }
            ArrayList arrayList = (ArrayList) view.getTag(R.id.tag_unhandled_key_listeners);
            if (arrayList != null && arrayList.size() - 1 >= 0) {
                I0.a.d(arrayList.get(size));
                throw null;
            }
        }
        return null;
    }
}
