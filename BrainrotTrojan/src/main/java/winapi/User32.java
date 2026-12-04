package winapi;

import com.sun.jna.Native;
import com.sun.jna.Pointer;
import com.sun.jna.platform.win32.WinDef.HBRUSH;
import com.sun.jna.platform.win32.WinDef.HDC;
import com.sun.jna.platform.win32.WinDef.HICON;
import com.sun.jna.platform.win32.WinDef.HINSTANCE;
import com.sun.jna.platform.win32.WinDef.HWND;
import com.sun.jna.win32.StdCallLibrary;
import com.sun.jna.win32.W32APIOptions;

public interface User32 extends StdCallLibrary {

    User32 INSTANCE = Native.load(
        "user32",
        User32.class,
        W32APIOptions.DEFAULT_OPTIONS
    );

    HWND GetDesktopWindow();
    HDC GetWindowDC(HWND hWnd);
    int ReleaseDC(HWND hwnd, HDC hdc);
    boolean SystemParametersInfoW(int uiAction, int uiParam, String pvParam, int fWinIni);
    boolean SystemParametersInfoW(int uiAction, int uiParam, char[] pvParam, int fWinIni);

    boolean DrawIconEx(
        HDC hdc,
        int x,
        int y,
        HICON hIcon,
        int cxWidth,
        int cyWidth,
        int istepIfAniCur,
        HBRUSH hBrush,
        int flags
    );

    HICON LoadIconW(
        HINSTANCE hInstance,
        Pointer lpIconName
    );

    int MessageBox(
        HWND hWnd,
        String lpText,
        String lpCaption,
        int uType
    );

    int FindWindowW(
        String className,
        String windowName
    );

    boolean SetWindowPos(
        int hwnd,
        int hwndInsertAfter,
        int x,
        int y,
        int cx,
        int cy,
        int flags
    );
    
    HWND CreateWindowExW(
    	    int dwExStyle,
    	    String lpClassName,
    	    String lpWindowName,
    	    int dwStyle,
    	    int x,
    	    int y,
    	    int width,
    	    int height,
    	    HWND hWndParent,
    	    Pointer hMenu,
    	    HINSTANCE hInstance,
    	    Pointer lpParam
    	);

    	boolean ShowWindow(
    	    HWND hWnd,
    	    int nCmdShow
    	);
    
    	HICON LoadImage(
                HINSTANCE hInst,
                String name,
                int type,
                int cx,
                int cy,
                int flags
        );
}