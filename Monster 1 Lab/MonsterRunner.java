//(c) A+ Computer Science
//www.apluscompsci.com
//Name -

import java.util.Scanner;
import static java.lang.System.*;

public class MonsterRunner
{
    public static void main( String args[] )
    {
        Scanner keyboard = new Scanner(System.in);

        // ask for name and size for monster one
        out.print("Enter 1st monster's name : ");
        String name1 = keyboard.next();
        out.print("Enter 1st monster's size : ");
        int size1 = keyboard.nextInt();
        Monster m1 = new Skeleton(name1, size1);

        out.println();

        // ask for name and size for monster two
        out.print("Enter 2nd monster's name : ");
        String name2 = keyboard.next();
        out.print("Enter 2nd monster's size : ");
        int size2 = keyboard.nextInt();
        Monster m2 = new Skeleton(name2, size2);

        out.println();

        // display the monsters
        out.println("Monster 1 - " + m1);
        out.println("Monster 2 - " + m2);
        out.println();

        // compare sizes
        if (m1.isBigger(m2))
            out.println("Monster one is bigger than Monster two.");
        else if (m1.isSmaller(m2))
            out.println("Monster one is smaller than Monster two.");
        else
            out.println("Monster one and Monster two are the same size.");

        // compare names
        if (m1.namesTheSame(m2))
            out.println("Monster one and Monster two have the same name.");
        else
            out.println("Monster one and Monster two do not have the same name.");
    }
}
