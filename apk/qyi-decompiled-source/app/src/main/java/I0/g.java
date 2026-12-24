package I0;

import G0.AbstractC0046w;
import G0.C0029e;
import G0.C0036l;
import G0.InterfaceC0028d;
import G0.a0;
import L0.AbstractC0050a;
import L0.x;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* loaded from: classes.dex */
public abstract class g {

    /* renamed from: a, reason: collision with root package name */
    public static final m f311a = new m(-1, null, null, 0);

    /* renamed from: b, reason: collision with root package name */
    public static final int f312b = AbstractC0050a.k("kotlinx.coroutines.bufferedChannel.segmentSize", 32, 0, 0, 12);

    /* renamed from: c, reason: collision with root package name */
    public static final int f313c = AbstractC0050a.k("kotlinx.coroutines.bufferedChannel.expandBufferCompletionWaitIterations", 10000, 0, 0, 12);

    /* renamed from: d, reason: collision with root package name */
    public static final x f314d = new x("BUFFERED", 0);

    /* renamed from: e, reason: collision with root package name */
    public static final x f315e = new x("SHOULD_BUFFER", 0);

    /* renamed from: f, reason: collision with root package name */
    public static final x f316f = new x("S_RESUMING_BY_RCV", 0);

    /* renamed from: g, reason: collision with root package name */
    public static final x f317g = new x("RESUMING_BY_EB", 0);
    public static final x h = new x("POISONED", 0);

    /* renamed from: i, reason: collision with root package name */
    public static final x f318i = new x("DONE_RCV", 0);

    /* renamed from: j, reason: collision with root package name */
    public static final x f319j = new x("INTERRUPTED_SEND", 0);

    /* renamed from: k, reason: collision with root package name */
    public static final x f320k = new x("INTERRUPTED_RCV", 0);

    /* renamed from: l, reason: collision with root package name */
    public static final x f321l = new x("CHANNEL_CLOSED", 0);

    /* renamed from: m, reason: collision with root package name */
    public static final x f322m = new x("SUSPEND", 0);

    /* renamed from: n, reason: collision with root package name */
    public static final x f323n = new x("SUSPEND_NO_WAITER", 0);

    /* renamed from: o, reason: collision with root package name */
    public static final x f324o = new x("FAILED", 0);

    /* renamed from: p, reason: collision with root package name */
    public static final x f325p = new x("NO_RECEIVE_RESULT", 0);

    /* renamed from: q, reason: collision with root package name */
    public static final x f326q = new x("CLOSE_HANDLER_CLOSED", 0);

    /* renamed from: r, reason: collision with root package name */
    public static final x f327r = new x("CLOSE_HANDLER_INVOKED", 0);

    /* renamed from: s, reason: collision with root package name */
    public static final x f328s = new x("NO_CLOSE_CAUSE", 0);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final boolean a(InterfaceC0028d interfaceC0028d, Object obj, y0.l lVar) {
        x xVar;
        C0029e c0029e = (C0029e) interfaceC0028d;
        c0029e.getClass();
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C0029e.h;
            Object obj2 = atomicReferenceFieldUpdater.get(c0029e);
            boolean z2 = obj2 instanceof a0;
            xVar = AbstractC0046w.f253a;
            if (!z2) {
                boolean z3 = obj2 instanceof C0036l;
                xVar = null;
                break;
            }
            Object objW = C0029e.w(obj, c0029e.f189d, lVar);
            while (!atomicReferenceFieldUpdater.compareAndSet(c0029e, obj2, objW)) {
                if (atomicReferenceFieldUpdater.get(c0029e) != obj2) {
                    break;
                }
            }
            if (!c0029e.s()) {
                c0029e.m();
            }
        }
        if (xVar == null) {
            return false;
        }
        c0029e.o(c0029e.f189d);
        return true;
    }
}
