package androidx.emoji2.text;

import androidx.work.impl.foreground.SystemForegroundService;
import g0.AbstractC0143f;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class i implements Runnable {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f1158b = 1;

    /* renamed from: c, reason: collision with root package name */
    public final int f1159c;

    /* renamed from: d, reason: collision with root package name */
    public final Object f1160d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public i(SystemForegroundService systemForegroundService, int i2) {
        this.f1160d = systemForegroundService;
        this.f1159c = i2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f1158b) {
            case 0:
                ArrayList arrayList = (ArrayList) this.f1160d;
                int size = arrayList.size();
                int i2 = 0;
                if (this.f1159c == 1) {
                    while (i2 < size) {
                        ((h) arrayList.get(i2)).a();
                        i2++;
                    }
                    break;
                } else {
                    while (i2 < size) {
                        ((h) arrayList.get(i2)).getClass();
                        i2++;
                    }
                    break;
                }
            default:
                ((SystemForegroundService) this.f1160d).f1512e.cancel(this.f1159c);
                break;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public i(List list, int i2, Throwable th) {
        AbstractC0143f.h(list, "initCallbacks cannot be null");
        this.f1160d = new ArrayList(list);
        this.f1159c = i2;
    }
}
