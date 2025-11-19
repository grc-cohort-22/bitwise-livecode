public class Practice {
    public static void main(String[] args) {
        // System.out.println("Yay bitwise operations!");
        int color = 0xc4246D;
        int blueMask = 0x0000ff;
        int blue = color & blueMask;
        int greenMask = 0x00ff00;
        int green = (color & greenMask) >> 8;
        // System.out.println(Integer.toHexString(blue));
        System.out.println(Integer.toHexString(green));
        // int x = 21;
        // int p = 0b11001;
        // int q = x & p;
        // System.out.println(Integer.toBinaryString(q));
        // int y = 0xcf4e;
        // int z = 94;
     
  
        // System.out.println(Integer.toBinaryString(z));
        // System.out.println(Integer.toHexString(z));
    }
}