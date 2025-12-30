public class task8 {
    public static void main(String[] args) {
        long num = 122;
        long cube = cube(num);
        System.out.println(cube);
    }

    public static long cube(long num){
        return (long) Math.pow(num, 3);
    }
}
