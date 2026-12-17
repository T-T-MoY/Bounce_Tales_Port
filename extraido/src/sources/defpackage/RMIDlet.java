package defpackage;

import javax.microedition.midlet.MIDlet;

/* JADX INFO: loaded from: bounce_tales_es.jar:RMIDlet.class */
public class RMIDlet extends MIDlet {
    protected void startApp() {
        if (p.f271a != null) {
            p.h(3);
        } else {
            p.f271a = this;
            p.h(1);
        }
    }

    protected void pauseApp() {
        p.h(2);
        notifyPaused();
    }

    protected void destroyApp(boolean z) {
        p.a();
    }
}
