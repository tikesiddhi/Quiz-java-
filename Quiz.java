import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
public class Quiz
{
	public static void main(String[] args) {
	    Map<String,String> quiz=new HashMap<>();
	    quiz.put("Capital of France?","Paris");
	    quiz.put("5 + 3?","8");
	    quiz.put("Java is a ____ language?","Programming");
	    quiz.put("What is 10/2","5");
	    
	    Scanner sc=new Scanner(System.in);
	    int score=0;
	    for(Map.Entry<String,String> q:quiz.entrySet()){
	        System.out.println(q.getKey());
	        System.out.print("Your Answer: ");
	        String useranswer=sc.nextLine().trim();
	        if(useranswer.equalsIgnoreCase(q.getValue())){
	            System.out.println("Correct!\n");
	            score++;
	        }
	        else{
	            System.out.println("Wrong! Correct Answer: "+q.getValue());
	        }
	    }
	    System.out.println("Quiz completed! Your score: "+score+" outof "+quiz.size());
        sc.close();
	}
}
