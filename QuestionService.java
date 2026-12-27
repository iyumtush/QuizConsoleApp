import java.util.Scanner;

public class QuestionService {
    
    Question[] questions = new Question[5];
    int selection[] = new int[5];
    public QuestionService()
    {
        questions[0] = new Question(1, "What is the capital of India ?", "Mumbai", "Chennai", "Delhi", "Jammu Kashmir", 1);
       
        questions[1] = new Question(2, "Who provide enviroment to the Java code to run ?", "JVM", "JRE", "JDK", "JAR", 2);
        questions[2] = new Question(3, "Which is the best enterprise programming language ?", "C++", "Java", "Python", "Rust", 2);
        questions[3] = new Question(4, "Who converts bytecode to machine code ?", "JDK ", "JRE", "JVM", "JAR", 3);
        questions[4] = new Question(5 , "Which OOP conecpt is used hide internal implementation ?", "Abstraction", "Encapsulation", "Inheritance", "Polymorphism", 3);
    }
    public void playQuiz()
    {
        int i = 0;
       for(Question q : questions)
       {
           System.out.println(q.getId()+")"+q.getQuestion());
           System.out.println("1. "+q.getOp1());
           System.out.println("2. "+q.getOp2());
           System.out.println("3. "+q.getOp3());
           System.out.println("4. "+q.getOp4());
           Scanner sc = new Scanner(System.in);
           System.out.print("Enter your answer : ");
           selection[i] = sc.nextInt();
           i++; 

           System.out.println("-----------------------------------------");
       }

       int qNum = 0;
       for(int s : selection)
       {
    	   qNum++;
           System.out.println("Given Answer for Q.No : "+qNum+" is : "+s);

        }

}
int score = 0;
public void displayScore()
       {
         for(int i = 0 ; i < questions.length; i++)
         {
            Question q = questions[i];
            if(q.getCorrectAnswer() == selection[i])
            {
                score++;
            }

         }
         System.out.println("Your score is : " + score);
}

public void displayResult()
{
   if(score >= 3)
   {
       System.out.println("You have passed the quiz");
   }
   else
   {
       System.out.println("You have failed the quiz");
   }

}

}
