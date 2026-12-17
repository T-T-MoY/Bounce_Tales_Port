package defpackage;

import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Vector;

/* JADX INFO: loaded from: bounce_tales_es.jar:r.class */
public final class r {
    private static r a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static DataInputStream f286a = null;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static String f287a;

    private r() {
    }

    private static String a(String str, String str2, String str3) {
        int iIndexOf;
        do {
            iIndexOf = str.indexOf(str2);
            if (iIndexOf >= 0) {
                str = new StringBuffer().append(str.substring(0, iIndexOf)).append(str3).append(str.substring(iIndexOf + str2.length())).toString();
            }
        } while (iIndexOf >= 0);
        return str;
    }

    public static String a(int i) {
        return a(i, null);
    }

    public static synchronized String a(int i, String[] strArr) {
        if (f287a == null) {
            f287a = System.getProperty("microedition.locale");
        }
        try {
            if (a == null) {
                a = new r();
            }
            if (f286a == null) {
                InputStream resourceAsStream = a.getClass().getResourceAsStream(new StringBuffer().append("/lang.").append(f287a).toString());
                InputStream resourceAsStream2 = resourceAsStream;
                if (resourceAsStream == null) {
                    resourceAsStream2 = a.getClass().getResourceAsStream("/lang.xx");
                }
                if (resourceAsStream2 == null) {
                    return "X";
                }
                DataInputStream dataInputStream = new DataInputStream(resourceAsStream2);
                f286a = dataInputStream;
                dataInputStream.mark(512);
            }
            f286a.skipBytes(i << 1);
            f286a.skipBytes((f286a.readUnsignedShort() - (i << 1)) - 2);
            String utf = f286a.readUTF();
            if (f286a.markSupported()) {
                try {
                    f286a.reset();
                } catch (IOException unused) {
                    f286a.close();
                    f286a = null;
                }
            } else {
                f286a.close();
                f286a = null;
            }
            if (strArr != null) {
                if (strArr.length == 1) {
                    utf = a(utf, "%U", strArr[0]);
                } else {
                    for (int i2 = 0; i2 < strArr.length; i2++) {
                        utf = a(utf, new StringBuffer().append("%").append(i2).append("U").toString(), strArr[i2]);
                    }
                }
            }
            return utf;
        } catch (IOException unused2) {
            f286a = null;
            return "E";
        }
    }

    private static boolean a(String str, String str2, int i, int i2) {
        while (true) {
            if (i == str.length() && i2 == str2.length()) {
                return true;
            }
            if (i != str.length() && i2 != str2.length()) {
                switch (str2.charAt(i2)) {
                    case '*':
                        if (i2 == str2.length() - 1 || a(str, str2, i, i2 + 1)) {
                            return true;
                        }
                        i++;
                        break;
                    case '?':
                        i++;
                        i2++;
                        break;
                    default:
                        if (str.charAt(i) != str2.charAt(i2)) {
                            return false;
                        }
                        i++;
                        i2++;
                        break;
                        break;
                }
            } else {
                return false;
            }
        }
    }

    private static StringBuffer a(InputStream inputStream) {
        StringBuffer stringBuffer = new StringBuffer();
        try {
            if (((char) inputStream.read()) != ' ') {
                return stringBuffer;
            }
            while (true) {
                int i = inputStream.read();
                if (i < 0) {
                    break;
                }
                if (((char) i) != '\r') {
                    if (((char) i) == '\n') {
                        stringBuffer.append((Object) a(inputStream));
                        break;
                    }
                    stringBuffer.append((char) i);
                }
            }
        } catch (IOException unused) {
        }
        return stringBuffer;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0106  */
    static {
        a = null;
        String property = System.getProperty("microedition.platform");
        boolean z = false;
        StringBuffer stringBuffer = new StringBuffer();
        if (a == null) {
            a = new r();
        }
        InputStream resourceAsStream = a.getClass().getResourceAsStream("/META-INF/MANIFEST.MF");
        if (resourceAsStream != null) {
            while (true) {
                try {
                    int i = resourceAsStream.read();
                    if (i >= 0) {
                        if (((char) i) != '\r') {
                            if (((char) i) != '\n') {
                                stringBuffer.append((char) i);
                            } else {
                                if (stringBuffer.toString().trim().startsWith("Nokia-Platform:")) {
                                    stringBuffer.append((Object) a(resourceAsStream));
                                    String strSubstring = stringBuffer.toString().trim().substring(15);
                                    Vector vector = new Vector();
                                    while (true) {
                                        int iIndexOf = strSubstring.indexOf("@");
                                        if (iIndexOf == -1) {
                                            break;
                                        }
                                        vector.addElement(strSubstring.substring(0, iIndexOf));
                                        strSubstring = strSubstring.substring(iIndexOf + 1, strSubstring.length());
                                    }
                                    vector.addElement(strSubstring);
                                    for (int i2 = 0; i2 < vector.size(); i2++) {
                                        if (a(property, ((String) vector.elementAt(i2)).trim(), 0, 0)) {
                                            z = true;
                                            break;
                                        }
                                    }
                                    break;
                                }
                                stringBuffer.delete(0, stringBuffer.length());
                            }
                        }
                    }
                } catch (IOException unused) {
                }
            }
            if (!z) {
                System.exit(0);
            }
        } else if (!z) {
            System.exit(0);
        }
        f287a = null;
    }
}
