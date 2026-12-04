package winapi;

import com.sun.jna.Pointer;

public class WinConstants {

    public static final Pointer IDI_APPLICATION = Pointer.createConstant(32512);
    public static final Pointer IDI_HAND = Pointer.createConstant(32513);
    public static final Pointer IDI_QUESTION = Pointer.createConstant(32514);
    public static final Pointer IDI_EXCLAMATION = Pointer.createConstant(32515);
    public static final Pointer IDI_ASTERISK = Pointer.createConstant(32516);
    
    public static final int IMAGE_BITMAP = 0;
    public static final int IMAGE_ICON = 1;
    public static final int IMAGE_CURSOR = 2;
    
    public static final int LR_DEFAULTCOLOR = 0x0000;
    public static final int LR_LOADFROMFILE = 0x0010;
    public static final int LR_SHARED = 0x8000;
    public static final int LR_DEFAULTSIZE = 0x0040;
    
    public static final int DI_NORMAL = 0x0003;
    
    public static final int SPI_GETDESKWALLPAPER = 0x0073;
    public static final int SPI_SETDESKWALLPAPER = 0x0014;
    public static final int MAX_PATH = 260;
}