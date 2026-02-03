
    public class Calculator {
        private String name;

        public Calculator(String name) {
            this.name = name;
        }

        // Add two numbers
        public double add(double a, double b) {
            return a + b;
        }

        // Subtract b from a
        public double subtract(double a, double b) {
            return a - b;
        }

        // Multiply two numbers
        public double multiply(double a, double b) {
            return a * b;
        }

        // Divide a by b
        public double divide(double a, double b) throws IllegalArgumentException {
            if (b == 0) {
                throw new IllegalArgumentException("Cannot divide by zero!");
            }
            return a / b;
        }
    }


