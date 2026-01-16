import java.util.Scanner;

public class QuestionService {
   Question[] questions = new Question[10];
   String userAnswer[] = new String[10];
   public QuestionService(){
      questions[0] = new Question(1,"Size of int?",new String[]{"2 bytes","4 bytes","8 bytes","16 bytes"},"4 bytes");
      questions[1] = new Question(2,"Size of float?",new String[]{"2 bytes","4 bytes","8 bytes","16 bytes"},"4 bytes");
      questions[2] = new Question(3,"Size of double?",new String[]{"2 bytes","4 bytes","8 bytes","16 bytes"},"8 bytes");
      questions[3] = new Question(4,"Size of char?",new String[]{"2 bytes","4 bytes","8 bytes","16 bytes"},"2 bytes");
      questions[4] = new Question(5,"Size of boolean?",new String[]{"2 bytes","4 bytes","8 bytes","16 bytes"},"1 byte");
      questions[5] = new Question(6,"Size of long?",new String[]{"2 bytes","4 bytes","8 bytes","16 bytes"},"8 bytes");
      questions[6] = new Question(7,"Size of short?",new String[]{"2 bytes","4 bytes","8 bytes","16 bytes"},"2 bytes");
      questions[7] = new Question(8,"Size of byte?",new String[]{"1 byte","2 bytes","4 bytes","8 bytes"},"1 byte");
      questions[8] = new Question(9,"Size of void?",new String[]{"0 byte","1 byte","2 bytes","4 bytes"},"0 byte");
      questions[9] = new Question(10,"Size of String?",new String[]{"Depends on content","2 bytes","4 bytes","8 bytes"},"Depends on content");
   }
   public void playQuiz(){
        int i = 0 ;
         Scanner sc = new Scanner(System.in);
   for(Question q: questions){
    System.out.println("Question no: " + q.getId());
    System.out.println(q.getQuestion());
    for(String option : q.getOpt()){
         System.out.println(option);
    }
   
      System.out.println("Enter your answer: ");
      userAnswer[i] = sc.nextLine();
      i++;
      
   }
   sc.close();

   for(String ans: userAnswer){
      System.out.println("Your answer: " + ans);
   }

}
public void showResult(){
   int score = 0;
   for(int i=0; i<questions.length; i++){
      if(questions[i].getAnswer().equalsIgnoreCase(userAnswer[i])){
         score++;
      }
   }
   System.out.println("Your total score is: " + score + " out of " + questions.length);   
}
}