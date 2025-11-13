public class test {
    public static void main(String[] args) {
        String[] lang = { "PHP", "J", "C++", "Python" };
        int exist = 0;
        for (int i = 0; i < lang.length; i++) {
            if (lang[i].equals("J")) {
                exist++;
            }
        }
        if (exist > 0) {
            System.out.println("Java existe dans le tableau.");
        } else {
            System.out.println("Java n'existe pas dans le tableau.");
        }
    }

}
