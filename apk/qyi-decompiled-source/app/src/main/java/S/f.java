package S;

import A.C0003d;
import N.l;
import a.AbstractC0052a;
import android.content.Context;
import android.database.DatabaseErrorHandler;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;
import android.util.Pair;
import androidx.fragment.app.B;
import java.io.File;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;

/* loaded from: classes.dex */
public final class f extends SQLiteOpenHelper {

    /* renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ int f657i = 0;

    /* renamed from: b, reason: collision with root package name */
    public final Context f658b;

    /* renamed from: c, reason: collision with root package name */
    public final C0003d f659c;

    /* renamed from: d, reason: collision with root package name */
    public final l f660d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f661e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f662f;

    /* renamed from: g, reason: collision with root package name */
    public final T.a f663g;
    public boolean h;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(Context context, String str, final C0003d c0003d, final l lVar, boolean z2) {
        super(context, str, null, lVar.f547a, new DatabaseErrorHandler() { // from class: S.d
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // android.database.DatabaseErrorHandler
            public final void onCorruption(SQLiteDatabase sQLiteDatabase) {
                z0.i.e(lVar, "$callback");
                C0003d c0003d2 = c0003d;
                z0.i.e(c0003d2, "$dbRef");
                int i2 = f.f657i;
                z0.i.d(sQLiteDatabase, "dbObj");
                c cVarR = AbstractC0052a.r(c0003d2, sQLiteDatabase);
                Log.e("SupportSQLite", "Corruption reported by sqlite on database: " + cVarR + ".path");
                SQLiteDatabase sQLiteDatabase2 = cVarR.f651b;
                if (!sQLiteDatabase2.isOpen()) {
                    String path = sQLiteDatabase2.getPath();
                    if (path != null) {
                        l.b(path);
                        return;
                    }
                    return;
                }
                List list = null;
                try {
                    try {
                        list = cVarR.f652c;
                    } catch (SQLiteException unused) {
                    }
                    try {
                        cVarR.close();
                    } catch (IOException unused2) {
                    }
                    if (list != null) {
                        return;
                    }
                } finally {
                    if (list != null) {
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            Object obj = ((Pair) it.next()).second;
                            z0.i.d(obj, "p.second");
                            l.b((String) obj);
                        }
                    } else {
                        String path2 = sQLiteDatabase2.getPath();
                        if (path2 != null) {
                            l.b(path2);
                        }
                    }
                }
            }
        });
        z0.i.e(context, "context");
        z0.i.e(lVar, "callback");
        this.f658b = context;
        this.f659c = c0003d;
        this.f660d = lVar;
        this.f661e = z2;
        if (str == null) {
            str = UUID.randomUUID().toString();
            z0.i.d(str, "randomUUID().toString()");
        }
        File cacheDir = context.getCacheDir();
        z0.i.d(cacheDir, "context.cacheDir");
        this.f663g = new T.a(str, cacheDir, false);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final c a(boolean z2) throws IOException {
        T.a aVar = this.f663g;
        try {
            aVar.a((this.h || getDatabaseName() == null) ? false : true);
            this.f662f = false;
            SQLiteDatabase sQLiteDatabaseI = i(z2);
            if (!this.f662f) {
                c cVarB = b(sQLiteDatabaseI);
                aVar.b();
                return cVarB;
            }
            close();
            c cVarA = a(z2);
            aVar.b();
            return cVarA;
        } catch (Throwable th) {
            aVar.b();
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final c b(SQLiteDatabase sQLiteDatabase) {
        z0.i.e(sQLiteDatabase, "sqLiteDatabase");
        return AbstractC0052a.r(this.f659c, sQLiteDatabase);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.database.sqlite.SQLiteOpenHelper, java.lang.AutoCloseable
    public final void close() {
        T.a aVar = this.f663g;
        try {
            aVar.a(aVar.f673a);
            super.close();
            this.f659c.f35b = null;
            this.h = false;
        } finally {
            aVar.b();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final SQLiteDatabase g(boolean z2) {
        if (z2) {
            SQLiteDatabase writableDatabase = getWritableDatabase();
            z0.i.d(writableDatabase, "{\n                super.…eDatabase()\n            }");
            return writableDatabase;
        }
        SQLiteDatabase readableDatabase = getReadableDatabase();
        z0.i.d(readableDatabase, "{\n                super.…eDatabase()\n            }");
        return readableDatabase;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 5, expect 1 */
    public final SQLiteDatabase i(boolean z2) throws Throwable {
        File parentFile;
        String databaseName = getDatabaseName();
        Context context = this.f658b;
        if (databaseName != null && (parentFile = context.getDatabasePath(databaseName).getParentFile()) != null) {
            parentFile.mkdirs();
            if (!parentFile.isDirectory()) {
                Log.w("SupportSQLite", "Invalid database parent file, not a directory: " + parentFile);
            }
        }
        try {
            return g(z2);
        } catch (Throwable unused) {
            super.close();
            try {
                Thread.sleep(500L);
            } catch (InterruptedException unused2) {
            }
            try {
                return g(z2);
            } catch (Throwable th) {
                super.close();
                if (th instanceof e) {
                    e eVar = th;
                    int iA = B.a(eVar.f655b);
                    Throwable th2 = eVar.f656c;
                    if (iA == 0 || iA == 1 || iA == 2 || iA == 3 || !(th2 instanceof SQLiteException)) {
                        throw th2;
                    }
                } else if (!(th instanceof SQLiteException) || databaseName == null || !this.f661e) {
                    throw th;
                }
                context.deleteDatabase(databaseName);
                try {
                    return g(z2);
                } catch (e e2) {
                    throw e2.f656c;
                }
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onConfigure(SQLiteDatabase sQLiteDatabase) {
        z0.i.e(sQLiteDatabase, "db");
        try {
            this.f660d.d(b(sQLiteDatabase));
        } catch (Throwable th) {
            throw new e(1, th);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onCreate(SQLiteDatabase sQLiteDatabase) {
        z0.i.e(sQLiteDatabase, "sqLiteDatabase");
        try {
            this.f660d.e(b(sQLiteDatabase));
        } catch (Throwable th) {
            throw new e(2, th);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onDowngrade(SQLiteDatabase sQLiteDatabase, int i2, int i3) {
        z0.i.e(sQLiteDatabase, "db");
        this.f662f = true;
        try {
            this.f660d.f(b(sQLiteDatabase), i2, i3);
        } catch (Throwable th) {
            throw new e(4, th);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onOpen(SQLiteDatabase sQLiteDatabase) {
        z0.i.e(sQLiteDatabase, "db");
        if (!this.f662f) {
            try {
                this.f660d.g(b(sQLiteDatabase));
            } catch (Throwable th) {
                throw new e(5, th);
            }
        }
        this.h = true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i2, int i3) {
        z0.i.e(sQLiteDatabase, "sqLiteDatabase");
        this.f662f = true;
        try {
            this.f660d.h(b(sQLiteDatabase), i2, i3);
        } catch (Throwable th) {
            throw new e(3, th);
        }
    }
}
