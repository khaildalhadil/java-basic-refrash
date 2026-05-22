
class Question {

  int id;
  String question;
  String[] options;
  String answer;

  public Question(int id, String question, String[] op, String answer) {
    this.id = id;
    this.question = question;
    this.options = op;
    this.answer = answer;
  }
}