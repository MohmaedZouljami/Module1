public class oefE2 {
    public static void main(String[] args) {
        String zin1 = "the quick brown fox ";
        String zin2 = "Jumps over the lazy dog";
        String samen = zin1 + " " + zin2;
        String vervangen = samen.replace("fox", "cat");
        System.out.println("origneel: " + samen);
        System.out.println("vervangen: " +vervangen);
    }}
