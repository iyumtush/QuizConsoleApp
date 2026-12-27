public class QuestionService {
    
    Question[] questions = new Question[5];

    public QuestionService()
    {
        questions[0] = new Question();
        questions[0].setId(1);
        questions[0].setQuestion("What is the capital of India ?");
        questions[0].setOp1("Berlin");
        questions[0].setOp2("Madrid");
        questions[0].setOp3("Paris");
        questions[0].setOp4("Rome");
        questions[0].setCorrectAnswer(3);
       
        questions[1] = new Question();
        questions[1].setId(2);
        questions[1].setQuestion("Who provide enviroment to the Java code to run ?");
        questions[1].setOp1("JVM");
        questions[1].setOp2("JRE");
        questions[1].setOp3(" JDK");
        questions[1].setOp4("JAR");
        questions[1].setCorrectAnswer(1);

        questions[2] = new Question(3, "Which is the best enterprise programming language ?", "C++", "Java", "Python", "Rust", "Java");
        
        questions[3] =  new Question(1, "Who converts bytecode to machine code" , "JDK " , "JRE" , "JVM" , "JAR" , "JVM");
       
    }
    public void displayQuestions()
    {
        System.out.println(questions[0].getQuestion());
        System.out.println(questions[1].getQuestion());
    }
}

  
