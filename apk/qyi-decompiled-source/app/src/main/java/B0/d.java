package b0;

import android.app.job.JobParameters;
import android.net.Network;

/* loaded from: classes.dex */
public abstract class d {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static Network a(JobParameters jobParameters) {
        return jobParameters.getNetwork();
    }
}
