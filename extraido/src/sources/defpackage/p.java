package defpackage;

import com.nokia.mid.ui.DeviceControl;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Vector;
import javax.microedition.lcdui.Command;
import javax.microedition.lcdui.CommandListener;
import javax.microedition.lcdui.Display;
import javax.microedition.lcdui.Displayable;
import javax.microedition.lcdui.Font;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;
import javax.microedition.lcdui.game.GameCanvas;
import javax.microedition.media.Manager;
import javax.microedition.media.Player;
import javax.microedition.media.control.VolumeControl;
import javax.microedition.midlet.MIDlet;
import javax.microedition.rms.RecordStore;
import javax.microedition.rms.RecordStoreException;

/* JADX INFO: loaded from: bounce_tales_es.jar:p.class */
public final class p extends GameCanvas implements j, Runnable, CommandListener {

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public static n f232a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static int[] f233a;
    private static int e;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    private static int[] f234b;
    private static int f;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static long f238a;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    private static long f240b;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public static int f241a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static String[] f243a;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    private static String[] f244b;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    private static int[] f245c;
    private static int l;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static Vector f253a;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    private static Vector f254b;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static j[] f255a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static Object[] f256a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static boolean[] f257a;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    private static String[] f258c;

    /* JADX INFO: renamed from: e, reason: collision with other field name */
    private static int[] f259e;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static short[][] f260a;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    private static short[][] f261b;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static short[] f262a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static Image[] f263a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static byte[] f264a;

    /* JADX INFO: renamed from: d, reason: collision with other field name */
    private static String[] f266d;
    private static int o;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public static MIDlet f271a;

    /* JADX INFO: renamed from: f, reason: collision with other field name */
    private static int[] f272f;
    private static int w;

    /* JADX INFO: renamed from: l, reason: collision with other field name */
    private static boolean f273l;
    private static int z;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static char f277a;
    private static p a = null;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public static boolean f228a = false;
    private static boolean b = false;
    private static boolean c = true;
    private static boolean d = false;

    /* JADX INFO: renamed from: d, reason: collision with other field name */
    private static int f229d = 500;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static Object f230a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    private static Object f231b = new Object();

    /* JADX INFO: renamed from: e, reason: collision with other field name */
    private static boolean f235e = false;

    /* JADX INFO: renamed from: f, reason: collision with other field name */
    private static boolean f236f = false;
    private static boolean g = false;
    private static boolean h = false;

    /* JADX INFO: renamed from: g, reason: collision with other field name */
    private static int f237g = -1;
    private static boolean i = false;

    /* JADX INFO: renamed from: h, reason: collision with other field name */
    private static int f239h = 500;

    /* JADX INFO: renamed from: i, reason: collision with other field name */
    private static int f242i = 1;
    private static int j = 0;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static char[] f246a = {'\n', ' ', '-'};

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public static int f247b = 240;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public static int f248c = 320;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static Graphics f249a = null;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    private static Graphics f250b = null;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static Font[] f251a = {Font.getFont(64, 2, 0), Font.getFont(64, 1, 0), Font.getFont(64, 0, 0)};

    /* JADX INFO: renamed from: d, reason: collision with other field name */
    private static int[] f252d = new int[2];
    private static int k = 0;
    private static int m = -1;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    private static final short[] f265b = new short[6];
    private static int n = -1;
    private static int p = 0;

    /* JADX INFO: renamed from: j, reason: collision with other field name */
    private static boolean f267j = false;

    /* JADX INFO: renamed from: k, reason: collision with other field name */
    private static boolean f268k = false;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static Player f269a = null;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    private static Player f270b = null;
    private static int q = 60;
    private static int r = -1;
    private static int s = 1;
    private static int t = 0;
    private static int u = 0;
    private static int v = 0;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    private static long f274c = 0;
    private static int x = 0;
    private static int y = 0;

    /* JADX INFO: renamed from: d, reason: collision with other field name */
    private static long f275d = 0;

    /* JADX INFO: renamed from: m, reason: collision with other field name */
    private static boolean f276m = false;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static char[][] f278a = {new char[]{' ', '0'}, new char[]{'.', ',', '?', '!', '\'', '-', '(', ')', '@', '/', ':', '_', '1'}, new char[]{'a', 'b', 'c', 228, 229, '2'}, new char[]{'d', 'e', 'f', '3'}, new char[]{'g', 'h', 'i', '4'}, new char[]{'j', 'k', 'l', '5'}, new char[]{'m', 'n', 'o', 246, '6'}, new char[]{'p', 'q', 'r', 's', '7'}, new char[]{'t', 'u', 'v', '8'}, new char[]{'w', 'x', 'y', 'z', '9'}, new char[0], new char[0]};

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    private static char[][] f279b = null;

    /* JADX INFO: renamed from: n, reason: collision with other field name */
    private static boolean f280n = false;

    public p() {
        super(false);
    }

    private static void i(int i2) {
        if (e == 20) {
            return;
        }
        f233a[e] = i2;
        e++;
    }

    public static void a(int i2) {
        if (f == 40) {
            throw new RuntimeException();
        }
        f234b[f] = i2;
        f++;
    }

    public static void a() {
        h = true;
    }

    public static void b(int i2) {
        f242i = 2;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static int m46a() {
        return f242i;
    }

    public static void c(int i2) {
        f239h = i2;
    }

    public static void a(int i2, String str, int i3) {
        f243a[i2] = str;
        f245c[i2] = i3;
    }

    public static void b() {
        for (int i2 = 0; i2 < 3; i2++) {
            a(i2, (String) null, -1);
        }
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public static int m47b() {
        if ((m48c(0) & 114) == (m48c(1) & 114)) {
            return (m48c(0) & 32) == 32 ? 2 : 1;
        }
        if ((m48c(0) & 13) == (m48c(1) & 13)) {
            return (m48c(0) & 4) == 4 ? 3 : 4;
        }
        return 0;
    }

    public static int c() {
        if (m47b() != 0) {
            return n.m37b();
        }
        return 0;
    }

    public static int d() {
        return m47b() != 0 ? -1 : 0;
    }

    /* JADX INFO: renamed from: c, reason: collision with other method in class */
    private static int m48c(int i2) {
        switch (i2) {
            case 0:
                return 33;
            case 1:
                return 40;
            case 2:
                return 36;
            default:
                return -1;
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static boolean m49a() {
        return m47b() == 3 || m47b() == 4;
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public static boolean m50b() {
        return m47b() == 1 || m47b() == 2;
    }

    public static String[] a(String str, int i2, int i3, boolean z2, int i4, int i5, boolean z3) {
        int i6;
        String[] strArrA = new String[5];
        int i7 = 0;
        int i8 = 0;
        int iMax = i4;
        int iMax2 = 0;
        int length = str.length();
        int i9 = 0;
        while (i9 < length) {
            boolean z4 = z2 && m54a(i3) * i7 < i5;
            boolean z5 = z4;
            if (z4) {
                i6 = i2 - i4;
                i8++;
            } else {
                i6 = i2;
            }
            int i10 = 0;
            int i11 = i9;
            int i12 = length;
            while (i9 < length) {
                int i13 = length;
                for (int i14 = i9; i14 < length; i14++) {
                    int i15 = 0;
                    while (i15 < f246a.length && str.charAt(i14) != f246a[i15]) {
                        i15++;
                    }
                    if (i15 < f246a.length) {
                        i13 = i14;
                        if (str.charAt(i13) != '-') {
                            break;
                        }
                        i13++;
                        break;
                    }
                }
                if (a(i3, str, i11, i13 - i11) >= i6) {
                    if (i10 != 0) {
                        break;
                    }
                    int i16 = i11;
                    while (a(i3, str, i11, (i16 - i11) + 1) < i6) {
                        i16++;
                    }
                    i12 = i16;
                    i9 = i16;
                    break;
                }
                i12 = i13;
                i9 = i13;
                i10++;
                if (i12 < length && str.charAt(i12) == '\n') {
                    break;
                }
                while (i9 < length) {
                    int i17 = 0;
                    while (i17 < f246a.length && str.charAt(i9) != f246a[i17]) {
                        i17++;
                    }
                    if (i17 >= f246a.length || str.charAt(i9) == '-' || str.charAt(i9) == '\n') {
                        break;
                    }
                    i9++;
                }
            }
            int iA = a(i3, str, i11, i12 - i11);
            if (z5) {
                iMax = Math.max(iMax, iA + i4);
                iMax2 = Math.max(iMax2, iA + i4);
            } else {
                iMax2 = Math.max(iMax2, iA);
            }
            strArrA = f228a ? a(strArrA, i7 + 1, new StringBuffer().append((char) 8207).append(str.substring(i11, i12)).toString()) : a(strArrA, i7 + 1, str.substring(i11, i12));
            i7++;
            if (i9 < length && str.charAt(i9) == '\n') {
                i9++;
            }
            try {
                Thread.sleep(1L);
            } catch (InterruptedException unused) {
            }
        }
        strArrA[0] = new StringBuffer().append("").append(i7).append(" ").append(i8).append(" ").append(iMax).append(" ").append(z3 ? iMax2 : i2).append(" ").append(z2 ? Math.max(i7 * m54a(i3), i5) : (i7 * m54a(i3)) + i5).toString();
        return strArrA;
    }

    private static String[] a(String[] strArr, int i2, String str) {
        if (strArr.length <= i2) {
            String[] strArr2 = new String[strArr.length + 5];
            System.arraycopy(strArr, 0, strArr2, 0, strArr.length);
            strArr = strArr2;
        }
        strArr[i2] = str;
        return strArr;
    }

    public static int e() {
        return f247b;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static boolean m51a(int i2) {
        return (v & (1 << i2)) != 0;
    }

    public static void d(int i2) {
        t = 0;
        s = 2;
    }

    /* JADX INFO: renamed from: c, reason: collision with other method in class */
    public static void m52c() {
        t = 0;
        v = 0;
        u = 0;
        w = 0;
        f273l = true;
    }

    public static void a(String str, byte[] bArr) {
        RecordStore recordStore = null;
        try {
            RecordStore recordStoreOpenRecordStore = RecordStore.openRecordStore(str, true);
            recordStore = recordStoreOpenRecordStore;
            if (recordStoreOpenRecordStore.getNumRecords() < 1) {
                recordStore.addRecord((byte[]) null, 0, 0);
            }
            byte[] bArr2 = new byte[bArr.length + 2];
            bArr2[0] = 1;
            bArr2[1] = 14;
            System.arraycopy(bArr, 0, bArr2, 2, bArr.length);
            recordStore.setRecord(1, bArr2, 0, bArr2.length);
            if (recordStore != null) {
                try {
                    recordStore.closeRecordStore();
                } catch (Exception unused) {
                }
            }
        } catch (Exception unused2) {
            if (recordStore != null) {
                try {
                    recordStore.closeRecordStore();
                } catch (Exception unused3) {
                }
            }
        } catch (RecordStoreException unused4) {
            if (recordStore != null) {
                try {
                    recordStore.closeRecordStore();
                } catch (Exception unused5) {
                }
            }
        } catch (Throwable th) {
            if (recordStore != null) {
                try {
                    recordStore.closeRecordStore();
                } catch (Exception unused6) {
                    throw th;
                }
            }
            throw th;
        }
    }

    public static byte[] a(String str) {
        RecordStore recordStore = null;
        try {
            RecordStore recordStoreOpenRecordStore = RecordStore.openRecordStore(str, false);
            recordStore = recordStoreOpenRecordStore;
            if (recordStoreOpenRecordStore == null || recordStore.getNumRecords() < 1) {
                if (recordStore != null) {
                    try {
                        recordStore.closeRecordStore();
                    } catch (Exception unused) {
                        return null;
                    }
                }
                return null;
            }
            byte[] record = recordStore.getRecord(1);
            if (record == null || record.length < 2 || record[0] != 1 || record[1] != 14) {
                if (recordStore != null) {
                    try {
                        recordStore.closeRecordStore();
                    } catch (Exception unused2) {
                        return null;
                    }
                }
                return null;
            }
            byte[] bArr = new byte[record.length - 2];
            System.arraycopy(record, 2, bArr, 0, bArr.length);
            if (recordStore != null) {
                try {
                    recordStore.closeRecordStore();
                } catch (Exception unused3) {
                }
            }
            return bArr;
        } catch (RecordStoreException unused4) {
            if (recordStore != null) {
                try {
                    recordStore.closeRecordStore();
                } catch (Exception unused5) {
                    return null;
                }
            }
            return null;
        } catch (Exception unused6) {
            if (recordStore != null) {
                try {
                    recordStore.closeRecordStore();
                } catch (Exception unused7) {
                    return null;
                }
            }
            return null;
        } catch (Throwable th) {
            if (recordStore != null) {
                try {
                    recordStore.closeRecordStore();
                } catch (Exception unused8) {
                    throw th;
                }
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static Graphics m53a() {
        return f250b;
    }

    public static void a(Graphics graphics) {
        f250b = graphics != null ? graphics : f249a;
    }

    public static boolean a(int i2, int i3, int i4, int i5, int[] iArr) {
        int clipX = f250b.getClipX();
        int clipY = f250b.getClipY();
        int clipWidth = f250b.getClipWidth();
        int clipHeight = f250b.getClipHeight();
        iArr[0] = clipX;
        iArr[1] = clipY;
        iArr[2] = clipWidth;
        iArr[3] = clipHeight;
        if (i2 < clipX) {
            i4 -= clipX - i2;
            i2 = clipX;
        }
        if (i3 < clipY) {
            i5 -= clipY - i3;
            i3 = clipY;
        }
        if (i2 + i4 > clipX + clipWidth) {
            i4 = (clipX + clipWidth) - i2;
        }
        if (i3 + i5 > clipY + clipHeight) {
            i5 = (clipY + clipHeight) - i3;
        }
        if (i4 <= 0 || i5 <= 0) {
            return false;
        }
        f250b.setClip(i2, i3, i4, i5);
        return true;
    }

    public static int a(int i2, String str, int i3, int i4) {
        char c2;
        if (i2 == -1) {
            c2 = 0;
        } else if (i2 == -2) {
            c2 = 1;
        } else {
            if (i2 != -3) {
                return -1;
            }
            c2 = 2;
        }
        return f251a[c2].substringWidth(str, i3, i4);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static int m54a(int i2) {
        char c2;
        if (i2 == -1) {
            c2 = 0;
        } else if (i2 == -2) {
            c2 = 1;
        } else {
            if (i2 != -3) {
                return -1;
            }
            c2 = 2;
        }
        return f251a[c2].getHeight();
    }

    public static void a(int i2, int i3) {
        m = i2;
        l = i3;
        f252d[0] = 0;
    }

    public static int f() {
        return m;
    }

    public static void b(int i2, int i3) {
        f252d[i2] = i3;
    }

    public static void a(String str, int i2, int i3, int i4, int i5, int i6) {
        char c2;
        if (m == -1) {
            c2 = 0;
        } else if (m == -2) {
            c2 = 1;
        } else if (m != -3) {
            return;
        } else {
            c2 = 2;
        }
        if ((i6 & 2) == 2) {
            i6 = (i6 & (-3)) | 16;
            i5 -= m54a(m) / 2;
        }
        f250b.setFont(f251a[c2]);
        if (l != 1) {
            f250b.setColor(f252d[1]);
            switch (l) {
                case 2:
                    f250b.drawSubstring(str, 0, i3, i4 + 1, i5 + 1, i6);
                    break;
                case 3:
                    int i7 = 0;
                    while (i7 < 4) {
                        int i8 = i4 + ((i7 & 1) * (i7 - 2));
                        i7++;
                        f250b.drawSubstring(str, 0, i3, i8, i5 + ((i7 & 1) * (i7 - 2)), i6);
                    }
                    break;
            }
        }
        f250b.setColor(f252d[0]);
        f250b.drawSubstring(str, 0, i3, i4, i5, i6);
    }

    public static void e(int i2) {
        if (i2 < 0) {
            return;
        }
        Integer num = new Integer(i2);
        if (!f253a.contains(num)) {
            f253a.addElement(num);
        }
        f254b.removeElement(num);
    }

    public static void f(int i2) {
        if (i2 < 0) {
            return;
        }
        Integer num = new Integer(i2);
        if (!f254b.contains(num)) {
            f254b.addElement(num);
        }
        f253a.removeElement(num);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static Object m55a(int i2) {
        if (i2 >= 0 && f256a != null) {
            return f256a[i2];
        }
        return null;
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public static boolean m56b(int i2) {
        return i2 >= 0 && f257a != null && f257a[i2];
    }

    private static void a(DataInputStream dataInputStream, int i2) throws IOException {
        int iSkipBytes = 0;
        while (true) {
            int i3 = iSkipBytes;
            if (i3 >= i2) {
                return;
            } else {
                iSkipBytes = dataInputStream.skipBytes(i2 - i3);
            }
        }
    }

    private static byte[] a(InputStream inputStream, int i2) throws IOException {
        if (i2 != -1) {
            byte[] bArr = new byte[i2];
            int i3 = 0;
            while (true) {
                int i4 = i3;
                if (i4 >= bArr.length) {
                    return bArr;
                }
                i3 = i4 + inputStream.read(bArr, i4, bArr.length - i4);
            }
        } else {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr2 = new byte[1024];
            while (true) {
                int i5 = inputStream.read(bArr2);
                if (i5 < 0) {
                    return byteArrayOutputStream.toByteArray();
                }
                byteArrayOutputStream.write(bArr2, 0, i5);
            }
        }
    }

    /* JADX INFO: renamed from: e, reason: collision with other method in class */
    private static void m57e() {
        if (f258c != null) {
            return;
        }
        try {
            DataInputStream dataInputStream = new DataInputStream(f271a.getClass().getResourceAsStream("/a"));
            int i2 = dataInputStream.readShort();
            f258c = new String[i2];
            f259e = new int[i2 << 1];
            for (int i3 = 0; i3 < i2; i3++) {
                f258c[i3] = dataInputStream.readUTF();
                f259e[i3 << 1] = dataInputStream.readInt();
                f259e[(i3 << 1) + 1] = dataInputStream.readInt();
            }
            int i4 = dataInputStream.readShort();
            f260a = new short[i4][];
            f256a = new Object[i4];
            f257a = new boolean[i4];
            for (int i5 = 0; i5 < i4; i5++) {
                short s2 = dataInputStream.readByte();
                byte b2 = dataInputStream.readByte();
                f260a[i5] = new short[b2 + 2];
                f260a[i5][0] = s2;
                f260a[i5][1] = dataInputStream.readShort();
                for (int i6 = 0; i6 < b2; i6++) {
                    f260a[i5][i6 + 2] = dataInputStream.readShort();
                }
            }
            int i7 = dataInputStream.readShort();
            short[] sArr = new short[i7];
            short[] sArr2 = new short[i7];
            for (int i8 = 0; i8 < i7; i8++) {
                sArr[i8] = dataInputStream.readShort();
                sArr2[i8] = dataInputStream.readShort();
            }
            dataInputStream.close();
            for (int i9 = 0; i9 < sArr2.length; i9++) {
                DataInputStream dataInputStreamM59a = m59a((int) sArr2[i9]);
                if (dataInputStreamM59a != null) {
                    for (int i10 = 0; i10 < f255a.length && !f255a[i10].mo60a(dataInputStreamM59a, sArr[i9]); i10++) {
                    }
                    dataInputStreamM59a.close();
                }
            }
            f255a[0].mo60a((DataInputStream) null, -1);
        } catch (IOException unused) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v10 */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX INFO: renamed from: f, reason: collision with other method in class */
    private static void m58f() {
        Vector vector = new Vector();
        for (int i2 = 0; i2 < f253a.size(); i2++) {
            int iIntValue = ((Integer) f253a.elementAt(i2)).intValue();
            if (!f257a[iIntValue]) {
                int i3 = 0;
                int i4 = -1;
                while (i4 < f260a[iIntValue].length - 2) {
                    short s2 = i4 == -1 ? f260a[iIntValue][1] : f260a[iIntValue][i4 + 2];
                    int size = vector.size();
                    int i5 = i3;
                    while (i5 < vector.size()) {
                        int[] iArr = (int[]) vector.elementAt(i5);
                        boolean zEquals = f258c[s2].equals(f258c[iArr[2]]);
                        boolean z2 = i5 == vector.size() - 1 || !f258c[s2].equals(f258c[((int[]) vector.elementAt(i5 + 1))[2]]);
                        if (zEquals && f259e[s2 << 1] < f259e[iArr[2] << 1]) {
                            size = i5;
                            break;
                        } else {
                            if (zEquals && z2) {
                                size = i5 + 1;
                                break;
                            }
                            i5++;
                        }
                    }
                    if (i4 == -1) {
                        i3 = size + 1;
                    }
                    vector.insertElementAt(new int[]{iIntValue, i4, s2}, size);
                    i4++;
                }
            }
        }
        DataInputStream dataInputStreamM59a = null;
        ?? r12 = 0;
        int i6 = 0;
        int i7 = 0;
        while (i7 < vector.size()) {
            try {
                int[] iArr2 = (int[]) vector.elementAt(i7);
                int i8 = iArr2[0];
                int i9 = iArr2[2];
                String str = f258c[i9];
                int i10 = f259e[i9 << 1];
                int i11 = f259e[(i9 << 1) + 1];
                if (dataInputStreamM59a == null || !str.equals(r12 == true ? 1 : 0) || i6 > i10) {
                    if (dataInputStreamM59a != null) {
                        dataInputStreamM59a.close();
                        dataInputStreamM59a = null;
                    }
                    if (i10 != -1 && i11 != 0) {
                        dataInputStreamM59a = m59a(i9);
                    }
                } else {
                    a(dataInputStreamM59a, i10 - i6);
                }
                boolean z3 = false;
                if (iArr2[1] == -1) {
                    if (i10 == -1) {
                        dataInputStreamM59a = new DataInputStream(f271a.getClass().getResourceAsStream(new StringBuffer().append("/").append(str).toString()));
                    }
                    for (int i12 = 0; i12 < f255a.length; i12++) {
                        Object objA = f255a[i12].a(i11 != 0 ? dataInputStreamM59a : null, i11, f260a[i8][0], i8);
                        if (objA != null) {
                            f256a[i8] = objA;
                            z3 = true;
                            break;
                        }
                    }
                } else if (i11 != 0) {
                    for (int i13 = 0; i13 < f255a.length; i13++) {
                        boolean zA = f255a[i13].a(dataInputStreamM59a, i11 == -1 ? str : null, i11, f260a[i8][0], i8, iArr2[1]);
                        z3 = zA;
                        if (zA) {
                            break;
                        }
                    }
                }
                if (!z3 && i10 != -1) {
                    a(dataInputStreamM59a, i11);
                }
                if (dataInputStreamM59a != null) {
                    r12 = str;
                    i6 = i10 + i11;
                }
                i7++;
                r12 = r12;
            } catch (IOException unused) {
            }
        }
        if (dataInputStreamM59a != null) {
            dataInputStreamM59a.close();
        }
        for (int i14 = 0; i14 < f253a.size(); i14++) {
            f257a[((Integer) f253a.elementAt(i14)).intValue()] = true;
        }
        f253a.removeAllElements();
    }

    private static void g() {
        for (int i2 = 0; i2 < f254b.size(); i2++) {
            int iIntValue = ((Integer) f254b.elementAt(i2)).intValue();
            if (f257a[iIntValue]) {
                short s2 = f260a[iIntValue][0];
                for (int i3 = 0; i3 < f255a.length && !f255a[i3].mo61a(s2, iIntValue); i3++) {
                }
                f256a[iIntValue] = null;
                f257a[iIntValue] = false;
            }
        }
        f254b.removeAllElements();
    }

    private static short a(byte[] bArr, int i2) {
        return (short) ((bArr[i2] << 8) | (bArr[i2 + 1] & 255));
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    private static DataInputStream m59a(int i2) throws IOException {
        if (f259e[(i2 << 1) + 1] == 0) {
            return null;
        }
        DataInputStream dataInputStream = new DataInputStream(f271a.getClass().getResourceAsStream(new StringBuffer().append("/").append(f258c[i2]).toString()));
        if (f259e[i2 << 1] != -1) {
            a(dataInputStream, f259e[i2 << 1]);
        }
        return dataInputStream;
    }

    @Override // defpackage.j
    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public final boolean mo60a(DataInputStream dataInputStream, int i2) throws IOException {
        switch (i2) {
            case -1:
                f262a = new short[428];
                f264a = new byte[2282];
                f263a = new Image[46];
                for (int i3 = 0; i3 < f262a.length; i3++) {
                    f262a[i3] = -1;
                }
                for (int i4 = 0; i4 < f264a.length; i4++) {
                    f264a[i4] = -1;
                }
                return false;
            case 0:
            case 1:
            case 2:
            case 3:
            case 5:
            default:
                return false;
            case 4:
                o = dataInputStream.readByte();
                f266d = new String[dataInputStream.readShort()];
                return false;
            case 6:
                int i5 = dataInputStream.readShort();
                f261b = new short[i5][];
                for (int i6 = 0; i6 < i5; i6++) {
                    int i7 = dataInputStream.readShort();
                    f261b[i6] = new short[i7];
                    for (int i8 = 0; i8 < i7; i8++) {
                        f261b[i6][i8] = dataInputStream.readShort();
                    }
                }
                return true;
            case 7:
                return true;
        }
    }

    @Override // defpackage.j
    public final Object a(DataInputStream dataInputStream, int i2, int i3, int i4) throws IOException {
        switch (i3) {
            case 2:
                byte b2 = dataInputStream.readByte();
                short s2 = dataInputStream.readShort();
                short s3 = dataInputStream.readShort();
                short s4 = dataInputStream.readShort();
                short s5 = dataInputStream.readShort();
                for (int i5 = 0; i5 < s3; i5++) {
                    short s6 = dataInputStream.readShort();
                    f262a[(s6 - 326) << 1] = (short) i4;
                    f262a[((s6 - 326) << 1) + 1] = (short) (dataInputStream.readShort() + 4);
                }
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(s4 + 4);
                DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
                dataOutputStream.writeShort(s2);
                dataOutputStream.writeShort(s2 + b2);
                for (int i6 = 0; i6 < s4; i6++) {
                    dataOutputStream.writeByte(dataInputStream.readByte());
                }
                int i7 = 0;
                for (int i8 = 0; i8 < (s5 << 3); i8++) {
                    if ((i8 & 7) == 0) {
                        i7 = 7 * dataInputStream.readShort();
                    } else {
                        f264a[(i7 + (i8 & 7)) - 1] = dataInputStream.readByte();
                    }
                }
                return byteArrayOutputStream.toByteArray();
            case 3:
                return new Object();
            case 4:
                short s7 = dataInputStream.readShort();
                short s8 = dataInputStream.readShort();
                int i9 = -999999;
                int i10 = -999999;
                int i11 = 0;
                for (int i12 = 0; i12 < o + 1; i12++) {
                    if (i12 == 0) {
                        i9 = dataInputStream.readInt();
                    } else {
                        i11 = dataInputStream.readInt();
                        if (i12 == 1) {
                            i10 = i11 - i9;
                        }
                    }
                }
                a(dataInputStream, i9);
                for (int i13 = 0; i13 < s7; i13++) {
                    if (f266d[s8 + i13] == null) {
                        f266d[s8 + i13] = dataInputStream.readUTF();
                    } else {
                        dataInputStream.readUTF();
                    }
                }
                a(dataInputStream, i11 - (i9 + i10));
                return new short[]{s8, s7};
            case 5:
            case 6:
            case 7:
            default:
                return a((InputStream) dataInputStream, i2);
        }
    }

    @Override // defpackage.j
    public final boolean a(DataInputStream dataInputStream, String str, int i2, int i3, int i4, int i5) throws IOException {
        switch (i3) {
            case 2:
                int iA = a((byte[]) m55a(i4), 0) + i5;
                if (dataInputStream == null) {
                    f263a[iA] = Image.createImage(new StringBuffer().append("/").append(str).toString());
                    return true;
                }
                byte[] bArrA = a((InputStream) dataInputStream, i2);
                f263a[iA] = Image.createImage(bArrA, 0, bArrA.length);
                return true;
            case 3:
            case 8:
                if (dataInputStream != null) {
                    a(a((InputStream) dataInputStream, i2), i4, (String) null);
                    return true;
                }
                a((byte[]) null, i4, new StringBuffer().append("/").append(str).toString());
                return true;
            case 4:
            case 5:
            case 6:
            case 7:
            default:
                return false;
        }
    }

    @Override // defpackage.j
    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public final boolean mo61a(int i2, int i3) {
        switch (i2) {
            case 2:
                byte[] bArr = (byte[]) f256a[i3];
                for (int i4 = 0; i4 < f262a.length; i4 += 2) {
                    if (f262a[i4] == i3) {
                        f262a[i4] = -1;
                        f262a[i4 + 1] = -1;
                    }
                }
                short sA = a(bArr, 0);
                short sA2 = a(bArr, 2);
                for (int i5 = 0; i5 < f264a.length; i5 += 7) {
                    byte b2 = f264a[i5 + 6];
                    if (b2 >= sA && b2 < sA2) {
                        for (int i6 = 0; i6 < 7; i6++) {
                            f264a[i5 + i6] = -1;
                        }
                    }
                }
                short sA3 = a(bArr, 2);
                for (int iA = a(bArr, 0); iA < sA3; iA++) {
                    f263a[iA] = null;
                }
                return true;
            case 3:
                return true;
            case 4:
                short[] sArr = (short[]) f256a[i3];
                for (int i7 = sArr[0]; i7 < sArr[1] + sArr[0]; i7++) {
                    f266d[i7] = null;
                }
                return true;
            case 5:
            case 6:
            case 7:
            default:
                return false;
        }
    }

    public static void g(int i2) {
        for (short s2 : f261b[0]) {
            e((int) s2);
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static Image m62a(int i2) {
        int iM63d = m63d(i2);
        if (iM63d >= 0) {
            return f263a[iM63d];
        }
        return null;
    }

    public static void a(int i2, Image image) {
        int iM63d = m63d(i2);
        if (iM63d >= 0) {
            f263a[iM63d] = image;
        }
    }

    /* JADX INFO: renamed from: d, reason: collision with other method in class */
    private static int m63d(int i2) {
        int i3;
        int i4;
        char c2;
        if (i2 == -1 || i2 < -1) {
            return -1;
        }
        byte[] bArr = null;
        if (i2 < 326) {
            i4 = -99;
            c2 = 0;
            i3 = 0;
            if (f264a[(i2 * 7) + 6] == -1) {
                return -1;
            }
        } else {
            int i5 = ((i2 - 326) << 1) + 1;
            if (i5 >= f262a.length) {
                return -1;
            }
            short s2 = f262a[i5];
            short s3 = f262a[(i2 - 326) << 1];
            if (s3 < 0) {
                return -1;
            }
            bArr = (byte[]) f256a[s3];
            if (s2 == -1 || bArr == null) {
                return -1;
            }
            i3 = s2 + 1;
            byte b2 = bArr[s2];
            i4 = b2 & 3;
            c2 = (b2 & 4) != 0 ? (char) 2 : (char) 1;
        }
        short s4 = -1;
        if (i4 == 0 || i4 == -99) {
            if (i4 == 0) {
                int i6 = c2 == 2 ? i3 + 12 : i3 + 6;
                s4 = (short) ((bArr[i6] << 8) | (bArr[i6 + 1] & 255));
            } else {
                s4 = f264a[(i2 * 7) + 6];
            }
        }
        return s4;
    }

    public static void a(int i2, int i3, int i4) {
        int i5;
        int i6;
        int i7;
        Image image;
        byte[] bArr = null;
        if (i4 < 326) {
            i6 = -99;
            i7 = 0;
            i5 = 0;
        } else {
            short s2 = f262a[((i4 - 326) << 1) + 1];
            byte[] bArr2 = (byte[]) f256a[f262a[(i4 - 326) << 1]];
            bArr = bArr2;
            i5 = s2 + 1;
            byte b2 = bArr2[s2];
            i6 = b2 & 3;
            i7 = (b2 & 4) != 0 ? 2 : 1;
        }
        if (i6 != 0 && i6 != -99) {
            if (i6 == 1) {
                int i8 = i5 + (i7 << 2);
                short s3 = (short) ((bArr[i8] << 8) | (bArr[i8 + 1] & 255));
                int i9 = i8 + 2;
                if (i7 == 2) {
                    for (int i10 = 0; i10 < s3; i10++) {
                        a(i2 + ((short) ((bArr[i9] << 8) | (bArr[i9 + 1] & 255))), i3 + ((short) ((bArr[i9 + 2] << 8) | (bArr[i9 + 3] & 255))), (short) ((bArr[i9 + 4] << 8) | (bArr[i9 + 5] & 255)));
                        i9 += 6;
                    }
                    return;
                }
                for (int i11 = 0; i11 < s3; i11++) {
                    int i12 = i9;
                    int i13 = i9 + 1;
                    int i14 = i2 + bArr[i12];
                    int i15 = i13 + 1;
                    int i16 = i3 + bArr[i13];
                    i9 = i15 + 1;
                    a(i14, i16, bArr[i15]);
                }
                return;
            }
            return;
        }
        if (i6 == 0) {
            if (i7 == 2) {
                for (int i17 = 0; i17 < 6; i17++) {
                    f265b[i17] = (short) ((bArr[i5] << 8) | (bArr[i5 + 1] & 255));
                    i5 += 2;
                }
            } else {
                for (int i18 = 0; i18 < 6; i18++) {
                    int i19 = i5;
                    i5++;
                    f265b[i18] = bArr[i19];
                }
            }
            image = f263a[(short) ((bArr[i5] << 8) | (bArr[i5 + 1] & 255))];
        } else {
            int i20 = i4 * 7;
            f265b[0] = (short) (f264a[i20] & 255);
            f265b[1] = (short) (f264a[i20 + 1] & 255);
            f265b[2] = f264a[i20 + 2];
            f265b[3] = f264a[i20 + 3];
            f265b[4] = (short) (f264a[i20 + 4] & 255);
            f265b[5] = (short) (f264a[i20 + 5] & 255);
            image = f263a[f264a[i20 + 6]];
        }
        int i21 = i2 - f265b[2];
        int i22 = i3 - f265b[3];
        f250b.getClipX();
        f250b.getClipY();
        f250b.getClipWidth();
        f250b.getClipHeight();
        short s4 = f265b[0];
        short s5 = f265b[1];
        if (s4 <= 0 || s5 <= 0) {
            return;
        }
        if (n == -1) {
            f250b.drawRegion(image, f265b[4], f265b[5], s4, s5, 0, i21, i22, 20);
        } else {
            f250b.drawRegion(image, f265b[4], f265b[5], s4, s5, n, i21, i22, 20);
            n = -1;
        }
    }

    public static void a(int i2, int i3, int i4, int i5) {
        int iM64a = i2 + m64a(i4, 2);
        int iM64a2 = i3 + m64a(i4, 3);
        if ((i5 & 1) == 1) {
            iM64a -= m64a(i4, 0) / 2;
        }
        if ((i5 & 8) == 8) {
            iM64a -= m64a(i4, 0);
        }
        if ((i5 & 2) == 2) {
            iM64a2 -= m64a(i4, 1) / 2;
        }
        if ((i5 & 32) == 32) {
            iM64a2 -= m64a(i4, 1);
        }
        a(iM64a, iM64a2, i4);
    }

    public static void a(int i2, int i3, int i4, int i5, int i6) {
        n = 6;
        a(i2, i3, 12, 24);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static int m64a(int i2, int i3) {
        if (i2 < 326) {
            return (i3 == 2 || i3 == 3) ? f264a[(i2 * 7) + i3] : f264a[(i2 * 7) + i3] & 255;
        }
        short s2 = f262a[((i2 - 326) << 1) + 1];
        byte[] bArr = (byte[]) f256a[f262a[(i2 - 326) << 1]];
        int i4 = s2 + 1;
        if (((bArr[s2] & 4) != 0 ? (char) 2 : (char) 1) != 2) {
            return bArr[i4 + i3];
        }
        int i5 = i4 + (i3 << 1);
        return (short) ((bArr[i5] << 8) | (bArr[i5 + 1] & 255));
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public static int m65b(int i2, int i3) {
        short s2 = f262a[((i2 - 326) << 1) + 1];
        byte[] bArr = (byte[]) f256a[f262a[(i2 - 326) << 1]];
        int i4 = s2 + 1;
        byte b2 = bArr[s2];
        int i5 = b2 & 3;
        int i6 = (b2 & 4) != 0 ? 2 : 1;
        if (i5 != 1) {
            return 0;
        }
        int i7 = i4 + (i6 << 2);
        int iA = i7 + 2 + (i6 * 3 * a(bArr, i7)) + ((i6 << 1) * i3);
        return i6 == 1 ? ((bArr[iA] << 16) & (-65536)) | (bArr[iA + 1] & 65535) : ((a(bArr, iA) << 16) & (-65536)) | (a(bArr, iA + 2) & 65535);
    }

    public static void b(int i2, int i3, int i4, int i5) {
        a(i2, i3, c(i4, i5));
    }

    public static int c(int i2, int i3) {
        short s2 = f262a[((i2 - 326) << 1) + 1];
        byte[] bArr = (byte[]) f256a[f262a[(i2 - 326) << 1]];
        int i4 = s2 + 3 + (i3 * 2);
        return (bArr[i4] << 8) | (bArr[i4 + 1] & 255);
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public static int m66b(int i2) {
        return a((byte[]) f256a[f262a[(i2 - 326) << 1]], f262a[((i2 - 326) << 1) + 1] + 1);
    }

    public static void a(boolean z2) {
        f267j = true;
    }

    /* JADX INFO: renamed from: c, reason: collision with other method in class */
    public static boolean m67c() {
        return f267j;
    }

    private static void a(byte[] bArr, int i2, String str) {
        if (bArr == null) {
            try {
                bArr = a(f271a.getClass().getResourceAsStream(str), -1);
            } catch (Exception unused) {
            }
        }
        byte[] bArr2 = bArr;
        if (i2 >= 0) {
            f256a[i2] = bArr2;
            f257a[i2] = bArr2 != null;
        }
    }

    /* JADX INFO: renamed from: c, reason: collision with other method in class */
    public static void m68c(int i2, int i3) {
        synchronized (f231b) {
            if (f236f) {
                if (i3 == -1) {
                    f237g = i2;
                } else {
                    f237g = -1;
                }
                return;
            }
            f237g = -1;
            byte[] bArr = (byte[]) m55a(i2);
            if (bArr == null) {
                return;
            }
            m69d();
            if (f267j) {
                if (i3 == -1) {
                    try {
                        i3 = -1;
                        r = i2;
                    } catch (Exception unused) {
                    }
                }
                Player playerCreatePlayer = Manager.createPlayer(new ByteArrayInputStream(bArr), "audio/midi");
                f269a = playerCreatePlayer;
                playerCreatePlayer.prefetch();
                VolumeControl control = f269a.getControl("VolumeControl");
                if (control != null) {
                    control.setLevel(q);
                }
                f269a.setLoopCount(i3);
                f269a.start();
            }
        }
    }

    /* JADX INFO: renamed from: d, reason: collision with other method in class */
    public static void m69d() {
        synchronized (f231b) {
            f237g = -1;
            if (f267j && f269a != null) {
                try {
                    if (f269a.getState() != 0) {
                        f269a.stop();
                        f269a.deallocate();
                        f269a.close();
                    }
                } catch (Exception unused) {
                }
                r = -1;
                f269a = null;
            }
        }
    }

    public static void b(boolean z2) {
        DeviceControl.setLights(0, 100);
    }

    public static void h(int i2) {
        synchronized (f231b) {
            t = 0;
            v = 0;
            u = 0;
            if (i2 == 1) {
                a = new p();
                new Thread(a).start();
                return;
            }
            if (a == null) {
                return;
            }
            if (i2 == 2 || i2 == 4) {
                if (!f235e) {
                    f235e = true;
                    f236f = true;
                    int i3 = r;
                    m69d();
                    f237g = i3;
                }
            } else if ((i2 == 3 || i2 == 5) && f235e) {
                f235e = false;
                f231b.notifyAll();
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2;
        try {
            if (b) {
                synchronized (f230a) {
                    try {
                        f230a.wait(500L);
                        while (g) {
                            j();
                            j(2);
                            f230a.wait(f229d);
                        }
                    } catch (InterruptedException unused) {
                    }
                }
                return;
            }
            b = true;
            f233a = new int[20];
            e = 0;
            f234b = new int[40];
            f = 0;
            f272f = new int[20];
            w = 0;
            f243a = new String[3];
            f244b = new String[3];
            f245c = new int[3];
            Display.getDisplay(f271a).setCurrent(this);
            super.setFullScreenMode(true);
            j();
            f253a = new Vector();
            f254b = new Vector();
            f255a = new j[]{a};
            f232a = new n();
            i(1);
            h();
            while (!h) {
                while (true) {
                    try {
                        f238a = System.currentTimeMillis();
                        if (!c) {
                            f236f = true;
                        }
                        j();
                        if (e > 0) {
                            synchronized (f233a) {
                                for (int i3 = 0; i3 < e; i3++) {
                                    f232a.m38c(f233a[i3]);
                                    f233a[i3] = 0;
                                }
                                e = 0;
                            }
                            synchronized (f231b) {
                                if (f237g != -1) {
                                    m68c(f237g, -1);
                                    f237g = -1;
                                }
                            }
                        }
                        if (m70d()) {
                            for (int i4 = 0; i4 < f243a.length; i4++) {
                                f244b[i4] = null;
                            }
                            i();
                            f238a = System.currentTimeMillis();
                        }
                        if (f236f) {
                            l();
                        } else {
                            for (int i5 = 0; i5 < f243a.length; i5++) {
                                if (f244b[i5] != f243a[i5]) {
                                    if (f244b[i5] == null || !f244b[i5].equals(f243a[i5])) {
                                        f244b[i5] = f243a[i5];
                                    } else {
                                        f243a[i5] = f244b[i5];
                                    }
                                }
                            }
                            j(1);
                            if (f236f) {
                                l();
                            } else {
                                k();
                                if (!h) {
                                    if (f276m && (i2 = z) >= 10 && i2 <= 19 && System.currentTimeMillis() - f275d > 500) {
                                        k(i2);
                                    }
                                    if (f236f) {
                                        l();
                                    } else {
                                        Thread.sleep(1L);
                                    }
                                }
                            }
                        }
                    } catch (Throwable unused2) {
                    }
                }
            }
            f232a = null;
            m69d();
            for (int i6 = 0; i6 < f256a.length; i6++) {
                f254b.addElement(new Integer(i6));
            }
            g();
            f271a.notifyDestroyed();
        } catch (Throwable unused3) {
        }
    }

    private static void h() {
        f240b = 0L;
        f241a = 0;
        m52c();
    }

    /* JADX INFO: renamed from: d, reason: collision with other method in class */
    private static boolean m70d() {
        return f253a.size() > 0 || f254b.size() > 0 || f > 0;
    }

    private void i() {
        g = true;
        new Thread(a).start();
        m57e();
        int i2 = 0;
        int i3 = 0;
        while (true) {
            if (i2 >= f && f253a.isEmpty() && f254b.isEmpty()) {
                synchronized (f230a) {
                    g = false;
                    f230a.notify();
                }
                f = 0;
                h();
                return;
            }
            if (!f254b.isEmpty()) {
                g();
                System.gc();
            }
            if (!f253a.isEmpty()) {
                m58f();
                System.gc();
            }
            if (i2 < f) {
                int iB = f232a.b(f234b[i2], i3);
                i3 = iB;
                if (iB == 0) {
                    i2++;
                }
            }
        }
    }

    private static void j() {
        int width = a.getWidth();
        int height = a.getHeight();
        if (f247b == width && f248c == height) {
            return;
        }
        f247b = width;
        f248c = height;
        if (f232a != null) {
            i(2);
        }
    }

    private void j(int i2) {
        j = i2;
        b(a.getGraphics());
        a.flushGraphics();
        j = 0;
    }

    private static void k() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (f240b != 0) {
            int i2 = (int) (jCurrentTimeMillis - f240b);
            f241a = i2;
            int i3 = i2 / f242i;
            f241a = i3;
            if (i3 > f239h) {
                f241a = f239h;
            }
        } else {
            f241a = 0;
        }
        f240b = jCurrentTimeMillis;
        f273l = false;
        for (int i4 = 0; i4 < f242i; i4++) {
            for (int i5 = 0; i5 < w; i5++) {
                f232a.m35b(f272f[i5]);
                f272f[i5] = -1;
            }
            w = 0;
            v = t | u;
            u = 0;
            int iM36a = f232a.m36a(0);
            while (true) {
                int i6 = iM36a;
                if (i6 == 0) {
                    break;
                } else {
                    iM36a = f232a.m36a(i6);
                }
            }
            if (m70d()) {
                return;
            }
        }
    }

    private static void l() {
        synchronized (f231b) {
            if (!m70d()) {
                f236f = false;
                i(3);
            }
            if (f235e) {
                try {
                    f231b.wait();
                } catch (InterruptedException unused) {
                }
            }
        }
        h();
    }

    private void b(Graphics graphics) {
        if (j == 0) {
            return;
        }
        try {
            f249a = graphics;
            f250b = graphics;
            graphics.setClip(0, 0, f247b, f248c);
            if (f232a == null) {
                graphics.setColor(0);
                graphics.fillRect(0, 0, f247b, f248c);
            } else {
                if (!c) {
                    return;
                }
                for (int iA = f232a.a(0, j); iA != 0; iA = f232a.a(iA, j)) {
                }
            }
            graphics.setClip(0, 0, f247b, f248c);
            for (int i2 = 0; i2 < 3; i2++) {
                String str = f244b[i2];
                if (str != null) {
                    int iM48c = m48c(i2);
                    int i3 = (iM48c & 4) == 4 ? 2 : 0;
                    if ((iM48c & 8) == 8) {
                        i3 = f247b - 2;
                    }
                    if ((iM48c & 1) == 1) {
                        i3 = f247b >> 1;
                    }
                    int i4 = (iM48c & 16) == 16 ? 2 : 0;
                    if ((iM48c & 32) == 32) {
                        i4 = f248c - 2;
                    }
                    if ((iM48c & 2) == 2) {
                        i4 = f248c >> 1;
                    }
                    n.a(str, f245c[i2], i3, i4, iM48c);
                }
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: e, reason: collision with other method in class */
    private static int m71e(int i2) {
        if (i2 == -7) {
            return 5;
        }
        if (i2 == -6) {
            return 6;
        }
        if (i2 == -5) {
            return 7;
        }
        switch (i2) {
            case 35:
                return 21;
            case 36:
            case 37:
            case 38:
            case 39:
            case 40:
            case 41:
            case 43:
            case 44:
            case 45:
            case 46:
            case 47:
            default:
                try {
                    switch (a.getGameAction(i2)) {
                        case 1:
                            return 1;
                        case 2:
                            return 3;
                        case 3:
                        case 4:
                        default:
                            return -1;
                        case 5:
                            return 4;
                        case 6:
                            return 2;
                    }
                } catch (IllegalArgumentException unused) {
                    return -1;
                }
            case 42:
                return 20;
            case 48:
                return 10;
            case 49:
                return 11;
            case 50:
                return 12;
            case 51:
                return 13;
            case 52:
                return 14;
            case 53:
                return 15;
            case 54:
                return 16;
            case 55:
                return 17;
            case 56:
                return 18;
            case 57:
                return 19;
        }
    }

    private static void d(int i2, int i3) {
        if (!f273l && c) {
            try {
                if ((i3 & 8) == 8) {
                    i2 = m71e(i2);
                }
                if (s == 2) {
                    if (i2 == 15) {
                        i2 = 7;
                    } else if (i2 == 12) {
                        i2 = 1;
                    } else if (i2 == 14) {
                        i2 = 3;
                    } else if (i2 == 18) {
                        i2 = 2;
                    } else if (i2 == 16) {
                        i2 = 4;
                    }
                }
                if (s != 3 || ((i2 < 10 || i2 > 21) && i2 != 21)) {
                    if ((i3 & 1) != 1) {
                        if ((i3 & 2) != 2 || i2 == -1) {
                            return;
                        }
                        t &= (1 << i2) ^ (-1);
                        return;
                    }
                    if (w < 20) {
                        f272f[w] = i2;
                        w++;
                    }
                    if (i2 != -1) {
                        t |= 1 << i2;
                        u |= 1 << i2;
                        return;
                    }
                    return;
                }
                if ((i3 & 1) != 1) {
                    if ((i3 & 2) == 2) {
                        int i4 = i2;
                        if (i4 >= 10 && i4 <= 19 && System.currentTimeMillis() - f274c > 1200) {
                            y = 0;
                            f274c = 0L;
                        }
                        k(i4);
                        return;
                    }
                    return;
                }
                int i5 = i2;
                if (i5 != 21) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if (jCurrentTimeMillis - f274c >= 700 || i5 != x) {
                        y = 0;
                    } else {
                        y++;
                    }
                    int i6 = i5 - 10;
                    if (f278a[i6].length == 0 || i6 < 0) {
                        return;
                    }
                    f274c = jCurrentTimeMillis;
                    x = i5;
                    char c2 = f278a[i6][y % f278a[i6].length];
                    if ((i5 == z && c2 == f277a) || f276m) {
                        return;
                    }
                    z = i5;
                    f277a = c2;
                    f275d = System.currentTimeMillis();
                    f276m = true;
                }
            } catch (Throwable unused) {
            }
        }
    }

    private static void k(int i2) {
        if (i2 == z && f276m) {
            f276m = false;
            z = 999;
            f277a = ' ';
        }
    }

    protected final void keyPressed(int i2) {
        d(i2, 9);
    }

    protected final void keyReleased(int i2) {
        d(i2, 10);
    }

    protected final void showNotify() {
        h(5);
    }

    protected final void hideNotify() {
        h(4);
    }

    public final void paint(Graphics graphics) {
        super.paint(graphics);
    }

    public final void commandAction(Command command, Displayable displayable) {
    }
}
