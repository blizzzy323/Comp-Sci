//(c) A+ Computer Science
//www.apluscompsci.com
//Name -

import static java.lang.System.*;

public class WordLab2 implements Comparable<WordLab2>
{
	private String word;

	public WordLab2( String s)
	{
		word=s;
	}

	private int numVowels()
	{
		String vowels = "AEIOUaeiou";
		int vowelCount=0;
		for(int i =0; i<word.length(); i++){
			for(int j =0; j<vowels.length(); j++){
				if(word.charAt(i)==vowels.charAt(j)){
					vowelCount++;
				}
			}
		}
		return vowelCount;
	}

	public int compareTo(WordLab2 rhs)
	{
		 if(this.numVowels() != rhs.numVowels())
		 {
			 return this.numVowels() - rhs.numVowels();
		 }
		 return word.compareTo(rhs.word);
	}

	public String toString()
	{
		return word;
	}
}
