package interpreter_Iterator_Patterns;

public class InterpreterDemo {
    public static void main(String[] args) {

        Expression java = new TerminalExpression("Java");
        Expression python = new TerminalExpression("Python");

        Expression orExpr = new OrExpression(java, python);

        System.out.println("=== Interpreter Pattern Output ===");
        System.out.println(orExpr.interpret("I love Java"));   // true
        System.out.println(orExpr.interpret("I love C++"));    // false
    }
}


