package w0;

import java.io.File;
import java.io.IOException;
import z0.i;

/* loaded from: classes.dex */
public class b extends IOException {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public b(File file, File file2, String str) {
        StringBuilder sb = new StringBuilder(file.toString());
        if (file2 != null) {
            sb.append(" -> " + file2);
        }
        if (str != null) {
            sb.append(": ".concat(str));
        }
        String string = sb.toString();
        i.d(string, "toString(...)");
        super(string);
    }
}
