//(c) A+ Computer Science
//www.apluscompsci.com
//Name - Andrew Brown

public class WordLab implements Comparable<WordLab>
{
   private String word;

   public WordLab(String s)
   {
      word = s;
   }

   public int compareTo(WordLab rhs)
   {
      if(word.length() != rhs.word.length())
      {
         return word.length() - rhs.word.length();
      }
      return word.compareTo(rhs.word);
   }

   public String toString()
   {
      return word;
   }
}