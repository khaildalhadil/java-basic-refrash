public class QuestionService {
  
  public Question[] StartQuiz() {
    Question[] questions = new Question[5];
    questions[0] = new Question(1, "What is the capital of France?", new String[]{"A) Paris", "B) London", "C) Rome", "D) Berlin"}, "A");
    questions[1] = new Question(2, "What is the largest planet in our solar system?", new String[]{"A) Earth", "B) Jupiter", "C) Saturn", "D) Mars"}, "B");
    questions[2] = new Question(3, "Who wrote 'To Kill a Mockingbird'?", new String[]{"A) Harper Lee", "B) Mark Twain", "C) J.K. Rowling", "D) Ernest Hemingway"}, "A");
    questions[3] = new Question(4, "What is the chemical symbol for water?", new String[]{"A) H2O", "B) CO2", "C) O2", "D) NaCl"}, "A");
    questions[4] = new Question(5, "Who painted the Mona Lisa?", new String[]{"A) Vincent van Gogh", "B) Pablo Picasso", "C) Leonardo da Vinci", "D) Michelangelo"}, "C");
    
    return questions;
  }
  
}
