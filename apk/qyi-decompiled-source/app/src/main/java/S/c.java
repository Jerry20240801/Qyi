package S;

import L0.x;
import android.content.ContentValues;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteStatement;
import android.os.CancellationSignal;
import android.text.TextUtils;
import java.io.Closeable;
import java.util.List;

/* loaded from: classes.dex */
public final class c implements Closeable {

    /* renamed from: d, reason: collision with root package name */
    public static final String[] f649d = {"", " OR ROLLBACK ", " OR ABORT ", " OR FAIL ", " OR IGNORE ", " OR REPLACE "};

    /* renamed from: e, reason: collision with root package name */
    public static final String[] f650e = new String[0];

    /* renamed from: b, reason: collision with root package name */
    public final SQLiteDatabase f651b;

    /* renamed from: c, reason: collision with root package name */
    public final List f652c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public c(SQLiteDatabase sQLiteDatabase) {
        z0.i.e(sQLiteDatabase, "delegate");
        this.f651b = sQLiteDatabase;
        this.f652c = sQLiteDatabase.getAttachedDbs();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a() {
        this.f651b.beginTransaction();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b() {
        this.f651b.beginTransactionNonExclusive();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f651b.close();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final i g(String str) throws SQLException {
        z0.i.e(str, "sql");
        SQLiteStatement sQLiteStatementCompileStatement = this.f651b.compileStatement(str);
        z0.i.d(sQLiteStatementCompileStatement, "delegate.compileStatement(sql)");
        return new i(sQLiteStatementCompileStatement);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void i() {
        this.f651b.endTransaction();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void k(String str) throws SQLException {
        z0.i.e(str, "sql");
        this.f651b.execSQL(str);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void l(String str, Object[] objArr) throws SQLException {
        z0.i.e(str, "sql");
        z0.i.e(objArr, "bindArgs");
        this.f651b.execSQL(str, objArr);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean m() {
        return this.f651b.inTransaction();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean n() {
        return this.f651b.isOpen();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean o() {
        SQLiteDatabase sQLiteDatabase = this.f651b;
        z0.i.e(sQLiteDatabase, "sQLiteDatabase");
        return sQLiteDatabase.isWriteAheadLoggingEnabled();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Cursor p(R.e eVar) {
        Cursor cursorRawQueryWithFactory = this.f651b.rawQueryWithFactory(new a(1, new b(eVar)), eVar.g(), f650e, null);
        z0.i.d(cursorRawQueryWithFactory, "delegate.rawQueryWithFac…EMPTY_STRING_ARRAY, null)");
        return cursorRawQueryWithFactory;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Cursor q(R.e eVar, CancellationSignal cancellationSignal) {
        String strG = eVar.g();
        String[] strArr = f650e;
        z0.i.b(cancellationSignal);
        a aVar = new a(0, eVar);
        SQLiteDatabase sQLiteDatabase = this.f651b;
        z0.i.e(sQLiteDatabase, "sQLiteDatabase");
        z0.i.e(strG, "sql");
        Cursor cursorRawQueryWithFactory = sQLiteDatabase.rawQueryWithFactory(aVar, strG, strArr, null, cancellationSignal);
        z0.i.d(cursorRawQueryWithFactory, "sQLiteDatabase.rawQueryW…ationSignal\n            )");
        return cursorRawQueryWithFactory;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Cursor r(String str) {
        z0.i.e(str, "query");
        return p(new x(str));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void s() {
        this.f651b.setTransactionSuccessful();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int t(String str, int i2, ContentValues contentValues, String str2, Object[] objArr) throws SQLException {
        z0.i.e(str, "table");
        z0.i.e(contentValues, "values");
        if (contentValues.size() == 0) {
            throw new IllegalArgumentException("Empty values".toString());
        }
        int size = contentValues.size();
        int length = objArr == null ? size : objArr.length + size;
        Object[] objArr2 = new Object[length];
        StringBuilder sb = new StringBuilder("UPDATE ");
        sb.append(f649d[i2]);
        sb.append(str);
        sb.append(" SET ");
        int i3 = 0;
        for (String str3 : contentValues.keySet()) {
            sb.append(i3 > 0 ? "," : "");
            sb.append(str3);
            objArr2[i3] = contentValues.get(str3);
            sb.append("=?");
            i3++;
        }
        if (objArr != null) {
            for (int i4 = size; i4 < length; i4++) {
                objArr2[i4] = objArr[i4 - size];
            }
        }
        if (!TextUtils.isEmpty(str2)) {
            sb.append(" WHERE ");
            sb.append(str2);
        }
        String string = sb.toString();
        z0.i.d(string, "StringBuilder().apply(builderAction).toString()");
        i iVarG = g(string);
        int length2 = objArr2.length;
        int i5 = 0;
        while (i5 < length2) {
            Object obj = objArr2[i5];
            i5++;
            if (obj == null) {
                iVarG.d(i5);
            } else if (obj instanceof byte[]) {
                iVarG.c(i5, (byte[]) obj);
            } else if (obj instanceof Float) {
                iVarG.f(i5, ((Number) obj).floatValue());
            } else if (obj instanceof Double) {
                iVarG.f(i5, ((Number) obj).doubleValue());
            } else if (obj instanceof Long) {
                iVarG.j(i5, ((Number) obj).longValue());
            } else if (obj instanceof Integer) {
                iVarG.j(i5, ((Number) obj).intValue());
            } else if (obj instanceof Short) {
                iVarG.j(i5, ((Number) obj).shortValue());
            } else if (obj instanceof Byte) {
                iVarG.j(i5, ((Number) obj).byteValue());
            } else if (obj instanceof String) {
                iVarG.e((String) obj, i5);
            } else {
                if (!(obj instanceof Boolean)) {
                    throw new IllegalArgumentException("Cannot bind " + obj + " at index " + i5 + " Supported types: Null, ByteArray, Float, Double, Long, Int, Short, Byte, String");
                }
                iVarG.j(i5, ((Boolean) obj).booleanValue() ? 1L : 0L);
            }
        }
        return iVarG.f671c.executeUpdateDelete();
    }
}
