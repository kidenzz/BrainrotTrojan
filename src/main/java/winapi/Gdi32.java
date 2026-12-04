package winapi;

import com.sun.jna.Native;
import com.sun.jna.platform.win32.WinDef.HBITMAP;
import com.sun.jna.platform.win32.WinDef.HDC;
import com.sun.jna.platform.win32.WinGDI.BITMAPINFO;
import com.sun.jna.platform.win32.WinNT.HANDLE;
import com.sun.jna.ptr.PointerByReference;
import com.sun.jna.win32.StdCallLibrary;
import com.sun.jna.win32.W32APIOptions;

public interface Gdi32 extends StdCallLibrary {

    Gdi32 INSTANCE = Native.load(
        "gdi32",
        Gdi32.class,
        W32APIOptions.DEFAULT_OPTIONS
    );


    boolean StretchBlt(
        HDC hdcDest,
        int xDest,
        int yDest,
        int widthDest,
        int heightDest,
        HDC hdcSrc,
        int xSrc,
        int ySrc,
        int widthSrc,
        int heightSrc,
        int rop
    );


    int SetBkMode(
        HDC hdc,
        int mode
    );
    
    boolean BitBlt(
	        HDC hdcDest,
	        int x,
	        int y,
	        int cx,
	        int cy,
	        HDC hdcSrc,
	        int x1,
	        int y1,
	        int x2,
	        int y2,
	        int rop
	);
	
	HDC CreateCompatibleDC(HDC hdc);
	HBITMAP CreateCompatibleBitmap(HDC hdc, int cx, int cy);
	HANDLE SelectObject(HDC hdc, HANDLE h);
	boolean DeleteObject(HANDLE hObject);
	boolean DeleteDC(HDC hdc);
	
	HBITMAP CreateDIBSection(
	        HDC hdc,
	        BITMAPINFO pbmi,
	        int usage,
	        PointerByReference ppvBits,
	        HANDLE hSection,
	        int offset
	);
}