package S;

import android.database.sqlite.SQLiteProgram;

/* loaded from: classes.dex */
public class h implements R.d {

    /* renamed from: b, reason: collision with root package name */
    public final SQLiteProgram f670b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public h(SQLiteProgram sQLiteProgram) {
        z0.i.e(sQLiteProgram, "delegate");
        this.f670b = sQLiteProgram;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // R.d
    public final void c(int i2, byte[] bArr) {
        this.f670b.bindBlob(i2, bArr);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f670b.close();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // R.d
    public final void d(int i2) {
        this.f670b.bindNull(i2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // R.d
    public final void e(String str, int i2) {
        z0.i.e(str, "value");
        this.f670b.bindString(i2, str);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // R.d
    public final void f(int i2, double d2) {
        this.f670b.bindDouble(i2, d2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // R.d
    public final void j(int i2, long j2) {
        this.f670b.bindLong(i2, j2);
    }
}
