package N;

import A.C0003d;
import A.V;
import L0.x;
import a.AbstractC0052a;
import android.content.Context;
import android.content.res.TypedArray;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Log;
import android.widget.ImageView;
import androidx.work.C;
import androidx.work.impl.WorkDatabase_Impl;
import f.AbstractC0113a;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.TreeMap;
import k.AbstractC0221n0;
import k.C0235v;
import k.U0;

/* loaded from: classes.dex */
public final class l {

    /* renamed from: a, reason: collision with root package name */
    public int f547a = 0;

    /* renamed from: b, reason: collision with root package name */
    public Object f548b;

    /* renamed from: c, reason: collision with root package name */
    public Object f549c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public l(ImageView imageView) {
        this.f548b = imageView;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void b(String str) {
        if (str.equalsIgnoreCase(":memory:")) {
            return;
        }
        int length = str.length() - 1;
        int i2 = 0;
        boolean z2 = false;
        while (i2 <= length) {
            char cCharAt = str.charAt(!z2 ? i2 : length);
            boolean z3 = cCharAt < ' ' || cCharAt == ' ';
            if (z2) {
                if (!z3) {
                    break;
                } else {
                    length--;
                }
            } else if (z3) {
                i2++;
            } else {
                z2 = true;
            }
        }
        if (str.subSequence(i2, length + 1).toString().length() == 0) {
            return;
        }
        Log.w("SupportSQLite", "deleting the database file: ".concat(str));
        try {
            SQLiteDatabase.deleteDatabase(new File(str));
        } catch (Exception e2) {
            Log.w("SupportSQLite", "delete failed: ", e2);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void a() {
        U0 u02;
        ImageView imageView = (ImageView) this.f548b;
        Drawable drawable = imageView.getDrawable();
        if (drawable != null) {
            AbstractC0221n0.a(drawable);
        }
        if (drawable == null || (u02 = (U0) this.f549c) == null) {
            return;
        }
        C0235v.d(drawable, u02, imageView.getDrawableState());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void c(AttributeSet attributeSet, int i2) {
        int resourceId;
        ImageView imageView = (ImageView) this.f548b;
        Context context = imageView.getContext();
        int[] iArr = AbstractC0113a.f1638f;
        E.h hVarN = E.h.n(context, attributeSet, iArr, i2, 0);
        V.g(imageView, imageView.getContext(), iArr, attributeSet, (TypedArray) hVarN.f128d, i2);
        try {
            Drawable drawable = imageView.getDrawable();
            TypedArray typedArray = (TypedArray) hVarN.f128d;
            if (drawable == null && (resourceId = typedArray.getResourceId(1, -1)) != -1 && (drawable = AbstractC0052a.n(imageView.getContext(), resourceId)) != null) {
                imageView.setImageDrawable(drawable);
            }
            if (drawable != null) {
                AbstractC0221n0.a(drawable);
            }
            if (typedArray.hasValue(2)) {
                F.g.c(imageView, hVarN.i(2));
            }
            if (typedArray.hasValue(3)) {
                F.g.d(imageView, AbstractC0221n0.b(typedArray.getInt(3, -1), null));
            }
            hVarN.q();
        } catch (Throwable th) {
            hVarN.q();
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void d(S.c cVar) {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void e(S.c cVar) throws SQLException {
        boolean z2;
        Cursor cursorR = cVar.r("SELECT count(*) FROM sqlite_master WHERE name != 'android_metadata'");
        try {
            if (cursorR.moveToFirst()) {
                z2 = cursorR.getInt(0) == 0;
            }
            C.j(cursorR, null);
            C0003d c0003d = (C0003d) this.f549c;
            c0003d.getClass();
            C0003d.y(cVar);
            if (!z2) {
                k kVarZ = C0003d.z(cVar);
                if (!kVarZ.f545a) {
                    throw new IllegalStateException("Pre-packaged database has an invalid schema: " + ((String) kVarZ.f546b));
                }
            }
            i(cVar);
            WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) c0003d.f35b;
            List list = workDatabase_Impl.f1486f;
            if (list != null) {
                int size = list.size();
                for (int i2 = 0; i2 < size; i2++) {
                    ((Y.b) workDatabase_Impl.f1486f.get(i2)).getClass();
                }
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                C.j(cursorR, th);
                throw th2;
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void f(S.c cVar, int i2, int i3) throws SQLException {
        h(cVar, i2, i3);
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[THROW, INVOKE, MOVE_EXCEPTION, THROW, MOVE_EXCEPTION] complete} */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void g(S.c cVar) throws SQLException {
        boolean z2;
        Cursor cursorR = cVar.r("SELECT 1 FROM sqlite_master WHERE type = 'table' AND name='room_master_table'");
        try {
            if (cursorR.moveToFirst()) {
                z2 = cursorR.getInt(0) != 0;
            }
            C.j(cursorR, null);
            if (z2) {
                Cursor cursorP = cVar.p(new x("SELECT identity_hash FROM room_master_table WHERE id = 42 LIMIT 1"));
                try {
                    String string = cursorP.moveToFirst() ? cursorP.getString(0) : null;
                    C.j(cursorP, null);
                    if (!"7d73d21f1bd82c9e5268b6dcf9fde2cb".equals(string) && !"3071c8717539de5d5353f4c8cd59a032".equals(string)) {
                        throw new IllegalStateException("Room cannot verify the data integrity. Looks like you've changed schema but forgot to update the version number. You can simply fix this by increasing the version number. Expected identity hash: 7d73d21f1bd82c9e5268b6dcf9fde2cb, found: " + string);
                    }
                } finally {
                }
            } else {
                ((C0003d) this.f549c).getClass();
                k kVarZ = C0003d.z(cVar);
                if (!kVarZ.f545a) {
                    throw new IllegalStateException("Pre-packaged database has an invalid schema: " + ((String) kVarZ.f546b));
                }
                i(cVar);
            }
            C0003d c0003d = (C0003d) this.f549c;
            ((WorkDatabase_Impl) c0003d.f35b).f1481a = cVar;
            cVar.k("PRAGMA foreign_keys = ON");
            WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) c0003d.f35b;
            workDatabase_Impl.getClass();
            g gVar = workDatabase_Impl.f1484d;
            gVar.getClass();
            synchronized (gVar.f525k) {
                if (gVar.f521f) {
                    Log.e("ROOM", "Invalidation tracker is initialized twice :/.");
                } else {
                    cVar.k("PRAGMA temp_store = MEMORY;");
                    cVar.k("PRAGMA recursive_triggers='ON';");
                    cVar.k("CREATE TEMP TABLE room_table_modification_log (table_id INTEGER PRIMARY KEY, invalidated INTEGER NOT NULL DEFAULT 0)");
                    gVar.c(cVar);
                    gVar.f522g = cVar.g("UPDATE room_table_modification_log SET invalidated = 0 WHERE invalidated = 1");
                    gVar.f521f = true;
                }
            }
            List list = ((WorkDatabase_Impl) c0003d.f35b).f1486f;
            if (list != null) {
                int size = list.size();
                for (int i2 = 0; i2 < size; i2++) {
                    Y.b bVar = (Y.b) ((WorkDatabase_Impl) c0003d.f35b).f1486f.get(i2);
                    bVar.getClass();
                    cVar.a();
                    try {
                        StringBuilder sb = new StringBuilder("DELETE FROM workspec WHERE state IN (2, 3, 5) AND (last_enqueue_time + minimum_retention_duration) < ");
                        bVar.f693a.getClass();
                        sb.append(System.currentTimeMillis() - Y.p.f745a);
                        sb.append(" AND (SELECT COUNT(*)=0 FROM dependency WHERE     prerequisite_id=id AND     work_spec_id NOT IN         (SELECT id FROM workspec WHERE state IN (2, 3, 5)))");
                        cVar.k(sb.toString());
                        cVar.s();
                        cVar.i();
                    } catch (Throwable th) {
                        cVar.i();
                        throw th;
                    }
                }
            }
            this.f548b = null;
        } finally {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0041 A[EDGE_INSN: B:92:0x0041->B:17:0x0041 BREAK  A[LOOP:3: B:11:0x002a->B:95:?], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void h(S.c cVar, int i2, int i3) throws SQLException {
        Iterable iterable;
        TreeMap treeMap;
        boolean z2;
        b bVar = (b) this.f548b;
        C0003d c0003d = (C0003d) this.f549c;
        if (bVar != null) {
            C0003d c0003d2 = bVar.f500d;
            c0003d2.getClass();
            if (i2 == i3) {
                iterable = n0.n.f2678b;
            } else {
                boolean z3 = i3 > i2;
                ArrayList arrayList = new ArrayList();
                int iIntValue = i2;
                do {
                    if (z3) {
                        if (iIntValue >= i3) {
                            iterable = arrayList;
                            break;
                        }
                        treeMap = (TreeMap) ((LinkedHashMap) c0003d2.f35b).get(Integer.valueOf(iIntValue));
                        if (treeMap == null) {
                            break;
                        }
                        for (Integer num : z3 ? treeMap.descendingKeySet() : treeMap.keySet()) {
                            if (z3) {
                                int i4 = iIntValue + 1;
                                z0.i.d(num, "targetVersion");
                                int iIntValue2 = num.intValue();
                                if (i4 <= iIntValue2 && iIntValue2 <= i3) {
                                    Object obj = treeMap.get(num);
                                    z0.i.b(obj);
                                    arrayList.add(obj);
                                    iIntValue = num.intValue();
                                    z2 = true;
                                    break;
                                }
                            } else {
                                z0.i.d(num, "targetVersion");
                                int iIntValue3 = num.intValue();
                                if (i3 <= iIntValue3 && iIntValue3 < iIntValue) {
                                    Object obj2 = treeMap.get(num);
                                    z0.i.b(obj2);
                                    arrayList.add(obj2);
                                    iIntValue = num.intValue();
                                    z2 = true;
                                    break;
                                    break;
                                }
                            }
                        }
                        z2 = false;
                    } else {
                        if (iIntValue <= i3) {
                            iterable = arrayList;
                            break;
                        }
                        treeMap = (TreeMap) ((LinkedHashMap) c0003d2.f35b).get(Integer.valueOf(iIntValue));
                        if (treeMap == null) {
                        }
                    }
                } while (z2);
                iterable = null;
            }
            if (iterable != null) {
                c0003d.getClass();
                o0.b bVar2 = new o0.b();
                Cursor cursorR = cVar.r("SELECT name FROM sqlite_master WHERE type = 'trigger'");
                while (cursorR.moveToNext()) {
                    try {
                        bVar2.add(cursorR.getString(0));
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            C.j(cursorR, th);
                            throw th2;
                        }
                    }
                }
                C.j(cursorR, null);
                ListIterator listIterator = C.e(bVar2).listIterator(0);
                while (true) {
                    o0.a aVar = (o0.a) listIterator;
                    if (!aVar.hasNext()) {
                        break;
                    }
                    String str = (String) aVar.next();
                    z0.i.d(str, "triggerName");
                    if (F0.l.M(str, "room_fts_content_sync_", false)) {
                        cVar.k("DROP TRIGGER IF EXISTS ".concat(str));
                    }
                }
                Iterator it = iterable.iterator();
                while (it.hasNext()) {
                    ((O.a) it.next()).a(cVar);
                }
                k kVarZ = C0003d.z(cVar);
                if (!kVarZ.f545a) {
                    throw new IllegalStateException("Migration didn't properly handle: " + ((String) kVarZ.f546b));
                }
                i(cVar);
                return;
            }
        }
        b bVar3 = (b) this.f548b;
        if (bVar3 == null || bVar3.a(i2, i3)) {
            throw new IllegalStateException("A migration from " + i2 + " to " + i3 + " was required but not found. Please provide the necessary Migration path via RoomDatabase.Builder.addMigration(Migration ...) or allow for destructive migrations via one of the RoomDatabase.Builder.fallbackToDestructiveMigration* methods.");
        }
        c0003d.getClass();
        cVar.k("DROP TABLE IF EXISTS `Dependency`");
        cVar.k("DROP TABLE IF EXISTS `WorkSpec`");
        cVar.k("DROP TABLE IF EXISTS `WorkTag`");
        cVar.k("DROP TABLE IF EXISTS `SystemIdInfo`");
        cVar.k("DROP TABLE IF EXISTS `WorkName`");
        cVar.k("DROP TABLE IF EXISTS `WorkProgress`");
        cVar.k("DROP TABLE IF EXISTS `Preference`");
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) c0003d.f35b;
        List list = workDatabase_Impl.f1486f;
        if (list != null) {
            int size = list.size();
            for (int i5 = 0; i5 < size; i5++) {
                ((Y.b) workDatabase_Impl.f1486f.get(i5)).getClass();
            }
        }
        C0003d.y(cVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void i(S.c cVar) throws SQLException {
        cVar.k("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        cVar.k("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '7d73d21f1bd82c9e5268b6dcf9fde2cb')");
    }
}
