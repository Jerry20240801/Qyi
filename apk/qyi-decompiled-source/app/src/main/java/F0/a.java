package F0;

import java.nio.charset.Charset;

/* loaded from: classes.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public static final Charset f171a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        Charset charsetForName = Charset.forName("UTF-8");
        z0.i.d(charsetForName, "forName(...)");
        f171a = charsetForName;
        z0.i.d(Charset.forName("UTF-16"), "forName(...)");
        z0.i.d(Charset.forName("UTF-16BE"), "forName(...)");
        z0.i.d(Charset.forName("UTF-16LE"), "forName(...)");
        z0.i.d(Charset.forName("US-ASCII"), "forName(...)");
        z0.i.d(Charset.forName("ISO-8859-1"), "forName(...)");
    }
}
