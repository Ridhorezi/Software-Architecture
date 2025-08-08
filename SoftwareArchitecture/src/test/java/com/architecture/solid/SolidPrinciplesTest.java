package com.architecture.solid;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.Arrays;
import java.util.List;

public class SolidPrinciplesTest {

    @Test
    void testSingleResponsibility() {
        SolidPrinciples.UserService userService = new SolidPrinciples.UserService();
        userService.registerUser("testuser");
        SolidPrinciples.EmailService emailService = new SolidPrinciples.EmailService();
        emailService.sendEmail("test@example.com", "Welcome");
        System.out.println("SRP: Each class has single responsibility");
    }

    @Test
    void testOpenClosedPrinciple() {
        List<SolidPrinciples.Shape> shapes = Arrays.asList(
            new SolidPrinciples.Rectangle(5, 4),
            new SolidPrinciples.Rectangle(3, 6)
        );
        
        SolidPrinciples.AreaCalculator calculator = new SolidPrinciples.AreaCalculator();
        double totalArea = calculator.calculateTotalArea(shapes);
        assertEquals(38.0, totalArea);
        System.out.println("OCP: Total area calculated is " + totalArea);
    }

    @Test
    void testLiskovSubstitution() {
        SolidPrinciples.Bird bird = new SolidPrinciples.Bird();
        bird.eat();
        SolidPrinciples.Bird flyingBird = new SolidPrinciples.FlyingBird();
        flyingBird.eat();
        System.out.println("LSP: FlyingBird can substitute Bird without issues");
    }

    @Test
    void testInterfaceSegregation() {
        SolidPrinciples.HumanWorker worker = new SolidPrinciples.HumanWorker();
        worker.work();
        worker.eat();
        System.out.println("ISP: HumanWorker implements only needed interfaces");
    }

    @Test
    void testDependencyInversion() {
        SolidPrinciples.Database db = new SolidPrinciples.MySQLDatabase();
        SolidPrinciples.DataManager manager = new SolidPrinciples.DataManager(db);
        manager.saveData("Test data");
        System.out.println("DIP: DataManager depends on Database abstraction");
    }
}