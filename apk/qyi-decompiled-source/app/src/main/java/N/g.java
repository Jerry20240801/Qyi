package N;

import android.database.SQLException;
import android.database.sqlite.SQLiteException;
import android.util.Log;
import androidx.work.impl.WorkDatabase;
import g0.AbstractC0143f;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import m.C0256f;

/* loaded from: classes.dex */
public final class g {

    /* renamed from: m, reason: collision with root package name */
    public static final String[] f515m = {"UPDATE", "DELETE", "INSERT"};

    /* renamed from: a, reason: collision with root package name */
    public final WorkDatabase f516a;

    /* renamed from: b, reason: collision with root package name */
    public final Map f517b;

    /* renamed from: c, reason: collision with root package name */
    public final LinkedHashMap f518c;

    /* renamed from: d, reason: collision with root package name */
    public final String[] f519d;

    /* renamed from: e, reason: collision with root package name */
    public final AtomicBoolean f520e;

    /* renamed from: f, reason: collision with root package name */
    public volatile boolean f521f;

    /* renamed from: g, reason: collision with root package name */
    public volatile S.i f522g;
    public final e h;

    /* renamed from: i, reason: collision with root package name */
    public final C0256f f523i;

    /* renamed from: j, reason: collision with root package name */
    public final Object f524j;

    /* renamed from: k, reason: collision with root package name */
    public final Object f525k;

    /* renamed from: l, reason: collision with root package name */
    public final F.b f526l;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public g(WorkDatabase workDatabase, HashMap map, HashMap map2, String... strArr) {
        String lowerCase;
        z0.i.e(workDatabase, "database");
        this.f516a = workDatabase;
        this.f517b = map;
        this.f520e = new AtomicBoolean(false);
        this.h = new e(strArr.length);
        z0.i.d(Collections.newSetFromMap(new IdentityHashMap()), "newSetFromMap(IdentityHashMap())");
        this.f523i = new C0256f();
        this.f524j = new Object();
        this.f525k = new Object();
        this.f518c = new LinkedHashMap();
        int length = strArr.length;
        String[] strArr2 = new String[length];
        for (int i2 = 0; i2 < length; i2++) {
            String str = strArr[i2];
            Locale locale = Locale.US;
            z0.i.d(locale, "US");
            String lowerCase2 = str.toLowerCase(locale);
            z0.i.d(lowerCase2, "this as java.lang.String).toLowerCase(locale)");
            this.f518c.put(lowerCase2, Integer.valueOf(i2));
            String str2 = (String) this.f517b.get(strArr[i2]);
            if (str2 != null) {
                lowerCase = str2.toLowerCase(locale);
                z0.i.d(lowerCase, "this as java.lang.String).toLowerCase(locale)");
            } else {
                lowerCase = null;
            }
            if (lowerCase != null) {
                lowerCase2 = lowerCase;
            }
            strArr2[i2] = lowerCase2;
        }
        this.f519d = strArr2;
        for (Map.Entry entry : this.f517b.entrySet()) {
            String str3 = (String) entry.getValue();
            Locale locale2 = Locale.US;
            z0.i.d(locale2, "US");
            String lowerCase3 = str3.toLowerCase(locale2);
            z0.i.d(lowerCase3, "this as java.lang.String).toLowerCase(locale)");
            if (this.f518c.containsKey(lowerCase3)) {
                String lowerCase4 = ((String) entry.getKey()).toLowerCase(locale2);
                z0.i.d(lowerCase4, "this as java.lang.String).toLowerCase(locale)");
                LinkedHashMap linkedHashMap = this.f518c;
                z0.i.e(linkedHashMap, "<this>");
                Object obj = linkedHashMap.get(lowerCase3);
                if (obj == null && !linkedHashMap.containsKey(lowerCase3)) {
                    throw new NoSuchElementException("Key " + ((Object) lowerCase3) + " is missing in the map.");
                }
                linkedHashMap.put(lowerCase4, obj);
            }
        }
        this.f526l = new F.b(1, this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean a() {
        if (!this.f516a.l()) {
            return false;
        }
        if (!this.f521f) {
            this.f516a.h().h();
        }
        if (this.f521f) {
            return true;
        }
        Log.e("ROOM", "database is not initialized even though it is open");
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b(S.c cVar, int i2) throws SQLException {
        cVar.k("INSERT OR IGNORE INTO room_table_modification_log VALUES(" + i2 + ", 0)");
        String str = this.f519d[i2];
        String[] strArr = f515m;
        for (int i3 = 0; i3 < 3; i3++) {
            String str2 = strArr[i3];
            String str3 = "CREATE TEMP TRIGGER IF NOT EXISTS " + AbstractC0143f.o(str, str2) + " AFTER " + str2 + " ON `" + str + "` BEGIN UPDATE room_table_modification_log SET invalidated = 1 WHERE table_id = " + i2 + " AND invalidated = 0; END";
            z0.i.d(str3, "StringBuilder().apply(builderAction).toString()");
            cVar.k(str3);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void c(S.c cVar) {
        z0.i.e(cVar, "database");
        if (cVar.m()) {
            return;
        }
        try {
            ReentrantReadWriteLock.ReadLock lock = this.f516a.h.readLock();
            z0.i.d(lock, "readWriteLock.readLock()");
            lock.lock();
            try {
                synchronized (this.f524j) {
                    int[] iArrA = this.h.a();
                    if (iArrA == null) {
                        return;
                    }
                    if (cVar.o()) {
                        cVar.b();
                    } else {
                        cVar.a();
                    }
                    try {
                        int length = iArrA.length;
                        int i2 = 0;
                        int i3 = 0;
                        while (i2 < length) {
                            int i4 = iArrA[i2];
                            int i5 = i3 + 1;
                            if (i4 == 1) {
                                b(cVar, i3);
                            } else if (i4 == 2) {
                                String str = this.f519d[i3];
                                String[] strArr = f515m;
                                for (int i6 = 0; i6 < 3; i6++) {
                                    String str2 = "DROP TRIGGER IF EXISTS " + AbstractC0143f.o(str, strArr[i6]);
                                    z0.i.d(str2, "StringBuilder().apply(builderAction).toString()");
                                    cVar.k(str2);
                                }
                            }
                            i2++;
                            i3 = i5;
                        }
                        cVar.s();
                        cVar.i();
                    } catch (Throwable th) {
                        cVar.i();
                        throw th;
                    }
                }
            } finally {
                lock.unlock();
            }
        } catch (SQLiteException e2) {
            Log.e("ROOM", "Cannot run invalidation tracker. Is the db closed?", e2);
        } catch (IllegalStateException e3) {
            Log.e("ROOM", "Cannot run invalidation tracker. Is the db closed?", e3);
        }
    }
}
