public class Question
{
    private int id ; 
    private String question ;
    private String op1;
    private String op2;
    private String op3;
    private String op4;
    int correctAnswer;

    public Question(int i, String string, String string2, String string3, String string4, String string5,
            String string6) {
        this.id = i;
        this.question = string;
        this.op1 = string2;
        this.op2 = string3;
        this.op3 = string4;
        this.op4 = string5;
        this.correctAnswer = string6.equals("JDK ") ? 1 : string6.equals("JRE") ? 2 : string6.equals("JVM") ? 3 : 4;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getQuestion() {
        return question;
    }

    public void setQuestion(String question) {
        this.question = question;
    }

    public String getOp1() {
        return op1;
    }

    public void setOp1(String op1) {
        this.op1 = op1;
    }

    public String getOp2() {
        return op2;
    }

    public void setOp2(String op2) {
        this.op2 = op2;
    }

    public String getOp3() {
        return op3;
    }

    public void setOp3(String op3) {
        this.op3 = op3;
    }

    public String getOp4() {
        return op4;
    }

    public void setOp4(String op4) {
        this.op4 = op4;
    }

    public int getCorrectAnswer() {
        return correctAnswer;
    }

    public void setCorrectAnswer(int correctAnswer) {
        this.correctAnswer = correctAnswer;
    }

    
}