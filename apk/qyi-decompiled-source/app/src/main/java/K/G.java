package k;

import A.C0003d;
import A.C0005f;
import A.InterfaceC0004e;
import android.app.Activity;
import android.content.ClipData;
import android.os.Build;
import android.text.Selection;
import android.text.Spannable;
import android.view.DragEvent;
import android.view.View;
import android.widget.TextView;

/* loaded from: classes.dex */
public abstract class G {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static boolean a(DragEvent dragEvent, TextView textView, Activity activity) {
        InterfaceC0004e c0003d;
        activity.requestDragAndDropPermissions(dragEvent);
        int offsetForPosition = textView.getOffsetForPosition(dragEvent.getX(), dragEvent.getY());
        textView.beginBatchEdit();
        try {
            Selection.setSelection((Spannable) textView.getText(), offsetForPosition);
            ClipData clipData = dragEvent.getClipData();
            if (Build.VERSION.SDK_INT >= 31) {
                c0003d = new C0003d(clipData, 3);
            } else {
                C0005f c0005f = new C0005f();
                c0005f.f41b = clipData;
                c0005f.f42c = 3;
                c0003d = c0005f;
            }
            A.V.f(textView, c0003d.m());
            textView.endBatchEdit();
            return true;
        } catch (Throwable th) {
            textView.endBatchEdit();
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static boolean b(DragEvent dragEvent, View view, Activity activity) {
        InterfaceC0004e c0003d;
        activity.requestDragAndDropPermissions(dragEvent);
        ClipData clipData = dragEvent.getClipData();
        if (Build.VERSION.SDK_INT >= 31) {
            c0003d = new C0003d(clipData, 3);
        } else {
            C0005f c0005f = new C0005f();
            c0005f.f41b = clipData;
            c0005f.f42c = 3;
            c0003d = c0005f;
        }
        A.V.f(view, c0003d.m());
        return true;
    }
}
