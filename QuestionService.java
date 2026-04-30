import java.util.Scanner;

public class QuestionService {

    Question[] questions = new Question[5];
    String[] in = new String[5];

    public QuestionService() {
        questions[0] = new Question(1, "How many continents are there?", 5, 6, 7, 8, "7");
        questions[1] = new Question(2, "Number of bits in a byte", 2, 4, 8, 16, "8");
        questions[2] = new Question(3, "Square root of 81", 7, 8, 9, 10, "9");
        questions[3] = new Question(4, "Value of 2^5", 16, 32, 64, 128, "32");
        questions[4] = new Question(5, "Total degrees in a triangle", 90, 120, 180, 360, "180");

    }

    public void displayQuestion() {
        int i = 0;
        for (Question q : questions){
            System.out.println("Question No : " + q.getId());
            System.out.println(q.getQuestion());
            System.out.println(q.getOpt1());
            System.out.println(q.getOpt2());
            System.out.println(q.getOpt3());
            System.out.println(q.getOpt4());
            Scanner sc = new Scanner(System.in);
            in[i] = sc.nextLine();
            i++;
        }
        System.out.print("Your Options are ");
        for(String s : in){

            System.out.print(s + " ");
        }
        System.out.println();
    }

    public void CalucalteScore(){
        int score = 0;
        for (int i = 0; i < questions.length; i++) {
            Question que = questions[i];
            String actualAnswer = que.getAnswer();
            String userAnswer = in[i];
            if(actualAnswer.equals(userAnswer)){
                score++;
            }
        }
        System.out.println("Quiz Score is " + score);

    }
}
