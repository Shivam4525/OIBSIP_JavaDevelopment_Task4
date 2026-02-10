package exammodel;

public class ExamData {

    public static Question[] getQuestions() {

        return new Question[]{
                new Question(
                        "Q1) Which keyword is used to create an object in Java?",
                        new String[]{"class", "new", "static", "void"},
                        1
                ),
                new Question(
                        "Q2) Which of the following is not a Java feature?",
                        new String[]{"Object Oriented", "Platform Independent", "Pointer Support", "Secure"},
                        2
                ),
                new Question(
                        "Q3) Which method is the entry point of Java program?",
                        new String[]{"start()", "main()", "run()", "execute()"},
                        1
                ),
                new Question(
                        "Q4) Which package is used for Swing GUI?",
                        new String[]{"java.util", "java.sql", "javax.swing", "java.io"},
                        2
                ),
                new Question(
                        "Q5) Which is used for inheritance in Java?",
                        new String[]{"extends", "implements", "import", "super"},
                        0
                )
        };
    }
}
