public class Practice {
    public static void main(String[] args) {
        int color = 0xc4246d;
        int mask = 0x0000FF;
        int blue = color & mask;

        System.out.println(Integer.toHexString(blue));
        
        int x = 0b10101;
        int p = 0b11001;

        int q = x & p;
        System.out.println(Integer.toBinaryString(q));

        int y = 0xcf4e;
        int z = 94;
        
        System.out.println(Integer.toBinaryString(y));
        System.out.println(Integer.toHexString(z));

    }
}