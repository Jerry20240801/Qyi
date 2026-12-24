package h0;

import androidx.work.impl.WorkDatabase;
import f0.InterfaceC0114a;
import g0.C0154q;
import j0.InterfaceC0188a;

/* loaded from: classes.dex */
public final class t implements androidx.work.j {

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC0188a f1985a;

    /* renamed from: b, reason: collision with root package name */
    public final InterfaceC0114a f1986b;

    /* renamed from: c, reason: collision with root package name */
    public final C0154q f1987c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        androidx.work.s.f("WMFgUpdater");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public t(WorkDatabase workDatabase, InterfaceC0114a interfaceC0114a, InterfaceC0188a interfaceC0188a) {
        this.f1986b = interfaceC0114a;
        this.f1985a = interfaceC0188a;
        this.f1987c = workDatabase.u();
    }
}
