package A;

import android.content.ClipData;
import android.content.ClipDescription;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Log;
import android.view.ContentInfo;
import android.view.MenuItem;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import androidx.profileinstaller.ProfileInstallReceiver;
import com.qyi.app.BuildConfig;
import d0.C0103a;
import e0.AbstractC0111f;
import e0.C0106a;
import g0.AbstractC0143f;
import g0.C0140c;
import g0.C0151n;
import g0.C0153p;
import java.io.Serializable;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import k.C0214k;
import k.H0;
import k.InterfaceC0195a0;
import k.InterfaceC0220n;
import k.X0;
import k.b1;
import l.AbstractC0249c;
import n0.AbstractC0274f;
import n0.AbstractC0275g;

/* renamed from: A.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0003d implements InterfaceC0004e, InterfaceC0006g, androidx.lifecycle.U, M.e, androidx.emoji2.text.j, H0, j.x, j.k, InterfaceC0195a0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34a;

    /* renamed from: b, reason: collision with root package name */
    public Object f35b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ C0003d(int i2, Object obj) {
        this.f34a = i2;
        this.f35b = obj;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void y(S.c cVar) {
        cVar.k("CREATE TABLE IF NOT EXISTS `Dependency` (`work_spec_id` TEXT NOT NULL, `prerequisite_id` TEXT NOT NULL, PRIMARY KEY(`work_spec_id`, `prerequisite_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE , FOREIGN KEY(`prerequisite_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
        cVar.k("CREATE INDEX IF NOT EXISTS `index_Dependency_work_spec_id` ON `Dependency` (`work_spec_id`)");
        cVar.k("CREATE INDEX IF NOT EXISTS `index_Dependency_prerequisite_id` ON `Dependency` (`prerequisite_id`)");
        cVar.k("CREATE TABLE IF NOT EXISTS `WorkSpec` (`id` TEXT NOT NULL, `state` INTEGER NOT NULL, `worker_class_name` TEXT NOT NULL, `input_merger_class_name` TEXT NOT NULL, `input` BLOB NOT NULL, `output` BLOB NOT NULL, `initial_delay` INTEGER NOT NULL, `interval_duration` INTEGER NOT NULL, `flex_duration` INTEGER NOT NULL, `run_attempt_count` INTEGER NOT NULL, `backoff_policy` INTEGER NOT NULL, `backoff_delay_duration` INTEGER NOT NULL, `last_enqueue_time` INTEGER NOT NULL DEFAULT -1, `minimum_retention_duration` INTEGER NOT NULL, `schedule_requested_at` INTEGER NOT NULL, `run_in_foreground` INTEGER NOT NULL, `out_of_quota_policy` INTEGER NOT NULL, `period_count` INTEGER NOT NULL DEFAULT 0, `generation` INTEGER NOT NULL DEFAULT 0, `next_schedule_time_override` INTEGER NOT NULL DEFAULT 9223372036854775807, `next_schedule_time_override_generation` INTEGER NOT NULL DEFAULT 0, `stop_reason` INTEGER NOT NULL DEFAULT -256, `required_network_type` INTEGER NOT NULL, `requires_charging` INTEGER NOT NULL, `requires_device_idle` INTEGER NOT NULL, `requires_battery_not_low` INTEGER NOT NULL, `requires_storage_not_low` INTEGER NOT NULL, `trigger_content_update_delay` INTEGER NOT NULL, `trigger_max_content_delay` INTEGER NOT NULL, `content_uri_triggers` BLOB NOT NULL, PRIMARY KEY(`id`))");
        cVar.k("CREATE INDEX IF NOT EXISTS `index_WorkSpec_schedule_requested_at` ON `WorkSpec` (`schedule_requested_at`)");
        cVar.k("CREATE INDEX IF NOT EXISTS `index_WorkSpec_last_enqueue_time` ON `WorkSpec` (`last_enqueue_time`)");
        cVar.k("CREATE TABLE IF NOT EXISTS `WorkTag` (`tag` TEXT NOT NULL, `work_spec_id` TEXT NOT NULL, PRIMARY KEY(`tag`, `work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
        cVar.k("CREATE INDEX IF NOT EXISTS `index_WorkTag_work_spec_id` ON `WorkTag` (`work_spec_id`)");
        cVar.k("CREATE TABLE IF NOT EXISTS `SystemIdInfo` (`work_spec_id` TEXT NOT NULL, `generation` INTEGER NOT NULL DEFAULT 0, `system_id` INTEGER NOT NULL, PRIMARY KEY(`work_spec_id`, `generation`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
        cVar.k("CREATE TABLE IF NOT EXISTS `WorkName` (`name` TEXT NOT NULL, `work_spec_id` TEXT NOT NULL, PRIMARY KEY(`name`, `work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
        cVar.k("CREATE INDEX IF NOT EXISTS `index_WorkName_work_spec_id` ON `WorkName` (`work_spec_id`)");
        cVar.k("CREATE TABLE IF NOT EXISTS `WorkProgress` (`work_spec_id` TEXT NOT NULL, `progress` BLOB NOT NULL, PRIMARY KEY(`work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
        cVar.k("CREATE TABLE IF NOT EXISTS `Preference` (`key` TEXT NOT NULL, `long_value` INTEGER, PRIMARY KEY(`key`))");
        cVar.k("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        cVar.k("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '7d73d21f1bd82c9e5268b6dcf9fde2cb')");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static N.k z(S.c cVar) {
        HashMap map = new HashMap(2);
        map.put("work_spec_id", new P.a("work_spec_id", "TEXT", true, 1, null, 1));
        map.put("prerequisite_id", new P.a("prerequisite_id", "TEXT", true, 2, null, 1));
        HashSet hashSet = new HashSet(2);
        hashSet.add(new P.b("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList("id")));
        hashSet.add(new P.b("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("prerequisite_id"), Arrays.asList("id")));
        HashSet hashSet2 = new HashSet(2);
        hashSet2.add(new P.d("index_Dependency_work_spec_id", false, Arrays.asList("work_spec_id"), Arrays.asList("ASC")));
        hashSet2.add(new P.d("index_Dependency_prerequisite_id", false, Arrays.asList("prerequisite_id"), Arrays.asList("ASC")));
        P.e eVar = new P.e("Dependency", map, hashSet, hashSet2);
        P.e eVarA = P.e.a(cVar, "Dependency");
        if (!eVar.equals(eVarA)) {
            return new N.k(false, "Dependency(androidx.work.impl.model.Dependency).\n Expected:\n" + eVar + "\n Found:\n" + eVarA);
        }
        HashMap map2 = new HashMap(30);
        map2.put("id", new P.a("id", "TEXT", true, 1, null, 1));
        map2.put("state", new P.a("state", "INTEGER", true, 0, null, 1));
        map2.put("worker_class_name", new P.a("worker_class_name", "TEXT", true, 0, null, 1));
        map2.put("input_merger_class_name", new P.a("input_merger_class_name", "TEXT", true, 0, null, 1));
        map2.put("input", new P.a("input", "BLOB", true, 0, null, 1));
        map2.put("output", new P.a("output", "BLOB", true, 0, null, 1));
        map2.put("initial_delay", new P.a("initial_delay", "INTEGER", true, 0, null, 1));
        map2.put("interval_duration", new P.a("interval_duration", "INTEGER", true, 0, null, 1));
        map2.put("flex_duration", new P.a("flex_duration", "INTEGER", true, 0, null, 1));
        map2.put("run_attempt_count", new P.a("run_attempt_count", "INTEGER", true, 0, null, 1));
        map2.put("backoff_policy", new P.a("backoff_policy", "INTEGER", true, 0, null, 1));
        map2.put("backoff_delay_duration", new P.a("backoff_delay_duration", "INTEGER", true, 0, null, 1));
        map2.put("last_enqueue_time", new P.a("last_enqueue_time", "INTEGER", true, 0, "-1", 1));
        map2.put("minimum_retention_duration", new P.a("minimum_retention_duration", "INTEGER", true, 0, null, 1));
        map2.put("schedule_requested_at", new P.a("schedule_requested_at", "INTEGER", true, 0, null, 1));
        map2.put("run_in_foreground", new P.a("run_in_foreground", "INTEGER", true, 0, null, 1));
        map2.put("out_of_quota_policy", new P.a("out_of_quota_policy", "INTEGER", true, 0, null, 1));
        map2.put("period_count", new P.a("period_count", "INTEGER", true, 0, "0", 1));
        map2.put("generation", new P.a("generation", "INTEGER", true, 0, "0", 1));
        map2.put("next_schedule_time_override", new P.a("next_schedule_time_override", "INTEGER", true, 0, "9223372036854775807", 1));
        map2.put("next_schedule_time_override_generation", new P.a("next_schedule_time_override_generation", "INTEGER", true, 0, "0", 1));
        map2.put("stop_reason", new P.a("stop_reason", "INTEGER", true, 0, "-256", 1));
        map2.put("required_network_type", new P.a("required_network_type", "INTEGER", true, 0, null, 1));
        map2.put("requires_charging", new P.a("requires_charging", "INTEGER", true, 0, null, 1));
        map2.put("requires_device_idle", new P.a("requires_device_idle", "INTEGER", true, 0, null, 1));
        map2.put("requires_battery_not_low", new P.a("requires_battery_not_low", "INTEGER", true, 0, null, 1));
        map2.put("requires_storage_not_low", new P.a("requires_storage_not_low", "INTEGER", true, 0, null, 1));
        map2.put("trigger_content_update_delay", new P.a("trigger_content_update_delay", "INTEGER", true, 0, null, 1));
        map2.put("trigger_max_content_delay", new P.a("trigger_max_content_delay", "INTEGER", true, 0, null, 1));
        map2.put("content_uri_triggers", new P.a("content_uri_triggers", "BLOB", true, 0, null, 1));
        HashSet hashSet3 = new HashSet(0);
        HashSet hashSet4 = new HashSet(2);
        hashSet4.add(new P.d("index_WorkSpec_schedule_requested_at", false, Arrays.asList("schedule_requested_at"), Arrays.asList("ASC")));
        hashSet4.add(new P.d("index_WorkSpec_last_enqueue_time", false, Arrays.asList("last_enqueue_time"), Arrays.asList("ASC")));
        P.e eVar2 = new P.e("WorkSpec", map2, hashSet3, hashSet4);
        P.e eVarA2 = P.e.a(cVar, "WorkSpec");
        if (!eVar2.equals(eVarA2)) {
            return new N.k(false, "WorkSpec(androidx.work.impl.model.WorkSpec).\n Expected:\n" + eVar2 + "\n Found:\n" + eVarA2);
        }
        HashMap map3 = new HashMap(2);
        map3.put("tag", new P.a("tag", "TEXT", true, 1, null, 1));
        map3.put("work_spec_id", new P.a("work_spec_id", "TEXT", true, 2, null, 1));
        HashSet hashSet5 = new HashSet(1);
        hashSet5.add(new P.b("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList("id")));
        HashSet hashSet6 = new HashSet(1);
        hashSet6.add(new P.d("index_WorkTag_work_spec_id", false, Arrays.asList("work_spec_id"), Arrays.asList("ASC")));
        P.e eVar3 = new P.e("WorkTag", map3, hashSet5, hashSet6);
        P.e eVarA3 = P.e.a(cVar, "WorkTag");
        if (!eVar3.equals(eVarA3)) {
            return new N.k(false, "WorkTag(androidx.work.impl.model.WorkTag).\n Expected:\n" + eVar3 + "\n Found:\n" + eVarA3);
        }
        HashMap map4 = new HashMap(3);
        map4.put("work_spec_id", new P.a("work_spec_id", "TEXT", true, 1, null, 1));
        map4.put("generation", new P.a("generation", "INTEGER", true, 2, "0", 1));
        map4.put("system_id", new P.a("system_id", "INTEGER", true, 0, null, 1));
        HashSet hashSet7 = new HashSet(1);
        hashSet7.add(new P.b("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList("id")));
        P.e eVar4 = new P.e("SystemIdInfo", map4, hashSet7, new HashSet(0));
        P.e eVarA4 = P.e.a(cVar, "SystemIdInfo");
        if (!eVar4.equals(eVarA4)) {
            return new N.k(false, "SystemIdInfo(androidx.work.impl.model.SystemIdInfo).\n Expected:\n" + eVar4 + "\n Found:\n" + eVarA4);
        }
        HashMap map5 = new HashMap(2);
        map5.put("name", new P.a("name", "TEXT", true, 1, null, 1));
        map5.put("work_spec_id", new P.a("work_spec_id", "TEXT", true, 2, null, 1));
        HashSet hashSet8 = new HashSet(1);
        hashSet8.add(new P.b("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList("id")));
        HashSet hashSet9 = new HashSet(1);
        hashSet9.add(new P.d("index_WorkName_work_spec_id", false, Arrays.asList("work_spec_id"), Arrays.asList("ASC")));
        P.e eVar5 = new P.e("WorkName", map5, hashSet8, hashSet9);
        P.e eVarA5 = P.e.a(cVar, "WorkName");
        if (!eVar5.equals(eVarA5)) {
            return new N.k(false, "WorkName(androidx.work.impl.model.WorkName).\n Expected:\n" + eVar5 + "\n Found:\n" + eVarA5);
        }
        HashMap map6 = new HashMap(2);
        map6.put("work_spec_id", new P.a("work_spec_id", "TEXT", true, 1, null, 1));
        map6.put("progress", new P.a("progress", "BLOB", true, 0, null, 1));
        HashSet hashSet10 = new HashSet(1);
        hashSet10.add(new P.b("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList("id")));
        P.e eVar6 = new P.e("WorkProgress", map6, hashSet10, new HashSet(0));
        P.e eVarA6 = P.e.a(cVar, "WorkProgress");
        if (!eVar6.equals(eVarA6)) {
            return new N.k(false, "WorkProgress(androidx.work.impl.model.WorkProgress).\n Expected:\n" + eVar6 + "\n Found:\n" + eVarA6);
        }
        HashMap map7 = new HashMap(2);
        map7.put("key", new P.a("key", "TEXT", true, 1, null, 1));
        map7.put("long_value", new P.a("long_value", "INTEGER", false, 0, null, 1));
        P.e eVar7 = new P.e("Preference", map7, new HashSet(0), new HashSet(0));
        P.e eVarA7 = P.e.a(cVar, "Preference");
        if (eVar7.equals(eVarA7)) {
            return new N.k(true, null);
        }
        return new N.k(false, "Preference(androidx.work.impl.model.Preference).\n Expected:\n" + eVar7 + "\n Found:\n" + eVarA7);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // j.x
    public void a(j.m mVar, boolean z2) {
        if (mVar instanceof j.E) {
            ((j.E) mVar).f2117z.k().c(false);
        }
        j.x xVar = ((C0214k) this.f35b).f2473e;
        if (xVar != null) {
            xVar.a(mVar, z2);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // A.InterfaceC0004e
    public void b(Bundle bundle) {
        ((ContentInfo.Builder) this.f35b).setExtras(bundle);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // j.x
    public boolean c(j.m mVar) {
        C0214k c0214k = (C0214k) this.f35b;
        if (mVar == c0214k.f2471c) {
            return false;
        }
        ((j.E) mVar).f2116A.getClass();
        c0214k.getClass();
        j.x xVar = c0214k.f2473e;
        if (xVar != null) {
            return xVar.c(mVar);
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // A.InterfaceC0004e
    public void e(Uri uri) {
        ((ContentInfo.Builder) this.f35b).setLinkUri(uri);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // k.H0
    public void f(j.m mVar, j.o oVar) {
        j.g gVar = (j.g) this.f35b;
        gVar.f2148g.removeCallbacksAndMessages(null);
        ArrayList arrayList = gVar.f2149i;
        int size = arrayList.size();
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                i2 = -1;
                break;
            } else if (mVar == ((j.f) arrayList.get(i2)).f2140b) {
                break;
            } else {
                i2++;
            }
        }
        if (i2 == -1) {
            return;
        }
        int i3 = i2 + 1;
        gVar.f2148g.postAtTime(new h0.u(this, i3 < arrayList.size() ? (j.f) arrayList.get(i3) : null, oVar, mVar, 1), mVar, SystemClock.uptimeMillis() + 200);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // A.InterfaceC0006g
    public int g() {
        return ((ContentInfo) this.f35b).getSource();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // A.InterfaceC0006g
    public ClipData i() {
        return ((ContentInfo) this.f35b).getClip();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // j.k
    public void j(j.m mVar) {
        j.k kVar = ((ActionMenuView) this.f35b).f1029v;
        if (kVar != null) {
            kVar.j(mVar);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // k.H0
    public void k(j.m mVar, j.o oVar) {
        ((j.g) this.f35b).f2148g.removeCallbacksAndMessages(mVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // j.k
    public boolean l(j.m mVar, MenuItem menuItem) {
        InterfaceC0220n interfaceC0220n = ((ActionMenuView) this.f35b).f1022A;
        if (interfaceC0220n == null) {
            return false;
        }
        Toolbar toolbar = ((X0) interfaceC0220n).f2376a;
        toolbar.f1054G.b();
        b1 b1Var = toolbar.f1056I;
        return b1Var != null ? ((g.I) b1Var).f1752a.f1754b.onMenuItemSelected(0, menuItem) : false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // A.InterfaceC0004e
    public C0007h m() {
        return new C0007h(new C0003d(((ContentInfo.Builder) this.f35b).build()));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // M.e
    public void n(int i2, Serializable serializable) {
        String str;
        switch (i2) {
            case 1:
                str = "RESULT_INSTALL_SUCCESS";
                break;
            case 2:
                str = "RESULT_ALREADY_INSTALLED";
                break;
            case 3:
                str = "RESULT_UNSUPPORTED_ART_VERSION";
                break;
            case 4:
                str = "RESULT_NOT_WRITABLE";
                break;
            case 5:
                str = "RESULT_DESIRED_FORMAT_UNSUPPORTED";
                break;
            case 6:
                str = "RESULT_BASELINE_PROFILE_NOT_FOUND";
                break;
            case 7:
                str = "RESULT_IO_EXCEPTION";
                break;
            case 8:
                str = "RESULT_PARSE_EXCEPTION";
                break;
            case 9:
            default:
                str = "";
                break;
            case 10:
                str = "RESULT_INSTALL_SKIP_FILE_SUCCESS";
                break;
            case BuildConfig.VERSION_CODE /* 11 */:
                str = "RESULT_DELETE_SKIP_FILE_SUCCESS";
                break;
        }
        if (i2 == 6 || i2 == 7 || i2 == 8) {
            Log.e("ProfileInstaller", str, (Throwable) serializable);
        } else {
            Log.d("ProfileInstaller", str);
        }
        ((ProfileInstallReceiver) this.f35b).setResultCode(i2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // androidx.lifecycle.U
    public androidx.lifecycle.Q o(Class cls, K.c cVar) {
        androidx.lifecycle.Q q2 = null;
        for (K.d dVar : (K.d[]) this.f35b) {
            if (z0.i.a(dVar.f368a, cls)) {
                Object objInvoke = dVar.f369b.invoke(cVar);
                q2 = objInvoke instanceof androidx.lifecycle.Q ? (androidx.lifecycle.Q) objInvoke : null;
            }
        }
        if (q2 != null) {
            return q2;
        }
        throw new IllegalArgumentException("No initializer set for given class ".concat(cls.getName()));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // A.InterfaceC0006g
    public int p() {
        return ((ContentInfo) this.f35b).getFlags();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // M.e
    public void r() {
        Log.d("ProfileInstaller", "DIAGNOSTIC_PROFILE_IS_COMPRESSED");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // A.InterfaceC0006g
    public ContentInfo s() {
        return (ContentInfo) this.f35b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // androidx.emoji2.text.j
    public void t(AbstractC0143f abstractC0143f) {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 15L, TimeUnit.SECONDS, new LinkedBlockingDeque(), new androidx.emoji2.text.a("EmojiCompatInitializer"));
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        threadPoolExecutor.execute(new Y.f(this, abstractC0143f, threadPoolExecutor, 1));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public String toString() {
        switch (this.f34a) {
            case 1:
                return "ContentInfoCompat{" + ((ContentInfo) this.f35b) + "}";
            default:
                return super.toString();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // A.InterfaceC0004e
    public void v(int i2) {
        ((ContentInfo.Builder) this.f35b).setFlags(i2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void w(O.a... aVarArr) {
        z0.i.e(aVarArr, "migrations");
        for (O.a aVar : aVarArr) {
            int i2 = aVar.f603a;
            LinkedHashMap linkedHashMap = (LinkedHashMap) this.f35b;
            Integer numValueOf = Integer.valueOf(i2);
            Object treeMap = linkedHashMap.get(numValueOf);
            if (treeMap == null) {
                treeMap = new TreeMap();
                linkedHashMap.put(numValueOf, treeMap);
            }
            TreeMap treeMap2 = (TreeMap) treeMap;
            int i3 = aVar.f604b;
            if (treeMap2.containsKey(Integer.valueOf(i3))) {
                Log.w("ROOM", "Overriding migration " + treeMap2.get(Integer.valueOf(i3)) + " with " + aVar);
            }
            treeMap2.put(Integer.valueOf(i3), aVar);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public boolean x(C0153p c0153p) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : (List) this.f35b) {
            d0.e eVar = (d0.e) obj;
            eVar.getClass();
            if (eVar.b(c0153p) && eVar.c(eVar.f1611a.a())) {
                arrayList.add(obj);
            }
        }
        if (!arrayList.isEmpty()) {
            androidx.work.s.d().a(c0.j.f1558a, "Work " + c0153p.f1905a + " constrained by " + AbstractC0274f.M(arrayList, null, null, null, c0.f.f1551b, 31));
        }
        return arrayList.isEmpty();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public C0003d(C0151n c0151n) {
        this.f34a = 14;
        z0.i.e(c0151n, "trackers");
        C0103a c0103a = new C0103a((AbstractC0111f) c0151n.f1898a, 0);
        C0103a c0103a2 = new C0103a((C0106a) c0151n.f1899b);
        C0103a c0103a3 = new C0103a((AbstractC0111f) c0151n.f1901d, 4);
        AbstractC0111f abstractC0111f = (AbstractC0111f) c0151n.f1900c;
        this.f35b = AbstractC0275g.K(c0103a, c0103a2, c0103a3, new C0103a(abstractC0111f, 2), new C0103a(abstractC0111f, 3), new d0.g(abstractC0111f), new d0.f(abstractC0111f));
    }

    public C0003d(K.d[] dVarArr) {
        this.f34a = 6;
        z0.i.e(dVarArr, "initializers");
        this.f35b = dVarArr;
    }

    public C0003d(TextView textView) {
        this.f34a = 5;
        AbstractC0143f.h(textView, "textView cannot be null");
        this.f35b = new I.g(textView);
    }

    public C0003d(EditText editText) {
        this.f34a = 4;
        AbstractC0143f.h(editText, "editText cannot be null");
        this.f35b = new C0140c(editText);
    }

    public C0003d(Context context) {
        this.f34a = 12;
        this.f35b = context.getApplicationContext();
    }

    public C0003d(Uri uri, ClipDescription clipDescription, Uri uri2) {
        this.f34a = 2;
        if (Build.VERSION.SDK_INT >= 25) {
            this.f35b = new E.g(uri, clipDescription, uri2);
            return;
        }
        E.h hVar = new E.h();
        hVar.f127c = uri;
        hVar.f129e = clipDescription;
        hVar.f128d = uri2;
        this.f35b = hVar;
    }

    public C0003d(ContentInfo contentInfo) {
        this.f34a = 1;
        contentInfo.getClass();
        this.f35b = AbstractC0002c.e(contentInfo);
    }

    public C0003d(ClipData clipData, int i2) {
        this.f34a = 0;
        this.f35b = AbstractC0002c.c(clipData, i2);
    }

    public C0003d(int i2) {
        Handler handler;
        Handler handlerB;
        this.f34a = i2;
        switch (i2) {
            case 9:
                this.f35b = null;
                return;
            case 10:
                Looper mainLooper = Looper.getMainLooper();
                if (Build.VERSION.SDK_INT >= 28) {
                    handlerB = AbstractC0249c.b(mainLooper);
                } else {
                    try {
                        handler = (Handler) Handler.class.getDeclaredConstructor(Looper.class, Handler.Callback.class, Boolean.TYPE).newInstance(mainLooper, null, Boolean.TRUE);
                    } catch (IllegalAccessException e2) {
                        e = e2;
                        Log.w("HandlerCompat", "Unable to invoke Handler(Looper, Callback, boolean) constructor", e);
                        handler = new Handler(mainLooper);
                        handlerB = handler;
                        this.f35b = handlerB;
                        return;
                    } catch (InstantiationException e3) {
                        e = e3;
                        Log.w("HandlerCompat", "Unable to invoke Handler(Looper, Callback, boolean) constructor", e);
                        handler = new Handler(mainLooper);
                        handlerB = handler;
                        this.f35b = handlerB;
                        return;
                    } catch (NoSuchMethodException e4) {
                        e = e4;
                        Log.w("HandlerCompat", "Unable to invoke Handler(Looper, Callback, boolean) constructor", e);
                        handler = new Handler(mainLooper);
                        handlerB = handler;
                        this.f35b = handlerB;
                        return;
                    } catch (InvocationTargetException e5) {
                        Throwable cause = e5.getCause();
                        if (!(cause instanceof RuntimeException)) {
                            if (cause instanceof Error) {
                                throw ((Error) cause);
                            }
                            throw new RuntimeException(cause);
                        }
                        throw ((RuntimeException) cause);
                    }
                    handlerB = handler;
                }
                this.f35b = handlerB;
                return;
            case 21:
                return;
            default:
                this.f35b = new LinkedHashMap();
                return;
        }
    }

    @Override // k.InterfaceC0195a0
    public void d(int i2) {
    }

    @Override // k.InterfaceC0195a0
    public void u(int i2) {
    }

    @Override // k.InterfaceC0195a0
    public void q(int i2, float f2) {
    }
}
