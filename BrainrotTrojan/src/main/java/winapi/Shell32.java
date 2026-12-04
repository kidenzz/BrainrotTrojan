package winapi;

import com.sun.jna.Native;
import com.sun.jna.platform.win32.WinDef.HICON;
import com.sun.jna.win32.StdCallLibrary;

public interface Shell32 extends StdCallLibrary {

    Shell32 INSTANCE = Native.load(
        "shell32",
        Shell32.class
    );


    int ExtractIconEx(
        String file,
        int index,
        HICON[] large,
        HICON[] small,
        int count
    );
}