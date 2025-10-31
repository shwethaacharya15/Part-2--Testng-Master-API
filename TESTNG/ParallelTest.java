package TESTNG;

import org.testng.annotations.Test;

public class ParallelTest {

    @Test
    public void test1() throws InterruptedException {
        System.out.println(Thread.currentThread().getName() + " → Running test1");
        Thread.sleep(1000);
    }

    @Test
    public void test2() throws InterruptedException {
        System.out.println(Thread.currentThread().getName() + " → Running test2");
        Thread.sleep(1000);
    }

    @Test
    public void test3() throws InterruptedException {
        System.out.println(Thread.currentThread().getName() + " → Running test3");
        Thread.sleep(1000);
    }

    @Test
    public void test4() throws InterruptedException {
        System.out.println(Thread.currentThread().getName() + " → Running test4");
        Thread.sleep(1000);
    }
}
