package g0;

import G0.C0039o;
import android.os.Build;
import androidx.fragment.app.B;
import androidx.work.C;
import androidx.work.C0085c;
import androidx.work.C0086d;
import androidx.work.impl.WorkDatabase;
import java.io.ByteArrayOutputStream;
import java.io.ObjectOutputStream;
import java.util.Set;

/* renamed from: g0.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0139b extends N.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f1875d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0139b(WorkDatabase workDatabase, int i2) {
        super(workDatabase);
        this.f1875d = i2;
        z0.i.e(workDatabase, "database");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // N.p
    public final String n() {
        switch (this.f1875d) {
            case 0:
                return "INSERT OR IGNORE INTO `Dependency` (`work_spec_id`,`prerequisite_id`) VALUES (?,?)";
            case 1:
                return "INSERT OR REPLACE INTO `Preference` (`key`,`long_value`) VALUES (?,?)";
            case 2:
                return "INSERT OR REPLACE INTO `SystemIdInfo` (`work_spec_id`,`generation`,`system_id`) VALUES (?,?,?)";
            case 3:
                return "INSERT OR IGNORE INTO `WorkName` (`name`,`work_spec_id`) VALUES (?,?)";
            case 4:
                return "INSERT OR REPLACE INTO `WorkProgress` (`work_spec_id`,`progress`) VALUES (?,?)";
            case 5:
                return "INSERT OR IGNORE INTO `WorkSpec` (`id`,`state`,`worker_class_name`,`input_merger_class_name`,`input`,`output`,`initial_delay`,`interval_duration`,`flex_duration`,`run_attempt_count`,`backoff_policy`,`backoff_delay_duration`,`last_enqueue_time`,`minimum_retention_duration`,`schedule_requested_at`,`run_in_foreground`,`out_of_quota_policy`,`period_count`,`generation`,`next_schedule_time_override`,`next_schedule_time_override_generation`,`stop_reason`,`required_network_type`,`requires_charging`,`requires_device_idle`,`requires_battery_not_low`,`requires_storage_not_low`,`trigger_content_update_delay`,`trigger_max_content_delay`,`content_uri_triggers`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
            default:
                return "INSERT OR IGNORE INTO `WorkTag` (`tag`,`work_spec_id`) VALUES (?,?)";
        }
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[THROW, INVOKE, MOVE_EXCEPTION, THROW, MOVE_EXCEPTION] complete} */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    public final void r(S.i iVar, Object obj) throws Throwable {
        int i2;
        int i3;
        byte[] byteArray;
        switch (this.f1875d) {
            case 0:
                C0138a c0138a = (C0138a) obj;
                String str = c0138a.f1873a;
                if (str == null) {
                    iVar.d(1);
                } else {
                    iVar.e(str, 1);
                }
                String str2 = c0138a.f1874b;
                if (str2 == null) {
                    iVar.d(2);
                    return;
                } else {
                    iVar.e(str2, 2);
                    return;
                }
            case 1:
                C0141d c0141d = (C0141d) obj;
                String str3 = c0141d.f1878a;
                if (str3 == null) {
                    iVar.d(1);
                } else {
                    iVar.e(str3, 1);
                }
                Long l2 = c0141d.f1879b;
                if (l2 == null) {
                    iVar.d(2);
                    return;
                } else {
                    iVar.j(2, l2.longValue());
                    return;
                }
            case 2:
                String str4 = ((C0144g) obj).f1882a;
                if (str4 == null) {
                    iVar.d(1);
                } else {
                    iVar.e(str4, 1);
                }
                iVar.j(2, r13.f1883b);
                iVar.j(3, r13.f1884c);
                return;
            case 3:
                C0148k c0148k = (C0148k) obj;
                String str5 = c0148k.f1892a;
                if (str5 == null) {
                    iVar.d(1);
                } else {
                    iVar.e(str5, 1);
                }
                String str6 = c0148k.f1893b;
                if (str6 == null) {
                    iVar.d(2);
                    return;
                } else {
                    iVar.e(str6, 2);
                    return;
                }
            case 4:
                C0150m c0150m = (C0150m) obj;
                String str7 = c0150m.f1896a;
                if (str7 == null) {
                    iVar.d(1);
                } else {
                    iVar.e(str7, 1);
                }
                byte[] bArrB = androidx.work.h.b(c0150m.f1897b);
                if (bArrB == null) {
                    iVar.d(2);
                    return;
                } else {
                    iVar.c(2, bArrB);
                    return;
                }
            case 5:
                C0153p c0153p = (C0153p) obj;
                int i4 = 1;
                String str8 = c0153p.f1905a;
                if (str8 == null) {
                    iVar.d(1);
                } else {
                    iVar.e(str8, 1);
                }
                iVar.j(2, AbstractC0143f.B(c0153p.f1906b));
                String str9 = c0153p.f1907c;
                if (str9 == null) {
                    iVar.d(3);
                } else {
                    iVar.e(str9, 3);
                }
                String str10 = c0153p.f1908d;
                if (str10 == null) {
                    iVar.d(4);
                } else {
                    iVar.e(str10, 4);
                }
                byte[] bArrB2 = androidx.work.h.b(c0153p.f1909e);
                if (bArrB2 == null) {
                    iVar.d(5);
                } else {
                    iVar.c(5, bArrB2);
                }
                byte[] bArrB3 = androidx.work.h.b(c0153p.f1910f);
                if (bArrB3 == null) {
                    iVar.d(6);
                } else {
                    iVar.c(6, bArrB3);
                }
                iVar.j(7, c0153p.f1911g);
                iVar.j(8, c0153p.h);
                iVar.j(9, c0153p.f1912i);
                iVar.j(10, c0153p.f1914k);
                int i5 = c0153p.f1915l;
                I0.a.c("backoffPolicy", i5);
                int iA = B.a(i5);
                if (iA == 0) {
                    i2 = 0;
                } else {
                    if (iA != 1) {
                        throw new C0039o();
                    }
                    i2 = 1;
                }
                iVar.j(11, i2);
                iVar.j(12, c0153p.f1916m);
                iVar.j(13, c0153p.f1917n);
                iVar.j(14, c0153p.f1918o);
                iVar.j(15, c0153p.f1919p);
                iVar.j(16, c0153p.f1920q ? 1L : 0L);
                int i6 = c0153p.f1921r;
                I0.a.c("policy", i6);
                int iA2 = B.a(i6);
                if (iA2 == 0) {
                    i4 = 0;
                } else if (iA2 != 1) {
                    throw new C0039o();
                }
                iVar.j(17, i4);
                iVar.j(18, c0153p.f1922s);
                iVar.j(19, c0153p.f1923t);
                iVar.j(20, c0153p.f1924u);
                iVar.j(21, c0153p.f1925v);
                iVar.j(22, c0153p.f1926w);
                C0086d c0086d = c0153p.f1913j;
                if (c0086d == null) {
                    iVar.d(23);
                    iVar.d(24);
                    iVar.d(25);
                    iVar.d(26);
                    iVar.d(27);
                    iVar.d(28);
                    iVar.d(29);
                    iVar.d(30);
                    return;
                }
                int i7 = c0086d.f1462a;
                I0.a.c("networkType", i7);
                int iA3 = B.a(i7);
                if (iA3 != 0) {
                    i3 = 1;
                    if (iA3 != 1) {
                        i3 = 2;
                        if (iA3 != 2) {
                            i3 = 3;
                            if (iA3 != 3) {
                                i3 = 4;
                                if (iA3 != 4) {
                                    if (Build.VERSION.SDK_INT < 30 || i7 != 6) {
                                        throw new IllegalArgumentException("Could not convert " + I0.a.e(i7) + " to int");
                                    }
                                    i3 = 5;
                                }
                            }
                        }
                    }
                } else {
                    i3 = 0;
                }
                iVar.j(23, i3);
                iVar.j(24, c0086d.f1463b ? 1L : 0L);
                iVar.j(25, c0086d.f1464c ? 1L : 0L);
                iVar.j(26, c0086d.f1465d ? 1L : 0L);
                iVar.j(27, c0086d.f1466e ? 1L : 0L);
                iVar.j(28, c0086d.f1467f);
                iVar.j(29, c0086d.f1468g);
                Set<C0085c> set = c0086d.h;
                z0.i.e(set, "triggers");
                if (set.isEmpty()) {
                    byteArray = new byte[0];
                } else {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    try {
                        ObjectOutputStream objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
                        try {
                            objectOutputStream.writeInt(set.size());
                            for (C0085c c0085c : set) {
                                objectOutputStream.writeUTF(c0085c.f1459a.toString());
                                objectOutputStream.writeBoolean(c0085c.f1460b);
                            }
                            C.j(objectOutputStream, null);
                            C.j(byteArrayOutputStream, null);
                            byteArray = byteArrayOutputStream.toByteArray();
                            z0.i.d(byteArray, "outputStream.toByteArray()");
                        } finally {
                        }
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            C.j(byteArrayOutputStream, th);
                            throw th2;
                        }
                    }
                }
                iVar.c(30, byteArray);
                return;
            default:
                C0155r c0155r = (C0155r) obj;
                String str11 = c0155r.f1940a;
                if (str11 == null) {
                    iVar.d(1);
                } else {
                    iVar.e(str11, 1);
                }
                String str12 = c0155r.f1941b;
                if (str12 == null) {
                    iVar.d(2);
                    return;
                } else {
                    iVar.e(str12, 2);
                    return;
                }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void s(Object obj) {
        S.i iVarA = a();
        try {
            r(iVarA, obj);
            iVarA.a();
        } finally {
            p(iVarA);
        }
    }
}
