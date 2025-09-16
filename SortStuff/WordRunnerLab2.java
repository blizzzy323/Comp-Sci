//(c) A+ Computer Science
//www.apluscompsci.com
//Name -

import java.io.File;
import java.io.IOException;
import java.util.Scanner;
import java.util.Arrays;
import static java.lang.System.*;

public class WordRunnerLab2
{
	public static void main( String args[] ) throws IOException
	{
		Scanner file = new Scanner(new File("word.dat"));

        int size = file.nextInt();
        file.nextLine();
        WordLab2[] words = new WordLab2[size];
        for(int i = 0; i < size; i++)
        {
            String w = file.nextLine();
            words[i] = new WordLab2(w);
        }

        Arrays.sort(words);

        for(WordLab2 w : words)
        {
            out.println(w);
        }
	}
}
