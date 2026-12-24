package L0;

import android.text.TextUtils;

/* loaded from: classes.dex */
public final class x implements R.e, androidx.emoji2.text.o {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f446b;

    /* renamed from: c, reason: collision with root package name */
    public final String f447c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ x(String str, int i2) {
        this.f446b = i2;
        this.f447c = str;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // androidx.emoji2.text.o
    public boolean a(CharSequence charSequence, int i2, int i3, androidx.emoji2.text.v vVar) {
        if (!TextUtils.equals(charSequence.subSequence(i2, i3), this.f447c)) {
            return true;
        }
        vVar.f1200c = (vVar.f1200c & 3) | 4;
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // R.e
    public String g() {
        return this.f447c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public String toString() {
        switch (this.f446b) {
            case 0:
                return "<" + this.f447c + '>';
            default:
                return super.toString();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public x(String str) {
        this.f446b = 1;
        z0.i.e(str, "query");
        this.f447c = str;
    }

    @Override // androidx.emoji2.text.o
    public Object b() {
        return this;
    }

    @Override // R.e
    public void i(R.d dVar) {
    }
}
