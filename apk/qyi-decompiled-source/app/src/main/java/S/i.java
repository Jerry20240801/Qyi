package S;

import android.database.sqlite.SQLiteStatement;

/* loaded from: classes.dex */
public final class i extends h implements R.d {

    /* renamed from: c, reason: collision with root package name */
    public final SQLiteStatement f671c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public i(SQLiteStatement sQLiteStatement) {
        super(sQLiteStatement);
        this.f671c = sQLiteStatement;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final long a() {
        return this.f671c.executeInsert();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int b() {
        return this.f671c.executeUpdateDelete();
    }
}
