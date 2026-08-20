package practice;

public class ArrayList {
    public static void main(String[] args) {

        String[] newVar = {"ben martin", "Benny & Betty", "Hugo"};

        String[] var;
        var = new String[]{"Even", "Odd", "Perfect", "Prime"};

        for(int i=0;i<newVar.length;i++){
            System.out.printf("%s ", newVar[i]);
        }
        System.out.println("\n");
        System.out.println("The new captured names");

        for(int i=0;i<var.length;i++){
            System.out.printf("%s " ,var[i]);
        }
        System.out.printf("%n");
        String[] names;
        names = new String[]{"Bane", "Joh"};
        String[] surnames;
        surnames = new String[]{"benjamin", "Paul", "Mthe", "Subramoney"};

        System.out.printf("Surnames are: %n");
        for(int counter=0;counter<surnames.length;counter++){
            System.out.printf("%s ", surnames[counter]);
        }

        System.out.printf("%nThe names is: %s", names[0]);
        System.out.printf("%n");
        System.out.printf("The surnames are: %s", surnames);
        System.out.printf("%n%n%n");

        int[] array = new int[5];
        System.out.printf("%s%n", "Index Count");
        for(int counter=0; counter < array.length;counter++){
            System.out.printf("%5d%s%8d%n", counter,"          ",array[counter]);

        }

        String[] n = {"Peter", "Kelvin","John", "Ben"};

        for(int counter=0;counter<n.length;counter++){
            System.out.println("The names are: " + n[counter]);
        }

//        Multidimentional Arrays Syntax

        int[][] id, age = new int[5][5];
    }

}
