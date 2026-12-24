package a0;

import android.app.Notification;
import android.content.Intent;
import android.content.IntentSender;
import android.graphics.Typeface;
import android.widget.TextView;
import androidx.work.impl.foreground.SystemForegroundService;

/* loaded from: classes.dex */
public final class j implements Runnable {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f859b;

    /* renamed from: c, reason: collision with root package name */
    public final int f860c;

    /* renamed from: d, reason: collision with root package name */
    public final Object f861d;

    /* renamed from: e, reason: collision with root package name */
    public final Object f862e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ j(Object obj, int i2, Object obj2, int i3) {
        this.f859b = i3;
        this.f862e = obj;
        this.f860c = i2;
        this.f861d = obj2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Runnable
    public final void run() {
        androidx.activity.result.b bVar;
        switch (this.f859b) {
            case 0:
                ((l) this.f861d).a((Intent) this.f862e, this.f860c);
                break;
            case 1:
                Object obj = ((B.k) this.f861d).f112a;
                androidx.activity.f fVar = (androidx.activity.f) this.f862e;
                String str = (String) fVar.f925b.get(Integer.valueOf(this.f860c));
                if (str != null) {
                    androidx.activity.result.e eVar = (androidx.activity.result.e) fVar.f929f.get(str);
                    if (eVar != null && (bVar = eVar.f920a) != null) {
                        if (fVar.f928e.remove(str)) {
                            bVar.a(obj);
                            break;
                        }
                    } else {
                        fVar.h.remove(str);
                        fVar.f930g.put(str, obj);
                        break;
                    }
                }
                break;
            case 2:
                ((androidx.activity.f) this.f862e).a(this.f860c, 0, new Intent().setAction("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST").putExtra("androidx.activity.result.contract.extra.SEND_INTENT_EXCEPTION", (IntentSender.SendIntentException) this.f861d));
                break;
            case 3:
                ((SystemForegroundService) this.f862e).f1512e.notify(this.f860c, (Notification) this.f861d);
                break;
            default:
                ((TextView) this.f861d).setTypeface((Typeface) this.f862e, this.f860c);
                break;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ j(Object obj, Object obj2, int i2, int i3) {
        this.f859b = i3;
        this.f861d = obj;
        this.f862e = obj2;
        this.f860c = i2;
    }
}
