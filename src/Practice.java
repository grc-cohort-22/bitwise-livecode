public class Practice {
    public static void main(String[] args) {
        // System.out.println("Yay bitwise operations!");
        // int x = 0b10101;
        // int p = 0b11001;

        // int q = x & p;

        // int y = 0xcf4e;
        // int z = 94;
        

        // System.out.println(x);
        // System.out.println(y);
        // System.out.println(Integer.toBinaryString(z));
        // System.out.println(Integer.toHexString(z));
        // System.out.println(Integer.toBinaryString(q));




        int color = 0xc4246d;


        //BLUE
        
        // int blueMask = 0x0000ff;
        // int blue = color & blueMask;
        // System.out.println(Integer.toHexString(blue));

        //GREEN

        int greenMask = 0x00ff00;
        int green = (color & greenMask) >> 8;
        System.out.println(Integer.toHexString(green));
    }
}