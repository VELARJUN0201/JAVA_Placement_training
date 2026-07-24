package java11.Basics.basic_1;

import java.util.logging.Logger;
public class variable {
    private static final Logger logger = Logger.getLogger(variable.class.getName());

    public static void main(String[] args) {

        String name = "Arjun";
        int age = 25;
        double percentage = 89.8;
        char grade = 'A';
        boolean is_passed = true;

        logger.info("Name :" + name);
        logger.info("Age :" + age);
        logger.info("Percentage :" + percentage);
        logger.info("Grade :" + grade);
        logger.info("Is Passed :" + is_passed);
    }
}