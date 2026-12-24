package P;

import a.AbstractC0052a;
import android.database.Cursor;
import androidx.work.C;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import n0.AbstractC0274f;
import n0.o;
import o0.h;
import z0.i;

/* loaded from: classes.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public final String f625a;

    /* renamed from: b, reason: collision with root package name */
    public final Map f626b;

    /* renamed from: c, reason: collision with root package name */
    public final Set f627c;

    /* renamed from: d, reason: collision with root package name */
    public final Set f628d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public e(String str, Map map, AbstractSet abstractSet, AbstractSet abstractSet2) {
        i.e(abstractSet, "foreignKeys");
        this.f625a = str;
        this.f626b = map;
        this.f627c = abstractSet;
        this.f628d = abstractSet2;
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[GOTO]}, finally: {[GOTO, THROW, INVOKE, MOVE_EXCEPTION, THROW, MOVE_EXCEPTION] complete} */
    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[INVOKE] complete} */
    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[THROW, INVOKE, MOVE_EXCEPTION, THROW, MOVE_EXCEPTION] complete} */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    /* JADX DEBUG: Incorrect finally slice size: {[GOTO] complete}, expected: {[GOTO, THROW, INVOKE, MOVE_EXCEPTION, THROW, MOVE_EXCEPTION] complete} */
    /* JADX WARN: Finally extract failed */
    public static final e a(S.c cVar, String str) {
        Map mapB;
        List listAsList;
        h hVarB;
        h hVar;
        int i2;
        String str2;
        int i3;
        int i4;
        Throwable th;
        d dVar;
        S.c cVar2 = cVar;
        StringBuilder sb = new StringBuilder("PRAGMA table_info(`");
        sb.append(str);
        String str3 = "`)";
        sb.append("`)");
        Cursor cursorR = cVar2.r(sb.toString());
        try {
            String str4 = "name";
            if (cursorR.getColumnCount() <= 0) {
                mapB = o.f2679b;
                C.j(cursorR, null);
            } else {
                int columnIndex = cursorR.getColumnIndex("name");
                int columnIndex2 = cursorR.getColumnIndex("type");
                int columnIndex3 = cursorR.getColumnIndex("notnull");
                int columnIndex4 = cursorR.getColumnIndex("pk");
                int columnIndex5 = cursorR.getColumnIndex("dflt_value");
                o0.e eVar = new o0.e();
                while (cursorR.moveToNext()) {
                    String string = cursorR.getString(columnIndex);
                    String string2 = cursorR.getString(columnIndex2);
                    boolean z2 = cursorR.getInt(columnIndex3) != 0;
                    int i5 = cursorR.getInt(columnIndex4);
                    String string3 = cursorR.getString(columnIndex5);
                    i.d(string, "name");
                    i.d(string2, "type");
                    eVar.put(string, new a(string, string2, z2, i5, string3, 2));
                    columnIndex = columnIndex;
                }
                mapB = eVar.b();
                C.j(cursorR, null);
            }
            cursorR = cVar2.r("PRAGMA foreign_key_list(`" + str + "`)");
            try {
                int columnIndex6 = cursorR.getColumnIndex("id");
                int columnIndex7 = cursorR.getColumnIndex("seq");
                int columnIndex8 = cursorR.getColumnIndex("table");
                int columnIndex9 = cursorR.getColumnIndex("on_delete");
                int columnIndex10 = cursorR.getColumnIndex("on_update");
                int columnIndex11 = cursorR.getColumnIndex("id");
                int columnIndex12 = cursorR.getColumnIndex("seq");
                int columnIndex13 = cursorR.getColumnIndex("from");
                int columnIndex14 = cursorR.getColumnIndex("to");
                o0.b bVar = new o0.b();
                while (cursorR.moveToNext()) {
                    String str5 = str4;
                    int i6 = cursorR.getInt(columnIndex11);
                    int i7 = columnIndex11;
                    int i8 = cursorR.getInt(columnIndex12);
                    int i9 = columnIndex12;
                    String string4 = cursorR.getString(columnIndex13);
                    int i10 = columnIndex13;
                    i.d(string4, "cursor.getString(fromColumnIndex)");
                    String string5 = cursorR.getString(columnIndex14);
                    i.d(string5, "cursor.getString(toColumnIndex)");
                    bVar.add(new c(i6, i8, string4, string5));
                    mapB = mapB;
                    str4 = str5;
                    columnIndex11 = i7;
                    columnIndex12 = i9;
                    columnIndex13 = i10;
                    columnIndex14 = columnIndex14;
                }
                Map map = mapB;
                String str6 = str4;
                o0.b bVarE = C.e(bVar);
                i.e(bVarE, "<this>");
                if (bVarE.a() <= 1) {
                    listAsList = AbstractC0274f.O(bVarE);
                } else {
                    Object[] array = bVarE.toArray(new Comparable[0]);
                    Comparable[] comparableArr = (Comparable[]) array;
                    if (comparableArr.length > 1) {
                        Arrays.sort(comparableArr);
                    }
                    listAsList = Arrays.asList(array);
                    i.d(listAsList, "asList(...)");
                }
                cursorR.moveToPosition(-1);
                h hVar2 = new h();
                while (cursorR.moveToNext()) {
                    if (cursorR.getInt(columnIndex7) == 0) {
                        int i11 = cursorR.getInt(columnIndex6);
                        ArrayList arrayList = new ArrayList();
                        ArrayList arrayList2 = new ArrayList();
                        ArrayList arrayList3 = new ArrayList();
                        for (Object obj : listAsList) {
                            List list = listAsList;
                            if (((c) obj).f617b == i11) {
                                arrayList3.add(obj);
                            }
                            listAsList = list;
                        }
                        List list2 = listAsList;
                        Iterator it = arrayList3.iterator();
                        while (it.hasNext()) {
                            c cVar3 = (c) it.next();
                            arrayList.add(cVar3.f619d);
                            arrayList2.add(cVar3.f620e);
                        }
                        String string6 = cursorR.getString(columnIndex8);
                        i.d(string6, "cursor.getString(tableColumnIndex)");
                        String string7 = cursorR.getString(columnIndex9);
                        i.d(string7, "cursor.getString(onDeleteColumnIndex)");
                        String string8 = cursorR.getString(columnIndex10);
                        i.d(string8, "cursor.getString(onUpdateColumnIndex)");
                        hVar2.add(new b(string6, string7, string8, arrayList, arrayList2));
                        columnIndex6 = columnIndex6;
                        listAsList = list2;
                    }
                }
                h hVarB2 = AbstractC0052a.b(hVar2);
                C.j(cursorR, null);
                cursorR = cVar2.r("PRAGMA index_list(`" + str + "`)");
                String str7 = str6;
                try {
                    int columnIndex15 = cursorR.getColumnIndex(str7);
                    int columnIndex16 = cursorR.getColumnIndex("origin");
                    int columnIndex17 = cursorR.getColumnIndex("unique");
                    if (columnIndex15 == -1 || columnIndex16 == -1 || columnIndex17 == -1) {
                        hVarB = null;
                        C.j(cursorR, null);
                    } else {
                        h hVar3 = new h();
                        while (cursorR.moveToNext()) {
                            if ("c".equals(cursorR.getString(columnIndex16))) {
                                String string9 = cursorR.getString(columnIndex15);
                                boolean z3 = cursorR.getInt(columnIndex17) == 1;
                                i.d(string9, str7);
                                cursorR = cVar2.r("PRAGMA index_xinfo(`" + string9 + str3);
                                try {
                                    int columnIndex18 = cursorR.getColumnIndex("seqno");
                                    int columnIndex19 = cursorR.getColumnIndex("cid");
                                    int columnIndex20 = cursorR.getColumnIndex(str7);
                                    int columnIndex21 = cursorR.getColumnIndex("desc");
                                    String str8 = str7;
                                    if (columnIndex18 == -1 || columnIndex19 == -1 || columnIndex20 == -1 || columnIndex21 == -1) {
                                        i2 = columnIndex15;
                                        str2 = str3;
                                        i3 = columnIndex16;
                                        i4 = columnIndex17;
                                        th = null;
                                        C.j(cursorR, null);
                                        dVar = null;
                                    } else {
                                        TreeMap treeMap = new TreeMap();
                                        i2 = columnIndex15;
                                        TreeMap treeMap2 = new TreeMap();
                                        while (cursorR.moveToNext()) {
                                            if (cursorR.getInt(columnIndex19) >= 0) {
                                                int i12 = cursorR.getInt(columnIndex18);
                                                String str9 = str3;
                                                String string10 = cursorR.getString(columnIndex20);
                                                int i13 = columnIndex21;
                                                String str10 = cursorR.getInt(columnIndex21) > 0 ? "DESC" : "ASC";
                                                int i14 = columnIndex16;
                                                Integer numValueOf = Integer.valueOf(i12);
                                                i.d(string10, "columnName");
                                                treeMap.put(numValueOf, string10);
                                                treeMap2.put(Integer.valueOf(i12), str10);
                                                str3 = str9;
                                                columnIndex16 = i14;
                                                columnIndex21 = i13;
                                                columnIndex17 = columnIndex17;
                                            }
                                        }
                                        str2 = str3;
                                        i3 = columnIndex16;
                                        i4 = columnIndex17;
                                        Collection collectionValues = treeMap.values();
                                        i.d(collectionValues, "columnsMap.values");
                                        List listO = AbstractC0274f.O(collectionValues);
                                        Collection collectionValues2 = treeMap2.values();
                                        i.d(collectionValues2, "ordersMap.values");
                                        dVar = new d(string9, z3, listO, AbstractC0274f.O(collectionValues2));
                                        C.j(cursorR, null);
                                        th = null;
                                    }
                                    if (dVar == null) {
                                        C.j(cursorR, th);
                                        hVar = null;
                                        break;
                                    }
                                    hVar3.add(dVar);
                                    cVar2 = cVar;
                                    str7 = str8;
                                    columnIndex15 = i2;
                                    str3 = str2;
                                    columnIndex16 = i3;
                                    columnIndex17 = i4;
                                } finally {
                                }
                            }
                        }
                        hVarB = AbstractC0052a.b(hVar3);
                        C.j(cursorR, null);
                    }
                    hVar = hVarB;
                    return new e(str, map, hVarB2, hVar);
                } finally {
                }
            } catch (Throwable th2) {
                try {
                    throw th2;
                } finally {
                }
            }
        } finally {
            try {
                throw th2;
            } finally {
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        Set set;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        if (!i.a(this.f625a, eVar.f625a) || !i.a(this.f626b, eVar.f626b) || !i.a(this.f627c, eVar.f627c)) {
            return false;
        }
        Set set2 = this.f628d;
        if (set2 == null || (set = eVar.f628d) == null) {
            return true;
        }
        return i.a(set2, set);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return this.f627c.hashCode() + ((this.f626b.hashCode() + (this.f625a.hashCode() * 31)) * 31);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "TableInfo{name='" + this.f625a + "', columns=" + this.f626b + ", foreignKeys=" + this.f627c + ", indices=" + this.f628d + '}';
    }
}
