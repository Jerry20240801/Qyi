package N;

import A.C0003d;
import android.content.Context;
import androidx.lifecycle.K;
import androidx.lifecycle.W;
import c0.AbstractC0097c;
import java.io.File;

/* loaded from: classes.dex */
public final class o extends z0.j implements y0.a {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f558b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f559c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ o(int i2, Object obj) {
        super(0);
        this.f558b = i2;
        this.f559c = obj;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // y0.a
    public final Object invoke() {
        S.f fVar;
        switch (this.f558b) {
            case 0:
                return ((p) this.f559c).m();
            case 1:
                S.g gVar = (S.g) this.f559c;
                if (gVar.f665c == null || !gVar.f667e) {
                    fVar = new S.f(gVar.f664b, gVar.f665c, new C0003d(9), gVar.f666d, gVar.f668f);
                } else {
                    Context context = gVar.f664b;
                    z0.i.e(context, "context");
                    File noBackupFilesDir = context.getNoBackupFilesDir();
                    z0.i.d(noBackupFilesDir, "context.noBackupFilesDir");
                    fVar = new S.f(gVar.f664b, new File(noBackupFilesDir, gVar.f665c).getAbsolutePath(), new C0003d(9), gVar.f666d, gVar.f668f);
                }
                fVar.setWriteAheadLoggingEnabled(gVar.h);
                return fVar;
            case 2:
                return K.e((W) this.f559c);
            default:
                return new AbstractC0097c[((J0.e[]) this.f559c).length];
        }
    }
}
