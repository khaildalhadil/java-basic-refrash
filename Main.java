import java.util.Scanner;

class Main {

  
  public static void main(String[] args) {
    
    QuestionService questionService = new QuestionService();
    Question[] questions = questionService.StartQuiz();
    int score = 0;
    int start = 0;
    int end = questions.length;

    Scanner userInput = new Scanner(System.in);

    
    System.out.println("Welcome to the Quiz! Please answer the following questions:");

    for(int index = 0; index < end; index++) {
      System.out.println("***************************************");
      System.out.println(questions[index].question);

      for(int qIndex = 0; qIndex < 4; qIndex++) {
        System.out.println(questions[index].options[qIndex]);
      }

      String userAnswer = userInput.nextLine().toUpperCase();
      
      if (userAnswer.equals(questions[index].answer)) {
        score = score + 1;
      }
    }

    System.out.println("Thank you, Your Score is: " + score + " From " + questionService.StartQuiz().length);

  }
}