package a0;

import android.content.Intent;
import android.os.PowerManager;
import androidx.work.impl.background.systemalarm.SystemAlarmService;
import androidx.work.s;
import g.ExecutorC0137o;
import g0.C0151n;
import h0.p;
import j0.ExecutorC0189b;

/* loaded from: classes.dex */
public final class i implements Runnable {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f857b;

    /* renamed from: c, reason: collision with root package name */
    public final l f858c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ i(l lVar, int i2) {
        this.f857b = i2;
        this.f858c = lVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0099 A[Catch: all -> 0x004b, TryCatch #5 {all -> 0x004b, blocks: (B:6:0x001d, B:8:0x0021, B:10:0x0047, B:13:0x004d, B:14:0x0054, B:15:0x0055, B:16:0x0061, B:20:0x006d, B:22:0x0075, B:23:0x0077, B:27:0x0083, B:29:0x0090, B:37:0x00a4, B:33:0x0098, B:34:0x0099, B:36:0x00a1, B:41:0x00a8, B:24:0x0078, B:25:0x0080, B:17:0x0062, B:18:0x006a), top: B:74:0x001d, inners: #2, #3 }] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        ExecutorC0189b executorC0189b;
        i iVar;
        boolean z2;
        boolean z3;
        switch (this.f857b) {
            case 0:
                synchronized (this.f858c.f870g) {
                    l lVar = this.f858c;
                    lVar.h = (Intent) lVar.f870g.get(0);
                }
                Intent intent = this.f858c.h;
                if (intent != null) {
                    String action = intent.getAction();
                    int intExtra = this.f858c.h.getIntExtra("KEY_START_ID", 0);
                    s sVarD = s.d();
                    String str = l.f863k;
                    sVarD.a(str, "Processing command " + this.f858c.h + ", " + intExtra);
                    PowerManager.WakeLock wakeLockA = p.a(this.f858c.f864a, action + " (" + intExtra + ")");
                    try {
                        s.d().a(str, "Acquiring operation wake lock (" + action + ") " + wakeLockA);
                        wakeLockA.acquire();
                        l lVar2 = this.f858c;
                        lVar2.f869f.a(lVar2.h, intExtra, lVar2);
                        s.d().a(str, "Releasing operation wake lock (" + action + ") " + wakeLockA);
                        wakeLockA.release();
                        l lVar3 = this.f858c;
                        executorC0189b = (ExecutorC0189b) ((C0151n) lVar3.f865b).f1901d;
                        iVar = new i(lVar3, 1);
                    } catch (Throwable th) {
                        try {
                            s sVarD2 = s.d();
                            String str2 = l.f863k;
                            sVarD2.c(str2, "Unexpected error in onHandleIntent", th);
                            s.d().a(str2, "Releasing operation wake lock (" + action + ") " + wakeLockA);
                            wakeLockA.release();
                            l lVar4 = this.f858c;
                            executorC0189b = (ExecutorC0189b) ((C0151n) lVar4.f865b).f1901d;
                            iVar = new i(lVar4, 1);
                        } catch (Throwable th2) {
                            s.d().a(l.f863k, "Releasing operation wake lock (" + action + ") " + wakeLockA);
                            wakeLockA.release();
                            l lVar5 = this.f858c;
                            ((ExecutorC0189b) ((C0151n) lVar5.f865b).f1901d).execute(new i(lVar5, 1));
                            throw th2;
                        }
                    }
                    executorC0189b.execute(iVar);
                    return;
                }
                return;
            default:
                l lVar6 = this.f858c;
                lVar6.getClass();
                s sVarD3 = s.d();
                String str3 = l.f863k;
                sVarD3.a(str3, "Checking if commands are complete.");
                l.b();
                synchronized (lVar6.f870g) {
                    try {
                        if (lVar6.h != null) {
                            s.d().a(str3, "Removing command " + lVar6.h);
                            if (!((Intent) lVar6.f870g.remove(0)).equals(lVar6.h)) {
                                throw new IllegalStateException("Dequeue-d command is not the first.");
                            }
                            lVar6.h = null;
                        }
                        ExecutorC0137o executorC0137o = (ExecutorC0137o) ((C0151n) lVar6.f865b).f1898a;
                        C0055c c0055c = lVar6.f869f;
                        synchronized (c0055c.f828c) {
                            z2 = !c0055c.f827b.isEmpty();
                        }
                        if (!z2 && lVar6.f870g.isEmpty()) {
                            synchronized (executorC0137o.f1846f) {
                                z3 = !executorC0137o.f1843c.isEmpty();
                            }
                            if (!z3) {
                                s.d().a(str3, "No more commands & intents.");
                                k kVar = lVar6.f871i;
                                if (kVar != null) {
                                    ((SystemAlarmService) kVar).a();
                                }
                            }
                        } else if (!lVar6.f870g.isEmpty()) {
                            lVar6.d();
                        }
                    } catch (Throwable th3) {
                        throw th3;
                    }
                }
                return;
        }
    }
}
