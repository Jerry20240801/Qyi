package androidx.activity.result;

import d.AbstractC0102a;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class d extends c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f916a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f917b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ AbstractC0102a f918c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g f919d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ d(g gVar, String str, AbstractC0102a abstractC0102a, int i2) {
        this.f916a = i2;
        this.f919d = gVar;
        this.f917b = str;
        this.f918c = abstractC0102a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // androidx.activity.result.c
    public final void a(Object obj) throws Exception {
        switch (this.f916a) {
            case 0:
                g gVar = this.f919d;
                HashMap map = gVar.f926c;
                String str = this.f917b;
                Integer num = (Integer) map.get(str);
                AbstractC0102a abstractC0102a = this.f918c;
                if (num != null) {
                    gVar.f928e.add(str);
                    try {
                        gVar.b(num.intValue(), abstractC0102a, obj);
                        return;
                    } catch (Exception e2) {
                        gVar.f928e.remove(str);
                        throw e2;
                    }
                }
                throw new IllegalStateException("Attempting to launch an unregistered ActivityResultLauncher with contract " + abstractC0102a + " and input " + obj + ". You must ensure the ActivityResultLauncher is registered before calling launch().");
            default:
                g gVar2 = this.f919d;
                HashMap map2 = gVar2.f926c;
                String str2 = this.f917b;
                Integer num2 = (Integer) map2.get(str2);
                AbstractC0102a abstractC0102a2 = this.f918c;
                if (num2 != null) {
                    gVar2.f928e.add(str2);
                    try {
                        gVar2.b(num2.intValue(), abstractC0102a2, obj);
                        return;
                    } catch (Exception e3) {
                        gVar2.f928e.remove(str2);
                        throw e3;
                    }
                }
                throw new IllegalStateException("Attempting to launch an unregistered ActivityResultLauncher with contract " + abstractC0102a2 + " and input " + obj + ". You must ensure the ActivityResultLauncher is registered before calling launch().");
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void b() {
        this.f919d.f(this.f917b);
    }
}
