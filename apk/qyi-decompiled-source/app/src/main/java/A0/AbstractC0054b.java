package a0;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemalarm.SystemAlarmService;
import androidx.work.s;
import g0.C0141d;
import g0.C0144g;
import g0.C0146i;
import g0.C0147j;
import java.util.concurrent.Callable;

/* renamed from: a0.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0054b {

    /* renamed from: a, reason: collision with root package name */
    public static final String f824a = s.f("Alarms");

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void a(Context context, C0147j c0147j, int i2) {
        AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
        String str = C0055c.f825f;
        Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent.setAction("ACTION_DELAY_MET");
        C0055c.d(intent, c0147j);
        PendingIntent service = PendingIntent.getService(context, i2, intent, 603979776);
        if (service == null || alarmManager == null) {
            return;
        }
        s.d().a(f824a, "Cancelling existing alarm with (workSpecId, systemId) (" + c0147j + ", " + i2 + ")");
        alarmManager.cancel(service);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void b(Context context, WorkDatabase workDatabase, C0147j c0147j, long j2) {
        C0146i c0146iQ = workDatabase.q();
        C0144g c0144gF = c0146iQ.f(c0147j);
        if (c0144gF != null) {
            int i2 = c0144gF.f1884c;
            a(context, c0147j, i2);
            AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
            String str = C0055c.f825f;
            Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
            intent.setAction("ACTION_DELAY_MET");
            C0055c.d(intent, c0147j);
            PendingIntent service = PendingIntent.getService(context, i2, intent, 201326592);
            if (alarmManager != null) {
                AbstractC0053a.a(alarmManager, 0, j2, service);
                return;
            }
            return;
        }
        final h0.i iVar = new h0.i(workDatabase, 0);
        Object objO = workDatabase.o(new Callable() { // from class: h0.g
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.concurrent.Callable
            public final Object call() {
                i iVar2 = iVar;
                z0.i.e(iVar2, "this$0");
                WorkDatabase workDatabase2 = iVar2.f1964a;
                Long lB = workDatabase2.m().b("next_alarm_manager_id");
                int iLongValue = lB != null ? (int) lB.longValue() : 0;
                workDatabase2.m().c(new C0141d("next_alarm_manager_id", Long.valueOf(iLongValue != Integer.MAX_VALUE ? iLongValue + 1 : 0)));
                return Integer.valueOf(iLongValue);
            }
        });
        z0.i.d(objO, "workDatabase.runInTransa…ANAGER_ID_KEY)\n        })");
        int iIntValue = ((Number) objO).intValue();
        c0146iQ.g(new C0144g(c0147j.f1890a, c0147j.f1891b, iIntValue));
        AlarmManager alarmManager2 = (AlarmManager) context.getSystemService("alarm");
        String str2 = C0055c.f825f;
        Intent intent2 = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent2.setAction("ACTION_DELAY_MET");
        C0055c.d(intent2, c0147j);
        PendingIntent service2 = PendingIntent.getService(context, iIntValue, intent2, 201326592);
        if (alarmManager2 != null) {
            AbstractC0053a.a(alarmManager2, 0, j2, service2);
        }
    }
}
